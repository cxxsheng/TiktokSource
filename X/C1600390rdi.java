package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600390rdi extends AbstractC1600420rdl<C1600480rdr> {
    public final C1600480rdr LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1600390rdi(BarrageSettingArea barrageArea, BarrageSettingFont barrageFont, float f) {
        C1600480rdr c1600480rdr;
        super(barrageArea, barrageFont, f);
        Intrinsics.checkNotNullParameter(barrageArea, "barrageArea");
        Intrinsics.checkNotNullParameter(barrageFont, "barrageFont");
        int i = C1600400rdj.LIZ[barrageFont.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        C1600540rdx.LIZ(28.0f);
                        c1600480rdr = new C1600480rdr(C1600540rdx.LIZ(28.0f), C1600540rdx.LIZ(52.5f), C1600540rdx.LIZ(28.0f), C1600540rdx.LIZ(17.5f), C1600540rdx.LIZ(24.0f), C1600540rdx.LIZ(14.0f));
                    } else {
                        C1600540rdx.LIZ(20.0f);
                        c1600480rdr = new C1600480rdr(C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(37.5f), C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(12.5f), C1600540rdx.LIZ(18.0f), C1600540rdx.LIZ(14.0f));
                    }
                } else {
                    C1600540rdx.LIZ(24.0f);
                    c1600480rdr = new C1600480rdr(C1600540rdx.LIZ(21.0f), C1600540rdx.LIZ(40.5f), C1600540rdx.LIZ(21.0f), C1600540rdx.LIZ(13.5f), C1600540rdx.LIZ(18.0f), C1600540rdx.LIZ(12.0f));
                }
            } else {
                C1600540rdx.LIZ(28.0f);
                c1600480rdr = new C1600480rdr(C1600540rdx.LIZ(28.0f), C1600540rdx.LIZ(52.5f), C1600540rdx.LIZ(28.0f), C1600540rdx.LIZ(17.5f), C1600540rdx.LIZ(24.0f), C1600540rdx.LIZ(14.0f));
            }
        } else {
            C1600540rdx.LIZ(32.0f);
            c1600480rdr = new C1600480rdr(C1600540rdx.LIZ(32.0f), C1600540rdx.LIZ(60.0f), C1600540rdx.LIZ(32.0f), C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(26.0f), C1600540rdx.LIZ(22.0f));
        }
        this.LIZLLL = c1600480rdr;
    }
}
