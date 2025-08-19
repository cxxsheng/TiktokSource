package com.bytedance.android.live.revlink.impl.multianchor.pk;

import X.C0XNL;
import X.C1621630sBy;
import X.C175G;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PkSwitchMultiSelectPkView extends LinearLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.pk.PkSwitchMultiSelectPkView", "com_bytedance_android_live_revlink_impl_multianchor_pk_PkSwitchMultiSelectPkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List anchorLinkUserList) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(anchorLinkUserList, "anchorLinkUserList");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ArrayList arrayList = new ArrayList();
        Iterator it = anchorLinkUserList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() < 4) {
            i2 = 50;
        } else {
            i2 = 0;
        }
        if (arrayList.size() <= 4) {
            i3 = 16;
        } else if (arrayList.size() == 6) {
            i3 = 7;
        } else {
            i3 = 11;
        }
        if (arrayList.size() <= 6) {
            int iLJJI = (((C1621630sBy.LJJI() - UtilityKotlinExtentionsKt.LJIIJ(32)) - (UtilityKotlinExtentionsKt.LJIIJ(i2) * 2)) / arrayList.size()) - (UtilityKotlinExtentionsKt.LJIIJ(i3) * 2);
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            int size = arrayList.size();
            for (i = 0; i < size; i++) {
                C175G c175g = new C175G(getContext());
                IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) arrayList.get(i);
                if (iAnchorLinkUser != null) {
                    c175g.LIZ(iAnchorLinkUser, iLJJI);
                }
                UtilityKotlinExtentionsKt.LJIL(c175g);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLJJI, -2);
                layoutParams.gravity = 17;
                layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(i3);
                layoutParams.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(i3);
                linearLayout.addView(c175g, layoutParams);
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 17;
            addView(linearLayout, layoutParams2);
            return;
        }
        int iLJJI2 = (((C1621630sBy.LJJI() - UtilityKotlinExtentionsKt.LJIIJ(32)) - (UtilityKotlinExtentionsKt.LJIIJ(i2) * 2)) / 5) - (UtilityKotlinExtentionsKt.LJIIJ(i3) * 2);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        int i4 = 0;
        do {
            C175G c175g2 = new C175G(getContext());
            IAnchorLinkUser iAnchorLinkUser2 = (IAnchorLinkUser) arrayList.get(i4);
            if (iAnchorLinkUser2 != null) {
                c175g2.LIZ(iAnchorLinkUser2, iLJJI2);
            }
            UtilityKotlinExtentionsKt.LJIL(c175g2);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iLJJI2, -2);
            layoutParams3.gravity = 17;
            layoutParams3.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(i3);
            layoutParams3.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(i3);
            linearLayout2.addView(c175g2, layoutParams3);
            i4++;
        } while (i4 < 5);
        addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        int size2 = arrayList.size();
        for (int i5 = 5; i5 < size2; i5++) {
            C175G c175g3 = new C175G(getContext());
            IAnchorLinkUser iAnchorLinkUser3 = (IAnchorLinkUser) arrayList.get(i5);
            if (iAnchorLinkUser3 != null) {
                c175g3.LIZ(iAnchorLinkUser3, iLJJI2);
            }
            UtilityKotlinExtentionsKt.LJIL(c175g3);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iLJJI2, -2);
            layoutParams4.gravity = 17;
            layoutParams4.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(i3);
            layoutParams4.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(i3);
            linearLayout3.addView(c175g3, layoutParams4);
        }
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = UtilityKotlinExtentionsKt.LJIIJ(16);
        addView(linearLayout3, layoutParams5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkSwitchMultiSelectPkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
    }
}
