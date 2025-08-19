package Y;

import X.C0GU1;
import X.C1914690zoe;
import android.content.Context;
import com.bytedance.common.utility.Logger;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.external.ability.MvThemeServiceImpl;
import com.ss.android.ugc.aweme.services.mvtheme.OnProgressListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class AOSubscribeS67S0400000_9 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C1914690zoe> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$0(AOSubscribeS67S0400000_9 aOSubscribeS67S0400000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ((DitoPoiApi.DitoPoiRequestApi) ((DitoPoiApi) aOSubscribeS67S0400000_9.l0).LIZLLL.getValue()).getDitoChunkDataNoPathEncode((String) ((Ref.ObjectRef) aOSubscribeS67S0400000_9.l1).element, (Map) aOSubscribeS67S0400000_9.l2, (Map) aOSubscribeS67S0400000_9.l3).doOnError(new AConsumerS97S0100000_9(emitter, 2)).subscribe(new AConsumerS285S0200000_37((DitoPoiApi) aOSubscribeS67S0400000_9.l0, emitter, 6));
    }

    public static final void subscribe$1(AOSubscribeS67S0400000_9 aOSubscribeS67S0400000_9, final ObservableEmitter it) {
        OnProgressListener onProgressListener;
        Intrinsics.checkNotNullParameter(it, "it");
        C0GU1 c0gu1LIZ = ((MvThemeServiceImpl) aOSubscribeS67S0400000_9.l0).LIZ((Context) aOSubscribeS67S0400000_9.l1);
        if (c0gu1LIZ.LJIJI((Effect) aOSubscribeS67S0400000_9.l2)) {
            WeakReference weakReference = (WeakReference) aOSubscribeS67S0400000_9.l3;
            if (weakReference != null && (onProgressListener = (OnProgressListener) weakReference.get()) != null) {
                onProgressListener.onProgress(100);
            }
            it.onNext((Effect) aOSubscribeS67S0400000_9.l2);
            it.onComplete();
            return;
        }
        Effect effect = (Effect) aOSubscribeS67S0400000_9.l2;
        final WeakReference weakReference2 = (WeakReference) aOSubscribeS67S0400000_9.l3;
        c0gu1LIZ.fetchEffect(effect, new IEffectDownloadProgressListener() { // from class: X.0G3K
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                OnProgressListener onProgressListener2;
                if (!it.isDisposed()) {
                    if (effect2 == null) {
                        it.onError(new RuntimeException("downloadEffect fail"));
                        return;
                    }
                    WeakReference<OnProgressListener> weakReference3 = weakReference2;
                    if (weakReference3 != null && (onProgressListener2 = weakReference3.get()) != null) {
                        onProgressListener2.onProgress(100);
                    }
                    it.onNext(effect2);
                    it.onComplete();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                String effectId;
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadEffect failed,");
                if (effect2 != null) {
                    effectId = effect2.getEffectId();
                } else {
                    effectId = null;
                }
                sb.append(effectId);
                Logger.e("FamiliarBirthdayBless", StringBuilderCache.release(sb));
                if (it.isDisposed()) {
                    return;
                }
                ObservableEmitter<Effect> observableEmitter = it;
                String msg = e.getMsg();
                if (msg == null) {
                    msg = "";
                }
                observableEmitter.onError(new RuntimeException(msg));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
                WeakReference<OnProgressListener> weakReference3;
                OnProgressListener onProgressListener2;
                if (!it.isDisposed() && (weakReference3 = weakReference2) != null && (onProgressListener2 = weakReference3.get()) != null) {
                    onProgressListener2.onProgress(i);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS67S0400000_9(Object obj, DitoPoiApi ditoPoiApi, Ref.ObjectRef<String> objectRef, Map<String, ? extends Object> map, Map<String, String> map2) {
        this.$t = map2;
        this.l0 = obj;
        this.l1 = ditoPoiApi;
        this.l2 = objectRef;
        this.l3 = map;
    }
}
