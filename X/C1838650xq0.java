package X;

import Y.ACListenerS48S0200000_36;
import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImCreateGroupNumLimitExp;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838650xq0 extends AbstractC1838680xq3 {
    public final String LIZIZ;
    public final String LIZJ;
    public final CreateGroupParams LIZLLL;
    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> LJ;
    public final ChatEnterParams LJFF;
    public final ShareParams LJI;
    public DmtTextView LJII;

    public final boolean LIZIZ() {
        List<C1842120xvb> listLIZ;
        int size;
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null) {
            listLIZ = interfaceC555920LkRLIZ.LIZ();
        } else {
            listLIZ = null;
        }
        if (listLIZ != null) {
            size = listLIZ.size();
        } else {
            size = 0;
        }
        if (size < ImCreateGroupNumLimitExp.LIZ() - 1) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        List<C1842120xvb> listLIZ;
        int size;
        DmtTextView dmtTextView = this.LJII;
        if (dmtTextView != null) {
            if (LIZIZ()) {
                DmtTextView dmtTextView2 = this.LJII;
                if (dmtTextView2 != null) {
                    dmtTextView2.setBackgroundDrawable(ContextCompat.getDrawable(dmtTextView.getContext(), R.drawable.im_picker_create_group_confirm_bg));
                }
                DmtTextView dmtTextView3 = this.LJII;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.ConstTextInverse));
                }
            } else {
                DmtTextView dmtTextView4 = this.LJII;
                if (dmtTextView4 != null) {
                    dmtTextView4.setBackgroundDrawable(ContextCompat.getDrawable(dmtTextView.getContext(), R.drawable.im_picker_create_group_disable_confirm_bg));
                }
                DmtTextView dmtTextView5 = this.LJII;
                if (dmtTextView5 != null) {
                    dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060187));
                }
            }
            InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
            if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null && (size = listLIZ.size()) > 0) {
                DmtTextView dmtTextView6 = this.LJII;
                if (dmtTextView6 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("建群并分享(");
                    sb.append(size);
                    sb.append(')');
                    dmtTextView6.setText(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            DmtTextView dmtTextView7 = this.LJII;
            if (dmtTextView7 == null) {
                return;
            }
            dmtTextView7.setText("建群并分享");
        }
    }

    @Override // X.AbstractC1838680xq3
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CharSequence text = null;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1bc2, null);
        if (viewInflate != null) {
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.edp);
            this.LJII = dmtTextView;
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS48S0200000_36(dmtTextView, this, 6));
            }
            LIZJ();
        }
        DmtTextView dmtTextView2 = this.LJII;
        if (dmtTextView2 != null) {
            text = dmtTextView2.getText();
        }
        C1435805cv.LIZJ(dmtTextView2, String.valueOf(text));
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1838650xq0(String str, String str2, CreateGroupParams createGroupParams, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2, ChatEnterParams chatEnterParams, ShareParams shareParams) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = createGroupParams;
        this.LJ = function2;
        this.LJFF = chatEnterParams;
        this.LJI = shareParams;
    }
}
