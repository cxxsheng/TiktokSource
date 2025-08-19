package X;

import Y.ACListenerS48S0200000_36;
import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838520xpn extends AbstractC1838680xq3 {
    public final String LIZIZ;
    public final String LIZJ;
    public final CreateGroupParams LIZLLL;
    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> LJ;
    public final ChatEnterParams LJFF;
    public final ShareParams LJI;
    public final boolean LJII = true;

    @Override // X.AbstractC1838680xq3
    public final View LIZ(Context context) {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        C1838550xpq c1838550xpqLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1b45, null);
        if (viewInflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.root_view);
            ImImageView imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.be1);
            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dh3);
            if (imImageView != null) {
                imImageView.setVisibility(0);
            }
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f0w);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0l2_res_0x7f0aad4a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            if (imImageView != null) {
                imImageView.setImageResource(R.drawable.im_ic_share_wechat_new);
            }
            if (appCompatTextView != null) {
                appCompatTextView.setText(C817760Vvn.LJFF(R.string.__res_0x7f1149ee));
            }
            InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
            if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (c1838550xpqLIZ = interfaceC1838030xp0LIZIZ.LIZ()) != null) {
                int i = c1838550xpqLIZ.LIZIZ;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    IMViewExtKt.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
                    IMViewExtKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
                }
                C0ZN5.LIZ(imImageView, Integer.valueOf(c1838550xpqLIZ.LIZLLL), Integer.valueOf(c1838550xpqLIZ.LIZLLL));
                IMExtKt.LJIIL(c1838550xpqLIZ.LJFF, imImageView);
                if (appCompatTextView != null) {
                    appCompatTextView.setTextSize(0, c1838550xpqLIZ.LJI);
                    appCompatTextView.setTextColor(c1838550xpqLIZ.LJII);
                    appCompatTextView.setTypeface(null, 1);
                }
                C0ZN5.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(c1838550xpqLIZ.LJIIL), Integer.valueOf(c1838550xpqLIZ.LJIIL));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS48S0200000_36(this, context, 7));
        }
        return viewInflate;
    }

    public C1838520xpn(String str, String str2, CreateGroupParams createGroupParams, Function2 function2, ChatEnterParams chatEnterParams, ShareParams shareParams) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = createGroupParams;
        this.LJ = function2;
        this.LJFF = chatEnterParams;
        this.LJI = shareParams;
    }
}
