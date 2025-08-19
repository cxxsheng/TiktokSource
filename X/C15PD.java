package X;

import Y.ACListenerS39S0300000_42;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.oldtitle.CommentSkuPanelViewV2;
import com.bytedance.android.shopping.anchorv3.commentv2.oldtitle.CommentTitleBarViewV2;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.15PD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PD extends BaseCommentUI<C15PB, C15PN> implements InterfaceC20558415Pv {
    public CommentTitleBarViewV2 j;
    public CommentSkuPanelViewV2 k;
    public View l;

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI
    public final int LJJJJZI() {
        return R.layout.__res_0x7f0d0c84;
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C15PB(null);
    }

    @Override // X.C15QJ, X.C15QK
    public final void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        View view = this.l;
        ViewParent parent = null;
        if (view != null) {
            parent = view.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.l);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() {
        CommentTitleBarViewV2 commentTitleBarViewV2;
        CommentSkuPanelViewV2 commentSkuPanelViewV2;
        ActivityResultCaller parentFragment;
        CommentTitleBarViewV2 commentTitleBarViewV22;
        int iLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Resources resources;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewParent parent;
        FrameLayout topRightControlsArea;
        ViewGroup viewGroup;
        View backView;
        super.onCreate();
        View view = this.d;
        Fragment parentFragment2 = null;
        if (view != null) {
            commentTitleBarViewV2 = (CommentTitleBarViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ed4);
        } else {
            commentTitleBarViewV2 = null;
        }
        this.j = commentTitleBarViewV2;
        View view2 = this.d;
        if (view2 != null) {
            commentSkuPanelViewV2 = (CommentSkuPanelViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ec0);
        } else {
            commentSkuPanelViewV2 = null;
        }
        this.k = commentSkuPanelViewV2;
        CommentTitleBarViewV2 commentTitleBarViewV23 = this.j;
        if (commentTitleBarViewV23 != null && (backView = commentTitleBarViewV23.getBackView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backView, new ACListenerS79S0100000_42(this, 11));
        }
        CommentTitleBarViewV2 commentTitleBarViewV24 = this.j;
        if (commentTitleBarViewV24 != null) {
            CommentViewModelV2 commentViewModelV2 = this.f;
            CommentSkuPanelViewV2 commentSkuPanelViewV22 = this.k;
            if (commentViewModelV2 != null && commentSkuPanelViewV22 != null) {
                commentTitleBarViewV24.k = commentViewModelV2;
                TextView textView = commentTitleBarViewV24.b;
                commentTitleBarViewV24.getCommentTitleText();
                textView.setText(commentTitleBarViewV24.getCommentTitleText());
                if (commentViewModelV2.getDataType() != 1) {
                    textView.setMaxWidth(((int) (ScreenUtils.getScreenWidth(textView.getContext()) * 0.4d)) - C357840Dtj.LIZIZ(12));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentTitleBarViewV24.d, new ACListenerS39S0300000_42(commentTitleBarViewV24, commentSkuPanelViewV22, commentViewModelV2, 0));
            }
        }
        this.c.observe(this, new AObjectS179S0100000_42(this, 30));
        Fragment fragmentLJJLI = LJJLI();
        if (fragmentLJJLI != null) {
            parentFragment = fragmentLJJLI.getParentFragment();
        } else {
            parentFragment = null;
        }
        KeyEventDispatcher.Component componentLJJL = LJJL();
        if (parentFragment instanceof C15PE) {
            this.l = ((C15PE) parentFragment).provideTopRightViews();
        } else if (componentLJJL instanceof C15PE) {
            this.l = ((C15PE) componentLJJL).provideTopRightViews();
        }
        View view3 = this.l;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams3.setMarginEnd(C357840Dtj.LIZIZ(22));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams3);
            View view4 = this.l;
            if (view4 != null) {
                parent = view4.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.l);
            }
            CommentTitleBarViewV2 commentTitleBarViewV25 = this.j;
            if (commentTitleBarViewV25 != null && (topRightControlsArea = commentTitleBarViewV25.getTopRightControlsArea()) != null) {
                topRightControlsArea.addView(this.l);
            }
            View view5 = this.l;
            if (view5 != null) {
                view5.setVisibility(0);
            }
        }
        Fragment fragmentLJJLI2 = LJJLI();
        if (fragmentLJJLI2 != null) {
            parentFragment2 = fragmentLJJLI2.getParentFragment();
        }
        if ((parentFragment2 instanceof AnchorV4Fragment) && (commentTitleBarViewV22 = this.j) != null) {
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(commentTitleBarViewV22.getContext());
            ConstraintLayout constraintLayout = commentTitleBarViewV22.a;
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            Context context = commentTitleBarViewV22.getContext();
            if (context != null && (resources = context.getResources()) != null) {
                iLIZIZ = MathKt__MathJVMKt.roundToInt(resources.getDimension(R.dimen.__res_0x7f0702d0));
            } else {
                iLIZIZ = C357840Dtj.LIZIZ(80);
            }
            layoutParams2.height = iLIZIZ - statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams2);
            View view6 = commentTitleBarViewV22.g;
            ViewGroup.LayoutParams layoutParams3 = view6.getLayoutParams();
            if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams.topMargin = C357840Dtj.LIZIZ(49) - statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, marginLayoutParams);
            FrameLayout frameLayout = commentTitleBarViewV22.h;
            ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
            if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) == null) {
                marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(43) - statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams2);
        }
    }

    @Override // X.InterfaceC20558415Pv
    public final boolean LJIIJ(C15PA c15pa) {
        if (this.b == 0 || c15pa == null) {
            return false;
        }
        Iterator<T> it = c15pa.LIZ.iterator();
        while (it.hasNext()) {
            List<String> specNameList = ((PromotionProductSkuStruct) it.next()).getSpecNameList();
            if (specNameList != null && specNameList.size() > 1) {
                return true;
            }
        }
        return false;
    }
}
