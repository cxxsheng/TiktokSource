package com.bytedance.android.gamecp.business.orderdownload.order.ws.impl;

import X.C11MS;
import X.C11MV;
import X.C11NV;
import X.C11O2;
import X.C11O4;
import X.C11OK;
import X.C11OR;
import X.C11OW;
import X.C11OX;
import X.C11ZL;
import X.C192184100l;
import X.C19533811Nt;
import X.C19534011Nv;
import X.InterfaceC19531911Na;
import X.InterfaceC19533411Np;
import X.InterfaceC19543511Rm;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.orderdownload.GameDownloadSdkInitStatusEnum;
import com.bytedance.android.gamecp.business.orderdownload.api.entity.GameOrderDownloadLaunchType;
import com.bytedance.android.gamecp.business.orderdownload.order.cache.GameOrderTriggerDownloadRecordCacheImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.impl.GameOrderDownloadRealTriggerImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.impl.GameOrderDownloadWaitDownloadSDKInit;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameOrderDownloadTriggerFrom;
import com.bytedance.android.gamecp.business.orderdownload.order.net.GameOrderDownloadNetworkManager;
import com.bytedance.android.gamecp.business.orderdownload.order.ws.GameOrderDownloadByWebSocketManager;
import com.bytedance.android.gamecp.business.orderdownload.order.ws.impl.GameOrderDownloadByWebSocketImpl;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameOrderDownloadByWebSocketImpl implements InterfaceC19531911Na<JSONObject> {
    public final HashMap<String, Integer> LIZ = new HashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(144));

    public static void LIZIZ(C19534011Nv c19534011Nv) {
        ((InterfaceC19533411Np) GameOrderDownloadByWebSocketManager.LIZIZ.getValue()).LIZJ(c19534011Nv);
    }

    public static void LIZJ(C19534011Nv c19534011Nv) {
        if (c19534011Nv == null || c19534011Nv.LIZLLL == null) {
            C11O2.LIZJ(1001, c19534011Nv);
            C11MV.LIZ("gameWsPayloadEntity is null");
        }
    }

    public static boolean LIZLLL(C19534011Nv c19534011Nv) throws JSONException {
        C11O4 c11o4 = c19534011Nv.LIZLLL;
        if (c11o4 == null) {
            C11O2.LIZJ(1001, c19534011Nv);
            C11MV.LIZ("gameWsPayloadEntity is null");
            return false;
        }
        String str = c11o4.LIZ;
        if (str != null && str.length() != 0) {
            String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
            if (Intrinsics.areEqual(curUserId, "0")) {
                C11O2.LIZJ(1003, c19534011Nv);
                C11MV.LIZ("curUserIdGetter is null");
                return false;
            }
            if (Intrinsics.areEqual(curUserId, c11o4.LIZJ)) {
                return true;
            }
            C11O2.LIZJ(1004, c19534011Nv);
            C11MV.LIZ("different user id");
            return false;
        }
        C11O2.LIZJ(1002, c19534011Nv);
        C11MV.LIZ("gameWsPayloadEntity.gameId is null");
        return false;
    }

    @Override // X.InterfaceC19531911Na
    public final void LIZ(final GameOrderDownloadLaunchType launchType, JSONObject jSONObject) throws JSONException {
        final JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        if (C192184100l.LIZ.getValue().intValue() == 1) {
            GameOrderDownloadWaitDownloadSDKInit.LIZ(new C11OK() { // from class: X.11O8
                @Override // X.C11OK
                public final void LIZ(boolean z) throws JSONException {
                    if (z) {
                        this.LIZ.LJII(launchType, jSONObject2, GameDownloadSdkInitStatusEnum.INIT_FINISH);
                    } else {
                        this.LIZ.LJII(launchType, jSONObject2, GameDownloadSdkInitStatusEnum.WAIT_INIT);
                    }
                    GameOrderDownloadWaitDownloadSDKInit.LIZIZ(this);
                }
            });
        } else {
            LJII(launchType, jSONObject2, GameDownloadSdkInitStatusEnum.DEFAULT);
        }
    }

    public static JSONArray LJFF(String str, C19534011Nv c19534011Nv) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C11O2.LIZIZ(1001, c19534011Nv);
            C11MV.LIZ("getResponseJsonArray response is null");
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("code") == 0 && !jSONObject.isNull("data")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray == null) {
                C11O2.LIZIZ(1003, c19534011Nv);
                C11MV.LIZ("getResponseJsonArray jsonArray is null");
                return null;
            }
            return jSONArrayOptJSONArray;
        }
        C11O2.LIZIZ(1002, c19534011Nv);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getResponseJsonArray response error code = ");
        sb.append(jSONObject.optInt("code"));
        C11MV.LIZ(StringBuilderCache.release(sb));
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.11O1] */
    public final void LJ(final C19534011Nv c19534011Nv, long j) {
        Object first;
        C11MV.LIZ("fetchGameInfo");
        C11O4 c11o4 = c19534011Nv.LIZLLL;
        if (c11o4 != null) {
            String str = c11o4.LIZ;
            Object obj = "";
            if (str == null) {
                str = "";
            }
            HashMap map = new HashMap();
            String str2 = c11o4.LJIIIZ;
            if (str2 != null && str2.length() != 0) {
                map.put("order_ids", str2);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("game_id", str);
            jSONObject.putOpt("reserve_type", Integer.valueOf(c11o4.LJIIJ));
            jSONObject.putOpt("reserve_version_num", c11o4.LJIIJJI);
            if (!TextUtils.isEmpty(c11o4.LIZ())) {
                jSONObject.putOpt("game_version_code", Integer.valueOf(C11ZL.LJIJJLI(C11NV.LIZ(), c11o4.LIZ())));
                Lazy lazy = GameApkMd5Manager.LIZ;
                Pair pairLJ = GameApkMd5Manager.LJ(str, c11o4.LIZ(), "GameOrderDownloadByWebSocketImpl.fetchGameInfo");
                if (pairLJ != null && (first = pairLJ.getFirst()) != null) {
                    obj = first;
                }
                jSONObject.putOpt("local_apk_md5", obj);
            }
            map.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("status", "query_start");
            C11O2.LIZ(jSONObject2, c19534011Nv);
            C11OW.LJFF("order_download_by_ws_query_game_info", jSONObject2, null);
            C11O4 c11o42 = c19534011Nv.LIZLLL;
            if (c11o42 != null && C19533811Nt.LJI() && c11o42.LJIIJ == 1) {
                Object value = this.LIZIZ.getValue();
                String str3 = c11o42.LIZ;
                value.getClass();
                if (!((GameOrderTriggerDownloadRecordCacheImpl) GameOrderDownloadRealTriggerImpl.LIZIZ.getValue()).LIZ(str3)) {
                    C11O2.LIZIZ(1008, c19534011Nv);
                    C11MV.LIZ("gameWsPayloadEntity no need request，has download task");
                    return;
                }
            }
            GameOrderDownloadNetworkManager.LIZ(map, new InterfaceC19543511Rm<String, Throwable>() { // from class: X.11O1
                @Override // X.InterfaceC19543511Rm
                public final void LIZ(Throwable th) throws JSONException {
                    C11O4 c11o43;
                    int iIntValue;
                    GameOrderDownloadByWebSocketImpl gameOrderDownloadByWebSocketImpl = this.LIZ;
                    C19534011Nv c19534011Nv2 = c19534011Nv;
                    gameOrderDownloadByWebSocketImpl.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleOnError t=");
                    sb.append(th);
                    C11MV.LIZIZ(StringBuilderCache.release(sb));
                    if (c19534011Nv2 != null && (c11o43 = c19534011Nv2.LIZLLL) != null) {
                        try {
                            C11O2.LIZIZ(1006, c19534011Nv2);
                            String str4 = c11o43.LIZ;
                            Intrinsics.checkNotNull(str4);
                            Integer num = gameOrderDownloadByWebSocketImpl.LIZ.get(str4);
                            if (num != null) {
                                iIntValue = num.intValue();
                                if (iIntValue > 2) {
                                    C11MV.LIZ("max retry limit");
                                    C11O2.LIZIZ(1007, c19534011Nv2);
                                    GameOrderDownloadByWebSocketImpl.LIZIZ(c19534011Nv2);
                                    return;
                                }
                            } else {
                                iIntValue = 0;
                            }
                            int i = iIntValue + 1;
                            gameOrderDownloadByWebSocketImpl.LIZ.put(str4, Integer.valueOf(i));
                            gameOrderDownloadByWebSocketImpl.LJ(c19534011Nv2, i * 1000);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ws.im.GameOrderDownloadByWebSocketImpl", "hoer", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("e = ");
                            sb2.append(e);
                            C11MV.LIZIZ(StringBuilderCache.release(sb2));
                            C11O2.LIZIZ(1000, c19534011Nv2);
                            GameOrderDownloadByWebSocketImpl.LIZIZ(c19534011Nv2);
                        }
                    }
                    GameOrderDownloadByWebSocketImpl.LIZJ(c19534011Nv2);
                }

                @Override // X.InterfaceC19543511Rm
                public final void onResponse(String str4) throws JSONException {
                    C11O4 c11o43;
                    JSONObject jSONObject3;
                    String str5 = str4;
                    GameOrderDownloadByWebSocketImpl gameOrderDownloadByWebSocketImpl = this.LIZ;
                    C19534011Nv c19534011Nv2 = c19534011Nv;
                    gameOrderDownloadByWebSocketImpl.getClass();
                    C11MV.LIZ("handleResponse response = " + str5);
                    if (c19534011Nv2 != null && (c11o43 = c19534011Nv2.LIZLLL) != null) {
                        try {
                            TypeIntrinsics.asMutableMap(gameOrderDownloadByWebSocketImpl.LIZ).remove(c11o43.LIZ);
                            JSONArray jSONArrayLJFF = GameOrderDownloadByWebSocketImpl.LJFF(str5, c19534011Nv2);
                            if (jSONArrayLJFF == null) {
                                GameOrderDownloadByWebSocketImpl.LIZIZ(c19534011Nv2);
                                C11MV.LIZ("handleResponse jsonArray is null");
                                return;
                            }
                            int length = jSONArrayLJFF.length();
                            for (int i = 0; i < length; i++) {
                                C11OX c11oxLIZIZ = C11OX.LIZIZ(null, jSONArrayLJFF.optJSONObject(i));
                                if (c11oxLIZIZ == null) {
                                    C11O2.LIZIZ(1004, c19534011Nv2);
                                    GameOrderDownloadByWebSocketImpl.LIZIZ(c19534011Nv2);
                                    C11MV.LIZ("GOrderDownloadItem.fromJson item is null");
                                } else {
                                    C11UI c11ui = c11oxLIZIZ.LJFF;
                                    if (c11ui != null && (jSONObject3 = c11ui.LJIIIZ) != null) {
                                        jSONObject3.put("reserve_type", c11o43.LJIIJ);
                                        jSONObject3.put("reserve_version_num", c11o43.LJIIJJI);
                                    }
                                    C11MV.LIZ("orderStatus=" + c11oxLIZIZ.LIZJ);
                                    if (c11oxLIZIZ.LIZJ == 1) {
                                        gameOrderDownloadByWebSocketImpl.LJI(c11oxLIZIZ, c19534011Nv2);
                                    } else {
                                        C11O2.LIZIZ(1005, c19534011Nv2);
                                        int i2 = c11oxLIZIZ.LIZJ;
                                        if (i2 == -2 || i2 == -1 || i2 == 0) {
                                            GameOrderDownloadByWebSocketImpl.LIZIZ(c19534011Nv2);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ws.im.GameOrderDownloadByWebSocketImpl", "hres1", "java/lang/Exception", ProfileManager.VERSION);
                            C11MV.LIZIZ("e = " + e);
                            C11O2.LIZIZ(1000, c19534011Nv2);
                            GameOrderDownloadByWebSocketImpl.LIZIZ(c19534011Nv2);
                        }
                    }
                    GameOrderDownloadByWebSocketImpl.LIZJ(c19534011Nv2);
                }
            }, j);
        }
        LIZJ(c19534011Nv);
    }

    public final void LJI(C11OX c11ox, C19534011Nv c19534011Nv) {
        JSONObject jSONObject;
        String strOptString;
        if (c19534011Nv.LIZLLL != null) {
            int iLIZ = C11OR.LIZ(c11ox);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doOrderDownloadCheck=");
            sb.append(iLIZ);
            C11MV.LIZ(StringBuilderCache.release(sb));
            if (iLIZ != 1) {
                if (iLIZ != 2) {
                    if (iLIZ != 6) {
                        C11O2.LIZIZ(1009, c19534011Nv);
                    } else {
                        C11O2.LIZIZ(1011, c19534011Nv);
                    }
                } else {
                    C11O2.LIZIZ(1010, c19534011Nv);
                }
            } else {
                C11O4 c11o4 = c19534011Nv.LIZLLL;
                if (c11o4 != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("status", "query_success");
                    C11O2.LIZ(jSONObject2, c19534011Nv);
                    C11OW.LJFF("order_download_by_ws_query_game_info", jSONObject2, null);
                    C11MV.LIZ("realDownload");
                    try {
                        jSONObject = new JSONObject();
                        jSONObject.putOpt("game_id", c11o4.LIZ);
                        jSONObject.putOpt("game_name", c11o4.LIZIZ);
                        jSONObject.putOpt("anchor_id", c11o4.LJ);
                        jSONObject.putOpt("room_id", c11o4.LJFF);
                        jSONObject.putOpt(Scene.SCENE_SERVICE, Integer.valueOf(c11o4.LIZLLL));
                        jSONObject.putOpt("video_id", c11o4.LJI);
                        jSONObject.putOpt("biz_type", Integer.valueOf(c11o4.LJII));
                        jSONObject.putOpt("enter_from", "web_socket_auto_download");
                        jSONObject.putOpt("reserve_id", c11o4.LJIIIZ);
                        jSONObject.putOpt("promote_instance_id", c11o4.LJIIIIZZ);
                        jSONObject.putOpt("reserve_type", Integer.valueOf(c11o4.LJIIJ));
                        jSONObject.putOpt("reserve_version_num", c11o4.LJIIJJI);
                        jSONObject.putOpt(Constants.PACKAGE_NAME, c11o4.LIZ());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ws.ut.GameOrderDownloadStatusReportHelper", "grdowstapbws", "java/lang/Exception", ProfileManager.VERSION);
                        C11MV.LIZIZ("e = " + e);
                        jSONObject = new JSONObject();
                    }
                    try {
                        JSONObject jSONObject3 = c11ox.LJII;
                        if (jSONObject3 == null || (strOptString = jSONObject3.optString("pkg_name")) == null) {
                            strOptString = "";
                        }
                        jSONObject.putOpt(Constants.PACKAGE_NAME, strOptString);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.orderdownload.ord.ws.im.GameOrderDownloadByWebSocketImpl", "rea1dow", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("realDownload#putOptKEY_PACKAGE_NAME exception = ");
                        sb2.append(e2);
                        C11MV.LIZIZ(StringBuilderCache.release(sb2));
                    }
                    C11MS c11ms = new C11MS(jSONObject);
                    GameOrderDownloadRealTriggerImpl gameOrderDownloadRealTriggerImpl = (GameOrderDownloadRealTriggerImpl) this.LIZIZ.getValue();
                    GameOrderDownloadTriggerFrom gameOrderDownloadTriggerFrom = GameOrderDownloadTriggerFrom.WEB_SOCKET;
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.putOpt("message_state", Integer.valueOf(c19534011Nv.LJFF));
                    GameDownloadSdkInitStatusEnum gameDownloadSdkInitStatusEnum = c19534011Nv.LJI;
                    if (gameDownloadSdkInitStatusEnum == null) {
                        gameDownloadSdkInitStatusEnum = GameDownloadSdkInitStatusEnum.DEFAULT;
                    }
                    jSONObject4.putOpt("game_wait_sdk_init_status", Integer.valueOf(gameDownloadSdkInitStatusEnum.getV()));
                    gameOrderDownloadRealTriggerImpl.LIZJ(c11ms, c11ox, gameOrderDownloadTriggerFrom, jSONObject4);
                    ((InterfaceC19533411Np) GameOrderDownloadByWebSocketManager.LIZIZ.getValue()).LIZIZ(c19534011Nv);
                }
                LIZJ(c19534011Nv);
            }
        }
        LIZJ(c19534011Nv);
    }

    public final void LJII(GameOrderDownloadLaunchType gameOrderDownloadLaunchType, JSONObject jSONObject, GameDownloadSdkInitStatusEnum gameDownloadSdkInitStatusEnum) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C19534011Nv c19534011Nv;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleOrderDownload currentThread is main thread ？");
        sb.append(Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()));
        sb.append(" --wsMessage = ");
        C19534011Nv c19534011Nv2 = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append("---launchType = ");
        sb.append(gameOrderDownloadLaunchType.name());
        sb.append(' ');
        C11MV.LIZ(StringBuilderCache.release(sb));
        try {
            c19534011Nv = new C19534011Nv(jSONObject);
        } catch (Exception e) {
            e = e;
        }
        try {
            Intrinsics.checkNotNullParameter(gameDownloadSdkInitStatusEnum, "<set-?>");
            c19534011Nv.LJI = gameDownloadSdkInitStatusEnum;
            C11O2.LIZLLL(c19534011Nv);
            if (C19533811Nt.LIZ() == 0) {
                C11MV.LIZ("non-experimental-group");
                return;
            }
            if (!LIZLLL(c19534011Nv)) {
                C11MV.LIZ("conditionCheck not pass");
                return;
            }
            C11O4 c11o4 = c19534011Nv.LIZLLL;
            if (c11o4 != null && (str = c11o4.LIZ) != null) {
                this.LIZ.remove(str);
            }
            LJ(c19534011Nv, 0L);
        } catch (Exception e2) {
            e = e2;
            c19534011Nv2 = c19534011Nv;
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ws.im.GameOrderDownloadByWebSocketImpl", "realHandleOrderDownload", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("e = ");
            sb2.append(e);
            C11MV.LIZIZ(StringBuilderCache.release(sb2));
            C11O2.LIZJ(1000, c19534011Nv2);
            LIZIZ(c19534011Nv2);
        }
    }
}
