package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.AbstractC212611182c;
import X.C1421020myP;
import X.C20995084g;
import Y.ACListenerS533S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS582S0200000_4;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class DialogMethod extends BaseStatefulMethod<C1421020myP, C20995084g> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1421020myP c1421020myP, CallContext context) {
        C1421020myP params = c1421020myP;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (Intrinsics.areEqual(params.LJII(), "confirm")) {
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                LJIIIZ(params, context2);
                return;
            }
            finishWithFailure();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.dia37", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            finishWithFailure(th);
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StackTraceElement[] stackTrace = th.getStackTrace();
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIILJJIL(stackTrace, 5);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.jvm.internal.AFLambdaS328S0000000_30] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.jvm.internal.ALambdaS861S0100000_30] */
    public final void LJIIIZ(C1421020myP c1421020myP, Context context) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AFLambdaS328S0000000_30.get$arr$(258);
        if (new SettingKey<Boolean>() { // from class: X.0UnU
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && !(context instanceof Activity)) {
            ActivityUtil.LIZ.getClass();
            context = ActivityUtil.LIZLLL();
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        String strLJI = c1421020myP.LJI();
        if (strLJI != null) {
            builder.LIZ.LIZJ = strLJI;
        }
        String strLJFF = c1421020myP.LJFF();
        if (strLJFF != null) {
            builder.LIZ.LIZLLL = strLJFF;
        }
        Float fLIZ = c1421020myP.LIZ();
        if (fLIZ != null) {
            builder.LJ(fLIZ.floatValue());
        }
        builder.LIZ.LJIIJ = false;
        LJIIIIZZ(builder, 0, c1421020myP.LIZLLL(), c1421020myP.LJ(), new ALambdaS582S0200000_4(this, (DialogMethod) objectRef, (Ref.ObjectRef<Function0<Unit>>) 0));
        LJIIIIZZ(builder, 1, c1421020myP.LIZIZ(), c1421020myP.LIZJ(), new ALambdaS582S0200000_4(this, (DialogMethod) objectRef, (Ref.ObjectRef<Function0<Unit>>) 1));
        objectRef.element = new ALambdaS861S0100000_30(builder.LJII(), 449);
    }

    public static void LJIIIIZZ(LiveDialog.Builder builder, int i, String str, String str2, Function2 function2) {
        if (str != null && str.length() > 0) {
            SpannableString spannableString = new SpannableString(str);
            if (str2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2)), 0, spannableString.length(), 33);
            }
            builder.LIZJ(i, spannableString, new ACListenerS533S0100000_4(function2, 3));
        }
    }
}
