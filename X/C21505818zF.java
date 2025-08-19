package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.ComponentRelation;
import com.ss.android.mannor_data.model.StyleTemplate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21505818zF {
    public Context LIZ;
    public AdData LIZIZ;
    public StyleTemplate LIZJ;
    public String LJ;
    public Integer LJFF;
    public Map<String, ? extends ViewGroup> LJIIJ;
    public InterfaceC21508618zh LJIIJJI;
    public ILokiBus LJIIL;
    public IMannorDownloadHandler LJIILIIL;
    public String LJIILJJIL;
    public C1565490qjQ LJIILLIIL;
    public C190L LJIJ;
    public Map<String, ? extends Map<String, ? extends Object>> LJIJI;
    public Boolean LJIJJLI;
    public final Map<String, Object> LJIL;
    public boolean LJJ;
    public C21503318yq LJJI;
    public InterfaceC21506018zH LJJIFFI;
    public List<? extends AbstractC21490618wn> LJJII;
    public Map<String, ? extends List<String>> LJJIII;
    public Boolean LJJIIJ;
    public final Map<String, Object> LIZLLL = new LinkedHashMap();
    public final Map<String, ComponentData> LJI = new LinkedHashMap();
    public final Map<String, ComponentRelation> LJII = new LinkedHashMap();
    public final Map<String, InterfaceC21506818zP> LJIIIIZZ = new LinkedHashMap();
    public final Map<String, InterfaceC21504618z3> LJIIIZ = new LinkedHashMap();
    public C21510218zx LJIILL = new C21510218zx(null, null, null, 7);
    public Map<String, Object> LJIIZILJ = new LinkedHashMap();
    public Boolean LJIJJ = Boolean.TRUE;

    public final float LIZLLL() {
        InterfaceC21506018zH interfaceC21506018zH = this.LJJIFFI;
        if (interfaceC21506018zH == null) {
            return 1.0f;
        }
        return interfaceC21506018zH.getFontScale();
    }

    public C21505818zF() {
        Boolean bool = Boolean.FALSE;
        this.LJIJJLI = bool;
        this.LJIL = new LinkedHashMap();
        this.LJJIIJ = bool;
    }

    public final void LIZ() {
        this.LJJ = true;
        this.LIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        C21510218zx c21510218zx = this.LJIILL;
        c21510218zx.LIZ.clear();
        ((LinkedHashMap) c21510218zx.LIZIZ.LIZ).clear();
        ((ArrayList) c21510218zx.LIZLLL).clear();
        this.LJIILLIIL = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJ = null;
        this.LJIJI = null;
        ((LinkedHashMap) this.LJI).clear();
        ((LinkedHashMap) this.LJII).clear();
        ((LinkedHashMap) this.LJIIIIZZ).clear();
        ((LinkedHashMap) this.LJIIIZ).clear();
        this.LJIIZILJ.clear();
        ((LinkedHashMap) this.LIZLLL).clear();
        ((LinkedHashMap) this.LJIL).clear();
        IMannorDownloadHandler iMannorDownloadHandler = this.LJIILIIL;
        if (iMannorDownloadHandler != null) {
            iMannorDownloadHandler.onDestroy();
        }
        C21503318yq c21503318yq = C21503318yq.LJI;
        this.LJJI = C21503318yq.LJI;
        this.LJJIFFI = null;
        this.LJJII = null;
    }

    public final InterfaceC21504618z3 LJ(String str) {
        if (str == null) {
            return null;
        }
        return (InterfaceC21504618z3) ((LinkedHashMap) this.LJIIIZ).get(str);
    }

    public final InterfaceC21506818zP LIZJ(String str) {
        InterfaceC21506818zP interfaceC21506818zP;
        if (str == null || (interfaceC21506818zP = (InterfaceC21506818zP) ((LinkedHashMap) this.LJIIIIZZ).get(str)) == null || !interfaceC21506818zP.LIZLLL(str)) {
            return null;
        }
        return interfaceC21506818zP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(C21505918zG c21505918zG) {
        Context context;
        AdData adData;
        StyleTemplate styleTemplate;
        String str;
        Integer numValueOf;
        Map<String, ? extends ViewGroup> map;
        Map<String, ComponentRelation> componentRelationMap;
        Map<String, ComponentData> componentDataMap;
        InterfaceC21508618zh interfaceC21508618zh;
        String str2;
        ILokiBus iLokiBusCreateLokiBus;
        C21510218zx c21510218zx;
        C1565490qjQ c1565490qjQ;
        Map<String, Object> linkedHashMap;
        C190L c190l;
        Map<String, Map<String, Object>> map2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        C21503318yq c21503318yq;
        InterfaceC21506018zH interfaceC21506018zH;
        StyleTemplate styleTemplate2;
        Map<String, List<String>> map3 = null;
        if (c21505918zG == null) {
            context = null;
        } else {
            context = c21505918zG.LIZ;
        }
        this.LIZ = context;
        if (c21505918zG == null) {
            adData = null;
        } else {
            adData = c21505918zG.LIZIZ;
        }
        this.LIZIZ = adData;
        if (c21505918zG == null) {
            styleTemplate = null;
        } else {
            styleTemplate = c21505918zG.LIZLLL;
        }
        this.LIZJ = styleTemplate;
        if (c21505918zG == null) {
            str = null;
        } else {
            str = c21505918zG.LIZJ;
        }
        this.LJ = str;
        if (c21505918zG != null && (styleTemplate2 = c21505918zG.LIZLLL) != null) {
            numValueOf = Integer.valueOf(styleTemplate2.getTemplateId());
        } else {
            numValueOf = null;
        }
        this.LJFF = numValueOf;
        if (c21505918zG == null) {
            map = null;
        } else {
            StyleTemplate styleTemplate3 = c21505918zG.LIZLLL;
            if (styleTemplate3 != null && (componentDataMap = styleTemplate3.getComponentDataMap()) != null) {
                this.LJI.putAll(componentDataMap);
                int i = 0;
                for (Object obj : ((LinkedHashMap) this.LJI).entrySet()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    ((ComponentData) entry.getValue()).setComponentIndex(i);
                    try {
                        String atpConfig = ((ComponentData) entry.getValue()).getAtpConfig();
                        if (((ComponentData) entry.getValue()).getAtpConfigCompress()) {
                            AtmSDK.INSTANCE.formatEncryptedRules(atpConfig, new ALambdaS517S0200000_44(this, (C21505818zF) entry, (Map.Entry<String, ComponentData>) 6));
                        } else {
                            Map<String, ? extends Object> map4 = (Map) new Gson().fromJson(atpConfig, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01T7
                            }.getType());
                            if (map4 != null) {
                                AtmSDK.INSTANCE.formatComponentRules(map4);
                                this.LIZLLL.put(entry.getKey(), map4);
                            }
                        }
                        C21504918z6.LIZLLL("Spider_Mannor_SDK_Info", "Parse atp_config, key=" + ((String) entry.getKey()) + ", value=" + ((Object) ((ComponentData) entry.getValue()).getAtpConfig()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.man1.ba.MannorContextHolder", "parseAtpConfig", "java/lang/Exception", ProfileManager.VERSION);
                        C21504918z6.LIZIZ("Spider_Mannor_SDK_ParseConfig", Intrinsics.stringPlus("Parse error: ", e));
                    }
                    i = i2;
                }
            }
            StyleTemplate styleTemplate4 = c21505918zG.LIZLLL;
            if (styleTemplate4 != null && (componentRelationMap = styleTemplate4.getComponentRelationMap()) != null) {
                this.LJII.putAll(componentRelationMap);
            }
            map = c21505918zG.LJFF;
        }
        this.LJIIJ = map;
        if (c21505918zG == null) {
            interfaceC21508618zh = null;
        } else {
            interfaceC21508618zh = c21505918zG.LJI;
        }
        this.LJIIJJI = interfaceC21508618zh;
        if (c21505918zG == null) {
            str2 = null;
        } else {
            str2 = c21505918zG.LJ;
        }
        this.LJIILJJIL = str2;
        InterfaceC1574810qyS interfaceC1574810qySLIZ = C1565470qjO.LIZJ.LIZ();
        if (interfaceC1574810qySLIZ != null) {
            iLokiBusCreateLokiBus = interfaceC1574810qySLIZ.createLokiBus();
        } else {
            iLokiBusCreateLokiBus = null;
        }
        this.LJIIL = iLokiBusCreateLokiBus;
        if (c21505918zG == null || (c21510218zx = c21505918zG.LJII) == null) {
            c21510218zx = new C21510218zx(null, null, null, 7);
        }
        this.LJIILL = c21510218zx;
        if (c21505918zG == null) {
            c1565490qjQ = null;
        } else {
            c1565490qjQ = c21505918zG.LJIIIZ;
        }
        this.LJIILLIIL = c1565490qjQ;
        if (c21505918zG == null || (linkedHashMap = c21505918zG.LJIIIIZZ) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.LJIIZILJ = linkedHashMap;
        if (c21505918zG == null) {
            c190l = null;
        } else {
            c190l = c21505918zG.LJIIJ;
        }
        this.LJIJ = c190l;
        if (c21505918zG == null) {
            map2 = null;
        } else {
            map2 = c21505918zG.LJIIJJI;
        }
        this.LJIJI = map2;
        if (c21505918zG == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(c21505918zG.LJIIL);
        }
        this.LJIJJ = boolValueOf;
        if (c21505918zG == null) {
            boolValueOf2 = null;
        } else {
            boolValueOf2 = Boolean.valueOf(c21505918zG.LJIILJJIL);
        }
        this.LJIJJLI = boolValueOf2;
        if (c21505918zG == null) {
            boolValueOf3 = null;
        } else {
            boolValueOf3 = Boolean.valueOf(c21505918zG.LJIJ);
        }
        this.LJJIIJ = boolValueOf3;
        if (c21505918zG == null) {
            c21503318yq = null;
        } else {
            c21503318yq = c21505918zG.LJIILL;
        }
        this.LJJI = c21503318yq;
        if (c21505918zG == null) {
            interfaceC21506018zH = null;
        } else {
            interfaceC21506018zH = c21505918zG.LJIILLIIL;
        }
        this.LJJIFFI = interfaceC21506018zH;
        if (c21505918zG != null) {
            map3 = c21505918zG.LJIIZILJ;
        }
        this.LJJIII = map3;
    }

    public static Map LIZIZ(String str, Map map) {
        Object obj;
        Object objCreateFailure;
        Object obj2 = null;
        if (map == null) {
            obj = null;
        } else {
            try {
                obj = map.get(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.ba.MannorContextHolder", "getAsMap", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (obj instanceof Map) {
            objCreateFailure = (Map) obj;
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (Map) obj2;
    }

    public final boolean LJFF(String str, String str2, String str3) {
        Map mapLIZIZ;
        Map mapLIZIZ2;
        if (str == null || (mapLIZIZ = LIZIZ(str, this.LIZLLL)) == null || (mapLIZIZ2 = LIZIZ(str2, mapLIZIZ)) == null || mapLIZIZ2.get(str3) == null) {
            return false;
        }
        return true;
    }
}
