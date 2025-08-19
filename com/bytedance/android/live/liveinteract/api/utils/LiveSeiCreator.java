package com.bytedance.android.live.liveinteract.api.utils;

import X.C0C58;
import X.C0C62;
import X.C0CF8;
import X.C0Q6W;
import X.C309360Bxj;
import X.C640880OyB;
import X.C641740OzZ;
import X.C668970Q5s;
import X.C918490Zts;
import X.InterfaceC643530P5w;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LiveSeiCreator {
    public long LIZIZ;
    public List<C641740OzZ> LIZJ = new ArrayList();
    public final InterfaceC643530P5w LIZ = new InterfaceC643530P5w() { // from class: X.0P5v
        @Override // X.InterfaceC643530P5w
        public final boolean LIZ(C641740OzZ c641740OzZ, C641740OzZ c641740OzZ2) {
            if (c641740OzZ == null || c641740OzZ2 == null || !TextUtils.equals(c641740OzZ.LIZIZ, c641740OzZ2.LIZIZ) || !TextUtils.equals(c641740OzZ.LIZJ, c641740OzZ2.LIZJ) || c641740OzZ.LIZLLL != c641740OzZ2.LIZLLL || c641740OzZ.LJ != c641740OzZ2.LJ || c641740OzZ.LJFF != c641740OzZ2.LJFF || c641740OzZ.LJI != c641740OzZ2.LJI || c641740OzZ.LJII != c641740OzZ2.LJII || c641740OzZ.LJIIJ != c641740OzZ2.LJIIJ) {
                return false;
            }
            return true;
        }
    };

    public static JSONObject LJ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                jSONObject.put("func_type", iInteractService.getFunctionType2());
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.liv71", "gep", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static int LJFF() {
        int i;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF == null || c0c62LJFF.LLIIZ().getValue() == null || (i = c0c62LJFF.LLIIZ().getValue().LJJIII().LIZ) == 0) {
            return 8;
        }
        return i;
    }

    public static int LIZLLL(int i) {
        int i2;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && c0c62LJFF.LJJ().getValue() != null) {
            i2 = c0c62LJFF.LJJ().getValue().LJJIII().LIZ;
        } else {
            i2 = 0;
        }
        if (i == 0) {
            if (i2 != 9) {
                return 0;
            }
        } else if (i2 == 0) {
            return 5;
        }
        return i2;
    }

    public static String LJI(List<C641740OzZ> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("RegionList{");
        Iterator<C641740OzZ> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().LIZIZ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("}");
        return sb.toString();
    }

    public static JSONObject LIZ(List<C641740OzZ> list, Config config, long j) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MicroConstants.Key.VERSION, config.LJJJJZI);
            jSONObject.put("vendor", Config.Vendor.BYTE.getName());
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("channel_id", String.valueOf(j));
            JSONArray jSONArray = new JSONArray();
            for (C641740OzZ c641740OzZ : list) {
                if (c641740OzZ.LJIIIZ) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", c641740OzZ.LIZ);
                    int i2 = 1;
                    jSONObject2.put("alpha", 1);
                    jSONObject2.put("w", c641740OzZ.LJFF);
                    jSONObject2.put("h", c641740OzZ.LJI);
                    jSONObject2.put("x", c641740OzZ.LIZLLL);
                    jSONObject2.put("y", c641740OzZ.LJ);
                    jSONObject2.put("account", 0);
                    jSONObject2.put("uid", 0);
                    jSONObject2.put("uid_str", c641740OzZ.LIZIZ);
                    jSONObject2.put("zorder", c641740OzZ.LJIIL);
                    jSONObject2.put("render_mode", c641740OzZ.LJIILLIIL);
                    jSONObject2.put("stat", c641740OzZ.LJII);
                    if (c641740OzZ.LJIIIIZZ) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject2.put("talk", i);
                    if (!c641740OzZ.LJIIJ) {
                        i2 = 0;
                    }
                    jSONObject2.put("mute_audio", i2);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("grids", jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null && currentRoom.getStreamUrlExtra() != null) {
                jSONObject3.put("width", currentRoom.getStreamUrlExtra().getWidth());
                jSONObject3.put("height", currentRoom.getStreamUrlExtra().getHeight());
            } else {
                C640880OyB c640880OyB = config.LJIILIIL;
                if (c640880OyB != null) {
                    jSONObject3.put("width", c640880OyB.LIZ);
                    jSONObject3.put("height", config.LJIILIIL.LIZIZ);
                }
            }
            if (config.LIZ() != null) {
                jSONObject3.put("background", config.LIZ().LIZIZ());
            }
            jSONObject.put("canvas", jSONObject3);
            HashMap map = new HashMap();
            map.put("sei", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C0CF8.LJIL(map);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.liv71", "cseij", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject LIZIZ(List<C641740OzZ> list, Map<String, Integer> map, Config config, Map<String, Integer> map2, long j, int i, boolean z, int i2, List<Integer> list2, int i3) throws JSONException {
        int i4;
        int i5;
        int i6;
        int i7;
        try {
            JSONObject jSONObject = new JSONObject();
            C0C62 c0c62LJFF = C309360Bxj.LJFF();
            if (c0c62LJFF != null && c0c62LJFF.LJJ().getValue() != null) {
                i5 = c0c62LJFF.LJJ().getValue().LJJIII().LIZ;
                i4 = c0c62LJFF.LJJ().getValue().LJJIII().LIZIZ;
            } else {
                i4 = 0;
                i5 = 0;
            }
            if (i5 == 16) {
                if (i4 == 51) {
                    i6 = 17;
                } else if (i4 == 56) {
                    i6 = 31;
                } else if (i4 == 57) {
                    i6 = 32;
                } else if (i4 == 58) {
                    i6 = 33;
                } else {
                    i6 = 0;
                }
            } else {
                i6 = config.LJJJJZI;
            }
            jSONObject.put(MicroConstants.Key.VERSION, i6);
            jSONObject.put("ui_layout", i);
            jSONObject.put("vendor", Config.Vendor.BYTE.getName());
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("channel_id", String.valueOf(j));
            if (i3 != -1) {
                jSONObject.put("sub_scene", i3);
                jSONObject.put("interactive_scene", i3);
            } else {
                jSONObject.put("sub_scene", LIZLLL(i));
                jSONObject.put("interactive_scene", LIZLLL(i));
            }
            jSONObject.put("event_params", LJ());
            jSONObject.put("sub_ui_layout", i2);
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C641740OzZ c641740OzZ = (C641740OzZ) it.next();
                if (c641740OzZ.LJIIIZ) {
                    JSONObject jSONObject2 = new JSONObject();
                    ReadOnlyProperty readOnlyProperty = C0Q6W.r4;
                    KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
                    if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[508])).booleanValue()) {
                        jSONObject2.put("account", c641740OzZ.LIZJ);
                    }
                    if (!((Boolean) C0Q6W.s4.getValue(null, kPropertyArr[509])).booleanValue()) {
                        jSONObject2.put("uid", 0);
                    }
                    jSONObject2.put("uid_str", c641740OzZ.LIZIZ);
                    if (map != null && map.containsKey(c641740OzZ.LIZIZ) && ((Boolean) C0Q6W.t4.getValue(null, kPropertyArr[510])).booleanValue()) {
                        if (c641740OzZ.LJIIIIZZ) {
                            int iIntValue = map.get(c641740OzZ.LIZIZ).intValue();
                            if (iIntValue == 0) {
                                iIntValue = 2;
                            }
                            jSONObject2.put("talk", iIntValue);
                        } else {
                            jSONObject2.put("talk", 0);
                        }
                    } else {
                        if (c641740OzZ.LJIIIIZZ) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        jSONObject2.put("talk", i7);
                    }
                    if (map2.containsKey(c641740OzZ.LIZIZ)) {
                        jSONObject2.put("p", map2.get(c641740OzZ.LIZIZ));
                    }
                    jSONObject2.put("type", c641740OzZ.LIZ);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("grids", jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null && currentRoom.getStreamUrlExtra() != null) {
                jSONObject3.put("width", currentRoom.getStreamUrlExtra().getWidth());
                jSONObject3.put("height", currentRoom.getStreamUrlExtra().getHeight());
            } else {
                C640880OyB c640880OyB = config.LJIILIIL;
                if (c640880OyB != null) {
                    jSONObject3.put("width", c640880OyB.LIZ);
                    jSONObject3.put("height", config.LJIILIIL.LIZIZ);
                }
            }
            if (config.LIZ() != null) {
                jSONObject3.put("background", config.LIZ().LIZIZ());
            }
            if (z) {
                jSONObject.put("show_player", z);
                if (C668970Q5s.LJJLI().LJII() && config.LIZ() != null) {
                    jSONObject3.put("width", config.LIZ().LIZ);
                    jSONObject3.put("height", config.LIZ().LIZIZ);
                }
            }
            if (list2 != null) {
                jSONObject.put("ui_feature_list", new JSONArray((Collection) list2));
            }
            jSONObject.put("canvas", jSONObject3);
            HashMap map3 = new HashMap();
            map3.put("sei", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C0CF8.LJIJJLI("rtc_mix_sei", map3, C0C58.LJIIL());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.liv71", "ctalroseij", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject LIZJ(List<C641740OzZ> list, Config config, Map<String, Integer> map, long j, int i, int i2, int i3, int i4, String str, List<Integer> list2) throws JSONException {
        String ownerUserIdString;
        boolean z;
        int i5;
        int i6;
        boolean z2 = false;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MicroConstants.Key.VERSION, i);
            jSONObject.put("ui_layout", i2);
            if (i3 != 0) {
                jSONObject.put("style", i3);
            }
            jSONObject.put("position_stash_status", i4);
            jSONObject.put("vendor", Config.Vendor.BYTE.getName());
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("channel_id", String.valueOf(j));
            jSONObject.put("sub_scene", LJFF());
            jSONObject.put("interactive_scene", LJFF());
            jSONObject.put("event_params", LJ());
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                ownerUserIdString = currentRoom.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C641740OzZ c641740OzZ = (C641740OzZ) it.next();
                if (c641740OzZ.LJIIIZ) {
                    ReadOnlyProperty readOnlyProperty = C0Q6W.v4;
                    KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
                    if (((Boolean) readOnlyProperty.getValue(z2, kPropertyArr[512])).booleanValue() || map.containsKey(c641740OzZ.LIZIZ)) {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!((Boolean) C0Q6W.r4.getValue(z2, kPropertyArr[508])).booleanValue()) {
                            jSONObject2.put("account", c641740OzZ.LIZJ);
                        }
                        jSONObject2.put("uid_str", c641740OzZ.LIZIZ);
                        if (c641740OzZ.LJIIIIZZ) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        jSONObject2.put("talk", i5);
                        jSONObject2.put("type", c641740OzZ.LIZ);
                        if (map.containsKey(c641740OzZ.LIZIZ)) {
                            jSONObject2.put("p", map.get(c641740OzZ.LIZIZ));
                        }
                        if (c641740OzZ.LJIIJ) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        jSONObject2.put("mute_audio", i6);
                        if (i2 == 15) {
                            if (i4 == 2) {
                                if (!TextUtils.isEmpty(c641740OzZ.LIZJ) && (c641740OzZ.LIZJ.equals(str) || c641740OzZ.LIZJ.equals(ownerUserIdString))) {
                                    jSONObject2.put("visible", 1);
                                } else {
                                    jSONObject2.put("visible", 0);
                                }
                            } else {
                                jSONObject2.put("visible", 1);
                            }
                        }
                        jSONArray.put(jSONObject2);
                        z2 = false;
                    }
                }
            }
            jSONObject.put("grids", jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            ReadOnlyProperty readOnlyProperty2 = C0Q6W.s0;
            KProperty<?>[] kPropertyArr2 = C0Q6W.LIZ;
            if (((Boolean) readOnlyProperty2.getValue(null, kPropertyArr2[302])).booleanValue() && currentRoom != null && currentRoom.getStreamUrlExtraSafely() != null) {
                int heightFlex = (int) currentRoom.getStreamUrlExtraSafely().getHeightFlex();
                jSONObject3.put("height", currentRoom.getStreamUrlExtraSafely().getHeightFlex());
                if (currentRoom.getSceneTypeInfo() != null && currentRoom.getSceneTypeInfo().isLandscapeVerticalRoom() != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jSONObject3.put("width", C918490Zts.LIZLLL((String) ((HashMap) C0Q6W.t0.getValue(null, kPropertyArr2[303])).get(String.valueOf(heightFlex))));
                } else {
                    jSONObject3.put("width", currentRoom.getStreamUrlExtraSafely().getWidthFlex());
                }
            } else if (currentRoom != null && currentRoom.getStreamUrlExtra() != null) {
                jSONObject3.put("width", currentRoom.getStreamUrlExtra().getWidth());
                jSONObject3.put("height", currentRoom.getStreamUrlExtra().getHeight());
            } else if (((Boolean) C668970Q5s.p1.getValue(null, C668970Q5s.LIZ[352])).booleanValue()) {
                if (config.LIZ() != null) {
                    jSONObject3.put("width", config.LIZ().LIZ);
                    jSONObject3.put("height", config.LIZ().LIZIZ);
                }
            } else {
                C640880OyB c640880OyB = config.LJIILIIL;
                if (c640880OyB != null) {
                    jSONObject3.put("width", c640880OyB.LIZ);
                    jSONObject3.put("height", config.LJIILIIL.LIZIZ);
                }
            }
            if (config.LIZ() != null) {
                jSONObject3.put("background", config.LIZ().LIZIZ());
            }
            jSONObject.put("canvas", jSONObject3);
            if (list2 != null) {
                jSONObject.put("ui_feature_list", new JSONArray((Collection) list2));
            }
            HashMap map2 = new HashMap();
            map2.put("sei", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C0CF8.LJIJJLI("rtc_mix_sei", map2, C0C58.LJIIL());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.liv71", "cvitalseij", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }
}
