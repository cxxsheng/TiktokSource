package X;

import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.traffic.SecJumpControllerImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.squirtle.security.jump.safe.CreditIntentFactory;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogButtonConsumeStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewIconStyle;
import com.ss.android.ugc.aweme.api.popview.NativeDynamicPopViewStyle;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.UgProductDiversionConfigSetting;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.IRouteOutControlRuleDataFetcher;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutCompatBPEAExp;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutControlDialogForceTrigger;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutRuleMissMatchDialogForceTrigger;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutStartActivitiesBPEASettings;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.DialogStyle;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.RuleExtraData;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ieg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255030ieg extends AbstractC1254510idq {
    public static final C1255030ieg LIZ = new C1255030ieg();
    public static final ControlRule LIZIZ;
    public static final IRouteOutControlRuleDataFetcher LIZJ;

    @Override // X.AbstractC1254510idq
    public final List<String> LIZLLL() {
        return (List) UgProductDiversionConfigSetting.LIZIZ.getValue();
    }

    static {
        C1254500idp c1254500idp = ControlRule.Companion;
        JSONObject jSONObject = new JSONObject();
        c1254500idp.getClass();
        LIZIZ = C1254500idp.LIZIZ("", jSONObject);
        LIZJ = (IRouteOutControlRuleDataFetcher) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(IRouteOutControlRuleDataFetcher.class);
    }

    @Override // X.AbstractC1254510idq
    public final boolean LJ(Intent[] intents) {
        Intrinsics.checkNotNullParameter(intents, "intents");
        if (((Boolean) RouteOutStartActivitiesBPEASettings.LIZ.getValue()).booleanValue()) {
            SecurityServiceImpl.LJIIIIZZ().LJ();
            if (SecJumpControllerImpl.LIZ.LIZJ(intents)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1254510idq
    public final boolean LJFF(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (((Boolean) RouteOutCompatBPEAExp.LIZ.getValue()).booleanValue()) {
            SecurityServiceImpl.LJIIIIZZ().LJ();
            SecJumpControllerImpl secJumpControllerImpl = SecJumpControllerImpl.LIZ;
            if (CreditIntentFactory.LIZ(intent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static C2243331CkS LJIIIZ(ControlRule controlRule) {
        DialogStyle dialogStyle;
        RuleExtraData extraData;
        if (controlRule == null || (extraData = controlRule.getExtraData()) == null || (dialogStyle = extraData.getDialogStyle()) == null) {
            DialogStyle.Companion.getClass();
            dialogStyle = DialogStyle.defaultInterceptDialogStyle;
        }
        return new C2243331CkS(NativeDynamicPopViewStyle.CENTER, DynamicPopViewIconStyle.NO_ICON, null, dialogStyle.getTitle(), dialogStyle.getText(), CollectionsKt__CollectionsKt.listOf((Object[]) new C12IG[]{new C12IG(dialogStyle.getNegativeText(), null, DynamicPopViewDialogStyle.NEGATIVE.getValue(), 0, DynamicPopViewDialogButtonConsumeStyle.CONSUME.getValue()), new C12IG(dialogStyle.getPositiveText(), null, DynamicPopViewDialogStyle.POSITIVE.getValue(), (int) (dialogStyle.getDialogDismissMs() / 1000), DynamicPopViewDialogButtonConsumeStyle.NOTHING.getValue())}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0iei] */
    public static void LJIIJ(C1253780icf ruleMatchResult, final InterfaceC1255060iej routeIRouteOutRuleMissMatchHandleCallback) {
        Intrinsics.checkNotNullParameter(ruleMatchResult, "ruleMatchResult");
        Intrinsics.checkNotNullParameter(routeIRouteOutRuleMissMatchHandleCallback, "routeIRouteOutRuleMissMatchHandleCallback");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == 0) {
            return;
        }
        ?? r4 = new InterfaceC1254620ie1() { // from class: X.0iei
            @Override // X.InterfaceC1254620ie1
            public final void LIZ(ControlRule rule) {
                Intrinsics.checkNotNullParameter(rule, "rule");
            }

            @Override // X.InterfaceC1254620ie1
            public final void LJ(ControlRule rule) {
                Intrinsics.checkNotNullParameter(rule, "rule");
            }

            @Override // X.InterfaceC1254620ie1
            public final void LIZIZ(ControlRule rule) {
                Intrinsics.checkNotNullParameter(rule, "rule");
                routeIRouteOutRuleMissMatchHandleCallback.LIZIZ();
            }

            @Override // X.InterfaceC1254620ie1
            public final void LIZJ(ControlRule rule) {
                Intrinsics.checkNotNullParameter(rule, "rule");
                routeIRouteOutRuleMissMatchHandleCallback.LIZ();
            }

            @Override // X.InterfaceC1254620ie1
            public final void LIZLLL(ControlRule rule) {
                Intrinsics.checkNotNullParameter(rule, "rule");
                routeIRouteOutRuleMissMatchHandleCallback.LIZ();
            }
        };
        Intrinsics.checkNotNull(topActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        C112J c112jLIZ = C112K.LIZ(C112J.LIZJ, topActivity, (LifecycleOwner) topActivity);
        ControlRule controlRule = LIZIZ;
        Intrinsics.checkNotNull(controlRule);
        PopViewManager.LJIILIIL(c112jLIZ, new RouteOutRuleMissMatchDialogForceTrigger(controlRule, r4, LJIIIZ(null)));
    }

    @Override // X.AbstractC1254510idq
    public final boolean LIZ(List<C1253680icV> historyRouteOutList, C1253680icV routeOutInfo) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(historyRouteOutList, "historyRouteOutList");
        Intrinsics.checkNotNullParameter(routeOutInfo, "routeOutInfo");
        if (!Intrinsics.areEqual(routeOutInfo.LIZIZ, "com.tencent.mm")) {
            return true;
        }
        long j = routeOutInfo.LIZLLL;
        LinkedList linkedList = (LinkedList) historyRouteOutList;
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (Intrinsics.areEqual(((C1253680icV) objPrevious).LIZIZ, "com.tencent.mm")) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        C1253680icV c1253680icV = (C1253680icV) objPrevious;
        if (c1253680icV == null || j - c1253680icV.LIZLLL > 1000) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute routeOutInfo report because too often, packageName = ");
        sb.append(routeOutInfo.LIZIZ);
        sb.append(", routeOutInfo = ");
        sb.append(routeOutInfo);
        CrashlyticsWrapper.log(4, "RouteOutAbility", StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.AbstractC1254510idq
    public final void LJI(Activity activity, ControlRule rule, InterfaceC1254620ie1 routeOutUserAlertCallback) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(routeOutUserAlertCallback, "routeOutUserAlertCallback");
        LJIIJJI(activity, rule, routeOutUserAlertCallback, LJIIIZ(rule));
    }

    @Override // X.AbstractC1254510idq
    public final void LIZIZ(C1254490ido controlRuleResponseData, final String scene, final C1254140idF dataFetchResultCallback) {
        Intrinsics.checkNotNullParameter(controlRuleResponseData, "controlRuleResponseData");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dataFetchResultCallback, "dataFetchResultCallback");
        long j = controlRuleResponseData.LIZ;
        long j2 = controlRuleResponseData.LIZJ;
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutAbility$fetchRouteOutControlData$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !Intrinsics.areEqual(scene, "cold_start") ? 1 : 0;
            }
        }).second;
        IRouteOutControlRuleDataFetcher iRouteOutControlRuleDataFetcher = LIZJ;
        if (iRouteOutControlRuleDataFetcher != null) {
            Intrinsics.checkNotNull(str);
            Call<String> callRequestUndertakeBizList = iRouteOutControlRuleDataFetcher.requestUndertakeBizList(str, j, j2, scene);
            if (callRequestUndertakeBizList != null) {
                callRequestUndertakeBizList.enqueue(new Callback<String>() { // from class: X.0iek
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<String> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        InterfaceC1255080iel interfaceC1255080iel = dataFetchResultCallback;
                        String message = t2.getMessage();
                        if (message == null) {
                            message = "unknown";
                        }
                        interfaceC1255080iel.LIZIZ(-1, message);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<String> call, SsResponse<String> response) {
                        String strRelease;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (response.isSuccessful()) {
                            C1255030ieg.LIZ.getClass();
                            String strBody = response.body();
                            boolean z = true;
                            int iOptInt = 0;
                            if (strBody != null && strBody.length() != 0) {
                                JSONObject jSONObjectOptJSONObject = null;
                                try {
                                    JSONObject jSONObject = new JSONObject(strBody);
                                    jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                    iOptInt = jSONObject.optInt("status_code", -1);
                                    z = false;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.rou2.RouteOutAbility$fetchRouteOutControlData$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (jSONObjectOptJSONObject != null && iOptInt == 0) {
                                    dataFetchResultCallback.LIZ(jSONObjectOptJSONObject);
                                    return;
                                }
                                InterfaceC1255080iel interfaceC1255080iel = dataFetchResultCallback;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Got null rule data: ");
                                if (z) {
                                    strRelease = "syntax error";
                                } else if (iOptInt != 0) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("status code = ");
                                    sb2.append(iOptInt);
                                    strRelease = StringBuilderCache.release(sb2);
                                } else {
                                    strRelease = "data key not exists";
                                }
                                sb.append(strRelease);
                                interfaceC1255080iel.LIZIZ(-3, StringBuilderCache.release(sb));
                                return;
                            }
                            dataFetchResultCallback.LIZIZ(-2, "Got null response data");
                            return;
                        }
                        int iCode = response.code();
                        String strMessage = response.message();
                        InterfaceC1255080iel interfaceC1255080iel2 = dataFetchResultCallback;
                        Intrinsics.checkNotNull(strMessage);
                        interfaceC1255080iel2.LIZIZ(iCode, strMessage);
                    }
                });
                return;
            }
        }
        dataFetchResultCallback.LIZIZ(-4, "client api object is null");
    }

    @Override // X.AbstractC1254510idq
    public final void LJIIIIZZ(Activity activity, ControlRule rule, InterfaceC1254620ie1 routeOutUserAlertCallback) {
        DialogStyle dialogStyle;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(routeOutUserAlertCallback, "routeOutUserAlertCallback");
        RuleExtraData extraData = rule.getExtraData();
        if (extraData == null || (dialogStyle = extraData.getDialogStyle()) == null) {
            DialogStyle.Companion.getClass();
            dialogStyle = DialogStyle.defaultAlertDialogStyle;
        }
        LJIIJJI(activity, rule, routeOutUserAlertCallback, new C2243331CkS(NativeDynamicPopViewStyle.CENTER, DynamicPopViewIconStyle.NO_ICON, null, dialogStyle.getTitle(), dialogStyle.getText(), CollectionsKt__CollectionsKt.listOf((Object[]) new C12IG[]{new C12IG(dialogStyle.getNegativeText(), null, DynamicPopViewDialogStyle.NEGATIVE.getValue(), 0, DynamicPopViewDialogButtonConsumeStyle.NOTHING.getValue()), new C12IG(dialogStyle.getPositiveText(), null, DynamicPopViewDialogStyle.POSITIVE.getValue(), 0, DynamicPopViewDialogButtonConsumeStyle.CONSUME.getValue())})));
    }

    public static void LJIIJJI(Activity activity, ControlRule controlRule, InterfaceC1254620ie1 interfaceC1254620ie1, C2243331CkS c2243331CkS) {
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        PopViewManager.LJIILIIL(C112K.LIZ(C112J.LIZJ, activity, (LifecycleOwner) activity), new RouteOutControlDialogForceTrigger(controlRule, interfaceC1254620ie1, c2243331CkS));
    }
}
