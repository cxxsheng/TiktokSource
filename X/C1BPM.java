package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.EditPanelAdapter;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.EditPanelRecyclerView;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.EditPanelAdaptLargeFontExp;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.HpEditPanelBigFontOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageEditPanelStyleOptExpr;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1BPM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BPM extends ConstraintLayout {
    public final InterfaceC2208441BOt a;
    public final EditPanelAdapter b;

    public final boolean getHasEdit() {
        return this.b.c;
    }

    private final float getHeaderAndBottomHeight() {
        if (HpEditPanelBigFontOpt.LIZ()) {
            return TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        if (EditPanelAdaptLargeFontExp.LIZ()) {
            float f = 28;
            return TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        return TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.edi9.EditPanelContentView", "com_ss_android_ugc_aweme_homepage_edit_editpanel_EditPanelContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BPM(FragmentActivity context, C2208371BOm editManager) {
        float fLIZJ;
        Drawable drawable;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editManager, "editManager");
        this.a = editManager;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d1585, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ConstraintLayout.LayoutParams(-1, -2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hg6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        EditPanelRecyclerView editPanelRecyclerView = (EditPanelRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hg5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RadiusLayout radiusLayout = (RadiusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        float f = 8;
        radiusLayout.setRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (HomepageEditPanelStyleOptExpr.LIZ()) {
            radiusLayout.setBackground(new ColorDrawable(0));
            ViewExtKt.LIZJ(DuxUnitExtensionKt.dp2px(12), radiusLayout);
            ViewExtKt.setMarginStart(radiusLayout, DuxUnitExtensionKt.dp2px(12));
        }
        if (HpEditPanelBigFontOpt.LIZ()) {
            float f2 = 16;
            ViewExtKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), radiusLayout);
            ViewExtKt.setMarginStart(radiusLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        EditPanelAdapter editPanelAdapter = new EditPanelAdapter(editManager.LIZJ());
        this.b = editPanelAdapter;
        editPanelRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        editPanelRecyclerView.setAdapter(editPanelAdapter);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C2253708lY c2253708lY = new C2253708lY(context2);
        if (!HomepageEditPanelStyleOptExpr.LIZ() && (drawable = AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f0824a0)) != null) {
            c2253708lY.b = drawable;
        }
        editPanelRecyclerView.addItemDecoration(c2253708lY);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(300L);
        editPanelRecyclerView.setItemAnimator(defaultItemAnimator);
        float headerAndBottomHeight = getHeaderAndBottomHeight();
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            fLIZJ = ScreenUtils.getScreenHeight(getContext()) * 0.72f;
        } else {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            fLIZJ = C10D1.LIZJ(context3);
        }
        int i = (int) (fLIZJ - headerAndBottomHeight);
        ViewGroup.LayoutParams layoutParams = editPanelRecyclerView.getLayoutParams();
        if (HomepageEditPanelStyleOptExpr.LIZ()) {
            layoutParams.height = Math.min(i, (int) ((editPanelRecyclerView.getItemHeight() + TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * editPanelAdapter.getItemCount()));
        } else {
            layoutParams.height = Math.min(i, layoutParams.height);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(editPanelRecyclerView, layoutParams);
    }
}
