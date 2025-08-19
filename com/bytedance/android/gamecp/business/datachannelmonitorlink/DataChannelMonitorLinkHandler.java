package com.bytedance.android.gamecp.business.datachannelmonitorlink;

import X.AbstractC19782212Lh;
import X.C11U6;
import X.C12CK;
import X.C1631580sS1;
import X.C19552811Vb;
import X.C19603111g2;
import X.C19613911hm;
import X.C2544309rK;
import X.C646030PFm;
import X.C936210aMS;
import X.InterfaceC19606011gV;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.api.DataChannelMonitorLinkApi;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.api.response.GameDataChannelMonitorInfo;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.api.response.GetGameDataChannelMonitorInfoResponse;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DataChannelMonitorLinkHandler {
    public static final Lazy LIZ;
    public static final long LIZIZ;
    public static final long LIZJ;
    public static final long LIZLLL;
    public static SharedPreferences LJ;

    public static SharedPreferences LIZJ() {
        SharedPreferences sharedPreferences = LJ;
        if (sharedPreferences == null) {
            Application application = C936210aMS.LIZ;
            if (application == null) {
                return sharedPreferences;
            }
            LJ = KevaSpAopHook.getSharedPreferences(application, "data_channel_monitor_link", 0);
        }
        return LJ;
    }

    public static String LIZLLL() {
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        if (currentUserId == null) {
            return null;
        }
        return currentUserId;
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(34));
        LIZ = lazy;
        LIZIZ = ((C19603111g2) lazy.getValue()).LIZ();
        LIZJ = ((C19603111g2) lazy.getValue()).LIZJ();
        LIZLLL = ((C19603111g2) lazy.getValue()).LIZLLL();
    }

    public static long LJ(String str) {
        SharedPreferences sharedPreferencesLIZJ = LIZJ();
        if (sharedPreferencesLIZJ == null) {
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_duration");
        return sharedPreferencesLIZJ.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static String LJFF(String str) {
        SharedPreferences sharedPreferencesLIZJ = LIZJ();
        if (sharedPreferencesLIZJ == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_list");
        String string = sharedPreferencesLIZJ.getString(StringBuilderCache.release(sb), "");
        if (string == null) {
            return "";
        }
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    public static void LJI(final String eventName, final Map params) throws NumberFormatException {
        SharedPreferences sharedPreferencesLIZJ;
        final int i;
        SharedPreferences sharedPreferencesLIZJ2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!((C19603111g2) LIZ.getValue()).LIZIZ() || !HostProxy.getHostService().getUserService().user().isLogin() || (sharedPreferencesLIZJ = LIZJ()) == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        try {
            String str2 = (String) params.get(Scene.SCENE_SERVICE);
            if (str2 == null) {
                str2 = "0";
            }
            i = Integer.parseInt(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.dat9.dat10", "hmolin", "java/lang/Exception", ProfileManager.VERSION);
            i = 0;
        }
        try {
            String str3 = (String) params.get("game_id");
            if (str3 == null) {
                str3 = "";
            }
            if (str3.length() == 0) {
                return;
            }
            ?? LIZIZ2 = LIZIZ(str3, eventName, params);
            objectRef.element = LIZIZ2;
            if (LIZIZ2.length() == 0) {
                return;
            }
            SharedPreferences sharedPreferencesLIZJ3 = LIZJ();
            if (sharedPreferencesLIZJ3 != null) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(5);
                if (sharedPreferencesLIZJ3.getInt("data_channel_monitor_link_key_data", 0) != i2 && (sharedPreferencesLIZJ2 = LIZJ()) != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesLIZJ2.edit();
                    editorEdit.clear().apply();
                    editorEdit.putInt("data_channel_monitor_link_key_data", i2).apply();
                }
            }
            if (LIZ(i, eventName, (String) objectRef.element, params)) {
                return;
            }
            sharedPreferencesLIZJ.edit().putBoolean((String) objectRef.element, true).apply();
            HashMap map = new HashMap();
            Object obj = params.get("host_id");
            if (obj == null) {
                obj = "";
            }
            map.put("anchor_id", obj);
            Object obj2 = params.get("game_id");
            if (obj2 == null) {
                obj2 = "";
            }
            map.put("game_id", obj2);
            Object obj3 = params.get(Scene.SCENE_SERVICE);
            if (obj3 == null) {
                obj3 = "0";
            }
            map.put(Scene.SCENE_SERVICE, obj3);
            if (Intrinsics.areEqual(obj3, "0")) {
                Object obj4 = params.get("content_id");
                if (obj4 == null) {
                    obj4 = "";
                }
                map.put("room_id", obj4);
            } else if (Intrinsics.areEqual(obj3, ProfileManager.VERSION)) {
                Object obj5 = params.get("content_id");
                if (obj5 == null) {
                    obj5 = "";
                }
                map.put("item_id", obj5);
            }
            Object obj6 = params.get("req_id");
            if (obj6 != 0) {
                str = obj6;
            }
            map.put("req_id", str);
            Observable<AbstractC19782212Lh<GetGameDataChannelMonitorInfoResponse>> gamePromoteMonitorInfo = ((DataChannelMonitorLinkApi) C12CK.LIZ().LIZIZ(DataChannelMonitorLinkApi.class)).getGamePromoteMonitorInfo(map);
            AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
            gamePromoteMonitorInfo.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new Function1<AbstractC19782212Lh<GetGameDataChannelMonitorInfoResponse>, Unit>() { // from class: com.bytedance.android.gamecp.business.datachannelmonitorlink.DataChannelMonitorLinkHandler$handleMonitorLink$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC19782212Lh<GetGameDataChannelMonitorInfoResponse> abstractC19782212Lh) throws JSONException {
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    String str8;
                    String str9;
                    String str10;
                    C2544309rK c2544309rK;
                    C2544309rK c2544309rK2;
                    C2544309rK c2544309rK3;
                    C2544309rK c2544309rK4;
                    C2544309rK c2544309rK5;
                    Object obj7;
                    Object obj8;
                    Object obj9;
                    Object obj10;
                    AbstractC19782212Lh<GetGameDataChannelMonitorInfoResponse> abstractC19782212Lh2 = abstractC19782212Lh;
                    if (abstractC19782212Lh2 != null) {
                        String str11 = eventName;
                        Map<String, String> map2 = params;
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        int i3 = i;
                        Map map3 = abstractC19782212Lh2.LIZ.a;
                        if (map3 == null) {
                            map3 = new HashMap();
                        }
                        for (Map.Entry entry : map3.entrySet()) {
                            Lazy lazy = DataChannelMonitorLinkHandler.LIZ;
                            GameDataChannelMonitorInfo gameDataChannelMonitorInfo = (GameDataChannelMonitorInfo) entry.getValue();
                            String str12 = objectRef2.element;
                            HashMap map4 = new HashMap();
                            boolean zAreEqual = Intrinsics.areEqual(str11, "douyin_game_content_consume_click_monitor");
                            String str13 = ProfileManager.VERSION;
                            if (zAreEqual) {
                                String str14 = map2.get("is_ads");
                                if (str14 == null) {
                                    str14 = "0";
                                }
                                map4.put("is_ads", str14);
                                String str15 = map2.get("host_id");
                                if (str15 == null) {
                                    str15 = "";
                                }
                                map4.put("host_id", str15);
                                String str16 = map2.get("if_promote_icon");
                                if (str16 == null) {
                                    str16 = "0";
                                }
                                map4.put("if_promote_icon", str16);
                                String str17 = map2.get("action_type");
                                if (str17 == null) {
                                    str17 = "";
                                }
                                map4.put("action_type", str17);
                                switch (str17.hashCode()) {
                                    case -1268958287:
                                        if (str17.equals("follow") && i3 == 0) {
                                            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                                            if (interfaceC19606011gV == null || !interfaceC19606011gV.hasToolbarShow()) {
                                                obj10 = "0";
                                            } else {
                                                obj10 = ProfileManager.VERSION;
                                            }
                                            map4.put("if_promote_icon", obj10);
                                            break;
                                        }
                                        break;
                                    case -796946064:
                                        if (str17.equals("promote_download_click")) {
                                            String str18 = map2.get("status");
                                            if (str18 == null) {
                                                str18 = "";
                                            }
                                            map4.put("status", str18);
                                            break;
                                        }
                                        break;
                                    case 3321751:
                                        if (str17.equals("like") && i3 == 0) {
                                            InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                                            if (interfaceC19606011gV2 == null || !interfaceC19606011gV2.hasToolbarShow()) {
                                                obj9 = "0";
                                            } else {
                                                obj9 = ProfileManager.VERSION;
                                            }
                                            map4.put("if_promote_icon", obj9);
                                            break;
                                        }
                                        break;
                                    case 109400031:
                                        if (str17.equals("share") && i3 == 0) {
                                            InterfaceC19606011gV interfaceC19606011gV3 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                                            if (interfaceC19606011gV3 == null || !interfaceC19606011gV3.hasToolbarShow()) {
                                                obj8 = "0";
                                            } else {
                                                obj8 = ProfileManager.VERSION;
                                            }
                                            map4.put("if_promote_icon", obj8);
                                            break;
                                        }
                                        break;
                                    case 950398559:
                                        if (str17.equals(UGCMonitor.EVENT_COMMENT) && i3 == 0) {
                                            InterfaceC19606011gV interfaceC19606011gV4 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                                            if (interfaceC19606011gV4 == null || !interfaceC19606011gV4.hasToolbarShow()) {
                                                obj7 = "0";
                                            } else {
                                                obj7 = ProfileManager.VERSION;
                                            }
                                            map4.put("if_promote_icon", obj7);
                                            break;
                                        }
                                        break;
                                }
                                String str19 = map2.get("content_id");
                                if (str19 == null) {
                                    str19 = "";
                                }
                                map4.put("content_id", str19);
                                map4.put("game_channel", C11U6.LJFF(Integer.valueOf(i3)));
                            } else if (Intrinsics.areEqual(str11, "douyin_game_content_consume_watch_monitor")) {
                                String str20 = map2.get("watch_type");
                                if (str20 == null) {
                                    str20 = "";
                                }
                                int iHashCode = str20.hashCode();
                                if (iHashCode != -100118948) {
                                    if (iHashCode != 875036513) {
                                        if (iHashCode == 1200497931 && str20.equals("watch_video")) {
                                            map4.put("action_info", DataChannelMonitorLinkHandler.LJFF(str12));
                                            map4.put("duration", String.valueOf(DataChannelMonitorLinkHandler.LJ(str12)));
                                            map4.put("watch_type", str20);
                                        }
                                    } else if (str20.equals("detail_watch")) {
                                        map4.put("watch_type", str20);
                                        String str21 = map2.get("duration");
                                        if (str21 == null) {
                                            str21 = "0";
                                        }
                                        map4.put("duration", str21);
                                        JSONArray jSONArray = new JSONArray();
                                        String str22 = map2.get("is_ads");
                                        if (str22 == null) {
                                            str22 = "0";
                                        }
                                        String str23 = map2.get("host_id");
                                        if (str23 == null) {
                                            str23 = "";
                                        }
                                        String str24 = map2.get("content_id");
                                        if (str24 == null) {
                                            str24 = "";
                                        }
                                        String strLJFF = C11U6.LJFF(Integer.valueOf(i3));
                                        String str25 = map2.get("if_promote_icon");
                                        if (str25 == null) {
                                            str25 = "0";
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("is_ads", str22);
                                        jSONObject.put("host_id", str23);
                                        jSONObject.put("content_id", str24);
                                        jSONObject.put("game_channel", strLJFF);
                                        jSONObject.put("if_promote_icon", str25);
                                        jSONArray.put(jSONObject);
                                        String string = jSONArray.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        map4.put("action_info", string);
                                    }
                                } else if (str20.equals("watch_live")) {
                                    map4.put("action_info", DataChannelMonitorLinkHandler.LJFF(str12));
                                    map4.put("duration", String.valueOf(DataChannelMonitorLinkHandler.LJ(str12)));
                                    map4.put("watch_type", str20);
                                }
                            }
                            map4.put("promote_scene", C11U6.LJFF(Integer.valueOf(i3)));
                            if (gameDataChannelMonitorInfo == null || (c2544309rK5 = gameDataChannelMonitorInfo.d) == null || (str4 = c2544309rK5.b) == null) {
                                str4 = "";
                            }
                            map4.put("gamecp_extra", str4);
                            String strLIZLLL = DataChannelMonitorLinkHandler.LIZLLL();
                            if (strLIZLLL == null) {
                                strLIZLLL = "";
                            }
                            map4.put("audience_id", strLIZLLL);
                            if (gameDataChannelMonitorInfo == null || (str5 = gameDataChannelMonitorInfo.a) == null) {
                                str5 = "";
                            }
                            map4.put("game_id", str5);
                            if (gameDataChannelMonitorInfo == null || (c2544309rK4 = gameDataChannelMonitorInfo.d) == null || (str6 = c2544309rK4.d) == null) {
                                str6 = "";
                            }
                            map4.put("game_name", str6);
                            if (gameDataChannelMonitorInfo == null || (c2544309rK3 = gameDataChannelMonitorInfo.d) == null || (str7 = c2544309rK3.e) == null) {
                                str7 = "";
                            }
                            map4.put(Constants.PACKAGE_NAME, str7);
                            if (gameDataChannelMonitorInfo == null || !Intrinsics.areEqual(gameDataChannelMonitorInfo.e, Boolean.TRUE)) {
                                str13 = "0";
                            }
                            map4.put("device_info_permission", str13);
                            if (gameDataChannelMonitorInfo == null || (str8 = gameDataChannelMonitorInfo.b) == null) {
                                str8 = "";
                            }
                            map4.put("track_url", str8);
                            if (gameDataChannelMonitorInfo == null || (c2544309rK2 = gameDataChannelMonitorInfo.d) == null || (str9 = c2544309rK2.a) == null) {
                                str9 = "";
                            }
                            map4.put("click_id_nature", str9);
                            if (gameDataChannelMonitorInfo == null || (c2544309rK = gameDataChannelMonitorInfo.d) == null || (str10 = c2544309rK.c) == null) {
                                str10 = "";
                            }
                            map4.put("gamecp_pass_through", str10);
                            if (i3 != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("noLivePrefix");
                                sb.append(str11);
                                C19552811Vb.LJI(StringBuilderCache.release(sb), new String[0], map4);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("noLivePrefix");
                                sb2.append(str11);
                                C19552811Vb.LJI(StringBuilderCache.release(sb2), new String[]{"Room", "LiveAdLog"}, map4);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 12), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(sharedPreferencesLIZJ, (SharedPreferences) objectRef, (Ref.ObjectRef<String>) 7), 12));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.dat9.dat10", "hmolin", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LIZIZ(String str, String str2, Map map) {
        String str3 = "";
        if (Intrinsics.areEqual(str2, "douyin_game_content_consume_click_monitor")) {
            String str4 = (String) map.get("action_type");
            if (str4 == null) {
                str4 = "";
            }
            if (str4.length() <= 0) {
                return "";
            }
            StringBuilder sb = StringBuilderCache.get();
            String strLIZLLL = LIZLLL();
            if (strLIZLLL != null) {
                str3 = strLIZLLL;
            }
            sb.append(str3);
            sb.append('_');
            sb.append(str);
            sb.append('_');
            sb.append(str4);
            return StringBuilderCache.release(sb);
        }
        if (!Intrinsics.areEqual(str2, "douyin_game_content_consume_watch_monitor")) {
            return "";
        }
        String str5 = (String) map.get("watch_type");
        if (str5 == null) {
            str5 = "";
        }
        if (str5.length() <= 0) {
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        String strLIZLLL2 = LIZLLL();
        if (strLIZLLL2 != null) {
            str3 = strLIZLLL2;
        }
        sb2.append(str3);
        sb2.append('_');
        sb2.append(str);
        sb2.append('_');
        sb2.append(str5);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:64|117|65|(1:67)|68|(1:70)|71|(1:73)|74|75|119|(9:115|77|(3:79|(1:81)(2:82|(0))|84)(0)|125|103|(1:105)|106|109|(1:134)(1:137))(2:85|(1:87))|88|(3:90|(1:95)(1:94)|96)|125|103|(0)|106|109|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01d4, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01d5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.b.a.g.bu.dat9.dat10", "wattotdufil", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r3 = 86400;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0146 A[Catch: Exception -> 0x01b9, TRY_ENTER, TryCatch #2 {Exception -> 0x01b9, blocks: (B:88:0x0161, B:90:0x0167, B:92:0x018c, B:94:0x0192, B:96:0x01ab, B:95:0x019f, B:82:0x0146, B:85:0x0157), top: B:119:0x0132 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(int r21, java.lang.String r22, java.lang.String r23, java.util.Map r24) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.datachannelmonitorlink.DataChannelMonitorLinkHandler.LIZ(int, java.lang.String, java.lang.String, java.util.Map):boolean");
    }
}
