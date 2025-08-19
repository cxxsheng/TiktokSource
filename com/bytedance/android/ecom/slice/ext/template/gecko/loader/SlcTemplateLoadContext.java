package com.bytedance.android.ecom.slice.ext.template.gecko.loader;

import X.C1528340plV;
import X.C1896860zLt;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SlcTemplateLoadContext {
    public static final /* synthetic */ KProperty[] LJIJI;
    public Map<String, ? extends Object> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(68));
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public String LJII;
    public String LJIIIIZZ;
    public volatile Response LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final String LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public C1896860zLt LJIJ;

    public final ArrayList<Function2<SlcTemplateLoadResult, SlcTemplateViewInfo, Unit>> LJFF() {
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LJIJI;
        return (ArrayList) lazy.getValue();
    }

    public final synchronized void LJIIIIZZ() {
        LJFF().clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcTemplateLoadContext.class), "listeners", "getListeners()Ljava/util/ArrayList;");
        Reflection.property1(propertyReference1Impl);
        LJIJI = new KProperty[]{propertyReference1Impl};
        new Object() { // from class: X.0CQQ
        };
    }

    public final String LJ() {
        String strValueOf;
        Response response = this.LJIIIZ;
        if (response != null && (strValueOf = String.valueOf(response.getVersion())) != null) {
            return strValueOf;
        }
        return "";
    }

    public final JSONObject LIZIZ() {
        try {
            JSONObject jSONObject = new JSONObject();
            Map<String, ? extends Object> map = this.LIZ;
            if (map != null) {
                jSONObject.put("custom_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
                return jSONObject;
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.loa.SlcTemplateLoadContext", "buildCommonExtraLog", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th, AFLambdaS335S0000000_37.get$arr$(67));
            return new JSONObject();
        }
    }

    public final String LJI() {
        ResourceFrom from;
        Response response = this.LJIIIZ;
        if (response != null && (from = response.getFrom()) != null) {
            int i = C1528340plV.LIZ[from.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return "MEMORY";
                        }
                        return "";
                    }
                    return "CDN";
                }
                return "GECKO";
            }
            return "BUILTIN";
        }
        return "";
    }

    public final Map<String, Object> LIZLLL() {
        String str;
        String string;
        Request request;
        List<FetcherType> fetcherSequence;
        HashMap map = new HashMap();
        Map<String, ? extends Object> map2 = this.LIZ;
        if (map2 != null) {
            map.put("custom_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2)));
        }
        if (this.LJI) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("success", str);
        map.put("is_preload", String.valueOf(this.LJIILJJIL));
        map.put("force_builtin", String.valueOf(this.LJFF));
        map.put("load_from", LJI());
        Response response = this.LJIIIZ;
        String str2 = "";
        if (response == null || (request = response.LJIILLIIL) == null || (fetcherSequence = request.getFetcherSequence()) == null || (string = fetcherSequence.toString()) == null) {
            string = "";
        }
        map.put("load_seq", string);
        map.put("gecko_version", LJ());
        String str3 = this.LJII;
        if (str3 == null) {
            str3 = "";
        }
        map.put("error_code", str3);
        String str4 = this.LJIIIIZZ;
        if (str4 != null) {
            str2 = str4;
        }
        map.put("error_msg", str2);
        map.put("parse_time", Long.valueOf(this.LJ));
        map.put("total_time", Long.valueOf(this.LIZLLL - this.LIZJ));
        map.put("is_gecko_parse_error_opt", Boolean.valueOf(this.LJIIJ));
        map.put("is_hit_builtin_opt", Boolean.valueOf(this.LJIIJJI));
        map.put("is_async_fetch", Boolean.valueOf(this.LJIIL));
        Response response2 = this.LJIIIZ;
        if (response2 != null) {
            map.put("gecko_error_code", String.valueOf(response2.getErrorInfo().getErrorCode()));
            map.put("gecko_error_msg", LIZJ(response2));
        }
        LIZ(map);
        return map;
    }

    public final void LIZ(Map<String, Object> map) {
        HashMap map2 = (HashMap) map;
        map2.put("biz", this.LJIILIIL);
        map2.put("template_name", this.LJIILLIIL);
        map2.put("template_ver", this.LJIIZILJ);
        map2.put("template_url", this.LJIILL);
        map2.put("platform", "android");
        map2.put("EVENT_PAGE_TECHNOLOGY", "Android");
        map2.put("slice_version", "2.24");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void LJII(Function2<? super SlcTemplateLoadResult, ? super SlcTemplateViewInfo, Unit> function2) {
        if (LJFF().contains(function2)) {
            LJFF().remove(LJFF().indexOf(function2));
        }
        LJFF().add(function2);
    }

    public static String LIZJ(Response response) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("res_error_msg", response.getErrorInfo().toString());
        jSONObject.put("net_library_error_code", String.valueOf(response.getErrorInfo().LIZIZ));
        jSONObject.put("http_status_code", String.valueOf(response.getErrorInfo().LIZJ));
        jSONObject.put("gecko_error_msg", response.getErrorInfo().LJIIIIZZ);
        jSONObject.put("builtin_error_msg", response.getErrorInfo().LJIIIZ);
        jSONObject.put("cdn_error_msg", response.getErrorInfo().LJIIJ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "geckoErrorMsg.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public SlcTemplateLoadContext(String str, boolean z, String str2, String str3, String str4, C1896860zLt c1896860zLt) {
        this.LJIILIIL = str;
        this.LJIILJJIL = z;
        this.LJIILL = str2;
        this.LJIILLIIL = str3;
        this.LJIIZILJ = str4;
        this.LJIJ = c1896860zLt;
    }
}
