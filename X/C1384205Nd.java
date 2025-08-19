package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1384205Nd implements StyleController {
    public final View LIZ;
    public final EditText LIZIZ;
    public final AppCompatImageView LIZJ;
    public final ViewGroup LIZLLL;
    public final DuxTextView LJ;
    public String LJFF;
    public DuxAlertDialog LJI;
    public Function0<Unit> LJII;
    public C926903d2 LJIIIIZZ;

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToDialog(DuxAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.setAutoDismiss(false);
        this.LJI = dialog;
    }

    public C1384205Nd(Context context) throws Throwable {
        EditText editText;
        AppCompatImageView appCompatImageView;
        ViewGroup viewGroup;
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cae, null, false);
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jec);
        } else {
            editText = null;
        }
        this.LIZIZ = editText;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lw__res_0x7f0a5079);
        } else {
            appCompatImageView = null;
        }
        this.LIZJ = appCompatImageView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.p90);
        } else {
            viewGroup = null;
        }
        this.LIZLLL = viewGroup;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1r7_res_0x7f0ab49c);
        } else {
            duxTextView = null;
        }
        this.LJ = duxTextView;
        DuxTextView duxTextView2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1_0_res_0x7f0ab7e0) : null;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(appCompatImageView, this, 328));
            DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(appCompatImageView, "清除");
        }
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.05Ne
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (editable != null && !TextUtils.isEmpty(editable.toString())) {
                        AppCompatImageView appCompatImageView2 = this.a.LIZJ;
                        if (appCompatImageView2 != null) {
                            ViewExtensionsKt.LJIIIIZZ(appCompatImageView2);
                            return;
                        }
                        return;
                    }
                    AppCompatImageView appCompatImageView3 = this.a.LIZJ;
                    if (appCompatImageView3 == null) {
                        return;
                    }
                    ViewExtensionsKt.makeGone(appCompatImageView3);
                }
            });
        }
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(duxTextView2, this, 329));
        }
    }

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToParent(Context context, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        parent.addView(this.LIZ, new FrameLayout.LayoutParams(-1, -2));
    }
}
