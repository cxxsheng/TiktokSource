package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10IZ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10IZ extends AbstractC19264310Ic {
    public DuxTextView LJII;
    public DmtTextView LJIIIIZZ;
    public View LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Boolean boolValueOf;
        String string;
        CharSequence text;
        DmtTextView dmtTextView;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            if (c1dxtLIZ != null) {
                boolValueOf = Boolean.valueOf(c1dxtLIZ.LJJIJIIJI(aweme));
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf) && (dmtTextView = this.LJIIIIZZ) != null) {
                ViewExtensionsKt.makeGone(dmtTextView);
            }
            Lazy lazy = PostTabHolderHelper.LIZ;
            PostTabHolderHelper.LJIILL(aweme, this.LJII);
            DuxTextView duxTextView = this.LJII;
            if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
                string = "";
            }
            this.LJIIJ = string;
            DmtTextView dmtTextView2 = this.LJIIIIZZ;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(C207520162h.LIZ(aweme.getCreateTime() * 1000, LJIIIZ()));
            }
            this.LJIIJJI = C207520162h.LJFF(aweme.getCreateTime() * 1000);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._12h_res_0x7f0ab63c);
        this.LJII = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._14m_res_0x7f0ab691);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3533));
        }
        DuxTextView duxTextView = this.LJII;
        if (duxTextView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            duxTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
        }
    }
}
