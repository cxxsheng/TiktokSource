package com.bytedance.android.livesdk.interactivity.common.combinedtext;

import X.C0XNL;
import X.InterfaceC1599800rcl;
import X.InterfaceC1599930rcy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.ComboInfo;
import com.bytedance.android.live.base.model.message.DisplayItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CombinedTextRenderView extends LinearLayout {
    public CombinedText a;
    public final List<Pair<DisplayItem, InterfaceC1599800rcl>> b;
    public InterfaceC1599930rcy c;
    public Function0<Unit> d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CombinedTextRenderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Function0<Unit> getOnImageRenderEndCallback() {
        return this.d;
    }

    public final InterfaceC1599930rcy getOnSchemaHandleListener() {
        return this.c;
    }

    public final ComboInfo getComboInfo() {
        CombinedText combinedText = this.a;
        if (combinedText != null) {
            return combinedText.getComboInfo();
        }
        return null;
    }

    public final void setOnSchemaHandleListener(InterfaceC1599930rcy interfaceC1599930rcy) {
        this.c = interfaceC1599930rcy;
    }

    public final void setOnImageRenderEndCallback(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.d = function0;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.combinedtext.CombinedTextRenderView", "com_bytedance_android_livesdk_interactivity_common_combinedtext_CombinedTextRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b5 A[PHI: r4 r5
      0x02b5: PHI (r4v8 float) = (r4v3 float), (r4v9 float) binds: [B:115:0x026b, B:120:0x0298] A[DONT_GENERATE, DONT_INLINE]
      0x02b5: PHI (r5v3 android.view.ViewGroup$LayoutParams) = (r5v1 android.view.ViewGroup$LayoutParams), (r5v11 android.view.ViewGroup$LayoutParams) binds: [B:115:0x026b, B:120:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02d2 A[Catch: Exception -> 0x0306, TryCatch #1 {Exception -> 0x0306, blocks: (B:125:0x02c5, B:127:0x02d2), top: B:272:0x02c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x044e  */
    /* JADX WARN: Type inference failed for: r1v22, types: [T, X.0rIz] */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.04EV, android.widget.ImageView, com.facebook.drawee.view.DraweeView, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.base.model.message.CombinedText r22, X.C1599290rbw r23) {
        /*
            Method dump skipped, instructions count: 1437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView.LIZ(com.bytedance.android.live.base.model.message.CombinedText, X.0rbw):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CombinedTextRenderView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.b = new ArrayList();
        this.d = AFLambdaS330S0000000_32.get$arr$(321);
        setOrientation(0);
        setGravity(17);
    }
}
