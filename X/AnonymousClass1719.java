package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.link.model.IAnchorBattleSettings;
import com.bytedance.android.livesdk.link.model.IAnchorLinkSettings;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleDataConfigResponse;
import com.bytedance.android.livesdk.link.model.IBattleFinishResponse;
import com.bytedance.android.livesdk.link.model.IBattleInviteResult;
import com.bytedance.android.livesdk.link.model.IBattleRecordsResponse;
import com.bytedance.android.livesdk.link.model.IBattleStateTransitionResponse;
import com.bytedance.android.livesdk.link.model.IBattleUserSettingsListResponse;
import com.bytedance.android.livesdk.link.model.IChangeMultiPkModeTabResponse;
import com.bytedance.android.livesdk.link.model.IChangeMultiPkTeamResponse;
import com.bytedance.android.livesdk.link.model.ICutShortCount;
import com.bytedance.android.livesdk.link.model.IInterComData;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
import com.bytedance.android.livesdk.link.model.ILinkRecordsResponse;
import com.bytedance.android.livesdk.link.model.IListRivalsSearchData;
import com.bytedance.android.livesdk.link.model.IPkFeedbackIssues;
import com.bytedance.android.livesdk.link.model.IPropInfoNotifyResponse;
import com.bytedance.android.livesdk.link.model.IRecommendAreaActionResponse;
import com.bytedance.android.livesdk.link.model.IReserveRecordResponse;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData;
import com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1719, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1719 implements InterfaceC20981816wv {
    public final InterfaceC1487320ohL LIZIZ;

    @Override // X.InterfaceC20981816wv
    public final Observable LJJ() {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        new C1635670sYc(c1643180skj.LIZIZ).LIZ("activity_name", "");
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/cancel_match/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<ICutShortCount, Extra>> LJJJI() {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        new C1635670sYc(c1643180skj.LIZIZ);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/battle/cut_short_count/", TypesJVMKt.getJavaType(Reflection.typeOf(ICutShortCount.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final String LJJJJLI() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        jSONObject.put("live_sdk_pk_ab_crop_opt", AnonymousClass1701.LJJIIZI.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[29]));
        if (C170A.LIZ(this.LIZIZ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("linkmic_panel_opt", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJ() {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        c1643180skj.LIZ(C21045617Hf.a);
        Long l = 14L;
        new C1635670sYc(c1643180skj.LIZIZ).LIZ("ban_type", l.toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/review/get_latest_ban_record/", TypesJVMKt.getJavaType(Reflection.typeOf(ILatestBanRecord.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public AnonymousClass1719(InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZIZ = interfaceC1487320ohL;
    }

    public static String LJJJJZ(List list) throws JSONException {
        Long longOrNull;
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C779550UbG c779550UbG = (C779550UbG) it.next();
                JSONObject jSONObject = new JSONObject();
                String str = c779550UbG.LIZ;
                if (str != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                } else {
                    longOrNull = null;
                }
                jSONObject.put("UserID", longOrNull);
                jSONObject.put("RoomID", c779550UbG.LIZIZ);
                jSONArray.put(jSONObject);
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<Object, Extra>> feedback(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        LJJJJL(map, new C1635670sYc(c1643180skj.LIZIZ));
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/feedback/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIJI(String editWord) {
        Intrinsics.checkNotNullParameter(editWord, "editWord");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("pd", "live_pk");
        Long l = 30010L;
        c1635670sYc.LIZ("business_id", l.toString());
        c1635670sYc.LIZ("query", editWord);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "https://i.snssdk.com/api/suggest_words/", TypesJVMKt.getJavaType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(C0CYV.class)))), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<IBattleDataConfigResponse, Extra>> LJJIJ(int i) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        new C1635670sYc(c1643180skj.LIZIZ).LIZ("data_type", Integer.valueOf(i).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/battle/get_battle_self_data_config/", TypesJVMKt.getJavaType(Reflection.typeOf(IBattleDataConfigResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public static void LJJJJLL(Map map, C1643180skj c1643180skj) {
        LJJJJL(map, new C1635670sYc(c1643180skj.LIZIZ));
    }

    public static void LJJJJL(Map map, C1635670sYc c1635670sYc) {
        String string;
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                c1635670sYc.LIZ((String) entry.getKey(), String.valueOf(((Boolean) value).booleanValue()));
            } else if (value instanceof Number) {
                c1635670sYc.LIZ((String) entry.getKey(), value.toString());
            } else {
                String str = (String) entry.getKey();
                if (value == null || (string = value.toString()) == null) {
                    string = "";
                }
                c1635670sYc.LIZ(str, string);
            }
        }
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIILL(long j, String str) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        if (str == null) {
            str = "";
        }
        c1635670sYc.LIZ(MiPushMessage.KEY_CONTENT, str);
        c1635670sYc.LIZ("to_user_ids", "null");
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/send_signal/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJI(int i, String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("activity_id", activityId);
        c1635670sYc.LIZ("action_type", Integer.valueOf(i).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/battle/recommend_area_action/", TypesJVMKt.getJavaType(Reflection.typeOf(IRecommendAreaActionResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIJIL(int i, String openGameAppId) {
        Intrinsics.checkNotNullParameter(openGameAppId, "openGameAppId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("activity_name", "");
        if (openGameAppId.length() > 0) {
            c1635670sYc.LIZ("open_game_app_id", openGameAppId);
        }
        c1635670sYc.LIZ("match_type", Integer.valueOf(i).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/cancel_match/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJJIL(int i, String str) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        if (str == null) {
            str = "";
        }
        c1635670sYc.LIZ("offset", str);
        Integer num = 20;
        c1635670sYc.LIZ("count", num.toString());
        c1635670sYc.LIZ("filter_type", Integer.valueOf(i).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/records/", TypesJVMKt.getJavaType(Reflection.typeOf(ILinkRecordsResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<Object, Extra>> LJJJJJL(long j, long j2) {
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("battle_id", Long.valueOf(j2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(c17hy.LIZIZ(), "/webcast/linkmic/battle/end_punish/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<IAnchorLinkSettings, Extra>> getAnchorLinkSetting(long j, String str) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        new C1635670sYc(c1643180skj.LIZIZ).LIZ("room_id", Long.valueOf(j).toString());
        if (str == null) {
            str = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sec_user_id", str));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/get_settings/", TypesJVMKt.getJavaType(Reflection.typeOf(IAnchorLinkSettings.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<IInterComData, Extra>> intercomClose(long j, long j2) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/interaction/intercom/close/", TypesJVMKt.getJavaType(Reflection.typeOf(IInterComData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<IInterComData, Extra>> intercomInvite(long j, long j2) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/interaction/intercom/invite/", TypesJVMKt.getJavaType(Reflection.typeOf(IInterComData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<IChangeMultiPkTeamResponse, Extra>> LIZLLL(long j, long j2, String str) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        if (str2 == null) {
            str2 = "";
        }
        c1635670sYc.LIZ("battle_config_setting", str2);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/change_multi_pk_team/", TypesJVMKt.getJavaType(Reflection.typeOf(IChangeMultiPkTeamResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIL(int i, long j, String offsetId) {
        Intrinsics.checkNotNullParameter(offsetId, "offsetId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("tab_type", Integer.valueOf(i).toString());
        Integer num = 10;
        c1635670sYc.LIZ("limit", num.toString());
        c1635670sYc.LIZ("offset_id", offsetId);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/battle/reserve_record/", TypesJVMKt.getJavaType(Reflection.typeOf(IReserveRecordResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIFFI(int i, int i2, String str) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("offset", Integer.valueOf(i).toString());
        Integer num = 20;
        c1635670sYc.LIZ("count", num.toString());
        if (str == null) {
            str = "";
        }
        c1635670sYc.LIZ("activity_name", str);
        c1635670sYc.LIZ("from_type", Integer.valueOf(i2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/battle/record/", TypesJVMKt.getJavaType(Reflection.typeOf(IBattleRecordsResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIIJ(int i, int i2, List list) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("activity_name", "");
        c1635670sYc.LIZ("cancel_multi_match", String.valueOf(true));
        c1635670sYc.LIZ("participants_str", LJJJJZ(list));
        c1635670sYc.LIZ("match_type", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("cancel_scene", Integer.valueOf(i2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/cancel_match/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJJJI(long j, long j2, int i) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        Integer num = 7;
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, num.toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        Long l = 0L;
        c1635670sYc.LIZ("to_room_id", l.toString());
        c1635670sYc.LIZ("silence_action", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("is_to_all", String.valueOf(true));
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_user_id", ""));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/silence/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LIZ(int i, long j, long j2, String str) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        if (str2 == null) {
            str2 = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_user_id", str2));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/silence/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LIZIZ(long j, long j2, int i, long j3) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        Integer num = 1;
        c1635670sYc.LIZ("transition_type", num.toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("battle_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j3).toString());
        c1635670sYc.LIZ("stage", Integer.valueOf(i).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/state_transition/", TypesJVMKt.getJavaType(Reflection.typeOf(IBattleStateTransitionResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJI(int i, long j, long j2, String appID) {
        Intrinsics.checkNotNullParameter(appID, "appID");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("biz_type", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("game_app_id", appID);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/biz/end/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<IPropInfoNotifyResponse, Extra>> LJIIIZ(int i, long j, long j2, String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("notify_type", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("battle_id", Long.valueOf(j2).toString());
        LJJJJLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("anchor_id", anchorId)), c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/prop_info_notify/", TypesJVMKt.getJavaType(Reflection.typeOf(IPropInfoNotifyResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIILLIIL(long j, long j2, String str, String str2) {
        String str3 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, str3);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        if (str2 != null) {
            str4 = str2;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("anchor_id", str4));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/feedback_issues/", TypesJVMKt.getJavaType(Reflection.typeOf(IPkFeedbackIssues.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIJJLI(int i, long j, long j2, String appID) {
        Intrinsics.checkNotNullParameter(appID, "appID");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("biz_type", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("game_app_id", appID);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/biz/start/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJII(int i, long j, long j2, boolean z) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("reply_status", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("always_reject", String.valueOf(z));
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/interaction/intercom/reply/", TypesJVMKt.getJavaType(Reflection.typeOf(IInterComData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<Object, Extra>> LJJIIJZLJL(long j, long j2, String inviterUid, String clientAttachedInfo) {
        Intrinsics.checkNotNullParameter(inviterUid, "inviterUid");
        Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("reply_status", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("invite_user_id", inviterUid);
        c1635670sYc.LIZ("client_attached_info", clientAttachedInfo);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/battle/match_reply/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIIZ(int i, long j, long j2, String str) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("multi_pk_mode_tab", Integer.valueOf(i).toString());
        if (str2 == null) {
            str2 = "";
        }
        c1635670sYc.LIZ("battle_config_setting", str2);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/change_multi_pk_mode_tab/", TypesJVMKt.getJavaType(Reflection.typeOf(IChangeMultiPkModeTabResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIIZI(long j, long j2, boolean z, boolean z2) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("show_interaction_score_close", String.valueOf(z));
        c1635670sYc.LIZ("clear_score", String.valueOf(z2));
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        Long l = 0L;
        c1635670sYc.LIZ("battle_id", l.toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/interaction_update_setting/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIJLIJ(int i, String str, long j, Map map) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("battle_effective_field", Integer.valueOf(i).toString());
        LJJJJL(map, c1635670sYc);
        if (str == null) {
            str = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sec_user_id", str));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/update_settings/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIL(int i, long j, String str, String str2) {
        String str3 = str;
        String str4 = str2;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i).toString());
        Pair[] pairArr = new Pair[2];
        if (str4 == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("user_id", str4);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("sec_user_id", str3);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/get_settings/", TypesJVMKt.getJavaType(Reflection.typeOf(IAnchorBattleSettings.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIZ(int i, String str, long j, Map map) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("effective_field", Integer.valueOf(i).toString());
        LJJJJL(map, c1635670sYc);
        if (str == null) {
            str = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sec_user_id", str));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/update_settings/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIIIIZZ(int i, long j, int i2, long j2, String str) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("update_anchor_layout_type", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("ui_operation_type", Integer.valueOf(i2).toString());
        if (str2 == null) {
            str2 = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_user_id", str2));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/update_anchor_layout/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIIJ(int i, long j, int i2, long j2, String openAppID) {
        Intrinsics.checkNotNullParameter(openAppID, "openAppID");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("biz_type", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("open_app_id", openAppID);
        c1635670sYc.LIZ("invite_type", Integer.valueOf(i2).toString());
        String strValueOf = String.valueOf(j2);
        if (strValueOf == null) {
            strValueOf = "";
        }
        LJJJJLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("open_to_uid", strValueOf)), c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/biz/invite/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJJJ(int i, long j, int i2, long j2, String flexActivityId) {
        Intrinsics.checkNotNullParameter(flexActivityId, "flexActivityId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("respond", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("precision_match_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("source", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("activity_id", flexActivityId);
        c1635670sYc.LIZ("not_disturb", Long.valueOf(j2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/battle/precision/match/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<Object, Extra>> updateLinkMicConfig(long j, long j2, String str, boolean z, boolean z2) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        if (str2 == null) {
            str2 = "";
        }
        c1635670sYc.LIZ("effective_fields", str2);
        c1635670sYc.LIZ("forbid_invite_by_general", String.valueOf(z));
        c1635670sYc.LIZ("forbid_apply_from_other", String.valueOf(z2));
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/update_linkmic_config/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LIZJ(long j, long j2, long j3, int i, int i2) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("to_room_id", Long.valueOf(j3).toString());
        Integer num = 1;
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, num.toString());
        c1635670sYc.LIZ("effective_fields", "0,1");
        c1635670sYc.LIZ("room_linker_silence_status", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("room_linker_is_background", Integer.valueOf(i2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/update_cross_room_info/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIIL(int i, long j, List inviteeAnchorIds, long j2, int i2) {
        Intrinsics.checkNotNullParameter(inviteeAnchorIds, "inviteeAnchorIds");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("match_type", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("invite_type", Integer.valueOf(i2).toString());
        HashMap map = new HashMap();
        map.put("invitee_anchor_ids", CollectionsKt___CollectionsKt.joinToString$default(inviteeAnchorIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        LJJJJLL(map, c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/switch_channel_cancel/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIJJ(long j, long j2, int i, boolean z, String str, long j3) {
        return LJIJ(j, j2, i, z, str, j3, null);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<IListRivalsSearchData, Extra>> searchRivals(String str, int i, int i2, String str2, String str3, int i3) {
        String str4 = str2;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        String str5 = "";
        if (str == null) {
            str = "";
        }
        c1635670sYc.LIZ("query_word", str);
        c1635670sYc.LIZ("offset", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("count", Integer.valueOf(i2).toString());
        if (str4 == null) {
            str4 = "";
        }
        c1635670sYc.LIZ("search_id", str4);
        if (str3 != null) {
            str5 = str3;
        }
        c1635670sYc.LIZ("activity_name", str5);
        c1635670sYc.LIZ("search_scene", Integer.valueOf(i3).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/rivals/search/", TypesJVMKt.getJavaType(Reflection.typeOf(IListRivalsSearchData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIILIIL(long j, long j2, int i, int i2, List inviteeAnchorIds, String clientAttachedInfo) {
        Intrinsics.checkNotNullParameter(inviteeAnchorIds, "inviteeAnchorIds");
        Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("match_type", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("invite_type", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("client_attached_info", clientAttachedInfo);
        HashMap map = new HashMap();
        map.put("invitee_anchor_ids", CollectionsKt___CollectionsKt.joinToString$default(inviteeAnchorIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        LJJJJLL(map, c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/switch_channel_invite/", TypesJVMKt.getJavaType(Reflection.typeOf(ISwitchChannelInviteData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIJIIJI(int i, long j, int i2, long j2, long j3, String str) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("to_room_id", Long.valueOf(j3).toString());
        c1635670sYc.LIZ("silence_action", Integer.valueOf(i2).toString());
        if (str2 == null) {
            str2 = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_user_id", str2));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/silence/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJJ(int i, String str, long j, long j2, String str2, String str3) {
        String str4 = str2;
        String str5 = str3;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        c1635670sYc.LIZ("cursor", str5);
        c1635670sYc.LIZ("count", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("battle_setting_type", Integer.valueOf(i).toString());
        Pair[] pairArr = new Pair[2];
        if (str4 == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("user_id", str4);
        if (str != null) {
            str6 = str;
        }
        pairArr[1] = TuplesKt.to("sec_user_id", str6);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/get_settings_list/", TypesJVMKt.getJavaType(Reflection.typeOf(IBattleUserSettingsListResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJJJJ(int i, int i2, boolean z, int i3, String str, int i4) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("entrance", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("reuse_last_recommend", String.valueOf(z));
        c1635670sYc.LIZ("tab_type", Integer.valueOf(i2).toString());
        if (str2 == null) {
            str2 = "";
        }
        c1635670sYc.LIZ("activity_name", str2);
        c1635670sYc.LIZ("new_recommend_type", Integer.valueOf(i3).toString());
        Long l = 0L;
        c1635670sYc.LIZ("flex_activity_id", l.toString());
        Integer num = 0;
        c1635670sYc.LIZ("flex_activity_plan", num.toString());
        Integer num2 = 0;
        c1635670sYc.LIZ("recommend_select_type", num2.toString());
        c1635670sYc.LIZ("load_type", Integer.valueOf(i4).toString());
        c1635670sYc.LIZ("ab_test_value_map", LJJJJLI());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/battle/rivals/recommend/", TypesJVMKt.getJavaType(Reflection.typeOf(IRivalRankRecommendResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJFF(long j, long j2, String battleAttachedInfo, int i, long j3, String reserveId, String toOpenId) {
        Intrinsics.checkNotNullParameter(battleAttachedInfo, "battleAttachedInfo");
        Intrinsics.checkNotNullParameter(reserveId, "reserveId");
        Intrinsics.checkNotNullParameter(toOpenId, "toOpenId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("settle_status", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("to_user_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("battle_attached_info", battleAttachedInfo);
        c1635670sYc.LIZ("reserve_id", reserveId);
        c1635670sYc.LIZ("to_open_id", toOpenId);
        c1635670sYc.LIZ("to_room_id", Long.valueOf(j3).toString());
        String strValueOf = String.valueOf(j2);
        if (strValueOf == null) {
            strValueOf = "";
        }
        LJJJJLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_user_id", strValueOf)), c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/battle/reserve_settle/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIJ(long j, long j2, int i, boolean z, String str, long j3, String str2) {
        String str3 = str2;
        String str4 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("link_status", Long.valueOf(j2).toString());
        Long l = 0L;
        c1635670sYc.LIZ("offset", l.toString());
        Long l2 = -1L;
        c1635670sYc.LIZ("count", l2.toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i).toString());
        c1635670sYc.LIZ("use_local_cache", String.valueOf(z));
        if (str4 == null) {
            str4 = "";
        }
        c1635670sYc.LIZ("request_source", str4);
        c1635670sYc.LIZ("room_id", Long.valueOf(j3).toString());
        if (str3 == null) {
            str3 = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("anchor_id", str3));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/list/", TypesJVMKt.getJavaType(Reflection.typeOf(IAnchorLinkUserList.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIJL(String str, int i, long j, long j2, int i2, int i3, int i4) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("battle_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("reply_status", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("invite_type", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("multi_pk_mode", Integer.valueOf(i3).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i4).toString());
        if (str == null) {
            str = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("invite_uid", str));
        if (mapMapOf != null) {
            LJJJJLL(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/reply/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJJJIZL(int i, String inviteUserId, String clientAttachedInfo, String reserveId, long j, long j2, String inviteOpenId) {
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
        Intrinsics.checkNotNullParameter(reserveId, "reserveId");
        Intrinsics.checkNotNullParameter(inviteOpenId, "inviteOpenId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("reply_status", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("invite_user_id", inviteUserId);
        c1635670sYc.LIZ("invite_room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("client_attached_info", clientAttachedInfo);
        c1635670sYc.LIZ("reserve_id", reserveId);
        c1635670sYc.LIZ("invite_open_id", inviteOpenId);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/battle/reserve_reply/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJII(long j, boolean z, int i, long j2, long j3, String str, int i2, String str2) {
        String str3 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("after_punish", String.valueOf(z));
        c1635670sYc.LIZ("invite_type", Integer.valueOf(i).toString());
        String str4 = "";
        c1635670sYc.LIZ("activity_name", "");
        c1635670sYc.LIZ("battle_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("duration_time", Long.valueOf(j3).toString());
        c1635670sYc.LIZ("multi_pk_mode", Integer.valueOf(i2).toString());
        C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
        if (str3 == null) {
            str3 = "";
        }
        c1644810snM.LIZ("battle_config_setting", str3);
        if (str2 != null) {
            str4 = str2;
        }
        c1644810snM.LIZ("client_attached_info", str4);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/invite/", TypesJVMKt.getJavaType(Reflection.typeOf(IBattleInviteResult.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<Object, Extra>> LJIIZILJ(int i, String fromAnchorId, long j, long j2, long j3, long j4, int i2, int i3) {
        Intrinsics.checkNotNullParameter(fromAnchorId, "fromAnchorId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("answer_status", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("from_room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("cur_channel_id", Long.valueOf(j3).toString());
        c1635670sYc.LIZ("to_join_channel_id", Long.valueOf(j4).toString());
        c1635670sYc.LIZ("match_type", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("invite_type", Integer.valueOf(i3).toString());
        LJJJJLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_anchor_id", fromAnchorId)), c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/switch_channel_reply/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIIJJI(int i, String str, String flexActivityId, int i2, int i3, int i4, int i5, String pos, String source) {
        Intrinsics.checkNotNullParameter(flexActivityId, "flexActivityId");
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(source, "source");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("entrance", Integer.valueOf(i).toString());
        Integer num = 0;
        c1635670sYc.LIZ("reuse_last_recommend", String.valueOf(false));
        c1635670sYc.LIZ("tab_type", num.toString());
        c1635670sYc.LIZ("activity_name", str);
        c1635670sYc.LIZ("new_recommend_type", num.toString());
        c1635670sYc.LIZ("activity_id", flexActivityId);
        c1635670sYc.LIZ("sub_tab_id", flexActivityId);
        c1635670sYc.LIZ("flex_activity_plan", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("recommend_select_type", Integer.valueOf(i3).toString());
        c1635670sYc.LIZ("load_type", Integer.valueOf(i4).toString());
        c1635670sYc.LIZ("is_recommend_init", Integer.valueOf(i5).toString());
        c1635670sYc.LIZ("selected_pk_sub_tab_key", pos);
        c1635670sYc.LIZ("request_source", source);
        c1635670sYc.LIZ("ab_test_value_map", LJJJJLI());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/battle/rivals/recommend/", TypesJVMKt.getJavaType(Reflection.typeOf(IRivalRankRecommendResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJIILJJIL(long j, long j2, int i, long j3, String str, long j4, int i2, int i3, int i4) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("battle_source", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("is_cut_short", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("mode", Long.valueOf(j2).toString());
        c1635670sYc.LIZ(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i3).toString());
        if (str2 == null) {
            str2 = "";
        }
        c1635670sYc.LIZ("token", str2);
        c1635670sYc.LIZ("room_id", Long.valueOf(j3).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i4).toString());
        c1635670sYc.LIZ("battle_id", Long.valueOf(j4).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/linkmic/battle/finish/", TypesJVMKt.getJavaType(Reflection.typeOf(IBattleFinishResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable LJJIII(long j, long j2, String str, int i, String str2, String str3, Long l, String inviteeIds, int i2, Map map) {
        String str4 = str2;
        String str5 = str;
        Intrinsics.checkNotNullParameter(inviteeIds, "inviteeIds");
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("duration", Long.valueOf(j2).toString());
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        c1635670sYc.LIZ("theme", str5);
        long jLongValue = 0;
        Long l2 = 0L;
        c1635670sYc.LIZ("mode", l2.toString());
        c1635670sYc.LIZ("invite_type", Integer.valueOf(i).toString());
        if (str4 == null) {
            str4 = "";
        }
        c1635670sYc.LIZ("token", str4);
        c1635670sYc.LIZ("invitee_ids", inviteeIds);
        c1635670sYc.LIZ("multi_pk_mode", Integer.valueOf(i2).toString());
        if (map != null) {
            LJJJJL(map, new C1635670sYc(c1643170ski.LIZIZ));
        }
        C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
        if (l != null) {
            jLongValue = l.longValue();
        }
        c1644810snM.LIZ("room_id", Long.valueOf(jLongValue).toString());
        if (str3 != null) {
            str6 = str3;
        }
        c1644810snM.LIZ("battle_config_setting", str6);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/open/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
    }

    @Override // X.InterfaceC20981816wv
    public final Observable<ExtraResponse<ILinkAutoMatchModel, C0AU1>> LJJIJIIJIL(long j, int i, int i2, int i3, boolean z, String str, int i4, List<C779550UbG> list, int i5, String str2, String activityId, String openGameAppId) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(openGameAppId, "openGameAppId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("is_first", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("match_type", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("sub_type", Integer.valueOf(i3).toString());
        c1635670sYc.LIZ("high_way", String.valueOf(z));
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        c1635670sYc.LIZ("activity_name", str3);
        c1635670sYc.LIZ("activity_id", activityId);
        c1635670sYc.LIZ("speed_up_level", Integer.valueOf(i4).toString());
        c1635670sYc.LIZ("participants_str", LJJJJZ(list));
        c1635670sYc.LIZ("match_style_type", Integer.valueOf(i5).toString());
        if (str2 != null) {
            str4 = str2;
        }
        c1635670sYc.LIZ("battle_attached_info", str4);
        c1635670sYc.LIZ("open_game_app_id", openGameAppId);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/battle/auto_match/", TypesJVMKt.getJavaType(Reflection.typeOf(ILinkAutoMatchModel.class)), C0AU1.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }
}
