package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622800OOd extends LinearLayout implements C0OQD {
    public final InterfaceC622650ONo a;
    public StringBuilder b;
    public final Map<Integer, C623150OPm> c;
    public final InterfaceC623030OPa d;
    public final String e;

    public String getType() {
        return this.e;
    }

    @Override // X.C0OQD
    public String getCurrentContentDescription() {
        String string;
        StringBuilder sb = this.b;
        if (sb == null || (string = sb.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // X.C0OQD
    public final void release() {
        for (C623150OPm c623150OPm : ((LinkedHashMap) this.c).values()) {
            InterfaceC623030OPa interfaceC623030OPa = this.d;
            if (interfaceC623030OPa != null) {
                interfaceC623030OPa.LIZJ(c623150OPm);
            }
        }
        ((LinkedHashMap) this.c).clear();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECTagOptWidget", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECTagOptWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C622800OOd(Context context, InterfaceC622650ONo interfaceC622650ONo, LivePromotionCardArgsV2 argument) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = interfaceC622650ONo;
        AccessibilityUtil.LIZLLL(this);
        this.c = new LinkedHashMap();
        Object objLJFF = argument.getContainerHandler().LJFF();
        this.d = objLJFF instanceof InterfaceC623030OPa ? (InterfaceC623030OPa) objLJFF : null;
        this.e = "platform_tag_opt_widget";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.bytedance.android.ec.model.response.ECBlockTagsDTO r31, final X.C0OIG r32, final java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C622800OOd.LIZ(com.bytedance.android.ec.model.response.ECBlockTagsDTO, X.0OIG, java.lang.String):void");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC623030OPa interfaceC623030OPa;
        super.onLayout(z, i, i2, i3, i4);
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8 && childAt.getLeft() + childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                C623150OPm c623150OPm = (C623150OPm) ((LinkedHashMap) this.c).get(Integer.valueOf(childAt.hashCode()));
                if (c623150OPm != null && (interfaceC623030OPa = this.d) != null) {
                    interfaceC623030OPa.LIZJ(c623150OPm);
                }
                this.c.remove(Integer.valueOf(childAt.hashCode()));
            }
        }
    }
}
