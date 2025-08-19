package X;

import Y.ACallableS34S0400000_48;
import android.content.Context;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.ButtonType;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246521Cpb extends AbstractC2166008Tv implements InterfaceC2246461CpV {
    public static final /* synthetic */ int LIZJ = 0;

    @Override // X.AbstractC2166008Tv
    public final String LIZLLL() {
        return "设置休息提醒间隔";
    }

    @Override // X.AbstractC2166008Tv
    public final void LJ() {
    }

    @Override // X.AbstractC2166008Tv
    public final NoticeType LJFF() {
        return NoticeType.Day;
    }

    @Override // X.InterfaceC2246461CpV
    public final boolean LIZ() {
        return ComplianceServiceProvider.antiAddictionService().LJJJJJL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2246521Cpb(C2165908Tu zoomInDayStyle) {
        super(zoomInDayStyle);
        Intrinsics.checkNotNullParameter(zoomInDayStyle, "zoomInDayStyle");
    }

    @Override // X.AbstractC2166008Tv
    public final String LIZIZ(int i) {
        Object objValueOf;
        int i2 = i % 60;
        if (i2 == 0) {
            objValueOf = Integer.valueOf(i / 60);
        } else {
            int i3 = i / 60;
            if (i2 / 60.0f < 0.1f) {
                objValueOf = Integer.valueOf(i3);
            } else {
                objValueOf = Float.valueOf(((int) ((i3 + r2) * 10)) / 10.0f);
            }
        }
        return "每隔" + objValueOf + "小时";
    }

    @Override // X.AbstractC2166008Tv
    public final void LJI(Context context, ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        super.LJI(context, buttonType);
        ImTask.callInBackground("DayAntiAddictionPushZoomInConfig_onButtonClick", new ACallableS34S0400000_48(this, buttonType, ComplianceServiceProvider.antiAddictionService(), context, 0));
    }
}
