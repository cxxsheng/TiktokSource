package X;

import Y.ACListenerS48S0200000_36;
import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xoy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838010xoy extends AbstractC1838680xq3 {
    public final String LIZIZ;
    public final String LIZJ;
    public final ShareParams LIZLLL;
    public DmtTextView LJ;
    public boolean LJFF;

    public final boolean LIZIZ() {
        List<C1842120xvb> listLIZ;
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null) {
            listLIZ = interfaceC555920LkRLIZ.LIZ();
        } else {
            listLIZ = null;
        }
        if (listLIZ == null || listLIZ.size() == 0) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        List<C1842120xvb> listLIZ;
        int size;
        DmtTextView dmtTextView = this.LJ;
        if (dmtTextView != null) {
            if (LIZIZ()) {
                DmtTextView dmtTextView2 = this.LJ;
                if (dmtTextView2 != null) {
                    dmtTextView2.setBackgroundDrawable(ContextCompat.getDrawable(dmtTextView.getContext(), R.drawable.im_picker_create_group_confirm_bg));
                }
                DmtTextView dmtTextView3 = this.LJ;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.ConstTextInverse));
                }
            } else {
                DmtTextView dmtTextView4 = this.LJ;
                if (dmtTextView4 != null) {
                    dmtTextView4.setBackgroundDrawable(ContextCompat.getDrawable(dmtTextView.getContext(), R.drawable.im_picker_create_group_disable_confirm_bg));
                }
                DmtTextView dmtTextView5 = this.LJ;
                if (dmtTextView5 != null) {
                    dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060187));
                }
            }
            InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
            if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null && (size = listLIZ.size()) > 0) {
                DmtTextView dmtTextView6 = this.LJ;
                if (dmtTextView6 != null) {
                    String string = dmtTextView.getContext().getString(R.string.__res_0x7f11468f);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    dmtTextView6.setText(str);
                    return;
                }
                return;
            }
            DmtTextView dmtTextView7 = this.LJ;
            if (dmtTextView7 == null) {
                return;
            }
            dmtTextView7.setText(dmtTextView.getContext().getString(R.string.__res_0x7f114690));
        }
    }

    @Override // X.AbstractC1838680xq3
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CharSequence text = null;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1b9b, null);
        if (viewInflate != null) {
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.edp);
            this.LJ = dmtTextView;
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS48S0200000_36(dmtTextView, this, 9));
            }
            LIZJ();
        }
        DmtTextView dmtTextView2 = this.LJ;
        if (dmtTextView2 != null) {
            text = dmtTextView2.getText();
        }
        C1435805cv.LIZJ(dmtTextView2, String.valueOf(text));
        return viewInflate;
    }

    public C1838010xoy(String str, String str2, ShareParams shareParams) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = shareParams;
    }
}
