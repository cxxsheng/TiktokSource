package X;

import android.os.Handler;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0X8U, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8U {
    public float LIZJ;
    public final /* synthetic */ DanmakuConfig LJII;
    public int LIZ = 4;
    public boolean LIZIZ = true;
    public int LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public long LJ = 8000;
    public float LJFF = 18.0f;
    public float LJI = 24.0f;

    public final void LIZ(float f) {
        this.LIZJ = f;
        C0X8Y c0x8y = this.LJII.LIZJ;
        if (c0x8y != null) {
            c0x8y.LJFF.setValue(Float.valueOf(f));
        }
    }

    public final void LIZIZ(int i) {
        if (i == 0) {
            return;
        }
        this.LIZ = i;
        C0X8Y c0x8y = this.LJII.LIZJ;
        if (c0x8y != null) {
            c0x8y.LIZLLL.setValue(Integer.valueOf(i));
        }
    }

    public final void LIZJ(boolean z) {
        this.LIZIZ = z;
        C0X8Y c0x8y = this.LJII.LIZJ;
        if (c0x8y != null) {
            c0x8y.LJ.setValue(Boolean.valueOf(z));
        }
    }

    public final void LJ(long j) {
        this.LJ = j;
        C0X8Y c0x8y = this.LJII.LIZJ;
        if (c0x8y != null) {
            c0x8y.LJI.setValue(Long.valueOf(j));
        }
    }

    public C0X8U(DanmakuConfig danmakuConfig) {
        this.LJII = danmakuConfig;
    }

    public final void LIZLLL(float f) {
        if (f >= 0.0f && f != this.LJFF) {
            this.LJFF = f;
            DanmakuConfig danmakuConfig = this.LJII;
            float f2 = danmakuConfig.LJII.LJFF;
            if (f2 != danmakuConfig.LJI) {
                danmakuConfig.LJI = f2;
            }
            QmiHandler.removeCallbacks2((Handler) danmakuConfig.LJIIIIZZ.getValue(), (Runnable) danmakuConfig.LJIIIZ.getValue());
            ((Handler) danmakuConfig.LJIIIIZZ.getValue()).post((Runnable) danmakuConfig.LJIIIZ.getValue());
        }
    }
}
