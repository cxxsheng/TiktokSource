package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.create.picker.CreateGroupPickerLauncher;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838540xpp extends AbstractC1838680xq3 {
    public final String LIZIZ;
    public final String LIZJ;
    public final CreateGroupParams LIZLLL;
    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> LJ;
    public final ChatEnterParams LJFF;
    public final ShareParams LJI;
    public final boolean LJII;
    public final Integer LJIIIIZZ;

    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new CreateGroupPickerLauncher(this.LJIIIIZZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI).LJIIIIZZ(context);
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJJIJIIJI(this.LIZJ);
    }

    @Override // X.AbstractC1838680xq3
    public final View LIZ(Context context) {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        C1838550xpq c1838550xpqLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.LJII) {
            return null;
        }
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1a1e, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j_e);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j_f);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j_h);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j_e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j_g);
        int i = 0;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(0);
        dmtTextView.setText(context.getResources().getString(R.string.__res_0x7f1149d1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a3__res_0x7f0a0b51);
        Intrinsics.checkNotNull(imageView);
        Intrinsics.checkNotNull(dmtTextView);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (c1838550xpqLIZ = interfaceC1838030xp0LIZIZ.LIZ()) != null) {
            C0ZN5.LIZ(imageView, Integer.valueOf(c1838550xpqLIZ.LIZLLL), Integer.valueOf(c1838550xpqLIZ.LIZLLL));
            dmtTextView.setTextSize(0, c1838550xpqLIZ.LJI);
            dmtTextView.setTextColor(c1838550xpqLIZ.LJII);
            dmtTextView.setTypeface(null, 1);
            LayoutParamsExtKt.LIZLLL(c1838550xpqLIZ.LIZJ + c1838550xpqLIZ.LJFF + c1838550xpqLIZ.LIZLLL, dmtTextView);
            C0ZN5.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, Integer.valueOf(c1838550xpqLIZ.LJIIL), Integer.valueOf(c1838550xpqLIZ.LJIIL));
            C0ZN5.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, Integer.valueOf((c1838550xpqLIZ.LIZIZ * 2) + c1838550xpqLIZ.LIZLLL));
            if (!c1838550xpqLIZ.LJIILJJIL) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(i);
        }
        imageView.setImageResource(R.drawable.im_ic_picker_create_group_icon);
        C1435805cv.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, dmtTextView.getText().toString());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(this, context, 678));
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1838540xpp(String str, String str2, CreateGroupParams createGroupParams, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2, ChatEnterParams chatEnterParams, ShareParams shareParams, boolean z, Integer num) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = createGroupParams;
        this.LJ = function2;
        this.LJFF = chatEnterParams;
        this.LJI = shareParams;
        this.LJII = z;
        this.LJIIIIZZ = num;
    }
}
