package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ixigua.commonui.view.recyclerview.ExtendLinearLayoutManager;
import com.ixigua.commonui.view.recyclerview.ExtendRecyclerView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0zVC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1902630zVC extends ExtendRecyclerView implements InterfaceC1902640zVD {
    public InterfaceC1902640zVD e;
    public AbstractC1902620zVB f;

    public abstract C1786906sS LJIJJLI(Context context);

    public abstract ExtendLinearLayoutManager LJJ();

    public abstract void LJJI();

    public InterfaceC1902640zVD getHeaderEmptyWrapper() {
        return this.e;
    }

    public AbstractC1902620zVB getLoadMoreFooter() {
        return this.f;
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJ() {
        InterfaceC1902640zVD interfaceC1902640zVD = this.e;
        if (interfaceC1902640zVD != null) {
            interfaceC1902640zVD.LJ();
        }
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJIILL() {
        InterfaceC1902640zVD interfaceC1902640zVD = this.e;
        if (interfaceC1902640zVD != null) {
            interfaceC1902640zVD.LJIILL();
        }
    }

    public void LJIJ() {
        InterfaceC1902640zVD interfaceC1902640zVD = this.e;
        if (interfaceC1902640zVD != null) {
            interfaceC1902640zVD.LJIJ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC1902640zVD interfaceC1902640zVD = this.e;
        if (interfaceC1902640zVD != null) {
            interfaceC1902640zVD.LJIILL();
        }
        super.onDetachedFromWindow();
    }

    public final void LJJIFFI() {
        AbstractC1902620zVB abstractC1902620zVB = this.f;
        if (abstractC1902620zVB != null) {
            if (abstractC1902620zVB.LJIIIIZZ != 6) {
                abstractC1902620zVB.LJIIIIZZ = 6;
                abstractC1902620zVB.LIZ.setVisibility(0);
                abstractC1902620zVB.LIZLLL.setVisibility(8);
                abstractC1902620zVB.LJ.setVisibility(0);
                abstractC1902620zVB.LIZJ.setVisibility(0);
                abstractC1902620zVB.LIZIZ.setText(R.string.__res_0x7f111da6);
                UIUtils.setViewVisibility(abstractC1902620zVB.LIZIZ, 8);
                View view = abstractC1902620zVB.LJFF;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = abstractC1902620zVB.LJI;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = abstractC1902620zVB.LJII;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            }
            TextView textView = abstractC1902620zVB.LIZIZ;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f111da8);
            }
        }
    }

    @Override // X.InterfaceC1902640zVD
    public final void LJIJJ(C827160WQd c827160WQd) {
        InterfaceC1902640zVD interfaceC1902640zVD = this.e;
        if (interfaceC1902640zVD != null) {
            interfaceC1902640zVD.LJIJJ(c827160WQd);
        }
    }

    public void setOnLoadMoreListener(InterfaceC1902600zV9 interfaceC1902600zV9) {
        AbstractC1902620zVB abstractC1902620zVB = this.f;
        if (abstractC1902620zVB instanceof C1902610zVA) {
            ((C1902610zVA) abstractC1902620zVB).LJIIIZ = interfaceC1902600zV9;
        }
    }

    @Override // com.ixigua.commonui.view.recyclerview.ExtendRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC1902630zVC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        RecyclerView.LayoutManager layoutManagerLJJ = LJJ();
        setLayoutManager(layoutManagerLJJ == null ? new LinearLayoutManager(context) : layoutManagerLJJ);
        C1786906sS c1786906sSLJIJJLI = LJIJJLI(context);
        this.e = c1786906sSLJIJJLI;
        if (c1786906sSLJIJJLI == null) {
            this.e = new C049G(context);
        }
        addHeaderView((View) this.e);
        LJJI();
        this.f = null;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(R.id.ywi);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ixigua.commonui.view.pullrefresh.CommonUiLayoutHelper.getCommonUiListFooter()");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        View view = new View(context);
        view.setId(R.id.ywj);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ixigua.commonui.view.pullrefresh.CommonUiLayoutHelper.getCommonUiListFooter()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 0.5f)));
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout.setId(R.id.ywg);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ixigua.commonui.view.pullrefresh.CommonUiLayoutHelper.getCommonUiListFooter()");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(0);
        int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
        linearLayout2.setPadding(iDip2Px, 0, iDip2Px, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
        linearLayout.addView(linearLayout2);
        TextView textView = new TextView(context);
        textView.setId(R.id.ywp);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.ixigua.commonui.view.pullrefresh.CommonUiLayoutHelper.getCommonUiListFooter()");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.rightMargin = (int) UIUtils.dip2Px(context, 5.0f);
        textView.setTextSize(12.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#505050"));
        textView.setText(R.string.__res_0x7f111da6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        linearLayout2.addView(textView);
        ProgressBar progressBar = new ProgressBar(context);
        progressBar.setId(R.id.ywl);
        SceneContextHookUtil.setViewInvokePoint(progressBar, "com.ixigua.commonui.view.pullrefresh.CommonUiLayoutHelper.getCommonUiListFooter()");
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressBar, new LinearLayout.LayoutParams(iDip2Px2, iDip2Px2));
        progressBar.setIndeterminate(true);
        linearLayout2.addView(progressBar);
        TextView textView2 = new TextView(context);
        textView2.setId(R.id.ywm);
        SceneContextHookUtil.setViewInvokePoint(textView2, "com.ixigua.commonui.view.pullrefresh.CommonUiLayoutHelper.getCommonUiListFooter()");
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        int iDip2Px3 = (int) UIUtils.dip2Px(context, 8.0f);
        textView2.setPadding(0, iDip2Px3, 0, iDip2Px3);
        textView2.setTextSize(14.0f);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#444444"));
        textView2.setGravity(17);
        textView2.setText(R.string.__res_0x7f111da5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams4);
        linearLayout.addView(textView2);
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.ywn);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.ixigua.commonui.view.pullrefresh.CommonUiLayoutHelper.getCommonUiListFooter()");
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        imageView.setPadding(0, (int) UIUtils.dip2Px(context, 15.0f), 0, (int) UIUtils.dip2Px(context, 5.0f));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams5);
        linearLayout.addView(imageView);
        View view2 = new View(context);
        view2.setId(R.id.ywh);
        SceneContextHookUtil.setViewInvokePoint(view2, "com.ixigua.commonui.view.pullrefresh.CommonUiLayoutHelper.getCommonUiListFooter()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 0.5f)));
        linearLayout.addView(view2);
        C1902610zVA c1902610zVA = new C1902610zVA(linearLayout);
        this.f = c1902610zVA;
        if (c1902610zVA.LJIIIIZZ != 1) {
            c1902610zVA.LJIIIIZZ = 1;
            linearLayout.setVisibility(8);
        }
        addFooterView(this.f.LIZ);
    }
}
