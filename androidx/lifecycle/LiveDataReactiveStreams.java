package androidx.lifecycle;

import X.InterfaceC1631510sRu;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class LiveDataReactiveStreams {

    public static class PublisherLiveData<T> extends LiveData<T> {
        public final Publisher<T> a;
        public final AtomicReference<PublisherLiveData<T>.LiveDataSubscriber> b = new AtomicReference<>();

        public final class LiveDataSubscriber extends AtomicReference<Subscription> implements InterfaceC1631510sRu<T> {
            public void cancelSubscription() {
                Subscription subscription = get();
                if (subscription != null) {
                    subscription.cancel();
                }
            }

            @Override // X.InterfaceC1631510sRu
            public void onComplete() {
                AtomicReference<PublisherLiveData<T>.LiveDataSubscriber> atomicReference = PublisherLiveData.this.b;
                while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
                }
            }

            public LiveDataSubscriber() {
            }

            @Override // X.InterfaceC1631510sRu
            public void onNext(T t2) {
                PublisherLiveData.this.postValue(t2);
            }

            @Override // X.InterfaceC1631510sRu
            public void onError(final Throwable th) {
                AtomicReference<PublisherLiveData<T>.LiveDataSubscriber> atomicReference = PublisherLiveData.this.b;
                while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
                }
                ArchTaskExecutor.getInstance().executeOnMainThread(new Runnable() { // from class: X.0sWm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        throw new RuntimeException("LiveData does not handle errors. Errors from publishers should be handled upstream and propagated as state", th);
                    }
                });
            }

            @Override // X.InterfaceC1631510sRu
            public void onSubscribe(Subscription subscription) {
                if (compareAndSet(null, subscription)) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.cancel();
                }
            }
        }

        @Override // androidx.lifecycle.LiveData
        public final void onActive() {
            super.onActive();
            PublisherLiveData<T>.LiveDataSubscriber liveDataSubscriber = new LiveDataSubscriber();
            this.b.set(liveDataSubscriber);
            this.a.subscribe(liveDataSubscriber);
        }

        @Override // androidx.lifecycle.LiveData
        public final void onInactive() {
            super.onInactive();
            PublisherLiveData<T>.LiveDataSubscriber andSet = this.b.getAndSet(null);
            if (andSet != null) {
                andSet.cancelSubscription();
            }
        }

        public PublisherLiveData(Publisher<T> publisher) {
            this.a = publisher;
        }
    }

    public static <T> LiveData<T> fromPublisher(Publisher<T> publisher) {
        return new PublisherLiveData(publisher);
    }

    public static <T> Publisher<T> toPublisher(final LifecycleOwner lifecycleOwner, final LiveData<T> liveData) {
        return new Publisher<T>(lifecycleOwner, liveData) { // from class: X.0sWl
            public final LifecycleOwner a;
            public final LiveData<T> b;

            @Override // org.reactivestreams.Publisher
            public final void subscribe(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
                interfaceC1631510sRu.onSubscribe(new C1634540sWn(interfaceC1631510sRu, this.a, this.b));
            }

            {
                this.a = lifecycleOwner;
                this.b = liveData;
            }
        };
    }
}
