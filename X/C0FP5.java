package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0FP5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FP5 implements StyleController {
    public final Context LIZ;
    public final View LIZIZ;
    public final EditText LIZJ;
    public final AppCompatImageView LIZLLL;
    public final MaxHeightScrollView LJ;
    public final DuxTextView LJFF;
    public final DuxTextView LJI;
    public final View LJII;
    public final View LJIIIIZZ;
    public DuxAlertDialog LJIIIZ;
    public final C0FP7 LJIIJ;

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToDialog(DuxAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", "attachToDialog");
        dialog.setAutoDismiss(false);
        this.LJIIIZ = dialog;
    }

    public static float LIZ(int i) {
        float fMin = Math.min(Math.abs(i) / TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 1.0f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculateEdgeAlpha, distanceToEdge: ");
        sb.append(i);
        sb.append(", alpha: ");
        sb.append(fMin);
        RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", StringBuilderCache.release(sb));
        return fMin;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0FP7] */
    public C0FP5(Context context) throws Throwable {
        EditText editText;
        AppCompatImageView appCompatImageView;
        MaxHeightScrollView maxHeightScrollView;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d23c1, null, false);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jec);
        } else {
            editText = null;
        }
        this.LIZJ = editText;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lw__res_0x7f0a5079);
        } else {
            appCompatImageView = null;
        }
        this.LIZLLL = appCompatImageView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            maxHeightScrollView = (MaxHeightScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qlo);
        } else {
            maxHeightScrollView = null;
        }
        this.LJ = maxHeightScrollView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qlp);
        } else {
            duxTextView = null;
        }
        this.LJFF = duxTextView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qln);
        } else {
            duxTextView2 = null;
        }
        this.LJI = duxTextView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qlq);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qlk) : null;
        this.LJIIJ = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0FP7
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                C0FP5 c0fp5 = this.a;
                MaxHeightScrollView maxHeightScrollView2 = c0fp5.LJ;
                if (maxHeightScrollView2 != null) {
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(maxHeightScrollView2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScrollChangedListener, distanceToTop: ");
                    sb.append(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", StringBuilderCache.release(sb));
                    View view = c0fp5.LJII;
                    if (view != null) {
                        view.setAlpha(C0FP5.LIZ(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY));
                    }
                    int height = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c0fp5.LJ, 0).getHeight() - (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c0fp5.LJ) + c0fp5.LJ.getHeight());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onScrollChangedListener, distanceToBottom: ");
                    sb2.append(height);
                    RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", StringBuilderCache.release(sb2));
                    View view2 = c0fp5.LJIIIIZZ;
                    if (view2 != null) {
                        view2.setAlpha(C0FP5.LIZ(height));
                    }
                }
            }
        };
        RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", "init");
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(appCompatImageView, this, 779));
            DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(appCompatImageView, "清除");
        }
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0FP6
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    DuxButton positiveButton;
                    DuxButton positiveButton2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("afterTextChanged, s: ");
                    sb.append((Object) editable);
                    RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", StringBuilderCache.release(sb));
                    if (editable != null && !TextUtils.isEmpty(StringsKt__StringsKt.trim((CharSequence) editable.toString()).toString())) {
                        AppCompatImageView appCompatImageView2 = this.a.LIZLLL;
                        if (appCompatImageView2 != null) {
                            ViewExtensionsKt.LJIIIIZZ(appCompatImageView2);
                        }
                        DuxAlertDialog duxAlertDialog = this.a.LJIIIZ;
                        if (duxAlertDialog != null && (positiveButton2 = duxAlertDialog.getPositiveButton()) != null) {
                            positiveButton2.setEnabled(true);
                            return;
                        }
                        return;
                    }
                    AppCompatImageView appCompatImageView3 = this.a.LIZLLL;
                    if (appCompatImageView3 != null) {
                        ViewExtensionsKt.makeGone(appCompatImageView3);
                    }
                    DuxAlertDialog duxAlertDialog2 = this.a.LJIIIZ;
                    if (duxAlertDialog2 == null || (positiveButton = duxAlertDialog2.getPositiveButton()) == null) {
                        return;
                    }
                    positiveButton.setEnabled(false);
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("beforeTextChanged, text: ");
                    sb.append((Object) charSequence);
                    sb.append(", start: ");
                    sb.append(i);
                    sb.append(", count: ");
                    sb.append(i2);
                    sb.append(", after: ");
                    sb.append(i3);
                    RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", StringBuilderCache.release(sb));
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTextChanged, text: ");
                    sb.append((Object) charSequence);
                    sb.append(", start: ");
                    sb.append(i);
                    sb.append(", before: ");
                    sb.append(i2);
                    sb.append(", count: ");
                    sb.append(i3);
                    RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", StringBuilderCache.release(sb));
                }
            });
        }
    }

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToParent(Context context, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", "attachToParent");
        parent.addView(this.LIZIZ, new FrameLayout.LayoutParams(-1, -2));
    }
}
