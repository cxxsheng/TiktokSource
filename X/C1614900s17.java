package X;

import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0s17, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614900s17 extends AbstractC1614940s1B<ActivityTopBannerViewIntent, AbstractC1614710s0o> {
    public final JSONObject LIZJ() throws JSONException {
        Object obj;
        Object obj2;
        String str;
        String str2;
        IRoom iRoom;
        boolean zBooleanValue;
        String str3;
        Long lValueOf;
        String requestId;
        String ownerUserIdString;
        Boolean bool;
        String str4;
        String str5;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ;
        JSONObject jSONObject = new JSONObject();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String log_pb = null;
        String str6 = "";
        if (!(filter instanceof IMiddlewarePageFilter)) {
            obj = "";
            obj2 = "";
        } else {
            if (!filter.getMap().containsKey("enter_from")) {
                str4 = "";
            } else {
                str4 = filter.getMap().get("enter_from");
            }
            if (!filter.getMap().containsKey("source")) {
                str5 = "";
            } else {
                str5 = filter.getMap().get("source");
            }
            HashMap map = new HashMap();
            if (str4 != null && str5 != null && (interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, null)) != null) {
                interfaceC1613830rzOLIZJ.dataMapping(str4, str5, map);
            }
            obj = map.get("enter_from_merge");
            obj2 = map.get("enter_method");
        }
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class);
        if (!(filter2 instanceof InterfaceC275060AjV)) {
            str = "";
            str2 = "";
        } else {
            if (!filter2.getMap().containsKey("IESLiveEffectAdTrackExtraServiceKey")) {
                str2 = "";
            } else {
                str2 = filter2.getMap().get("IESLiveEffectAdTrackExtraServiceKey");
            }
            str = filter2.getMap().containsKey("ad_extra_data") ? filter2.getMap().get("ad_extra_data") : "";
        }
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        } else {
            iRoom = null;
        }
        DataCenter dataCenter2 = this.LIZIZ;
        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        JSONObject jSONObjectPut = jSONObject.put("enter_from_merge", obj).put("enter_method", obj2);
        if (zBooleanValue) {
            str3 = "live_take_detail";
        } else {
            str3 = "live_detail";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("event_page", str3);
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("room_id", String.valueOf(lValueOf));
        if (iRoom != null && (ownerUserIdString = iRoom.getOwnerUserIdString()) != null) {
            str6 = ownerUserIdString;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("anchor_id", str6);
        if (iRoom != null) {
            requestId = iRoom.getRequestId();
        } else {
            requestId = null;
        }
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("request_id", requestId);
        if (iRoom != null) {
            log_pb = iRoom.getLog_pb();
        }
        jSONObjectPut5.put("log_pb", log_pb).put("IESLiveEffectAdTrackExtraServiceKey", str2).put("ad_extra_data", str);
        return jSONObject;
    }

    @Override // X.InterfaceC1615150s1W
    public final void LIZ(ActivityTopBannerViewIntent input) throws JSONException {
        boolean zAreEqual;
        List<IBannerInRoom> bannerList;
        boolean z;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        List<IBannerInRoom> bannerList2;
        String strLIZIZ;
        boolean zBooleanValue3;
        Boolean bool;
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        if (input instanceof C1614880s15) {
            C1614880s15 c1614880s15 = (C1614880s15) input;
            IInRoomBannerMessage iInRoomBannerMessage = c1614880s15.LIZ;
            if (iInRoomBannerMessage != null && iInRoomBannerMessage.getExtra() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("message = ");
                sb.append(c1614880s15.LIZ);
                ALogger.i("tag_banner_TOP", StringBuilderCache.release(sb));
                Single.just(c1614880s15.LIZ.getExtra()).observeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(382), 13)).map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 196), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, c1614880s15, 57), 131));
                return;
            }
            return;
        }
        if (input instanceof C1615030s1K) {
            int i = C1615200s1b.LIZ[((C1615030s1K) input).LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("foreground", true);
                    jSONObject.put("type", "app");
                    jSONObject.put("args", jSONObject2);
                    LIZIZ(new C1614580s0b("H5_appStateChange", jSONObject));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("foreground", false);
            jSONObject3.put("type", "app");
            jSONObject3.put("args", jSONObject4);
            LIZIZ(new C1614580s0b("H5_appStateChange", jSONObject3));
            return;
        }
        if (input instanceof C1615020s1J) {
            C1615020s1J c1615020s1J = (C1615020s1J) input;
            if (c1615020s1J.LIZ == null) {
                return;
            }
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObject6 = new JSONObject();
            IBaseUser.Status status = c1615020s1J.LIZ.LIZ;
            if (status != null) {
                int i2 = C1615200s1b.LIZIZ[status.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            str = "3";
                        }
                    } else {
                        str = "2";
                    }
                } else {
                    str = ProfileManager.VERSION;
                }
                try {
                    jSONObject6.put("code", str);
                    jSONObject5.put("args", jSONObject6);
                    LIZIZ(new C1614580s0b("H5_loginStatus", jSONObject5));
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.act.ban.use13.ban4", "huse", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("JsEventCase->");
                    sb2.append(e);
                    ALogger.e("tag_banner_TOP", StringBuilderCache.release(sb2));
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        if (input instanceof C1615040s1L) {
            JSONObject jSONObject7 = new JSONObject();
            JSONObject jSONObject8 = new JSONObject();
            try {
                DataCenter dataCenter = this.LIZIZ;
                if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                    zBooleanValue3 = bool.booleanValue();
                } else {
                    zBooleanValue3 = false;
                }
                jSONObject8.put("status", C1623206Hb.LIZ(zBooleanValue3));
                jSONObject7.put("args", jSONObject8);
                jSONObject7.put("code", 0);
                LIZIZ(new C1614580s0b("top_right_banner_status", jSONObject7));
                return;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.act.ban.use13.ban4", "hbanstae", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("JsEventCase->");
                sb3.append(e2);
                ALogger.e("tag_banner_TOP", StringBuilderCache.release(sb3));
                return;
            }
        }
        if (!(input instanceof C1614950s1C)) {
            return;
        }
        C1614950s1C c1614950s1C = (C1614950s1C) input;
        try {
            JSONObject jSONObject9 = new JSONObject();
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null) {
                zAreEqual = Intrinsics.areEqual(interfaceC1591810rPsLJ.LLFZ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                Boolean boolLJJJJZI = C313670CBe.LJ().LJJJJZI();
                if (boolLJJJJZI != null) {
                    zBooleanValue = boolLJJJJZI.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                Boolean boolLLJJIJIIJIL = C313670CBe.LJ().LLJJIJIIJIL();
                if (boolLLJJIJIIJIL != null) {
                    zBooleanValue2 = boolLLJJIJIIJIL.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                C07OP c07op = new C07OP(zBooleanValue, zBooleanValue2);
                BannerInRoomCollection.BannerInfo bannerInfo = c1614950s1C.LIZIZ;
                if (bannerInfo != null && (bannerList2 = bannerInfo.getBannerList()) != null) {
                    for (IBannerInRoom iBannerInRoom : bannerList2) {
                        String schemaUrl = iBannerInRoom.getSchemaUrl();
                        if (schemaUrl != null && schemaUrl.length() > 0 && (strLIZIZ = c07op.LIZIZ(schemaUrl)) != null) {
                            iBannerInRoom.setSchemaUrl(strLIZIZ);
                        }
                    }
                }
            }
            BannerInRoomCollection.BannerInfo bannerInfo2 = c1614950s1C.LIZIZ;
            if (bannerInfo2 != null) {
                bannerList = bannerInfo2.getBannerList();
            } else {
                bannerList = null;
            }
            jSONObject9.put("data", JsonUtil.toJSONString(bannerList));
            jSONObject9.put("type", "init");
            jSONObject9.put("log", LIZJ());
            InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
            if (interfaceC1591810rPsLJFF != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && roomAuthStatus.enableBanner()) {
                z = true;
            } else {
                z = false;
            }
            jSONObject9.put("enable", z);
            LIZIZ(new C1614580s0b("H5_roomStatusChange", jSONObject9));
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.vie2.act.ban.use13.ban4", "hbanlirese", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("JsEventCase->");
            sb4.append(e3);
            ALogger.e("tag_banner_TOP", StringBuilderCache.release(sb4));
        }
    }
}
