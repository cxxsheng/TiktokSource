package X;

import android.app.Application;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.OpenThirdAppDirectlyWhenRuleMissMatchExp;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0icj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253820icj implements InterfaceC1237040iBf {
    public static final C1253820icj LIZ = new C1253820icj();

    @Override // X.InterfaceC1237040iBf
    public final int priority() {
        return 1;
    }

    @Override // X.InterfaceC1237040iBf
    public final void LIZIZ(C1237180iBt result, InterfaceC1237000iBb caller) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(caller, "caller");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveSyncFinalResult() called with: result = ");
        sb.append(result);
        sb.append(", extra = ");
        sb.append((Object) null);
        sb.append(", caller = ");
        sb.append(caller);
        CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb));
        Intent intentLIZJ = caller.LIZJ();
        if (Intrinsics.areEqual(result, C1237180iBt.LIZJ)) {
            Intent[] intentArrLIZLLL = caller.LIZLLL();
            if (intentArrLIZLLL != null) {
                C1254020id3 c1254020id3 = C1254020id3.LJIIJJI;
                LruCache<Integer, C1253840icl> lruCache = C1253840icl.LJ;
                C1253840icl c1253840iclLIZIZ = C1253850icm.LIZIZ(intentArrLIZLLL);
                if (c1253840iclLIZIZ != null && c1253840iclLIZIZ.LIZJ != null) {
                    C1254340idZ c1254340idZ = c1253840iclLIZIZ.LIZJ;
                    if (c1254340idZ == null) {
                        Intrinsics.throwNpe();
                    }
                    Intent intent = c1254340idZ.LIZ;
                    C1254340idZ c1254340idZ2 = c1253840iclLIZIZ.LIZJ;
                    if (c1254340idZ2 == null) {
                        Intrinsics.throwNpe();
                    }
                    c1253840iclLIZIZ.LIZ(c1253840iclLIZIZ.LIZ.get(), intentArrLIZLLL, c1253840iclLIZIZ.LIZJ, true, c1254020id3.LJIIIIZZ(intent, c1254340idZ2.LIZIZ));
                    return;
                }
                Logger logger = Logger.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("trigStartThirdActivitiesLogic() called with: intents = ");
                sb2.append(intentArrLIZLLL);
                sb2.append(", pendingStartActivitiesAction = null");
                logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb2));
                return;
            }
            C1254020id3 c1254020id32 = C1254020id3.LJIIJJI;
            LruCache<Integer, C1253830ick> lruCache2 = C1253830ick.LJ;
            C1253830ick c1253830ickLIZIZ = C1253860icn.LIZIZ(intentLIZJ);
            if (c1253830ickLIZIZ == null) {
                Logger logger2 = Logger.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("trigStartThirdActivityLogic() called with: intent = ");
                sb3.append(intentLIZJ);
                sb3.append(", pendingStartActivityAction = null");
                logger2.i("RouteOutControlManagerTag", StringBuilderCache.release(sb3));
                return;
            }
            c1253830ickLIZIZ.LIZ(c1253830ickLIZIZ.LIZ.get(), intentLIZJ, c1253830ickLIZIZ.LIZJ, true, c1254020id32.LJIIIIZZ(intentLIZJ, c1253830ickLIZIZ.LIZJ));
            return;
        }
        if (!Intrinsics.areEqual(result, C1237180iBt.LIZLLL)) {
            return;
        }
        LJ(result, intentLIZJ, caller.LIZLLL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, X.0iBt] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0icw] */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, X.0iBt] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0ict] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0icv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0icu, java.lang.Object] */
    @Override // X.InterfaceC1237040iBf
    public final C1237180iBt LIZJ(AbstractC1237170iBs prevResult, final InterfaceC1237000iBb caller) {
        Intrinsics.checkNotNullParameter(prevResult, "prevResult");
        Intrinsics.checkNotNullParameter(caller, "caller");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInterceptor() called with: prevResult = ");
        sb.append(prevResult);
        sb.append(", caller = ");
        sb.append(caller);
        sb.append(", source = ");
        sb.append(caller.source());
        sb.append(", intent = ");
        sb.append(caller.LIZJ());
        CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb));
        C1254020id3 c1254020id3 = C1254020id3.LJIIJJI;
        if (!C1254020id3.LIZ()) {
            return caller.LIZIZ(C1237180iBt.LIZJ);
        }
        final Intent intentLIZJ = caller.LIZJ();
        final Intent[] intentArrLIZLLL = caller.LIZLLL();
        if (intentArrLIZLLL != null) {
            intentLIZJ.putExtra("RouteOutBPEAJumpInterceptorExecuteFlagKey", true);
            LruCache<Integer, C1253840icl> lruCache = C1253840icl.LJ;
            if (C1253850icm.LIZ(intentArrLIZLLL) != null) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = C1237180iBt.LJ;
                final ?? r5 = new AbstractC1254170idI() { // from class: X.0icu
                    @Override // X.AbstractC1254170idI
                    public final void LIZLLL(ControlRule rule) {
                        Intrinsics.checkNotNullParameter(rule, "rule");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("userAlertShow() called with: rule = ");
                        sb2.append(rule);
                        CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb2));
                    }

                    @Override // X.AbstractC1254170idI
                    public final void LIZJ(ControlRule rule) {
                        Intrinsics.checkNotNullParameter(rule, "rule");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ruleMatchSucceed() called with: rule = ");
                        sb2.append(rule);
                        CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb2));
                        Application application = C1254020id3.LIZ;
                        Intent intentLIZJ2 = caller.LIZJ();
                        intentLIZJ2.putExtra("ug_open_third_app_cert_id", rule.getCertId());
                        intentLIZJ2.putExtra("ug_open_third_app_rule_id", rule.getRuleId());
                    }

                    /* JADX WARN: Type inference failed for: r0v8, types: [T, X.0iBt] */
                    @Override // X.AbstractC1254170idI
                    public final void LIZIZ(C1253780icf ruleMatchResult) {
                        Intrinsics.checkNotNullParameter(ruleMatchResult, "ruleMatchResult");
                        boolean zBooleanValue = ((Boolean) OpenThirdAppDirectlyWhenRuleMissMatchExp.LIZ.getValue()).booleanValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ruleMatchFailed() called with: canOpenDirectly = ");
                        sb2.append(zBooleanValue);
                        sb2.append(",ruleMatchResult = ");
                        sb2.append(ruleMatchResult);
                        CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb2));
                        if (zBooleanValue) {
                            objectRef.element = C1237180iBt.LIZJ;
                            return;
                        }
                        C1255030ieg c1255030ieg = C1255030ieg.LIZ;
                        final InterfaceC1237000iBb interfaceC1237000iBb = caller;
                        final Intent intent = intentLIZJ;
                        final Intent[] intentArr = intentArrLIZLLL;
                        InterfaceC1255060iej interfaceC1255060iej = new InterfaceC1255060iej() { // from class: X.0iC4
                            @Override // X.InterfaceC1255060iej
                            public final void LIZIZ() {
                                InterfaceC1237000iBb interfaceC1237000iBb2 = interfaceC1237000iBb;
                                C1237310iC6 c1237310iC6 = C1237310iC6.LIZJ;
                                interfaceC1237000iBb2.LIZIZ(C1237310iC6.LIZJ);
                            }

                            @Override // X.InterfaceC1255060iej
                            public final void LIZ() {
                                interfaceC1237000iBb.LIZIZ(C1237310iC6.LIZLLL);
                                C1253820icj.LIZLLL(-5, "intercept by rule mismatch block", intent, intentArr);
                            }
                        };
                        c1255030ieg.getClass();
                        C1255030ieg.LJIIJ(ruleMatchResult, interfaceC1255060iej);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC1254170idI
                    public final void LIZ(ControlRule rule, boolean z) {
                        T t2;
                        Intrinsics.checkNotNullParameter(rule, "rule");
                        super.LIZ(rule, z);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ruleExecFinished() called with: canOpen = ");
                        sb2.append(z);
                        sb2.append(", rule = ");
                        sb2.append(rule);
                        CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb2));
                        if (rule.actionIsUserAlertConfirm()) {
                            if (z) {
                                InterfaceC1237000iBb interfaceC1237000iBb = caller;
                                C1237310iC6 c1237310iC6 = C1237310iC6.LIZJ;
                                interfaceC1237000iBb.LIZIZ(C1237310iC6.LIZJ);
                                return;
                            } else {
                                InterfaceC1237000iBb interfaceC1237000iBb2 = caller;
                                C1237310iC6 c1237310iC62 = C1237310iC6.LIZJ;
                                interfaceC1237000iBb2.LIZIZ(C1237310iC6.LIZLLL);
                                return;
                            }
                        }
                        Ref.ObjectRef<C1237180iBt> objectRef2 = objectRef;
                        if (z) {
                            C1237180iBt c1237180iBt = C1237180iBt.LIZJ;
                            t2 = C1237180iBt.LIZJ;
                        } else {
                            C1237180iBt c1237180iBt2 = C1237180iBt.LIZJ;
                            t2 = C1237180iBt.LIZLLL;
                        }
                        objectRef2.element = t2;
                    }
                };
                C1253840icl c1253840iclLIZ = C1253850icm.LIZ(intentArrLIZLLL);
                Logger logger = Logger.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startOpenThirdAppActivitiesByPendingAction() called with: intents = ");
                sb2.append(intentArrLIZLLL);
                sb2.append(", openThirdAppListener = ");
                sb2.append((Object) r5);
                sb2.append(", pendingStartActivitiesAction = ");
                sb2.append(c1253840iclLIZ);
                logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb2));
                if (c1253840iclLIZ != null) {
                    c1254020id3.LJIILJJIL(c1253840iclLIZ.LIZ.get(), intentArrLIZLLL, c1253840iclLIZ, new C1254010id2(r5) { // from class: X.0ict
                        @Override // X.C1254010id2, X.AbstractC1254170idI
                        public final void LIZ(ControlRule controlRule, boolean z) {
                            super.LIZ(controlRule, z);
                            if (!z || controlRule.actionIsUserAlertConfirm()) {
                                LruCache<Integer, C1253840icl> lruCache2 = C1253840icl.LJ;
                                C1253850icm.LIZIZ(intentArrLIZLLL);
                            }
                        }
                    });
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isInterceptor() called with: prevResult = ");
                sb3.append(prevResult);
                sb3.append(", return syncResult = ");
                sb3.append(objectRef.element);
                sb3.append(",caller = ");
                sb3.append(caller);
                CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb3));
                return caller.LIZIZ((AbstractC1237170iBs) objectRef.element);
            }
            CrashlyticsWrapper.log(5, "RouteOutBPEAJumpInterceptor", "isInterceptor() called, do not hasValidPendingStartActivityAction!");
            return caller.LIZIZ(C1237180iBt.LIZJ);
        }
        intentLIZJ.putExtra("RouteOutBPEAJumpInterceptorExecuteFlagKey", true);
        LruCache<Integer, C1253830ick> lruCache2 = C1253830ick.LJ;
        if (C1253860icn.LIZ(intentLIZJ) != null) {
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = C1237180iBt.LJ;
            final ?? r4 = new AbstractC1254170idI() { // from class: X.0icv
                @Override // X.AbstractC1254170idI
                public final void LIZLLL(ControlRule rule) {
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("userAlertShow() called with: rule = ");
                    sb4.append(rule);
                    CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb4));
                }

                @Override // X.AbstractC1254170idI
                public final void LIZJ(ControlRule rule) {
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ruleMatchSucceed() called with: rule = ");
                    sb4.append(rule);
                    CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb4));
                    Application application = C1254020id3.LIZ;
                    Intent intentLIZJ2 = caller.LIZJ();
                    intentLIZJ2.putExtra("ug_open_third_app_cert_id", rule.getCertId());
                    intentLIZJ2.putExtra("ug_open_third_app_rule_id", rule.getRuleId());
                }

                /* JADX WARN: Type inference failed for: r0v8, types: [T, X.0iBt] */
                @Override // X.AbstractC1254170idI
                public final void LIZIZ(C1253780icf ruleMatchResult) {
                    Intrinsics.checkNotNullParameter(ruleMatchResult, "ruleMatchResult");
                    boolean zBooleanValue = ((Boolean) OpenThirdAppDirectlyWhenRuleMissMatchExp.LIZ.getValue()).booleanValue();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ruleMatchFailed() called with: canOpenDirectly = ");
                    sb4.append(zBooleanValue);
                    sb4.append(",ruleMatchResult = ");
                    sb4.append(ruleMatchResult);
                    CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb4));
                    if (zBooleanValue) {
                        objectRef2.element = C1237180iBt.LIZJ;
                        return;
                    }
                    C1255030ieg c1255030ieg = C1255030ieg.LIZ;
                    final InterfaceC1237000iBb interfaceC1237000iBb = caller;
                    final Intent intent = intentLIZJ;
                    final Intent[] intentArr = intentArrLIZLLL;
                    InterfaceC1255060iej interfaceC1255060iej = new InterfaceC1255060iej() { // from class: X.0iC5
                        @Override // X.InterfaceC1255060iej
                        public final void LIZIZ() {
                            InterfaceC1237000iBb interfaceC1237000iBb2 = interfaceC1237000iBb;
                            C1237310iC6 c1237310iC6 = C1237310iC6.LIZJ;
                            interfaceC1237000iBb2.LIZIZ(C1237310iC6.LIZJ);
                        }

                        @Override // X.InterfaceC1255060iej
                        public final void LIZ() {
                            interfaceC1237000iBb.LIZIZ(C1237310iC6.LIZLLL);
                            C1253820icj.LIZLLL(-5, "intercept by rule mismatch block", intent, intentArr);
                        }
                    };
                    c1255030ieg.getClass();
                    C1255030ieg.LJIIJ(ruleMatchResult, interfaceC1255060iej);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1254170idI
                public final void LIZ(ControlRule rule, boolean z) {
                    T t2;
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    super.LIZ(rule, z);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ruleExecFinished() called with: canOpen = ");
                    sb4.append(z);
                    sb4.append(", rule = ");
                    sb4.append(rule);
                    CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb4));
                    if (rule.actionIsUserAlertConfirm()) {
                        if (z) {
                            InterfaceC1237000iBb interfaceC1237000iBb = caller;
                            C1237310iC6 c1237310iC6 = C1237310iC6.LIZJ;
                            interfaceC1237000iBb.LIZIZ(C1237310iC6.LIZJ);
                            return;
                        } else {
                            InterfaceC1237000iBb interfaceC1237000iBb2 = caller;
                            C1237310iC6 c1237310iC62 = C1237310iC6.LIZJ;
                            interfaceC1237000iBb2.LIZIZ(C1237310iC6.LIZLLL);
                            return;
                        }
                    }
                    Ref.ObjectRef<C1237180iBt> objectRef3 = objectRef2;
                    if (z) {
                        C1237180iBt c1237180iBt = C1237180iBt.LIZJ;
                        t2 = C1237180iBt.LIZJ;
                    } else {
                        C1237180iBt c1237180iBt2 = C1237180iBt.LIZJ;
                        t2 = C1237180iBt.LIZLLL;
                    }
                    objectRef3.element = t2;
                }
            };
            C1253830ick c1253830ickLIZ = C1253860icn.LIZ(intentLIZJ);
            Logger logger2 = Logger.LIZJ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("startOpenThirdAppActivityByPendingAction() called with: intent = ");
            sb4.append(intentLIZJ);
            sb4.append(", openThirdAppListener = ");
            sb4.append((Object) r4);
            sb4.append(", pendingStartActivityAction = ");
            sb4.append(c1253830ickLIZ);
            logger2.i("RouteOutControlManagerTag", StringBuilderCache.release(sb4));
            if (c1253830ickLIZ != null) {
                c1254020id3.LJIILL(c1253830ickLIZ.LIZ.get(), intentLIZJ, c1253830ickLIZ.LIZJ, c1253830ickLIZ, new C1254010id2(r4) { // from class: X.0icw
                    @Override // X.C1254010id2, X.AbstractC1254170idI
                    public final void LIZ(ControlRule controlRule, boolean z) {
                        super.LIZ(controlRule, z);
                        if (!z || controlRule.actionIsUserAlertConfirm()) {
                            LruCache<Integer, C1253830ick> lruCache3 = C1253830ick.LJ;
                            C1253860icn.LIZIZ(intentLIZJ);
                        }
                    }
                });
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("isInterceptor() called with: prevResult = ");
            sb5.append(prevResult);
            sb5.append(", return syncResult = ");
            sb5.append(objectRef2.element);
            sb5.append(", caller = ");
            sb5.append(caller);
            CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb5));
            return caller.LIZIZ((AbstractC1237170iBs) objectRef2.element);
        }
        CrashlyticsWrapper.log(5, "RouteOutBPEAJumpInterceptor", "isInterceptor() called, do not hasValidPendingStartActivityAction!");
        return caller.LIZIZ(C1237180iBt.LIZJ);
    }

    public static void LJ(AbstractC1237170iBs abstractC1237170iBs, Intent intent, Intent[] intentArr) {
        int i;
        String str;
        if ((Intrinsics.areEqual(abstractC1237170iBs, C1237180iBt.LIZLLL) || Intrinsics.areEqual(abstractC1237170iBs, C1237310iC6.LIZLLL)) && !intent.getBooleanExtra("RouteOutBPEAJumpInterceptorExecuteFlagKey", false)) {
            i = -4;
            str = "intercept by bpea";
        } else {
            i = Integer.MIN_VALUE;
            str = "";
        }
        LIZLLL(i, str, intent, intentArr);
    }

    @Override // X.InterfaceC1237040iBf
    public final void LIZ(String eventName, Map<String, ? extends Object> map, InterfaceC1237000iBb caller) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(caller, "caller");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveEvent() called with: eventName = ");
        sb.append(eventName);
        sb.append(", extra = ");
        sb.append(map);
        CrashlyticsWrapper.log(4, "RouteOutBPEAJumpInterceptor", StringBuilderCache.release(sb));
        C1237310iC6 c1237310iC6 = C1237310iC6.LIZLLL;
        if (Intrinsics.areEqual(eventName, c1237310iC6.LIZIZ)) {
            LJ(c1237310iC6, caller.LIZJ(), caller.LIZLLL());
        }
    }

    public static void LIZLLL(int i, String str, Intent intent, Intent[] intentArr) {
        ResolveInfo resolveInfo;
        ActivityInfo activityInfo;
        C1254340idZ c1254340idZ;
        if (intentArr != null) {
            C1254020id3 c1254020id3 = C1254020id3.LJIIJJI;
            LruCache<Integer, C1253840icl> lruCache = C1253840icl.LJ;
            C1253840icl c1253840iclLIZIZ = C1253850icm.LIZIZ(intentArr);
            if (c1253840iclLIZIZ != null && i != Integer.MIN_VALUE && (c1254340idZ = c1253840iclLIZIZ.LIZJ) != null) {
                ActivityInfo componentInfo = c1254340idZ.LIZIZ.activityInfo;
                ControlRule controlRuleLJII = c1254020id3.LJII(c1254340idZ.LIZ, componentInfo);
                Intrinsics.checkExpressionValueIsNotNull(componentInfo, "componentInfo");
                C1253670icU.LJIIJJI(componentInfo, c1254340idZ.LIZ, ComponentType.ACTIVITY, i, str, controlRuleLJII, "startActivities", intentArr);
                return;
            }
            return;
        }
        C1254020id3 c1254020id32 = C1254020id3.LJIIJJI;
        LruCache<Integer, C1253830ick> lruCache2 = C1253830ick.LJ;
        C1253830ick c1253830ickLIZIZ = C1253860icn.LIZIZ(intent);
        if (c1253830ickLIZIZ == null || i == Integer.MIN_VALUE || (resolveInfo = c1253830ickLIZIZ.LIZJ) == null || (activityInfo = resolveInfo.activityInfo) == null) {
            return;
        }
        C1253670icU.LJIIJJI(activityInfo, intent, ComponentType.ACTIVITY, i, str, c1254020id32.LJIIIIZZ(intent, resolveInfo), "startActivity", null);
    }
}
