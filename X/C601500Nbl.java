package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nbl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C601500Nbl extends AbstractC601490Nbk {
    public boolean j;

    @Override // X.AbstractC601490Nbk
    public int getResourceId() {
        return R.layout.__res_0x7f0d0ede;
    }

    public final boolean getEnableImageIcon() {
        return this.j;
    }

    public final void setEnableImageIcon(boolean z) {
        this.j = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C601500Nbl(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = true;
        setClipChildren(false);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.TopTabItemView", "com_bytedance_android_shopping_store_tabkit_view_TopTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC601490Nbk, X.C601510Nbm
    public void LIZ(boolean z, boolean z2) {
        C603390Neo c603390Neo;
        Integer numLIZIZ;
        Integer numLIZ;
        String strLJ;
        C603390Neo tab = getTab();
        if (tab != null) {
            c603390Neo = tab.LJIILLIIL;
        } else {
            c603390Neo = null;
        }
        if (c603390Neo == null) {
            setEnableBadge(false);
        }
        super.LIZ(z, z2);
        C601530Nbo tabStyle = getTabStyle();
        if (tabStyle != null) {
            C601540Nbp tabBarStyle = getTabBarStyle();
            if (tabBarStyle != null && (strLJ = tabBarStyle.LJ()) != null) {
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ2 = ECColorUtils.LIZIZ(strLJ);
                if (numLIZIZ2 != null) {
                    getTitleTV().setTextColor(numLIZIZ2.intValue());
                }
            }
            if (tabStyle.LIZIZ() != null && this.j) {
                if (C0NLE.LIZ() != 0) {
                    ExtensionsKt.LJI(getIconView(), tabStyle.LIZIZ());
                } else {
                    ExtensionsKt.LJ(ImageHelper.INSTANCE, getIconView(), tabStyle.LIZIZ());
                }
                com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(getIconView());
                com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(getTitleTV());
                return;
            }
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(getTitleTV());
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(getIconView());
            getTitleTV().setText(tabStyle.LJ());
            C601540Nbp tabBarStyle2 = getTabBarStyle();
            if (tabBarStyle2 != null && (numLIZ = tabBarStyle2.LIZ()) != null) {
                getTitleTV().setTextSize(1, numLIZ.intValue());
            }
            C601540Nbp tabBarStyle3 = getTabBarStyle();
            if (tabBarStyle3 == null || (numLIZIZ = tabBarStyle3.LIZIZ()) == null) {
                return;
            }
            C048J.LIZJ(getTitleTV(), Integer.valueOf(numLIZIZ.intValue()));
        }
    }
}
