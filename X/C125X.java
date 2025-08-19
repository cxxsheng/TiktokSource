package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.business.IHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.LoadingPageResponse;
import com.bytedance.gamecp.cloudgame_impl.api.SubscriptionReportSource;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameSubscriptionHelper;
import com.bytedance.gamecp.cloudgame_impl.jsb.ControlPanelAction;
import com.bytedance.gamecp.cloudgame_impl.jsb.ControlPanelEventType;
import com.bytedance.gamecp.cloudgame_impl.jsb.XplayPanelEventResultModel;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.LiveEnvProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.RtcConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.view.CloudGameNetworkView;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.125X, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C125X extends AbstractC1412680mkx<AnonymousClass1277, XplayPanelEventResultModel> {
    public final WeakReference<C19758012Bz> a;

    public final AnonymousClass1258 LJIIIIZZ() {
        CGRuntimeProvider cGRuntimeProvider;
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            return cGRuntimeProvider.LJJIJL();
        }
        return null;
    }

    public C125X(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    public final void LJIIIZ(String str) {
        InterfaceC197421125w interfaceC197421125w;
        Context context;
        if (str != null && str.length() != 0) {
            AnonymousClass1258 anonymousClass1258LJIIIIZZ = LJIIIIZZ();
            if (anonymousClass1258LJIIIIZZ != null && (interfaceC197421125w = anonymousClass1258LJIIIIZZ.LIZ) != null && (context = interfaceC197421125w.context()) != null) {
                HostProxy.getHostService().getActionHandleService().handle(context, str);
                return;
            }
            return;
        }
        ToastUtil.LIZIZ("出了点小问题，请稍后再试~", 0);
        C197347123a.LIZLLL("XplayPanelEventMethod", "xplay panel event method failed: schema is empty");
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean z;
        CloudGameFloatViewHelper cloudGameFloatViewHelper;
        int i;
        Object objCreateFailure;
        Integer numValueOf;
        String asString;
        int iIntValue;
        JsonPrimitive asJsonPrimitive;
        JsonPrimitive asJsonPrimitive2;
        JsonPrimitive asJsonPrimitive3;
        Object objCreateFailure2;
        CloudGameStartParam cloudGameStartParamLJIJJ;
        InterfaceC197421125w interfaceC197421125w;
        InterfaceC197421125w interfaceC197421125w2;
        C124W c124wLIZJ;
        JsonElement jsonElement;
        String str;
        String strLIZIZ;
        String strLIZ;
        Object objContext;
        C124W c124wLIZJ2;
        String strLIZJ;
        RtcConfigProvider rtcConfigProvider;
        C124W c124wLIZJ3;
        RtcConfigProvider rtcConfigProvider2;
        C124W c124wLIZJ4;
        CloudGameNetworkView cloudGameNetworkViewLJIJI;
        int i2;
        InterfaceC197421125w interfaceC197421125w3;
        C124W c124wLIZJ5;
        AnonymousClass1277 params = (AnonymousClass1277) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buttonType: ");
        String strLIZ2 = params.LIZ();
        String str2 = "";
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        sb.append(strLIZ2);
        sb.append(", eventType: ");
        String strLIZIZ2 = params.LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        sb.append(strLIZIZ2);
        C197347123a.LIZLLL("XplayPanelEventMethod", StringBuilderCache.release(sb));
        C12AA c12aa = ControlPanelEventType.Companion;
        String strLIZIZ3 = params.LIZIZ();
        c12aa.getClass();
        ControlPanelEventType[] controlPanelEventTypeArrValues = ControlPanelEventType.values();
        int length = controlPanelEventTypeArrValues.length;
        int i3 = 0;
        while (true) {
            String asString2 = null;
            Activity activity = null;
            Object obj2 = null;
            asString2 = null;
            if (i3 >= length) {
                break;
            }
            ControlPanelEventType controlPanelEventType = controlPanelEventTypeArrValues[i3];
            if (Intrinsics.areEqual(controlPanelEventType.getKey(), strLIZIZ3)) {
                int i4 = C126R.LIZ[controlPanelEventType.ordinal()];
                if (i4 != 1) {
                    if (i4 == 2) {
                        String strLIZ3 = params.LIZ();
                        AnonymousClass1258 anonymousClass1258LJIIIIZZ = LJIIIIZZ();
                        if (strLIZ3 != null && anonymousClass1258LJIIIIZZ != null && (interfaceC197421125w3 = anonymousClass1258LJIIIIZZ.LIZ) != null && (c124wLIZJ5 = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                            String strLJIILL = anonymousClass1258LJIIIIZZ.LIZJ.LJIILL();
                            C197379124g c197379124g = c124wLIZJ5.g;
                            c197379124g.getClass();
                            c197379124g.LIZ.LJL("livesdk_cg_button_show", MapsKt__MapsKt.mapOf(TuplesKt.to("button", strLIZ3), TuplesKt.to("definition", strLJIILL)));
                        }
                        XplayPanelEventResultModel xplayPanelEventResultModel = new XplayPanelEventResultModel();
                        xplayPanelEventResultModel.LIZ(XplayPanelEventResultModel.Code.Success);
                        finishWithResult(xplayPanelEventResultModel);
                        return;
                    }
                } else {
                    if (System.currentTimeMillis() - C12BC.LIZ > 500) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C12BC.LIZ = System.currentTimeMillis();
                    if (!z) {
                        return;
                    }
                    AnonymousClass1258 anonymousClass1258LJIIIIZZ2 = LJIIIIZZ();
                    if (anonymousClass1258LJIIIIZZ2 != null && (cloudGameFloatViewHelper = anonymousClass1258LJIIIIZZ2.LIZJ) != null) {
                        C12A9 c12a9 = ControlPanelAction.Companion;
                        String strLIZ4 = params.LIZ();
                        c12a9.getClass();
                        ControlPanelAction[] controlPanelActionArrValues = ControlPanelAction.values();
                        int length2 = controlPanelActionArrValues.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length2) {
                                ControlPanelAction controlPanelAction = controlPanelActionArrValues[i5];
                                if (Intrinsics.areEqual(controlPanelAction.getKey(), strLIZ4)) {
                                    i = C126R.LIZIZ[controlPanelAction.ordinal()];
                                    break;
                                }
                                i5++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        switch (i) {
                            case 1:
                                cloudGameFloatViewHelper.LJIIL();
                                try {
                                    JsonObject jsonObjectLIZJ = params.LIZJ();
                                    if (jsonObjectLIZJ != null && (jsonElement = jsonObjectLIZJ.get("restart_from")) != null) {
                                        objCreateFailure2 = jsonElement.getAsString();
                                    } else {
                                        objCreateFailure2 = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.g.cl.js.xpl4", "hcle", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                                    obj2 = objCreateFailure2;
                                }
                                String str3 = (String) obj2;
                                if (str3 == null) {
                                    str3 = "float_ball";
                                }
                                if (Intrinsics.areEqual(str3, "float_ball") && (interfaceC197421125w2 = cloudGameFloatViewHelper.a.LIZ) != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                                    c124wLIZJ.g.LIZ.LJL("livesdk_cg_suspended_ball_remind_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btn_type", "restart")));
                                }
                                InterfaceC197421125w interfaceC197421125w4 = cloudGameFloatViewHelper.a.LIZ;
                                if (interfaceC197421125w4 != null && (cloudGameStartParamLJIJJ = interfaceC197421125w4.LJIJJ()) != null && (interfaceC197421125w = cloudGameFloatViewHelper.a.LIZ) != null) {
                                    interfaceC197421125w.LJIIIIZZ(cloudGameStartParamLJIJJ, str3, new C12AB());
                                    break;
                                }
                                break;
                            case 2:
                                cloudGameFloatViewHelper.LJIIL();
                                cloudGameFloatViewHelper.LJIIJ();
                                break;
                            case 3:
                                LJIIIZ(params.LIZLLL());
                                break;
                            case 4:
                                JsonObject jsonObjectLIZJ2 = params.LIZJ();
                                if (jsonObjectLIZJ2 != null) {
                                    GsonUtil gsonUtil = GsonUtil.LIZ;
                                    String string = jsonObjectLIZJ2.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    gsonUtil.getClass();
                                    C197517129o c197517129o = (C197517129o) GsonUtil.LIZ(string, C197517129o.class);
                                    C123W c123w = anonymousClass1258LJIIIIZZ2.LJIILL;
                                    String cloudGameId = anonymousClass1258LJIIIIZZ2.LJJII;
                                    c123w.getClass();
                                    Intrinsics.checkNotNullParameter(cloudGameId, "cloudGameId");
                                    LoadingPageResponse loadingPageResponseLJIIJ = c123w.LJIIJ(cloudGameId, "now_play");
                                    if (loadingPageResponseLJIIJ != null) {
                                        str = loadingPageResponseLJIIJ.b;
                                    } else {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        str = anonymousClass1258LJIIIIZZ2.LJJIIJZLJL;
                                    }
                                    String strLIZ5 = c197517129o.LIZ();
                                    if (strLIZ5 == null) {
                                        strLIZ5 = "";
                                    }
                                    if (str == null) {
                                        str = "";
                                    }
                                    String str4 = anonymousClass1258LJIIIIZZ2.LJJII;
                                    String str5 = anonymousClass1258LJIIIIZZ2.LJJIIJ;
                                    C129F c129fLIZIZ = c197517129o.LIZIZ();
                                    if (c129fLIZIZ != null && (strLIZJ = c129fLIZIZ.LIZJ()) != null) {
                                        str2 = strLIZJ;
                                    }
                                    Pair[] pairArr = new Pair[2];
                                    C129F c129fLIZIZ2 = c197517129o.LIZIZ();
                                    if (c129fLIZIZ2 != null) {
                                        strLIZIZ = c129fLIZIZ2.LIZIZ();
                                    } else {
                                        strLIZIZ = null;
                                    }
                                    pairArr[0] = TuplesKt.to("game_info", strLIZIZ);
                                    C129F c129fLIZIZ3 = c197517129o.LIZIZ();
                                    if (c129fLIZIZ3 != null) {
                                        strLIZ = c129fLIZIZ3.LIZ();
                                    } else {
                                        strLIZ = null;
                                    }
                                    pairArr[1] = TuplesKt.to("extra_to_game", strLIZ);
                                    C12CX c12cx = new C12CX(strLIZ5, str, str4, str5, str2, MapsKt__MapsKt.mutableMapOf(pairArr));
                                    HashMap map = new HashMap();
                                    InterfaceC197421125w interfaceC197421125w5 = anonymousClass1258LJIIIIZZ2.LIZ;
                                    if (interfaceC197421125w5 != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w5)) != null) {
                                        map.putAll(c124wLIZJ2.LJJJJZI());
                                    }
                                    IHostBusiness hostBusiness = HostProxy.getHostService().getHostBusiness();
                                    InterfaceC197421125w interfaceC197421125w6 = anonymousClass1258LJIIIIZZ2.LIZ;
                                    if (interfaceC197421125w6 != null) {
                                        objContext = interfaceC197421125w6.context();
                                    } else {
                                        objContext = null;
                                    }
                                    if (objContext instanceof Activity) {
                                        activity = (Activity) objContext;
                                    }
                                    hostBusiness.LJII(activity, c12cx, map);
                                    break;
                                }
                                break;
                            case 5:
                                boolean z2 = !cloudGameFloatViewHelper.LJIIZILJ();
                                InterfaceC197421125w interfaceC197421125w7 = cloudGameFloatViewHelper.a.LIZ;
                                if (interfaceC197421125w7 != null && (rtcConfigProvider = (RtcConfigProvider) interfaceC197421125w7.LJIJ(RtcConfigProvider.class)) != null && rtcConfigProvider.LIZIZ()) {
                                    LiveEnvProvider liveEnvProvider = (LiveEnvProvider) AnonymousClass1263.LIZ(cloudGameFloatViewHelper.a, LiveEnvProvider.class);
                                    if (liveEnvProvider != null && liveEnvProvider.LIZJ()) {
                                        cloudGameFloatViewHelper.LJJIIJ(cloudGameFloatViewHelper.LJIJ(), z2);
                                        C1791230wbW.LJIIIIZZ(Sp.LIZIZ(), "key_cloud_game_live_voice_open", z2);
                                        InterfaceC197421125w interfaceC197421125w8 = cloudGameFloatViewHelper.a.LIZ;
                                        if (interfaceC197421125w8 != null && (c124wLIZJ3 = C197349123c.LIZJ(interfaceC197421125w8)) != null) {
                                            c124wLIZJ3.LJLJJI(cloudGameFloatViewHelper.LJIJ(), cloudGameFloatViewHelper.LJIIZILJ());
                                            break;
                                        }
                                    } else {
                                        ToastUtil.LIZ(R.string.__res_0x7f1134c3);
                                        break;
                                    }
                                } else {
                                    ToastUtil.LIZ(R.string.__res_0x7f113508);
                                    break;
                                }
                                break;
                            case 6:
                                boolean z3 = !anonymousClass1258LJIIIIZZ2.LIZJ.LJIJ();
                                InterfaceC197421125w interfaceC197421125w9 = cloudGameFloatViewHelper.a.LIZ;
                                if (interfaceC197421125w9 != null && (rtcConfigProvider2 = (RtcConfigProvider) interfaceC197421125w9.LJIJ(RtcConfigProvider.class)) != null && rtcConfigProvider2.LIZIZ()) {
                                    LiveEnvProvider liveEnvProvider2 = (LiveEnvProvider) AnonymousClass1263.LIZ(cloudGameFloatViewHelper.a, LiveEnvProvider.class);
                                    if (liveEnvProvider2 != null && liveEnvProvider2.LIZJ()) {
                                        cloudGameFloatViewHelper.LJJIIJ(z3, cloudGameFloatViewHelper.LJIIZILJ());
                                        C1791230wbW.LJIIIIZZ(Sp.LIZIZ(), "key_cloud_game_live_window_open", z3);
                                        InterfaceC197421125w interfaceC197421125w10 = cloudGameFloatViewHelper.a.LIZ;
                                        if (interfaceC197421125w10 != null && (c124wLIZJ4 = C197349123c.LIZJ(interfaceC197421125w10)) != null) {
                                            c124wLIZJ4.LJLJJI(cloudGameFloatViewHelper.LJIJ(), cloudGameFloatViewHelper.LJIIZILJ());
                                            break;
                                        }
                                    } else {
                                        ToastUtil.LIZ(R.string.__res_0x7f1134c3);
                                        break;
                                    }
                                } else {
                                    ToastUtil.LIZ(R.string.__res_0x7f113508);
                                    break;
                                }
                                break;
                            case 7:
                                InterfaceC197421125w interfaceC197421125w11 = cloudGameFloatViewHelper.a.LIZ;
                                if (interfaceC197421125w11 != null && (cloudGameNetworkViewLJIJI = interfaceC197421125w11.LJIJI()) != null) {
                                    try {
                                        cloudGameNetworkViewLJIJI.i = !cloudGameNetworkViewLJIJI.i;
                                        C1791230wbW.LJIIIIZZ(Sp.LIZIZ(), "key_cloud_game_show_net_state", cloudGameNetworkViewLJIJI.i);
                                        if (cloudGameNetworkViewLJIJI.i) {
                                            i2 = 0;
                                        } else {
                                            i2 = 8;
                                        }
                                        cloudGameNetworkViewLJIJI.setVisibility(i2);
                                        break;
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.g.cl.h.clo7", "osenet1worsta1", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                XplayPanelEventResultModel xplayPanelEventResultModel2 = new XplayPanelEventResultModel();
                                xplayPanelEventResultModel2.LIZ(XplayPanelEventResultModel.Code.Failed);
                                finishWithResult(xplayPanelEventResultModel2);
                                return;
                            case 8:
                                cloudGameFloatViewHelper.LJIILIIL(new ALambdaS846S0100000_15(this, 507), new ALambdaS846S0100000_15(this, 508));
                                return;
                            case 9:
                                cloudGameFloatViewHelper.LJIIL();
                                break;
                            case 10:
                                try {
                                    JsonObject jsonObjectLIZJ3 = params.LIZJ();
                                    if (jsonObjectLIZJ3 != null && (asJsonPrimitive3 = jsonObjectLIZJ3.getAsJsonPrimitive("scene_type")) != null) {
                                        numValueOf = Integer.valueOf(asJsonPrimitive3.getAsInt());
                                    } else {
                                        numValueOf = null;
                                    }
                                    JsonObject jsonObjectLIZJ4 = params.LIZJ();
                                    if (jsonObjectLIZJ4 != null && (asJsonPrimitive2 = jsonObjectLIZJ4.getAsJsonPrimitive("scene_name")) != null) {
                                        asString = asJsonPrimitive2.getAsString();
                                    } else {
                                        asString = null;
                                    }
                                    JsonObject jsonObjectLIZJ5 = params.LIZJ();
                                    if (jsonObjectLIZJ5 != null && (asJsonPrimitive = jsonObjectLIZJ5.getAsJsonPrimitive("pop_id")) != null) {
                                        asString2 = asJsonPrimitive.getAsString();
                                    }
                                    CloudGameSubscriptionHelper cloudGameSubscriptionHelper = anonymousClass1258LJIIIIZZ2.LJJIFFI;
                                    if (numValueOf != null) {
                                        iIntValue = numValueOf.intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                    SubscriptionReportSource subscriptionReportSource = SubscriptionReportSource.FLOAT_PANEL;
                                    if (asString2 != null) {
                                        str2 = asString2;
                                    }
                                    cloudGameSubscriptionHelper.LJIILIIL(iIntValue, subscriptionReportSource, str2, asString, AFLambdaS337S0000000_39.get$arr$(ReportExperiment.MASK_REPORT));
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.g.cl.js.xpl4", "hcle", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th3);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1865boximpl(objCreateFailure);
                                break;
                            default:
                                LJIIIZ(params.LIZLLL());
                                break;
                        }
                        XplayPanelEventResultModel xplayPanelEventResultModel3 = new XplayPanelEventResultModel();
                        xplayPanelEventResultModel3.LIZ(XplayPanelEventResultModel.Code.Success);
                        finishWithResult(xplayPanelEventResultModel3);
                        return;
                    }
                    XplayPanelEventResultModel xplayPanelEventResultModel4 = new XplayPanelEventResultModel();
                    xplayPanelEventResultModel4.LIZ(XplayPanelEventResultModel.Code.Failed);
                    xplayPanelEventResultModel4.LIZIZ("Float View Helper is null");
                    finishWithResult(xplayPanelEventResultModel4);
                    return;
                }
            } else {
                i3++;
            }
        }
        XplayPanelEventResultModel xplayPanelEventResultModel5 = new XplayPanelEventResultModel();
        xplayPanelEventResultModel5.LIZ(XplayPanelEventResultModel.Code.Failed);
        xplayPanelEventResultModel5.LIZIZ("Unknown Panel Event Type");
        finishWithResult(xplayPanelEventResultModel5);
    }
}
