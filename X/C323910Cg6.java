package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.logistics.ServiceComponent;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4PathEffectFlowLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323910Cg6 extends ConstraintLayout implements C0CYF {
    public final TextView a;
    public final TextWithOneIconElementView b;
    public final TextWithOneIconElementView c;
    public final int d;
    public final int e;
    public final List<LongContentLabelComponentView> f;
    public AnchorV4PathEffectFlowLayout g;
    public ServiceComponent h;
    public Integer i;
    public Function0<Unit> j;

    public final Function0<Unit> getRefresh() {
        return this.j;
    }

    public final Integer getServiceType() {
        return this.i;
    }

    public final TextWithOneIconElementView getTivDetailButton() {
        return this.b;
    }

    @Override // X.C0CYF
    public final List<ShowEvent> showEvent() {
        ServiceComponent serviceComponent = this.h;
        if (serviceComponent != null) {
            return serviceComponent.getShowEvent();
        }
        return null;
    }

    public final void D1() {
        ViewGroup.LayoutParams layoutParams;
        LongContentLabelComponentView next;
        Object objPrevious;
        ConstraintLayout.LayoutParams layoutParams2;
        TagsScrollBoxComponent processItems;
        List<TextWithOneIconElement> buttonList;
        ConstraintLayout.LayoutParams layoutParams3;
        ConstraintLayout.LayoutParams layoutParams4;
        Iterator<LongContentLabelComponentView> it = this.f.iterator();
        while (true) {
            layoutParams = null;
            if (it.hasNext()) {
                next = it.next();
                if (next.getVisibility() == 0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LongContentLabelComponentView longContentLabelComponentView = next;
        ArrayList arrayList = (ArrayList) this.f;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (((View) objPrevious).getVisibility() == 0) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        View view = (View) objPrevious;
        if (longContentLabelComponentView != null) {
            ViewGroup.LayoutParams layoutParams5 = longContentLabelComponentView.getLayoutParams();
            if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = 0;
                layoutParams4.topToTop = 0;
            }
            ViewGroup.LayoutParams layoutParams6 = this.a.getLayoutParams();
            if ((layoutParams6 instanceof ConstraintLayout.LayoutParams) && (layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams6) != null) {
                layoutParams3.topToTop = longContentLabelComponentView.getId();
                layoutParams3.bottomToBottom = longContentLabelComponentView.getId();
            }
        }
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
            ServiceComponent serviceComponent = this.h;
            if (serviceComponent != null && (processItems = serviceComponent.getProcessItems()) != null && (buttonList = processItems.getButtonList()) != null && (!buttonList.isEmpty())) {
                layoutParams2.bottomToTop = this.e;
            } else {
                layoutParams2.bottomToBottom = 0;
            }
        }
        requestLayout();
    }

    public final void setRefresh(Function0<Unit> function0) {
        this.j = function0;
    }

    public final void setServiceType(Integer num) {
        this.i = num;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof LongContentLabelComponentView) {
            C323770Cfs.LIZ((LongContentLabelComponentView) view, this);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.log11.AnchorV4LogisticsServiceDetailView", "com_bytedance_android_shopping_anchorv4_voavhs_logistics_AnchorV4LogisticsServiceDetailView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323910Cg6(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = ViewCompat.generateViewId();
        this.e = ViewCompat.generateViewId();
        this.f = new ArrayList();
        setBackgroundColor(-1);
        TextWithOneIconElementView textWithOneIconElementView = new TextWithOneIconElementView(context, null, null, 30);
        textWithOneIconElementView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(textWithOneIconElementView, "com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsServiceDetailView.<init>()");
        this.b = textWithOneIconElementView;
        TextWithOneIconElementView textWithOneIconElementView2 = new TextWithOneIconElementView(context, null, null, 30);
        textWithOneIconElementView2.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(textWithOneIconElementView2, "com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsServiceDetailView.<init>()");
        this.c = textWithOneIconElementView2;
        TextView textView = new TextView(context);
        textView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsServiceDetailView.<init>()");
        textView.setText("");
        textView.setMinHeight(C357840Dtj.LIZIZ(20));
        textView.setTextSize(2, 14.0f);
        textView.setVisibility(4);
        this.a = textView;
        setClipChildren(false);
        setClipToPadding(false);
    }
}
