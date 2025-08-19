package X;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ixigua.commonui.view.dialog.AlertDialog;
import com.ixigua.commonui.view.dialog.SSDialog;
import com.ixigua.create.base.view.dialog.DialogWrapper;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828390WUw {
    public View LIZ;
    public boolean LIZIZ;
    public CharSequence LIZJ;
    public Typeface LIZLLL;
    public C828410WUy LJ;
    public final List<C828410WUy> LJFF = new ArrayList();
    public Integer LJI;
    public Integer LJII;
    public CharSequence LJIIIIZZ;
    public DialogInterface.OnClickListener LJIIIZ;
    public CharSequence LJIIJ;
    public DialogInterface.OnClickListener LJIIJJI;
    public CharSequence LJIIL;
    public DialogInterface.OnClickListener LJIILIIL;
    public View LJIILJJIL;
    public final Context LJIILL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final SSDialog LIZ() {
        AlertDialog alertDialog;
        DialogInterface.OnKeyListener onKeyListener;
        int iIntValue;
        C828410WUy c828410WUy = this.LJ;
        if (c828410WUy == null || TextUtils.isEmpty(c828410WUy.LIZ)) {
            return null;
        }
        View viewInflate = LayoutInflater.from(this.LJIILL).inflate(R.layout.__res_0x7f0d450f, (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "LayoutInflater.from(cont…dit_dialog_content, null)");
        this.LIZ = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._5bz_res_0x7f0acb49);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.id.xigua_publish_title)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.LIZ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5bs_res_0x7f0acb42);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rootView.findViewById(R.id.xigua_publish_content)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.LIZ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._5bt_res_0x7f0acb43);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "rootView.findViewById(R.…_publish_content_wrapper)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.LIZ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.b6__res_0x7f0a122d);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "rootView.findViewById(R.id.bottom_divide)");
        View view4 = this.LIZ;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._5bq_res_0x7f0acb40);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "rootView.findViewById(R.…lish_compound_btn_layout)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, R.id._5by_res_0x7f0acb48);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "compoundBtnLayout.findVi…gua_publish_positive_btn)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, R.id._5bx_res_0x7f0acb47);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "compoundBtnLayout.findVi…gua_publish_negative_btn)");
        TextView textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view5 = this.LIZ;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._5br_res_0x7f0acb41);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "rootView.findViewById(R.…igua_publish_confirm_btn)");
        TextView textView5 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View view6 = this.LIZ;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._5bp_res_0x7f0acb3f);
        int i = 0;
        i = 0;
        if (!TextUtils.isEmpty(this.LIZJ)) {
            textView.setVisibility(0);
            textView.setText(this.LIZJ);
            Typeface typeface = this.LIZLLL;
            if (typeface != null) {
                textView.setTypeface(typeface);
            }
        }
        C1356705Co.LIZIZ(textView2, c828410WUy.LIZ, c828410WUy.LIZIZ, c828410WUy.LIZJ, c828410WUy.LIZLLL);
        Integer num = this.LJI;
        if (num != null) {
            textView2.setGravity(num.intValue());
        }
        List<C828410WUy> list = this.LJFF;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C828410WUy c828410WUy2 = (C828410WUy) it.next();
                if (c828410WUy2.LIZ.length() != 0) {
                    TextView textView6 = new TextView(this.LJIILL);
                    textView6.setLineSpacing(UIUtils.dip2Px(this.LJIILL, 2.0f), 1.0f);
                    Integer num2 = this.LJI;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 17;
                    }
                    textView6.setGravity(iIntValue);
                    textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJIILL.getResources(), R.color.__res_0x7f060951));
                    textView6.setTextSize(15.0f);
                    C1356705Co.LIZIZ(textView6, c828410WUy2.LIZ, c828410WUy2.LIZIZ, c828410WUy2.LIZJ, c828410WUy2.LIZLLL);
                    viewGroup.addView(textView6, -1, -2);
                    ViewGroup.LayoutParams layoutParams = textView6.getLayoutParams();
                    if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                        layoutParams = null;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = (int) UIUtils.dip2Px(this.LJIILL, 4.0f);
                    }
                    i = 0;
                }
            }
        }
        TextUtils.isEmpty(textView2.getText());
        Integer num3 = this.LJII;
        if (num3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundColor(num3.intValue());
        }
        if (this.LIZIZ) {
            Context context = this.LJIILL;
            View view7 = this.LIZ;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            }
            DialogWrapper dialogWrapper = new DialogWrapper(context, view7);
            dialogWrapper.setOnTouchOutsideListener(null);
            dialogWrapper.setAsCancelable(i);
            alertDialog = dialogWrapper;
        } else {
            C828420WUz c828420WUz = new C828420WUz(this.LJIILL);
            AlertDialog alertDialog2 = new AlertDialog(c828420WUz.LIZ.LIZ, i);
            c828420WUz.LIZ.getClass();
            c828420WUz.LIZ.getClass();
            alertDialog2.setCancelable(true);
            c828420WUz.LIZ.getClass();
            alertDialog2.setCanceledOnTouchOutside(true);
            c828420WUz.LIZ.getClass();
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialog2, null);
            c828420WUz.LIZ.getClass();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialog2, null);
            C0WV0 c0wv0 = c828420WUz.LIZ;
            if (c0wv0.LIZIZ != null) {
                alertDialog2.setOnKeyListener(c0wv0.LIZIZ);
            }
            View view8 = this.LIZ;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            }
            alertDialog2.setView(view8, i, i, i, i);
            alertDialog = alertDialog2;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialog, null);
        if (TextUtils.isEmpty(this.LJIIJ) && TextUtils.isEmpty(this.LJIIIIZZ)) {
            textView5.setVisibility(i);
            C1356705Co.LIZ(alertDialog, textView5, this.LJIIL, this.LJIILIIL, -3);
            onKeyListener = null;
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(i);
            C1356705Co.LIZ(alertDialog, textView3, this.LJIIJ, this.LJIIJJI, -1);
            C1356705Co.LIZ(alertDialog, textView4, this.LJIIIIZZ, this.LJIIIZ, -2);
            onKeyListener = null;
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialog, null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialog, null);
        }
        alertDialog.setOnKeyListener(onKeyListener);
        Window window = alertDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.drawable.__res_0x7f0874d5);
        }
        return alertDialog;
    }

    public C828390WUw(Context context) {
        this.LJIILL = context;
    }
}
