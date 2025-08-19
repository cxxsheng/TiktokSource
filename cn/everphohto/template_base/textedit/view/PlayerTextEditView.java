package cn.everphohto.template_base.textedit.view;

import X.C0XNL;
import X.C1112680ex5;
import X.C1113820eyv;
import X.C1378210lrM;
import X.InterfaceC1378230lrO;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PlayerTextEditView extends FrameLayout {
    public View a;
    public RecyclerView b;
    public C1378210lrM c;
    public InterfaceC1378230lrO d;

    public final int getCurSelectPos() {
        C1378210lrM c1378210lrM = this.c;
        if (c1378210lrM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
            c1378210lrM = null;
        }
        return c1378210lrM.c;
    }

    public final C1113820eyv getCurSelectItemData() {
        C1378210lrM c1378210lrM = this.c;
        if (c1378210lrM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
            c1378210lrM = null;
        }
        int i = c1378210lrM.c;
        if (i < 0 || i >= c1378210lrM.getItemCount()) {
            return null;
        }
        return c1378210lrM.b.get(c1378210lrM.c);
    }

    public final void setEditListener(InterfaceC1378230lrO interfaceC1378230lrO) {
        this.d = interfaceC1378230lrO;
    }

    public final void LIZ(int i) {
        C1378210lrM c1378210lrM = this.c;
        if (c1378210lrM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
            c1378210lrM = null;
        }
        int i2 = c1378210lrM.c;
        if (i2 != i) {
            c1378210lrM.c = i;
            int itemCount = c1378210lrM.getItemCount();
            int i3 = c1378210lrM.c;
            if (i3 >= 0 && i3 < itemCount) {
                c1378210lrM.notifyItemChanged(i3);
            }
            if (i2 >= 0 && i2 < c1378210lrM.getItemCount()) {
                c1378210lrM.notifyItemChanged(i2);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerTextEditView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2129, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0c__res_0x7f0aabe7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textRecyleView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wsi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C1112680ex5.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS860S0100000_29(this, 2));
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
        } else {
            view = view3;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        C1112680ex5.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ALambdaS860S0100000_29(this, 3));
    }
}
