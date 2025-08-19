package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.playerkit.configpickerimpl.data.ConditionConfig;
import com.ss.android.ugc.aweme.playkit.common.ServiceManager;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateCurveConfig;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.ttvideoengine.TTVideoEngine;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.13OD, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13OD implements InterfaceC20042713Nm {
    public final InterfaceC20042713Nm LIZ;
    public final InterfaceC20043313Ns LIZIZ;
    public final C13OZ LIZJ;
    public final C13OC LIZLLL;
    public InterfaceC20043313Ns LJ;

    @Override // X.InterfaceC20042713Nm
    public final void LIZ(InterfaceC20043313Ns interfaceC20043313Ns) {
    }

    public final InterfaceC20043313Ns LIZJ(Map<String, Object> map) {
        List<Float> listLJIIJJI;
        String str = (String) map.get("source_id");
        Object obj = map.get("KEY_AUTO_BITRATE_SET");
        if (obj instanceof InterfaceC20043313Ns) {
            if (obj instanceof C13OK) {
                LIZLLL(str, (C13OK) obj);
            }
            return (InterfaceC20043313Ns) obj;
        }
        IDimensionBitrateCurveConfig dimensionBitrateCurveConfig = C01VX.LIZ().getConfig().getDimensionBitrateCurveConfig();
        if (dimensionBitrateCurveConfig == null || !dimensionBitrateCurveConfig.enable()) {
            return null;
        }
        final C20046313Ow c20046313OwConfig = dimensionBitrateCurveConfig.config();
        c20046313OwConfig.LJI = str;
        SessionManager sessionManager = SessionManager.LJJIIZ;
        sessionManager.LJIIJJI(str);
        final Class<C13OK> cls = C13OK.class;
        final C20045513Oo c20045513Oo = (C20045513Oo) this.LIZJ;
        c20045513Oo.getClass();
        C13OK c13ok = (C13OK) C20044513Oe.LIZ("pick total cost", new InterfaceC20044413Od() { // from class: X.13Op
            @Override // X.InterfaceC20044413Od
            public final Object execute() {
                JsonElement jsonElementLIZIZ;
                C20045513Oo c20045513Oo2 = c20045513Oo;
                C20046313Ow c20046313Ow = c20046313OwConfig;
                Type type = cls;
                synchronized (c20045513Oo2) {
                    c20045513Oo2.LIZ.LIZJ(c20046313Ow);
                    c20045513Oo2.LIZIZ.LIZIZ(c20046313Ow);
                    C20045813Or c20045813Or = c20045513Oo2.LIZJ;
                    c20045813Or.LIZ = c20046313Ow;
                    if (c20045813Or.LIZIZ == null) {
                        c20045813Or.LIZIZ = c20045813Or.LIZ();
                    }
                    List<List<ConditionConfig>> list = c20045813Or.LIZIZ;
                    if (list == null) {
                        return null;
                    }
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        List<ConditionConfig> listLIZIZ = c20045513Oo2.LIZ.LIZIZ((List) it.next());
                        ArrayList arrayList = (ArrayList) listLIZIZ;
                        int size = arrayList.size();
                        if (size == 1) {
                            jsonElementLIZIZ = ((ConditionConfig) arrayList.get(0)).LIZIZ();
                        } else {
                            jsonElementLIZIZ = null;
                        }
                        if (size > 1) {
                            jsonElementLIZIZ = c20045513Oo2.LIZIZ.LIZ(listLIZIZ).LIZIZ();
                        }
                        if (jsonElementLIZIZ != null) {
                            return C423301e0.LIZ(jsonElementLIZIZ, type);
                        }
                    }
                    return null;
                }
            }
        });
        IPowerThermalTransmitter powerThermalTransmitter = ISimPlayerService.CC.get().getPowerThermalTransmitter();
        if (powerThermalTransmitter != null && powerThermalTransmitter.LJFF()) {
            listLJIIJJI = powerThermalTransmitter.LJIIJJI();
        } else {
            listLJIIJJI = null;
        }
        if (c13ok == null) {
            if (listLJIIJJI != null && this.LIZIZ != null) {
                C13OK c13ok2 = new C13OK();
                c13ok2.LJI(this.LIZIZ.LIZJ() * listLJIIJJI.get(0).floatValue());
                c13ok2.LJIIIZ(this.LIZIZ.LIZLLL() * listLJIIJJI.get(1).floatValue());
                c13ok2.LJIIJ(this.LIZIZ.LJ() * listLJIIJJI.get(2).floatValue());
                c13ok2.LJII(this.LIZIZ.LIZIZ() * listLJIIJJI.get(3).floatValue());
                c13ok2.LJIIIIZZ(this.LIZIZ.getMinBitrate() * listLJIIJJI.get(4).floatValue());
                c13ok2.LJFF("default_transmitter");
                LIZLLL(str, c13ok2);
                return c13ok2;
            }
            sessionManager.LJJIII(str, null);
            return null;
        }
        if (listLJIIJJI != null) {
            c13ok.LJI(c13ok.LIZJ() * listLJIIJJI.get(0).floatValue());
            c13ok.LJIIIZ(c13ok.LIZLLL() * listLJIIJJI.get(1).floatValue());
            c13ok.LJIIJ(c13ok.LJ() * listLJIIJJI.get(2).floatValue());
            c13ok.LJII(c13ok.LIZIZ() * listLJIIJJI.get(3).floatValue());
            c13ok.LJIIIIZZ(c13ok.getMinBitrate() * listLJIIJJI.get(4).floatValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c13ok.LIZ());
            sb.append("_transmitter");
            c13ok.LJFF(StringBuilderCache.release(sb));
        }
        LIZLLL(str, c13ok);
        return c13ok;
    }

    public static void LIZLLL(String str, C13OK c13ok) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(c13ok.LIZJ());
        sb.append(c13ok.LIZLLL());
        sb.append(c13ok.LJ());
        sb.append(c13ok.LIZIZ());
        sb.append(c13ok.getMinBitrate());
        StringBuilderCache.release(sb);
        SessionManager.LJJIIZ.LJJIII(str, c13ok.LIZ());
    }

    public C13OD(InterfaceC20042713Nm interfaceC20042713Nm, C13OK c13ok) {
        this.LIZ = interfaceC20042713Nm;
        this.LIZIZ = c13ok;
        C01VX.LIZ().getConfig().getDimensionPickConfig().getVersion();
        this.LIZJ = ((InterfaceC773270UEw) ServiceManager.getCompatService("com.ss.android.ugc.aweme.playerkit.configpickerimpl.ConfigPickerService")).LIZIZ();
        this.LIZLLL = new C13OC();
        IDimensionBitrateCurveConfig dimensionBitrateCurveConfig = C01VX.LIZ().getConfig().getDimensionBitrateCurveConfig();
        if (dimensionBitrateCurveConfig != null && dimensionBitrateCurveConfig.enable()) {
            C20046313Ow c20046313OwConfig = dimensionBitrateCurveConfig.config();
            JsonArray jsonArray = c20046313OwConfig.LIZ;
            JsonArray jsonArray2 = c20046313OwConfig.LIZIZ;
            if (jsonArray != null && jsonArray2 != null) {
                jsonArray.addAll(jsonArray2);
            }
            JsonArray jsonArray3 = c20046313OwConfig.LJ;
            String bitratePortraitType = PlayerSettingCenter.INSTANCE.getBitratePortraitType();
            JsonObject jsonObject = new JsonObject();
            if (jsonArray != null) {
                try {
                    jsonObject.add("conditionList", jsonArray);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.bit.dyn36", "<i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (jsonArray3 != null) {
                jsonObject.add("priorityList", jsonArray3);
            }
            if (!TextUtils.isEmpty(bitratePortraitType)) {
                jsonObject.add("portraitType", (JsonObject) new Gson().fromJson(bitratePortraitType, JsonObject.class));
            }
            TTVideoEngine.setAlgorithmJson(31025, jsonObject.toString());
        }
    }

    @Override // X.InterfaceC20042713Nm
    public final C13NP LIZIZ(List<? extends C13NO> list, Map<String, Object> map) {
        boolean z;
        InterfaceC20043313Ns interfaceC20043313Ns;
        InterfaceC20043313Ns interfaceC20043313Ns2;
        boolean z2;
        if (map.containsKey("KEY_DISABLE_DYNAMIC")) {
            this.LIZ.LIZ(this.LIZIZ);
            return this.LIZ.LIZIZ(list, map);
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        boolean z3 = false;
        if (!playerSettingCenter.getEnableNativeSelectSDK() || !playerSettingCenter.getNativeSelectUseFindCurve() || (playerSettingCenter.getEnableNativeSelectSDK() && playerSettingCenter.getNativeSelectUseFindCurve() && (playerSettingCenter.getNativeResultCompare() || playerSettingCenter.getNativeProcessCompare()))) {
            z = true;
        } else {
            z = false;
        }
        if (playerSettingCenter.getDashFindCurve()) {
            if (playerSettingCenter.getEnableNativeSelectSDK() && playerSettingCenter.getNativeSelectUseFindCurve() && (map.get("temp_find_curve_enable") instanceof Integer) && ((Integer) map.get("temp_find_curve_enable")).intValue() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            z |= z2;
        }
        C13NP c13npLIZIZ = null;
        if (map.get("bitrate_curve") instanceof InterfaceC20043313Ns) {
            interfaceC20043313Ns = (InterfaceC20043313Ns) map.get("bitrate_curve");
            if (interfaceC20043313Ns == null) {
                interfaceC20043313Ns2 = this.LIZIZ;
            } else {
                interfaceC20043313Ns2 = interfaceC20043313Ns;
            }
            this.LJ = interfaceC20043313Ns2;
        } else if (!(map.get("bitrate_curve") instanceof InterfaceC20043313Ns) && z) {
            System.currentTimeMillis();
            InterfaceC20043313Ns interfaceC20043313NsLIZJ = LIZJ(map);
            System.currentTimeMillis();
            if (interfaceC20043313NsLIZJ == null) {
                interfaceC20043313NsLIZJ = this.LIZIZ;
            }
            this.LJ = interfaceC20043313NsLIZJ;
            map.put("bitrate_curve", interfaceC20043313NsLIZJ);
            interfaceC20043313Ns = this.LJ;
        } else {
            interfaceC20043313Ns = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map.containsKey("force_use_biz_selector") && ((Integer) map.get("force_use_biz_selector")).intValue() == 1) {
            z3 = true;
        }
        if (playerSettingCenter.getEnableNativeSelectSDK() && !z3) {
            C13OC c13oc = this.LIZLLL;
            c13oc.getClass();
            try {
                C0IOH c0iohLIZIZ = C13OC.LIZIZ(map);
                if (c0iohLIZIZ != null) {
                    Map<String, Object> mapLIZ = c13oc.LIZ(map);
                    C0IKW.LJIIIZ(c0iohLIZIZ, mapLIZ, ((Integer) map.get("select_type")).intValue());
                    c13npLIZIZ = C13OC.LIZJ(list, map, mapLIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.bit.nat4", "sel", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            this.LIZ.LIZ(this.LJ);
            c13npLIZIZ = this.LIZ.LIZIZ(list, map);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C13O1 c13o1LIZ = C13O1.LIZ(c13npLIZIZ);
        if (c13o1LIZ == null) {
            if (interfaceC20043313Ns == null) {
                System.currentTimeMillis();
                InterfaceC20043313Ns interfaceC20043313NsLIZJ2 = LIZJ(map);
                System.currentTimeMillis();
                if (interfaceC20043313NsLIZJ2 == null) {
                    interfaceC20043313NsLIZJ2 = this.LIZIZ;
                }
                this.LJ = interfaceC20043313NsLIZJ2;
                map.put("bitrate_curve", interfaceC20043313NsLIZJ2);
                this.LIZ.LIZ(this.LJ);
            } else {
                this.LIZ.LIZ(interfaceC20043313Ns);
            }
            return C13O1.LIZ(this.LIZ.LIZIZ(list, map));
        }
        c13o1LIZ.u = jCurrentTimeMillis2 - jCurrentTimeMillis;
        return c13o1LIZ;
    }
}
