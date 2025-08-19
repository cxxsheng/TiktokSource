package com.bytedance.android.live.broadcast.preview.ui.common;

import X.C05B5;
import X.C0XNL;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class StartLiveVisibilityItemView extends ConstraintLayout {
    public Map<Integer, View> a;
    public Function1<? super Integer, Unit> b;
    public int c;
    public final boolean d;

    public final int getMStartLiveVisibility() {
        return this.c;
    }

    public final Function1<Integer, Unit> getOnEditIconClickListener() {
        return this.b;
    }

    public final void setMStartLiveVisibility(int i) {
        this.c = i;
    }

    public final void setOnEditIconClickListener(Function1<? super Integer, Unit> function1) {
        this.b = function1;
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.com.StartLiveVisibilityItemView", "com_bytedance_android_live_broadcast_preview_ui_common_StartLiveVisibilityItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSubTitleOrGone(String str) {
        if (TextUtils.isEmpty(str)) {
            D1(R.id._2_0_res_0x7f0abde0).setVisibility(8);
        } else {
            ((TextView) D1(R.id._2_0_res_0x7f0abde0)).setText(str);
            D1(R.id._2_0_res_0x7f0abde0).setVisibility(0);
        }
    }

    public final void setTitleSuffix(int i) {
        int i2;
        if (i != 2) {
            if (i != 5) {
                i2 = R.string.__res_0x7f11b040;
            } else if (this.d) {
                i2 = R.string.__res_0x7f11b04a;
            } else {
                i2 = R.string.__res_0x7f11b04e;
            }
        } else {
            i2 = R.string.__res_0x7f11b047;
        }
        TextView textView = (TextView) D1(R.id.n6h);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(": ");
        sb.append(C1621630sBy.LJJIII(i2));
        textView.setText(StringBuilderCache.release(sb));
    }

    public final void setSelect(boolean z) {
        if (z) {
            UtilityKotlinExtentionsKt.LJIL(D1(R.id.nig));
            UtilityKotlinExtentionsKt.LJIJI(D1(R.id.nif));
            int i = this.c;
            if (i == 3 || i == 4) {
                UtilityKotlinExtentionsKt.LJIL(D1(R.id.n6h));
                UtilityKotlinExtentionsKt.LJIL(D1(R.id.nih));
            }
            int i2 = this.c;
            if (i2 == -2 || i2 == 7) {
                UtilityKotlinExtentionsKt.LJIJI(D1(R.id.nig));
                UtilityKotlinExtentionsKt.LJIL(D1(R.id.nif));
                UtilityKotlinExtentionsKt.LJIL(D1(R.id.n6h));
                UtilityKotlinExtentionsKt.LJIJI(D1(R.id.nih));
                return;
            }
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(D1(R.id.nig));
        int i3 = this.c;
        if (i3 != -2 && i3 != 3 && i3 != 4 && i3 != 7) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(D1(R.id.n6h));
        UtilityKotlinExtentionsKt.LJIJI(D1(R.id.nih));
        UtilityKotlinExtentionsKt.LJIL(D1(R.id.nif));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StartLiveVisibilityItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartLiveVisibilityItemView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        boolean zBooleanValue;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = -1;
        Boolean value = C05B5.LIZ.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.d = zBooleanValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3eca, this, true);
        View viewD1 = D1(R.id.nih);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, new ACListenerS40S0100000_2(this, 238));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E1(int r9, java.lang.String r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.ui.common.StartLiveVisibilityItemView.E1(int, java.lang.String, java.lang.String, boolean, boolean):void");
    }
}
