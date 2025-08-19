package X;

import android.graphics.Color;
import android.graphics.Typeface;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;

/* renamed from: X.0X8V, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8V {
    public float LIZ = 48.0f;
    public Typeface LIZIZ;
    public final /* synthetic */ DanmakuConfig LIZJ;

    public C0X8V(DanmakuConfig danmakuConfig) {
        this.LIZJ = danmakuConfig;
        Color.argb(97, 0, 0, 0);
        this.LIZIZ = Typeface.DEFAULT;
        Color.argb(97, 0, 0, 0);
    }

    public final void LIZ(float f) {
        if (f == 0.0f) {
            return;
        }
        this.LIZ = f;
        C0X8Y c0x8y = this.LIZJ.LIZJ;
        if (c0x8y != null) {
            c0x8y.LIZJ.setValue(Float.valueOf(f));
        }
    }
}
