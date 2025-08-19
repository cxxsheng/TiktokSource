package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703100uJN extends AbstractC1703110uJO {
    public final Function0<Unit> d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1703100uJN(ViewGroup parent, Function0<Unit> onSelectSilentMember) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onSelectSilentMember, "onSelectSilentMember");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1906, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.d = onSelectSilentMember;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 2709));
    }

    @Override // X.AbstractC1703110uJO
    public final void h2(IMMember silentMember, long j, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(silentMember, "silentMember");
        View view = this.c;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        C555440Ljf c555440Ljf = new C555440Ljf(this.a);
        c555440Ljf.LIZ("cause_SilentMemberViewHolder");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJ = R.drawable.im_ic_input_multi_panel_opt;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        new C0MXZ().LJIIJ(this.itemView);
        this.b.setText(this.itemView.getContext().getString(R.string.__res_0x7f113b0a));
    }
}
