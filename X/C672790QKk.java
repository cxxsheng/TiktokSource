package X;

import Y.AConsumerS180S0000000_15;
import Y.AConsumerS274S0200000_15;
import Y.ARunnableS351S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0QKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672790QKk implements InterfaceC637840OtH {
    public final /* synthetic */ Runnable LIZ;
    public final /* synthetic */ C672780QKj LIZIZ;

    @Override // X.InterfaceC637840OtH
    public final void LIZ() {
        C672780QKj c672780QKj = this.LIZIZ;
        if (!c672780QKj.f2023m) {
            c672780QKj.n = Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS274S0200000_15(this, this.LIZ, 0), new AConsumerS180S0000000_15(2));
        }
    }

    public C672790QKk(C672780QKj c672780QKj, ARunnableS351S0100000_15 aRunnableS351S0100000_15) {
        this.LIZIZ = c672780QKj;
        this.LIZ = aRunnableS351S0100000_15;
    }

    @Override // X.InterfaceC637840OtH
    public final void onError(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) null);
        sb.append(",ret:");
        sb.append(i2);
        sb.append(",status:");
        sb.append(i);
        ALogger.e("StartLivePreviewFragment", StringBuilderCache.release(sb));
    }
}
