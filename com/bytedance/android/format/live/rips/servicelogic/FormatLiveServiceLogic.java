package com.bytedance.android.format.live.rips.servicelogic;

import X.AbstractC2237801CbX;
import X.C183P;
import X.C183Q;
import X.C2237791CbW;
import X.C2277871Dz4;
import X.C2277891Dz6;
import X.C2277911Dz8;
import X.C2277931DzA;
import X.C2277941DzB;
import X.C626802Pv;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.live.room.task.EnterFormatLiveTask;
import com.bytedance.android.format.live.room.task.GetFormatLiveRoomDataTask;
import com.bytedance.android.format.live.room.task.PingFormatLiveTask;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class FormatLiveServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public C2277931DzA c;
    public final Bundle d;
    public final boolean e;
    public final ReadOnlyProperty f;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveServiceLogic.class, "formatLiveEngineServiceLogic", "getFormatLiveEngineServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        String str;
        InterfaceC1702506eq interfaceC1702506eq;
        super.onCreate();
        C2277941DzB c2277941DzB = C2277931DzA.H1;
        Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        c2277941DzB.getClass();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C183Q.LIZ("FormatLiveRoomContext", C183P.LIZIZ(fragment, null).LIZ(C2277931DzA.class));
        C2277931DzA c2277931DzALIZ = C2277941DzB.LIZ();
        this.c = c2277931DzALIZ;
        LJIIZILJ(c2277931DzALIZ);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        btmSDK.registerBtmPageOnCreate((Activity) getInjectionAware().get(Activity.class, null), "a1128.b973172", (String) null);
        PageFinder pageFinderVia = PageFinder.via(getInjectionAware().get(Activity.class, null));
        BcmParams bcmParams = new BcmParams();
        C2277931DzA c2277931DzA = this.c;
        if (c2277931DzA == null || (interfaceC1702506eq = (InterfaceC1702506eq) c2277931DzA.e.LIZ(c2277931DzA, C2277931DzA.L1[3])) == null || (str = (String) interfaceC1702506eq.getValue()) == null) {
            str = "";
        }
        bcmParams.put("avatar_live_session_id", str);
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, true);
        LJIILLIIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILLIIL() {
        FormatLiveRoom.RtcInfo rtcInfo;
        Object value;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        String value2;
        InterfaceC1702406ep<Integer> interfaceC1702406epGl1;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value3;
        FormatLiveEngineServiceLogic formatLiveEngineServiceLogic = (FormatLiveEngineServiceLogic) this.f.getValue(this, g[0]);
        Context context = (Context) formatLiveEngineServiceLogic.getInjectionAware().get(Context.class, null);
        C2277931DzA c2277931DzA = formatLiveEngineServiceLogic.LJIJ().c;
        if (c2277931DzA != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value3 = interfaceC1162704ZyPl1.getValue()) != null) {
            rtcInfo = value3.getRtcInfo();
        } else {
            rtcInfo = null;
        }
        C2277931DzA c2277931DzA2 = formatLiveEngineServiceLogic.LJIJ().c;
        String str = "";
        if (c2277931DzA2 == null || (interfaceC1702406epGl1 = c2277931DzA2.Gl1()) == null || (value = interfaceC1702406epGl1.getValue()) == null) {
            value = "";
        }
        String string = value.toString();
        C2277931DzA c2277931DzA3 = formatLiveEngineServiceLogic.LJIJ().c;
        if (c2277931DzA3 != null && (interfaceC1702306eoZl1 = c2277931DzA3.zl1()) != null && (value2 = interfaceC1702306eoZl1.getValue()) != null) {
            str = value2;
        }
        formatLiveEngineServiceLogic.h = new PingFormatLiveTask(context, rtcInfo, str, string, formatLiveEngineServiceLogic.g);
        C2237791CbW c2237791CbW = formatLiveEngineServiceLogic.f;
        PingFormatLiveTask pingFormatLiveTask = formatLiveEngineServiceLogic.h;
        Intrinsics.checkNotNull(pingFormatLiveTask);
        AbstractC2237801CbX[] abstractC2237801CbXArr = {new EnterFormatLiveTask(formatLiveEngineServiceLogic.LJIIZILJ(), formatLiveEngineServiceLogic.LJIJ(), formatLiveEngineServiceLogic.LJIJI(), (Context) formatLiveEngineServiceLogic.getInjectionAware().get(Context.class, null)), new AbstractC2237801CbX(formatLiveEngineServiceLogic.LJIIZILJ(), formatLiveEngineServiceLogic.LJIJ(), formatLiveEngineServiceLogic.LJIJI()) { // from class: X.1Dz9
            public final InterfaceC2277881Dz5 LIZIZ;
            public final FormatLiveServiceLogic LIZJ;
            public final FormatLiveLogServiceLogic LIZLLL;

            /* JADX WARN: Removed duplicated region for block: B:97:0x0157  */
            @Override // X.AbstractC2237801CbX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r23) {
                /*
                    Method dump skipped, instructions count: 1006
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2277921Dz9.LIZ(java.util.Map):void");
            }

            {
                Intrinsics.checkNotNullParameter(formatLifecycleDispatcher, "formatLifecycleDispatcher");
                Intrinsics.checkNotNullParameter(formatLiveServiceLogic, "formatLiveServiceLogic");
                this.LIZIZ = formatLifecycleDispatcher;
                this.LIZJ = formatLiveServiceLogic;
                this.LIZLLL = formatLiveLogServiceLogic;
            }
        }, pingFormatLiveTask, new C2277871Dz4(formatLiveEngineServiceLogic.LJIIZILJ(), formatLiveEngineServiceLogic.LJIJ(), (FormatLiveRtcServiceLogic) formatLiveEngineServiceLogic.d.getValue(formatLiveEngineServiceLogic, FormatLiveEngineServiceLogic.j[1]), formatLiveEngineServiceLogic.LJIJI()), new C2277891Dz6(formatLiveEngineServiceLogic.LJIIZILJ(), formatLiveEngineServiceLogic.LJIJ(), formatLiveEngineServiceLogic, formatLiveEngineServiceLogic.LJIJI(), (Context) formatLiveEngineServiceLogic.getInjectionAware().get(Context.class, null)), new GetFormatLiveRoomDataTask(formatLiveEngineServiceLogic.LJIIZILJ(), formatLiveEngineServiceLogic.LJIJ(), formatLiveEngineServiceLogic.LJIJI(), (Context) formatLiveEngineServiceLogic.getInjectionAware().get(Context.class, null))};
        c2237791CbW.getClass();
        int i = 0;
        do {
            AbstractC2237801CbX abstractC2237801CbX = abstractC2237801CbXArr[i];
            c2237791CbW.LIZ.put(abstractC2237801CbX.getClass(), abstractC2237801CbX);
            abstractC2237801CbX.LIZ = c2237791CbW;
            i++;
        } while (i < 6);
        ((FormatLiveEngineServiceLogic) this.f.getValue(this, g[0])).f.LIZ(EnterFormatLiveTask.class, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveServiceLogic(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Bundle bundle = (Bundle) getInjectionAware().LIZ(Bundle.class, "fragmentArguments");
        this.d = bundle == null ? new Bundle() : bundle;
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "isFragmentReCreated");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.e = zBooleanValue;
        this.f = getInjectionAware().LJIIIZ(this, FormatLiveEngineServiceLogic.class, null);
    }

    public final void LJIIZILJ(C2277931DzA c2277931DzA) {
        String string;
        Bundle bundle;
        String string2;
        Bundle bundle2;
        int i;
        long jLongValue;
        boolean z;
        boolean z2;
        boolean z3;
        HashMap map;
        JSONObject jsonObject;
        Long longOrNull;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (c2277931DzA != null) {
            C951570alE c951570alE = c2277931DzA.e;
            KProperty<?>[] kPropertyArr = C2277931DzA.L1;
            InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) c951570alE.LIZ(c2277931DzA, kPropertyArr[3]);
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            interfaceC1702506eq.LIZLLL(string3);
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            IUser currentUser = null;
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUser = interfaceC1485280oe3User.getCurrentUser();
            }
            if ((currentUser instanceof User) && currentUser != null) {
                c2277931DzA.Ml1().LIZLLL(currentUser);
            }
            InterfaceC1702306eo<String> interfaceC1702306eoZl1 = c2277931DzA.zl1();
            Bundle bundle3 = this.d;
            String str = "";
            if (bundle3 == null || (string = bundle3.getString("format_live_play_id")) == null) {
                string = "";
            }
            interfaceC1702306eoZl1.LIZLLL(string);
            Bundle bundle4 = this.d;
            if (bundle4 == null || (bundle = bundle4.getBundle("format_live_mob_param")) == null) {
                bundle = new Bundle();
            }
            InterfaceC1702306eo<String> interfaceC1702306eoMl1 = c2277931DzA.ml1();
            String string4 = bundle.getString("enter_from");
            if (string4 == null) {
                string4 = "";
            }
            interfaceC1702306eoMl1.LIZLLL(string4);
            InterfaceC1702306eo<String> interfaceC1702306eoNl1 = c2277931DzA.nl1();
            String string5 = bundle.getString("enter_method");
            if (string5 == null) {
                string5 = "";
            }
            interfaceC1702306eoNl1.LIZLLL(string5);
            InterfaceC1702306eo<String> interfaceC1702306eoUl1 = c2277931DzA.ul1();
            String string6 = bundle.getString("item_id");
            if (string6 == null) {
                string6 = "";
            }
            interfaceC1702306eoUl1.LIZLLL(string6);
            InterfaceC1162204Zt<String> interfaceC1162204ZtVl1 = c2277931DzA.vl1();
            Bundle bundle5 = this.d;
            if (bundle5 == null || (string2 = bundle5.getString("format_live_nick_name")) == null) {
                string2 = "";
            }
            interfaceC1162204ZtVl1.setValue(string2);
            Bundle bundle6 = this.d;
            if (bundle6 == null || (bundle2 = bundle6.getBundle("format_live_extra_param")) == null) {
                bundle2 = new Bundle();
            }
            c2277931DzA.Gl1().LIZLLL(Integer.valueOf(bundle2.getInt("format_live_room_type")));
            InterfaceC1702306eo<Integer> interfaceC1702306eoBl1 = c2277931DzA.Bl1();
            Bundle bundle7 = this.d;
            if (bundle7 != null) {
                i = bundle7.getInt("format_live_preview_type");
            } else {
                i = 0;
            }
            interfaceC1702306eoBl1.LIZLLL(Integer.valueOf(i));
            InterfaceC1162204Zt<String> interfaceC1162204ZtFl1 = c2277931DzA.Fl1();
            String string7 = bundle2.getString("format_live_room_id");
            if (string7 == null) {
                string7 = "";
            }
            interfaceC1162204ZtFl1.setValue(string7);
            InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzA.i.LIZ(c2277931DzA, kPropertyArr[7]);
            String string8 = bundle2.getString("format_live_rtc_room_id");
            if (string8 == null) {
                string8 = "";
            }
            interfaceC1162304Zu.setValue(string8);
            c2277931DzA.ll1().LIZLLL(bundle2);
            InterfaceC1702306eo<String> interfaceC1702306eoJl1 = c2277931DzA.jl1();
            String string9 = bundle2.getString("request_id");
            if (string9 == null) {
                string9 = "";
            }
            interfaceC1702306eoJl1.LIZLLL(string9);
            C2277911Dz8 value = c2277931DzA.Ll1().getValue();
            String string10 = bundle2.getString("source");
            if (string10 == null) {
                string10 = "";
            }
            value.getClass();
            value.LIZ = string10;
            InterfaceC1702506eq interfaceC1702506eq2 = (InterfaceC1702506eq) c2277931DzA.k.LIZ(c2277931DzA, kPropertyArr[9]);
            String string11 = bundle2.getString("avatar_info");
            if (string11 == null) {
                string11 = "";
            }
            interfaceC1702506eq2.LIZLLL(string11);
            InterfaceC1702506eq interfaceC1702506eq3 = (InterfaceC1702506eq) c2277931DzA.l.LIZ(c2277931DzA, kPropertyArr[10]);
            String string12 = bundle2.getString("avatar_recmd_extra");
            if (string12 == null) {
                string12 = "";
            }
            interfaceC1702506eq3.LIZLLL(string12);
            String string13 = bundle2.getString("enter_trigger_time");
            if (string13 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string13)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            c2277931DzA.Ll1().getValue().LIZLLL = jLongValue;
            C2277911Dz8 value2 = c2277931DzA.Ll1().getValue();
            bundle2.getString("is_login_before_enter");
            value2.getClass();
            C2277911Dz8 value3 = c2277931DzA.Ll1().getValue();
            bundle2.getString("feed_live_init_when_bind");
            value3.getClass();
            InterfaceC1162204Zt<String> interfaceC1162204ZtYl1 = c2277931DzA.yl1();
            String string14 = bundle2.getString("opening_full_content");
            if (string14 == null) {
                string14 = "";
            }
            interfaceC1162204ZtYl1.setValue(string14);
            InterfaceC1702506eq interfaceC1702506eq4 = (InterfaceC1702506eq) c2277931DzA.E.LIZ(c2277931DzA, kPropertyArr[29]);
            String string15 = bundle2.getString("current_follow_status");
            if (string15 == null) {
                string15 = "";
            }
            interfaceC1702506eq4.LIZLLL(string15);
            InterfaceC1162304Zu interfaceC1162304Zu2 = (InterfaceC1162304Zu) c2277931DzA.D.LIZ(c2277931DzA, kPropertyArr[28]);
            String string16 = bundle2.getString("outer_desc");
            if (string16 == null) {
                string16 = "";
            }
            interfaceC1162304Zu2.setValue(string16);
            c2277931DzA.hl1().LIZLLL(Long.valueOf(System.currentTimeMillis()));
            ((InterfaceC1162304Zu) c2277931DzA.v1.LIZ(c2277931DzA, kPropertyArr[59])).setValue(Boolean.valueOf(this.e));
            c2277931DzA.El1().setValue(new HashMap());
            c2277931DzA.Kl1().setValue(Integer.valueOf(bundle2.getInt("task_type")));
            c2277931DzA.Al1().setValue(Integer.valueOf(bundle2.getInt("play_type")));
            String string17 = bundle2.getString("cache_key");
            if (string17 == null) {
                string17 = "";
            }
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(string17)) {
                c2277931DzA.el1().setValue(string17);
                InterfaceC1702306eo<Boolean> interfaceC1702306eoPl1 = c2277931DzA.Pl1();
                Boolean bool = Boolean.TRUE;
                interfaceC1702306eoPl1.LIZLLL(bool);
                Integer value4 = c2277931DzA.Gl1().getValue();
                int value5 = FormatLiveRoomType.SHARED.getValue();
                if ((value4 != null && value4.intValue() == value5) || c2277931DzA.Al1().getValue().intValue() == FormatLiveRoom.PlayType.V3.getType()) {
                    c2277931DzA.rl1().LIZLLL(bool);
                }
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1 = c2277931DzA.Hl1();
            int iIntValue = c2277931DzA.Kl1().getValue().intValue();
            if (c2277931DzA.Al1().getValue().intValue() == FormatLivePlayType.V4.getType() && (iIntValue == FormatLivePlayInfo.TaskType.ScriptInteract.getType() || iIntValue == FormatLivePlayInfo.TaskType.TopicInteract.getType())) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1162204ZtHl1.setValue(Boolean.valueOf(!z));
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1 = c2277931DzA.Jl1();
            if (c2277931DzA.Al1().getValue().intValue() == FormatLiveRoom.PlayType.V1.getType()) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC1162204ZtJl1.setValue(Boolean.valueOf(z2));
            InterfaceC1162204Zt<String> interfaceC1162204ZtCl1 = c2277931DzA.cl1();
            String string18 = bundle2.getString("format_live_avatar_url");
            if (string18 == null) {
                string18 = "";
            }
            interfaceC1162204ZtCl1.setValue(string18);
            try {
                String string19 = bundle2.getString("log_extra");
                if (string19 == null) {
                    string19 = "";
                }
                if (string19.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    String strDecode = URLDecoder.decode(string19, "UTF-8");
                    if (strDecode != null && (jsonObject = JsonUtilsKt.toJsonObject(strDecode)) != null) {
                        map = C626802Pv.LIZIZ(jsonObject);
                    } else {
                        map = new HashMap();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(map);
                    ((InterfaceC1162704Zy) c2277931DzA.A.LIZ(c2277931DzA, kPropertyArr[25])).setValue(linkedHashMap);
                }
                String string20 = bundle2.getString("business_extra");
                if (string20 == null) {
                    string20 = "";
                }
                if (string20.length() > 0) {
                    String strDecode2 = URLDecoder.decode(string20, "UTF-8");
                    if (strDecode2 != null) {
                        str = strDecode2;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("chat_extra");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    HashMap mapLIZIZ = C626802Pv.LIZIZ(JsonUtilsKt.toJsonObject(strOptString));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(mapLIZIZ);
                    ((InterfaceC1162704Zy) c2277931DzA.y.LIZ(c2277931DzA, kPropertyArr[23])).setValue(linkedHashMap2);
                    String strOptString2 = jSONObject.optString("enter_extra");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    HashMap mapLIZIZ2 = C626802Pv.LIZIZ(JsonUtilsKt.toJsonObject(strOptString2));
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.putAll(mapLIZIZ2);
                    ((InterfaceC1162704Zy) c2277931DzA.z.LIZ(c2277931DzA, kPropertyArr[24])).setValue(linkedHashMap3);
                    InterfaceC1162204Zt interfaceC1162204Zt = (InterfaceC1162204Zt) c2277931DzA.C1.LIZ(c2277931DzA, kPropertyArr[62]);
                    String strOptString3 = jSONObject.optString("cover_image_url");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    interfaceC1162204Zt.setValue(strOptString3);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.servicelogic.FormatLiveServiceLogic", "inp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
