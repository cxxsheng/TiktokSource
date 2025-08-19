package X;

import X.AnonymousClass1179;
import X.C117M;
import X.C382270Es2;
import X.RunnableC2053607uN;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.closefriends.relation.event.CloseFriendsEventCenter;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1179, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1179 implements Disposable, ByteXGenericLifecycleObserver {
    public final AnonymousClass1175 a;
    public C117M b;
    public final C381730ErA c;
    public boolean d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b = null;
        this.e = true;
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.117D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lifecycle lifecycle;
                LifecycleOwner lifecycleOwner = this.a.a.LJFF;
                if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.removeObserver(this.a);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1179.LIZIZ():void");
    }

    public AnonymousClass1179(AnonymousClass1175 config, C117M c117m) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = c117m;
        this.c = C381730ErA.LIZ;
        if (config.LJFF != null) {
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.117C
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lifecycle lifecycle;
                    LifecycleOwner lifecycleOwner = this.a.a.LJFF;
                    if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                        lifecycle.addObserver(this.a);
                    }
                }
            });
        }
    }

    public final void LIZ(final int i, CloseFriendRelationStatus closeFriendRelationStatus, final String str, final String str2, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendChangeTask, onError, ");
        sb.append(i);
        sb.append(", ");
        sb.append(str);
        C117I.LIZ(StringBuilderCache.release(sb));
        this.c.LIZLLL(closeFriendRelationStatus.getValue(), this.a.LIZ, "task_error");
        final C117K c117k = new C117K(closeFriendRelationStatus, this.a.LIZ, str, th);
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.closefriends.relation.logic.CloseFriendChangeTask$onError$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C117M c117m;
                CloseFriendsDataCompactService closeFriendsDataCompactService = CloseFriendsDataCompactService.INSTANCE;
                boolean z = true;
                if (this.a.a.LIZIZ != 1) {
                    z = false;
                }
                closeFriendsDataCompactService.LIZIZ(i, str, str2, z);
                PublishSubject<C382270Es2> publishSubject = CloseFriendsEventCenter.LIZ;
                FamiliarFeedCommonExtensionsKt.LIZIZ(new RunnableC2053607uN(new ALambdaS922S0100000_38(c117k, 197)));
                AnonymousClass1179 anonymousClass1179 = this.a;
                ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(c117k, 198);
                if (!anonymousClass1179.e && (c117m = anonymousClass1179.b) != null) {
                    aLambdaS922S0100000_38.invoke(c117m);
                }
                this.a.dispose();
            }
        });
    }
}
