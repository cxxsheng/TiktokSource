package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.marketing.sdk.impl.data.ECMarketingDataCenter;
import com.bytedance.android.marketing.sdk.impl.data.RitDataWrapper;
import com.bytedance.android.marketing.sdk.impl.data.TrackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339101GaX {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function0<RitDataWrapper> LIZLLL;
    public C21238817xH LJ;
    public JSONObject LJFF;
    public Object LJI;
    public C0O8Y LJII;
    public C854300XWn LJIIIIZZ;
    public String LJIIIZ;

    public final RitDataWrapper LJIIIIZZ() {
        Function0<RitDataWrapper> function0 = this.LIZLLL;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public final View LJII() {
        View hybridView;
        C0O8Y c0o8y = this.LJII;
        if (c0o8y == null || (hybridView = c0o8y.getHybridView()) == null) {
            C854300XWn c854300XWn = this.LJIIIIZZ;
            if (c854300XWn != null) {
                return c854300XWn.getHybridView();
            }
            return null;
        }
        return hybridView;
    }

    public final JSONObject LJFF() {
        Map<String, C2339091GaW> map = ECMarketingDataCenter.LIZ;
        ServiceBuilder serviceBuilder = (ServiceBuilder) ((LinkedHashMap) ECMarketingDataCenter.LIZIZ).get(this.LIZ);
        if (serviceBuilder == null) {
            return new JSONObject();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(serviceBuilder.LJIIL);
        JSONObject jSONObjectLIZIZ = C2339251Gam.LIZIZ(linkedHashMap);
        if (jSONObjectLIZIZ == null) {
            return new JSONObject();
        }
        return jSONObjectLIZIZ;
    }

    public final boolean LJIIIZ() {
        String str;
        C21238817xH c21238817xH;
        RitDataWrapper ritDataWrapperLJIIIIZZ = LJIIIIZZ();
        if (ritDataWrapperLJIIIIZZ != null) {
            str = ritDataWrapperLJIIIIZZ.LIZLLL;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, this.LIZJ) && ((c21238817xH = this.LJ) == null || !Intrinsics.areEqual(c21238817xH.LIZLLL(), Boolean.TRUE))) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        String str;
        ViewParent parent;
        ViewGroup viewGroup;
        ViewParent parent2;
        ViewGroup viewGroup2;
        RitDataWrapper ritDataWrapperLJIIIIZZ = LJIIIIZZ();
        if (ritDataWrapperLJIIIIZZ != null) {
            str = ritDataWrapperLJIIIIZZ.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, this.LIZJ)) {
            C854300XWn c854300XWn = this.LJIIIIZZ;
            if (c854300XWn != null) {
                View hybridView = c854300XWn.getHybridView();
                if (hybridView != null) {
                    parent2 = hybridView.getParent();
                } else {
                    parent2 = null;
                }
                if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c854300XWn.getHybridView());
                }
                c854300XWn.release();
                this.LJIIIIZZ = null;
            }
            C0O8Y c0o8y = this.LJII;
            if (c0o8y != null) {
                View hybridView2 = c0o8y.getHybridView();
                if (hybridView2 != null) {
                    parent = hybridView2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0o8y.getHybridView());
                }
                c0o8y.release();
                this.LJII = null;
            }
        }
    }

    public final Activity LJ() {
        String str;
        Activity activity;
        RitDataWrapper ritDataWrapperInvoke;
        Activity activityLIZJ = C616710O0s.LIZJ();
        Map<String, ServiceBuilder> map = ECMarketingDataCenter.LIZIZ;
        Function0<RitDataWrapper> function0 = this.LIZLLL;
        if (function0 == null || (ritDataWrapperInvoke = function0.invoke()) == null || (str = ritDataWrapperInvoke.LIZ) == null) {
            str = "";
        }
        ServiceBuilder serviceBuilder = (ServiceBuilder) ((LinkedHashMap) map).get(str);
        if (serviceBuilder == null) {
            return activityLIZJ;
        }
        WeakReference<Activity> weakReference = serviceBuilder.LJ;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        Fragment fragment = serviceBuilder.LIZIZ;
        if (fragment != null) {
            return fragment.getActivity();
        }
        if (serviceBuilder.getActivity() != null) {
            return serviceBuilder.getActivity();
        }
        if (activity == null) {
            return activityLIZJ;
        }
        return activity;
    }

    public final Map<String, Object> LJI() {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("ec_marketing_biz_params", LJFF());
        pairArr[1] = TuplesKt.to("ec_marketing_ohr_info", C616710O0s.LIZIZ());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("native_show_pendant_time", Long.valueOf(System.currentTimeMillis()));
        JSONObject jSONObjectLIZIZ = C2339251Gam.LIZIZ(linkedHashMap);
        if (jSONObjectLIZIZ == null) {
            jSONObjectLIZIZ = new JSONObject();
        }
        pairArr[2] = TuplesKt.to("ec_marketing_extra_business_info", jSONObjectLIZIZ);
        pairArr[3] = TuplesKt.to("ec_marketing_page_id", this.LIZ);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final JSONObject LIZLLL() {
        String strLIZ;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        boolean z;
        Object objCreateFailure;
        RitDataWrapper ritDataWrapperInvoke;
        C2339091GaW c2339091GaW;
        TrackData trackData;
        RitDataWrapper ritDataWrapperLJIIIIZZ = LJIIIIZZ();
        ServiceBuilder serviceBuilder = (ServiceBuilder) ((LinkedHashMap) ECMarketingDataCenter.LIZIZ).get(this.LIZ);
        JSONObject jSONObject = null;
        if (serviceBuilder != null) {
            strLIZ = C2339071GaU.LIZ(serviceBuilder);
        } else {
            strLIZ = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("pageId", this.LIZ);
        jSONObject2.put("rit", this.LIZIZ);
        jSONObject2.put("compName", this.LIZJ);
        Gson gson = C496101pk.LIZ;
        C496101pk.LIZJ(jSONObject2, this.LJFF, true);
        jSONObject2.put("isDefaultView", LJIIIZ());
        if (ritDataWrapperLJIIIIZZ != null) {
            linkedHashMap = new LinkedHashMap();
            Map<String, ? extends Object> map = ritDataWrapperLJIIIIZZ.LIZIZ.LJI;
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            Map<String, ? extends Object> map2 = ritDataWrapperLJIIIIZZ.LJIIIIZZ;
            if (map2 != null) {
                linkedHashMap.putAll(map2);
            }
        } else {
            linkedHashMap = null;
        }
        jSONObject2.put("commonLogParams", C2339251Gam.LIZIZ(linkedHashMap));
        if (ritDataWrapperLJIIIIZZ != null) {
            linkedHashMap2 = new LinkedHashMap();
            Map<String, ? extends Object> map3 = ritDataWrapperLJIIIIZZ.LIZIZ.LJFF;
            if (map3 != null) {
                linkedHashMap2.putAll(map3);
            }
            Map<String, ? extends Object> map4 = ritDataWrapperLJIIIIZZ.LJII;
            if (map4 != null) {
                linkedHashMap2.putAll(map4);
            }
        } else {
            linkedHashMap2 = null;
        }
        jSONObject2.put("extraData", C2339251Gam.LIZIZ(linkedHashMap2));
        jSONObject2.put("customData", C2339251Gam.LIZIZ(this.LJI));
        if (strLIZ == null) {
            strLIZ = null;
        }
        if (strLIZ != null) {
            jSONObject2.put(strLIZ, ((LinkedHashMap) ECMarketingDataCenter.LJFF).get(strLIZ));
        }
        Function0<RitDataWrapper> function0 = this.LIZLLL;
        if (function0 != null && (ritDataWrapperInvoke = function0.invoke()) != null && (c2339091GaW = ritDataWrapperInvoke.LIZIZ) != null && (trackData = c2339091GaW.LJIIIIZZ) != null) {
            jSONObject2.put("trackData", C2339251Gam.LIZIZ(trackData));
        }
        if (ritDataWrapperLJIIIIZZ != null && Intrinsics.areEqual(ritDataWrapperLJIIIIZZ.LJIIIZ, "v4")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            JSONObject jSONObject3 = ritDataWrapperLJIIIIZZ.LJIIJ;
            if (jSONObject3 != null) {
                try {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                    if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                        objCreateFailure = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.ut.GsonUtil", "cop", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JSONObject jSONObject4 = (JSONObject) objCreateFailure;
                if (jSONObject4 != null) {
                    jSONObject4.remove("extra_data");
                    jSONObject4.remove("common_log_params");
                    jSONObject4.remove("view_config");
                    jSONObject = jSONObject4;
                }
            }
            if (jSONObject != null) {
                C496101pk.LIZJ(jSONObject2, jSONObject, true);
            }
        }
        return jSONObject2;
    }

    public final void LJIILJJIL(boolean z) {
        if (z) {
            View viewLJII = LJII();
            if (viewLJII != null) {
                viewLJII.setVisibility(0);
                return;
            }
            return;
        }
        View viewLJII2 = LJII();
        if (viewLJII2 == null) {
            return;
        }
        viewLJII2.setVisibility(8);
    }

    public final void LJIIJJI(String schema) {
        InterfaceC2339261Gan interfaceC2339261Gan;
        IECHostALogService iECHostALogService = C2339241Gal.LIZ;
        String rit = this.LIZIZ;
        String component = this.LIZJ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(rit, "rit");
        Intrinsics.checkNotNullParameter(component, "component");
        C2339241Gal.LIZIZ("[LYNXLIFECYCLE][LOADVIEW]");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema ==>  ");
        sb.append(schema);
        C2339241Gal.LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("rit ==>  ");
        sb2.append(rit);
        C2339241Gal.LIZIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("component ==>  ");
        sb3.append(component);
        C2339241Gal.LIZIZ(StringBuilderCache.release(sb3));
        String pageId = this.LIZ;
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Map<String, InterfaceC2339261Gan> map = C11I0.LIZ;
        if (map.containsKey(pageId) && (interfaceC2339261Gan = (InterfaceC2339261Gan) ((LinkedHashMap) map).get(pageId)) != null) {
            interfaceC2339261Gan.LIZIZ(this.LIZIZ, this.LIZJ);
        }
    }

    public final String LIZ(String str) {
        String str2;
        boolean z;
        String strLIZLLL;
        String str3;
        Map<String, Object> map;
        RitDataWrapper ritDataWrapperInvoke;
        try {
            JSONObject jSONObject = new JSONObject();
            RitDataWrapper ritDataWrapperLJIIIIZZ = LJIIIIZZ();
            if (ritDataWrapperLJIIIIZZ != null) {
                str2 = ritDataWrapperLJIIIIZZ.LIZ;
            } else {
                str2 = null;
            }
            jSONObject.put("pageId", str2);
            jSONObject.put("rit", this.LIZIZ);
            jSONObject.put("compName", this.LIZJ);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            String strLIZ = C028A.LIZ(str);
            boolean z2 = false;
            if (strLIZ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                strLIZLLL = str;
            } else {
                String strLIZIZ = C5803027y.LIZIZ(strLIZ, "ecm_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                strLIZLLL = C5803027y.LIZLLL(C5803027y.LIZLLL(str, "url", strLIZIZ), "surl", strLIZIZ);
            }
            String strLIZIZ2 = C5803027y.LIZIZ(strLIZLLL, "ecm_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Map<String, ServiceBuilder> map2 = ECMarketingDataCenter.LIZIZ;
            Function0<RitDataWrapper> function0 = this.LIZLLL;
            if (function0 == null || (ritDataWrapperInvoke = function0.invoke()) == null || (str3 = ritDataWrapperInvoke.LIZ) == null) {
                str3 = "";
            }
            ServiceBuilder serviceBuilder = (ServiceBuilder) ((LinkedHashMap) map2).get(str3);
            if (serviceBuilder != null && (map = serviceBuilder.LJIIL) != null && (!map.isEmpty())) {
                z2 = true;
            }
            if (z2) {
                return C5803027y.LIZIZ(C5803027y.LIZIZ(strLIZIZ2, "ec_marketing_biz_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJFF())), "ec_marketing_ohr_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C616710O0s.LIZIZ()));
            }
            return strLIZIZ2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.dat.com48", "buecmsc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }

    public final void LJIILIIL(Object obj, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C0O8Y c0o8y = this.LJII;
        if (c0o8y != null) {
            c0o8y.LIZIZ(eventName, obj);
        }
        C854300XWn c854300XWn = this.LJIIIIZZ;
        if (c854300XWn != null) {
            c854300XWn.LIZJ(eventName, obj);
        }
    }

    public final void LJIIJ(String str, String str2) {
        InterfaceC2339261Gan interfaceC2339261Gan;
        IECHostALogService iECHostALogService = C2339241Gal.LIZ;
        C2339241Gal.LJ(str, this.LIZIZ, this.LIZJ, str2);
        String pageId = this.LIZ;
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Map<String, InterfaceC2339261Gan> map = C11I0.LIZ;
        if (map.containsKey(pageId) && (interfaceC2339261Gan = (InterfaceC2339261Gan) ((LinkedHashMap) map).get(pageId)) != null) {
            interfaceC2339261Gan.LIZ(str2);
        }
    }

    public C2339101GaX(String pageId, String rit, String compName, Function0<RitDataWrapper> function0) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(rit, "rit");
        Intrinsics.checkNotNullParameter(compName, "compName");
        this.LIZ = pageId;
        this.LIZIZ = rit;
        this.LIZJ = compName;
        this.LIZLLL = function0;
        this.LJIIIZ = "";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(8:65|(1:67)|(7:69|(1:71)|72|(1:74)(1:85)|(1:84)(1:78)|79|(2:81|(3:246|92|(1:(5:106|108|(3:120|(2:122|(1:128))|129)(3:111|(4:113|(1:115)|116|(1:118))|119)|130|(3:139|(1:150)(2:145|(1:151)(1:149))|(2:153|(1:155))(2:156|(7:(2:159|(1:161)(1:163))|162|(1:165)(3:181|182|(4:184|(2:(1:187)|193)(1:192)|194|197))|189|(1:191)(0)|194|197)(6:166|(5:168|(1:172)|(2:174|(1:176)(1:178))|177|(2:180|188)(0))|189|(0)(0)|194|197)))(3:134|(0)(1:138)|(0)(0)))(6:97|(1:107)(0)|108|(0)(0)|130|(3:132|139|(3:141|150|(0)(0))(0))(0))))(2:198|(4:200|(1:202)(1:213)|203|(4:205|(1:209)|(1:211)|212)(3:214|(1:216)|217))))(4:218|(1:220)|(1:222)|223))(1:86)|247|87|72|(0)(0)|(4:76|84|79|(0)(0))(0))(1:90)|91|(0)(0)|247|87|72|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x010a, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x010b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.b.a.mar.sd.im.dat.com48", "gur", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015d A[Catch: all -> 0x02b8, TRY_ENTER, TryCatch #2 {all -> 0x02b8, blocks: (B:92:0x011e, B:95:0x0126, B:97:0x012c, B:99:0x013c, B:101:0x0144, B:103:0x014c, B:111:0x015d, B:113:0x0161, B:115:0x017c, B:116:0x017f, B:118:0x018a, B:119:0x018d, B:130:0x01c0, B:132:0x01c6, B:134:0x01ca, B:136:0x01d0, B:138:0x01d4, B:153:0x020f, B:155:0x0214, B:156:0x0219, B:159:0x0221, B:161:0x0227, B:162:0x0229, B:165:0x0247, B:189:0x02a2, B:191:0x02a7, B:194:0x02b4, B:182:0x028f, B:184:0x0295, B:193:0x02af, B:166:0x024b, B:168:0x0255, B:170:0x025d, B:172:0x0261, B:174:0x0266, B:176:0x026c, B:177:0x026e, B:188:0x029f, B:139:0x01db, B:141:0x01e1, B:143:0x01e7, B:145:0x01ef, B:147:0x01f5, B:149:0x01fb, B:150:0x0202, B:120:0x0192, B:122:0x0196, B:124:0x01ab, B:126:0x01b3, B:128:0x01b9, B:129:0x01bc), top: B:246:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0192 A[Catch: all -> 0x02b8, TryCatch #2 {all -> 0x02b8, blocks: (B:92:0x011e, B:95:0x0126, B:97:0x012c, B:99:0x013c, B:101:0x0144, B:103:0x014c, B:111:0x015d, B:113:0x0161, B:115:0x017c, B:116:0x017f, B:118:0x018a, B:119:0x018d, B:130:0x01c0, B:132:0x01c6, B:134:0x01ca, B:136:0x01d0, B:138:0x01d4, B:153:0x020f, B:155:0x0214, B:156:0x0219, B:159:0x0221, B:161:0x0227, B:162:0x0229, B:165:0x0247, B:189:0x02a2, B:191:0x02a7, B:194:0x02b4, B:182:0x028f, B:184:0x0295, B:193:0x02af, B:166:0x024b, B:168:0x0255, B:170:0x025d, B:172:0x0261, B:174:0x0266, B:176:0x026c, B:177:0x026e, B:188:0x029f, B:139:0x01db, B:141:0x01e1, B:143:0x01e7, B:145:0x01ef, B:147:0x01f5, B:149:0x01fb, B:150:0x0202, B:120:0x0192, B:122:0x0196, B:124:0x01ab, B:126:0x01b3, B:128:0x01b9, B:129:0x01bc), top: B:246:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01db A[Catch: all -> 0x02b8, TryCatch #2 {all -> 0x02b8, blocks: (B:92:0x011e, B:95:0x0126, B:97:0x012c, B:99:0x013c, B:101:0x0144, B:103:0x014c, B:111:0x015d, B:113:0x0161, B:115:0x017c, B:116:0x017f, B:118:0x018a, B:119:0x018d, B:130:0x01c0, B:132:0x01c6, B:134:0x01ca, B:136:0x01d0, B:138:0x01d4, B:153:0x020f, B:155:0x0214, B:156:0x0219, B:159:0x0221, B:161:0x0227, B:162:0x0229, B:165:0x0247, B:189:0x02a2, B:191:0x02a7, B:194:0x02b4, B:182:0x028f, B:184:0x0295, B:193:0x02af, B:166:0x024b, B:168:0x0255, B:170:0x025d, B:172:0x0261, B:174:0x0266, B:176:0x026c, B:177:0x026e, B:188:0x029f, B:139:0x01db, B:141:0x01e1, B:143:0x01e7, B:145:0x01ef, B:147:0x01f5, B:149:0x01fb, B:150:0x0202, B:120:0x0192, B:122:0x0196, B:124:0x01ab, B:126:0x01b3, B:128:0x01b9, B:129:0x01bc), top: B:246:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0202 A[Catch: all -> 0x02b8, TryCatch #2 {all -> 0x02b8, blocks: (B:92:0x011e, B:95:0x0126, B:97:0x012c, B:99:0x013c, B:101:0x0144, B:103:0x014c, B:111:0x015d, B:113:0x0161, B:115:0x017c, B:116:0x017f, B:118:0x018a, B:119:0x018d, B:130:0x01c0, B:132:0x01c6, B:134:0x01ca, B:136:0x01d0, B:138:0x01d4, B:153:0x020f, B:155:0x0214, B:156:0x0219, B:159:0x0221, B:161:0x0227, B:162:0x0229, B:165:0x0247, B:189:0x02a2, B:191:0x02a7, B:194:0x02b4, B:182:0x028f, B:184:0x0295, B:193:0x02af, B:166:0x024b, B:168:0x0255, B:170:0x025d, B:172:0x0261, B:174:0x0266, B:176:0x026c, B:177:0x026e, B:188:0x029f, B:139:0x01db, B:141:0x01e1, B:143:0x01e7, B:145:0x01ef, B:147:0x01f5, B:149:0x01fb, B:150:0x0202, B:120:0x0192, B:122:0x0196, B:124:0x01ab, B:126:0x01b3, B:128:0x01b9, B:129:0x01bc), top: B:246:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020f A[Catch: all -> 0x02b8, TryCatch #2 {all -> 0x02b8, blocks: (B:92:0x011e, B:95:0x0126, B:97:0x012c, B:99:0x013c, B:101:0x0144, B:103:0x014c, B:111:0x015d, B:113:0x0161, B:115:0x017c, B:116:0x017f, B:118:0x018a, B:119:0x018d, B:130:0x01c0, B:132:0x01c6, B:134:0x01ca, B:136:0x01d0, B:138:0x01d4, B:153:0x020f, B:155:0x0214, B:156:0x0219, B:159:0x0221, B:161:0x0227, B:162:0x0229, B:165:0x0247, B:189:0x02a2, B:191:0x02a7, B:194:0x02b4, B:182:0x028f, B:184:0x0295, B:193:0x02af, B:166:0x024b, B:168:0x0255, B:170:0x025d, B:172:0x0261, B:174:0x0266, B:176:0x026c, B:177:0x026e, B:188:0x029f, B:139:0x01db, B:141:0x01e1, B:143:0x01e7, B:145:0x01ef, B:147:0x01f5, B:149:0x01fb, B:150:0x0202, B:120:0x0192, B:122:0x0196, B:124:0x01ab, B:126:0x01b3, B:128:0x01b9, B:129:0x01bc), top: B:246:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0219 A[Catch: all -> 0x02b8, TryCatch #2 {all -> 0x02b8, blocks: (B:92:0x011e, B:95:0x0126, B:97:0x012c, B:99:0x013c, B:101:0x0144, B:103:0x014c, B:111:0x015d, B:113:0x0161, B:115:0x017c, B:116:0x017f, B:118:0x018a, B:119:0x018d, B:130:0x01c0, B:132:0x01c6, B:134:0x01ca, B:136:0x01d0, B:138:0x01d4, B:153:0x020f, B:155:0x0214, B:156:0x0219, B:159:0x0221, B:161:0x0227, B:162:0x0229, B:165:0x0247, B:189:0x02a2, B:191:0x02a7, B:194:0x02b4, B:182:0x028f, B:184:0x0295, B:193:0x02af, B:166:0x024b, B:168:0x0255, B:170:0x025d, B:172:0x0261, B:174:0x0266, B:176:0x026c, B:177:0x026e, B:188:0x029f, B:139:0x01db, B:141:0x01e1, B:143:0x01e7, B:145:0x01ef, B:147:0x01f5, B:149:0x01fb, B:150:0x0202, B:120:0x0192, B:122:0x0196, B:124:0x01ab, B:126:0x01b3, B:128:0x01b9, B:129:0x01bc), top: B:246:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02a7 A[Catch: all -> 0x02b8, TryCatch #2 {all -> 0x02b8, blocks: (B:92:0x011e, B:95:0x0126, B:97:0x012c, B:99:0x013c, B:101:0x0144, B:103:0x014c, B:111:0x015d, B:113:0x0161, B:115:0x017c, B:116:0x017f, B:118:0x018a, B:119:0x018d, B:130:0x01c0, B:132:0x01c6, B:134:0x01ca, B:136:0x01d0, B:138:0x01d4, B:153:0x020f, B:155:0x0214, B:156:0x0219, B:159:0x0221, B:161:0x0227, B:162:0x0229, B:165:0x0247, B:189:0x02a2, B:191:0x02a7, B:194:0x02b4, B:182:0x028f, B:184:0x0295, B:193:0x02af, B:166:0x024b, B:168:0x0255, B:170:0x025d, B:172:0x0261, B:174:0x0266, B:176:0x026c, B:177:0x026e, B:188:0x029f, B:139:0x01db, B:141:0x01e1, B:143:0x01e7, B:145:0x01ef, B:147:0x01f5, B:149:0x01fb, B:150:0x0202, B:120:0x0192, B:122:0x0196, B:124:0x01ab, B:126:0x01b3, B:128:0x01b9, B:129:0x01bc), top: B:246:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(final X.C2339101GaX r13, java.lang.String r14, java.lang.Object r15, X.InterfaceC618620O8b r16, java.lang.String r17, int r18) {
        /*
            Method dump skipped, instructions count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2339101GaX.LJIIL(X.1GaX, java.lang.String, java.lang.Object, X.0O8b, java.lang.String, int):void");
    }

    public static Map LIZIZ(String str, String str2, String str3, String str4, String str5, Integer num, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("pageId", str);
        }
        if (str2 != null) {
            linkedHashMap.put("rit", str2);
        }
        if (str3 != null) {
            linkedHashMap.put("compName", str3);
        }
        if (str4 != null) {
            linkedHashMap.put("schema", str4);
        }
        if (str5 != null) {
            linkedHashMap.put("url", str5);
        }
        if (num != null) {
            linkedHashMap.put("status", Integer.valueOf(num.intValue()));
        }
        if (map != null) {
            linkedHashMap.put("initialData", map);
        }
        return linkedHashMap;
    }
}
