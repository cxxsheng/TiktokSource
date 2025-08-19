package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C601480Nbj extends AbstractC601490Nbk {
    public ECUrlModel j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C601480Nbj(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ECDraweeView.setPlaceholderImage$default(getIconView(), R.drawable.__res_0x7f081b0c, null, 2, null);
    }

    public void LJ(ECUrlModel eCUrlModel) {
        ECDraweeView draweeView = getIconView();
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        if (!Intrinsics.areEqual(this.j, eCUrlModel)) {
            this.j = eCUrlModel;
            ExtensionsKt.LJI(getIconView(), eCUrlModel);
        }
    }

    @Override // X.AbstractC601490Nbk, X.C601510Nbm, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.BottomTabItemView", "com_bytedance_android_shopping_store_tabkit_view_BottomTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC601490Nbk, X.C601510Nbm
    public void LIZ(boolean z, boolean z2) {
        Integer numLIZIZ;
        Integer numLIZ;
        String strLJ;
        String strLJ2;
        super.LIZ(z, z2);
        C601530Nbo tabStyle = getTabStyle();
        if (tabStyle != null && (strLJ2 = tabStyle.LJ()) != null && strLJ2.length() != 0) {
            getTitleTV().setVisibility(0);
        } else {
            getTitleTV().setVisibility(8);
        }
        C601530Nbo tabStyle2 = getTabStyle();
        if (tabStyle2 != null) {
            C601540Nbp tabBarStyle = getTabBarStyle();
            if (tabBarStyle != null && (strLJ = tabBarStyle.LJ()) != null) {
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ2 = ECColorUtils.LIZIZ(strLJ);
                if (numLIZIZ2 != null) {
                    getTitleTV().setTextColor(numLIZIZ2.intValue());
                }
            }
            getTitleTV().setText(tabStyle2.LJ());
            ECUrlModel eCUrlModelLIZ = tabStyle2.LIZ();
            if (eCUrlModelLIZ == null) {
                eCUrlModelLIZ = tabStyle2.LIZIZ();
            }
            LJ(eCUrlModelLIZ);
            C601540Nbp tabBarStyle2 = getTabBarStyle();
            if (tabBarStyle2 != null && (numLIZ = tabBarStyle2.LIZ()) != null) {
                getTitleTV().setTextSize(2, numLIZ.intValue());
            }
            C601540Nbp tabBarStyle3 = getTabBarStyle();
            if (tabBarStyle3 != null && (numLIZIZ = tabBarStyle3.LIZIZ()) != null) {
                C048J.LIZJ(getTitleTV(), Integer.valueOf(numLIZIZ.intValue()));
            }
        }
    }
}
