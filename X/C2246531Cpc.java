package X;

import Y.ACallableS34S0400000_48;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.ButtonType;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246531Cpc extends AbstractC2166008Tv implements InterfaceC2246461CpV {
    public static final /* synthetic */ int LIZJ = 0;

    @Override // X.AbstractC2166008Tv
    public final String LIZLLL() {
        return "设置睡眠提醒时间";
    }

    @Override // X.AbstractC2166008Tv
    public final void LJ() {
    }

    @Override // X.AbstractC2166008Tv
    public final NoticeType LJFF() {
        return NoticeType.Night;
    }

    @Override // X.InterfaceC2246461CpV
    public final boolean LIZ() {
        return ComplianceServiceProvider.antiAddictionService().LJJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2246531Cpc(C2165908Tu zoomInNightStyle) {
        super(zoomInNightStyle);
        Intrinsics.checkNotNullParameter(zoomInNightStyle, "zoomInNightStyle");
    }

    @Override // X.AbstractC2166008Tv
    public final String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i / 100);
        sb.append((char) 28857);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2166008Tv
    public final void LJI(Context context, ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        super.LJI(context, buttonType);
        ImTask.callInBackground("NightAntiAddictionPushZoomInConfig_onButtonClick", new ACallableS34S0400000_48(this, buttonType, ComplianceServiceProvider.antiAddictionService(), context, 1));
    }
}
