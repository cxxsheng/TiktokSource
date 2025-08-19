package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS531S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.yata.event.ability.confirm.ConfirmHandler$doHandleInternal$1;
import com.bytedance.android.shopping.yata.ability.YataConfirmAlertConfig;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0blL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990080blL implements AnonymousClass0563 {
    public final Context LIZ;
    public final boolean LIZIZ;

    public C990080blL(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
    }

    @Override // X.AnonymousClass0563
    public final void LIZ(Map map, ConfirmHandler$doHandleInternal$1 callback) {
        String str;
        boolean z;
        float f;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(callback, "callback");
        YataConfirmAlertConfig yataConfirmAlertConfig = new YataConfirmAlertConfig(map);
        ECAlertDialog eCAlertDialog = new ECAlertDialog(this.LIZ, R.style.__res_0x7f1205d4);
        eCAlertDialog.enableLargeFont(this.LIZIZ);
        String str5 = yataConfirmAlertConfig.LIZ().LIZ;
        if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
            eCAlertDialog.setTitle(yataConfirmAlertConfig.LIZ().LIZ);
        }
        String str6 = yataConfirmAlertConfig.LIZ().LIZIZ;
        if (str6 != null && !StringsKt__StringsKt.isBlank(str6)) {
            eCAlertDialog.setMessage(yataConfirmAlertConfig.LIZ().LIZIZ);
        }
        String str7 = yataConfirmAlertConfig.LIZ().LIZ;
        if ((str7 == null || StringsKt__StringsKt.isBlank(str7)) && (str = yataConfirmAlertConfig.LIZ().LIZIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            eCAlertDialog.setTitleTopPlaceHolderVisibility(true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        String str8 = yataConfirmAlertConfig.LIZ().LIZJ;
        if (str8 != null && !StringsKt__StringsKt.isBlank(str8)) {
            eCAlertDialog.setPositiveButton(yataConfirmAlertConfig.LIZ().LIZJ, new ACListenerS531S0100000_2(callback, 8));
        }
        String str9 = yataConfirmAlertConfig.LIZ().LIZLLL;
        if (str9 != null && !StringsKt__StringsKt.isBlank(str9)) {
            eCAlertDialog.setNegativeButton(yataConfirmAlertConfig.LIZ().LIZLLL, new ACListenerS531S0100000_2(callback, 9));
        }
        String str10 = ((C969640bEN) yataConfirmAlertConfig.LIZJ.getValue()).LIZ;
        if (str10 != null && !StringsKt__StringsKt.isBlank(str10)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ECDraweeView eCDraweeView = new ECDraweeView(this.LIZ, null, 0);
            Float f2 = ((C969640bEN) yataConfirmAlertConfig.LIZJ.getValue()).LIZIZ;
            if (f2 != null) {
                eCDraweeView.setAspectRatio(f2.floatValue());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new FrameLayout.LayoutParams(-1, -2));
            ImageHelper.LJ(eCDraweeView, ((C969640bEN) yataConfirmAlertConfig.LIZJ.getValue()).LIZ, new C1886380z4z("ec_default", "unknown"), null, null, 120);
            eCAlertDialog.setTopCustomView(eCDraweeView);
            C969660bEP c969660bEPLIZ = yataConfirmAlertConfig.LIZ();
            String str11 = c969660bEPLIZ.LIZ;
            if ((str11 == null || str11.length() == 0) && (((str2 = c969660bEPLIZ.LIZIZ) == null || str2.length() == 0) && (((str3 = c969660bEPLIZ.LIZJ) == null || str3.length() == 0) && ((str4 = c969660bEPLIZ.LIZLLL) == null || str4.length() == 0)))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCDraweeView, new ACListenerS16S0200000_2(callback, eCAlertDialog, 167));
            }
        }
        C969650bEO c969650bEO = (C969650bEO) yataConfirmAlertConfig.LIZLLL.getValue();
        if (!StringsKt__StringsKt.isBlank(c969650bEO.LIZ)) {
            LinearLayout linearLayout = new LinearLayout(this.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            FrameLayout frameLayout = new FrameLayout(this.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(0, C357840Dtj.LIZIZ(24)));
            linearLayout.addView(frameLayout);
            ECDraweeView eCDraweeView2 = new ECDraweeView(this.LIZ, null, 0);
            if (c969650bEO.LIZIZ) {
                f = c969650bEO.LIZLLL / 2.0f;
            } else {
                f = c969650bEO.LIZJ;
            }
            eCDraweeView2.setCornerRadius(f);
            int i = (int) c969650bEO.LIZLLL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, new FrameLayout.LayoutParams(i, i));
            ImageHelper.LJ(eCDraweeView2, c969650bEO.LIZ, new C1886380z4z("ec_default", "unknown"), null, null, 120);
            linearLayout.addView(eCDraweeView2);
            eCAlertDialog.setTopCustomView(linearLayout);
        }
        eCAlertDialog.setCancelable(false);
        eCAlertDialog.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog);
    }
}
