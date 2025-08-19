package X;

import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;

/* renamed from: X.0X8W, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8W {
    public float LIZ = 1.0f;
    public final /* synthetic */ DanmakuConfig LIZIZ;

    public C0X8W(DanmakuConfig danmakuConfig) {
        this.LIZIZ = danmakuConfig;
    }

    public final void LIZ(float f) {
        this.LIZ = f;
        C0X8Y c0x8y = this.LIZIZ.LIZJ;
        if (c0x8y != null) {
            c0x8y.LIZIZ.setValue(Integer.valueOf((int) (f * 255)));
        }
    }
}
