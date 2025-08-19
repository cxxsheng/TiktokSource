package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.ec.core.slice.ectag.ECTagViewWrapper;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.model.response.ECBlockTagsDTO;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622790OOc extends LinearLayout implements C0OQD {
    public final InterfaceC622650ONo a;
    public StringBuilder b;
    public final String c;

    public String getType() {
        return this.c;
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
        for (View view : ViewKt.getChildren(this)) {
            if (view instanceof ECTagViewWrapper) {
                ((ECTagViewWrapper) view).c = null;
            }
        }
    }

    public final Long LIZIZ(ECBlockTagsDTO eCBlockTagsDTO) {
        Long lLIZJ;
        Long serverTime = eCBlockTagsDTO.getServerTime();
        if (serverTime != null && serverTime.longValue() > 0) {
            long jLongValue = serverTime.longValue();
            InterfaceC622650ONo interfaceC622650ONo = this.a;
            if (interfaceC622650ONo != null && (lLIZJ = interfaceC622650ONo.LIZJ()) != null && lLIZJ.longValue() > 0) {
                long j = 1000;
                return Long.valueOf((jLongValue - (lLIZJ.longValue() / j)) + (SystemClock.elapsedRealtime() / j));
            }
        }
        return null;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECPlatformTagWidget", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECPlatformTagWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C622790OOc(Context context, InterfaceC622650ONo interfaceC622650ONo, LivePromotionCardArgsV2 argument) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = interfaceC622650ONo;
        AccessibilityUtil.LIZLLL(this);
        this.c = "platform_tag_widget";
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014c  */
    /* JADX WARN: Type inference failed for: r21v0, types: [X.0OOg, X.0zLS] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.bytedance.android.ec.model.response.ECBlockTagsDTO r31, final X.C0OIG r32, final java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C622790OOc.LIZ(com.bytedance.android.ec.model.response.ECBlockTagsDTO, X.0OIG, java.lang.String):void");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8 && childAt.getLeft() + childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                childAt.layout(i, i2, i, i4);
            }
        }
    }
}
