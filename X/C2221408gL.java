package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2221408gL extends LinearLayout {
    public final TextView a;
    public String b;
    public String c;

    private final void setBackAppName(String str) {
        this.a.setText(getContext().getResources().getString(R.string.__res_0x7f110244, str));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.bac4.adb4", "com_ss_android_ugc_aweme_commercialize_back_AdBackThirdPartyAppBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBackAppIcon(String str) {
        SmartImageView smartImageView = new SmartImageView(getContext());
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.into(smartImageView);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("AdBackThirdPartyAppBtn");
        lightenImageRequestBuilderLoad.display();
        float f = 20;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 16;
        addView(smartImageView, 2, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r16) {
        /*
            r15 = this;
            java.lang.String r2 = "cid"
            java.lang.String r9 = ""
            java.lang.String r0 = r15.c
            if (r0 == 0) goto L5a
            int r0 = r0.length()
            if (r0 == 0) goto L5a
            r6 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L30
            java.lang.String r0 = r15.c     // Catch: java.lang.Exception -> L30
            if (r0 != 0) goto L16
            r0 = r9
        L16:
            r1.<init>(r0)     // Catch: java.lang.Exception -> L30
            boolean r0 = r1.has(r2)     // Catch: java.lang.Exception -> L30
            if (r0 == 0) goto L40
            java.lang.Object r0 = r1.get(r2)     // Catch: java.lang.Exception -> L30
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Exception -> L30
            java.lang.String r0 = "log_extra"
            java.lang.String r6 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r0)     // Catch: java.lang.Exception -> L2e
            goto L3d
        L2e:
            r4 = move-exception
            goto L32
        L30:
            r4 = move-exception
            r5 = r6
        L32:
            java.lang.String r3 = "c.s.a.u.aw.com1.bac4.adb4"
            java.lang.String r2 = "mbt"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L3d:
            r10 = r6
            r6 = r5
            goto L41
        L40:
            r10 = r6
        L41:
            if (r16 == 0) goto L57
            java.lang.String r8 = "csj_back_button_show"
        L45:
            java.lang.String r7 = "draw_ad"
            if (r6 == 0) goto L4a
            r9 = r6
        L4a:
            r11 = 0
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r12 = r11
            r14 = r11
            X.12Zc r0 = X.C19818012Zb.LIZJ(r7, r8, r9, r10, r11, r12, r13, r14)
            r0.LJIIIZ()
            return
        L57:
            java.lang.String r8 = "csj_back_button_click"
            goto L45
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2221408gL.LIZ(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2221408gL(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        textView.setTextSize(13.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        textView.setText(context.getResources().getString(R.string.__res_0x7f110243));
        this.a = textView;
        setOrientation(0);
        setBackgroundResource(R.drawable.__res_0x7f080a5b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.__res_0x7f082636);
        float f = 20;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f2 = 6;
        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 16;
        addView(imageView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.gravity = 16;
        addView(textView, layoutParams2);
        addView(new View(context), new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS43S0100000_6(this, 652));
    }

    public final void LIZIZ(String str, String str2, String str3, String str4, boolean z) {
        if (Intrinsics.areEqual(str, this.b) && Intrinsics.areEqual(str4, this.c)) {
            return;
        }
        this.b = str;
        this.c = str4;
        if (str2 != null && str2.length() != 0) {
            setBackAppIcon(str2);
        } else if (str3 != null && str3.length() != 0) {
            setBackAppName(str3);
        }
        if (z) {
            LIZ(true);
        }
    }
}
