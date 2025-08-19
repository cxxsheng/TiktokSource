package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17WF, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C17WF implements C17RV, Runnable {
    public CallbackRunnable _d_p;
    public final long a;
    public final ILiveplaysHonorInfo b;
    public final C17NF c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        MainThreadPostUtils.LIZLLL(this);
    }

    @Override // X.C17RV
    public final long getId() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C17WD) this).LIZ();
    }

    @Override // X.C17RV
    public final void stopPlay() {
        ((C17WD) this).LIZ();
    }

    public C17WF(long j, ILiveplaysHonorInfo honorInfo, C17NF provider) {
        Intrinsics.checkNotNullParameter(honorInfo, "honorInfo");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = j;
        this.b = honorInfo;
        this.c = provider;
    }
}
