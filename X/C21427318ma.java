package X;

import com.GlobalProxyLancet;
import com.bytedance.android.atm.api.model.trackconfig.TrackConfig;
import com.bytedance.android.atm.api.model.trackconfig.TrackContent;
import com.bytedance.android.atm.impl.log.ALogProxyImpl;
import com.bytedance.android.atm.impl.sampling.SamplingMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.random.Random;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21427318ma implements InterfaceC21427718me {
    public static final /* synthetic */ KProperty[] LIZJ;
    public static final HashMap<String, InterfaceC21427718me> LIZLLL;
    public static final C21426018mN LJ;
    public final C0MI2 LIZ;
    public final C21426318mQ LIZIZ;

    @Override // X.InterfaceC21426118mO
    public final List<TrackConfig> LIZ() {
        return ((InterfaceC21426118mO) this.LIZIZ.getValue(this, LIZJ[1])).LIZ();
    }

    @Override // X.InterfaceC21427518mc
    public final Map<String, Object> getBusinessData() {
        return ((InterfaceC21427518mc) this.LIZ.getValue(this, LIZJ[0])).getBusinessData();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21427318ma.class, "businessDataStore", "getBusinessDataStore()Lcom/bytedance/android/atm/api/datastore/IBusinessDataStore;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21427318ma.class, "trackConfigDataStore", "getTrackConfigDataStore()Lcom/bytedance/android/atm/api/datastore/ITrackConfigDataStore;", 0);
        Reflection.property1(propertyReference1Impl2);
        LIZJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LJ = new C21426018mN();
        LIZLLL = new HashMap<>();
    }

    @Override // X.InterfaceC21426118mO
    public final void LIZIZ(List<TrackConfig> trackConfig) {
        Intrinsics.checkNotNullParameter(trackConfig, "trackConfig");
        ((InterfaceC21426118mO) this.LIZIZ.getValue(this, LIZJ[1])).LIZIZ(trackConfig);
    }

    public C21427318ma(String eventName) {
        CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = new C0MI2(eventName, scope);
        this.LIZIZ = new C21426318mQ(eventName, scope);
    }

    @Override // X.InterfaceC21427718me
    public final boolean onHookEvent(C824510WFy atmLancetModel) throws JSONException {
        Object next;
        Object objCreateFailure;
        boolean z;
        Map<String, Object> add;
        Map<String, Object> update;
        Map<String, Object> add2;
        Map<String, Object> update2;
        boolean z2;
        boolean z3;
        String str;
        Intrinsics.checkNotNullParameter(atmLancetModel, "atmLancetModel");
        Iterator<T> it = LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C21428118mi.LJI(((TrackConfig) next).getRules(), atmLancetModel.LIZIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TrackConfig trackConfig = (TrackConfig) next;
        if (trackConfig == null) {
            return false;
        }
        String str2 = atmLancetModel.LIZ;
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        String str3 = "";
        if (interfaceC547201xz != null) {
            HashMap map = new HashMap();
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            map.put("event_name", str);
            map.put("track_config", trackConfig.toString());
            String strName = C21426418mR.LIZ.name();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
            if (strName != null) {
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                map.put("source", lowerCase);
                interfaceC547201xz.LIZ("spider_atm_hook_event_matched", map);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        Lazy lazy = ALogProxyImpl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eventName: ");
        sb.append(str2);
        sb.append(", trackConfig: ");
        sb.append(trackConfig);
        ALogProxyImpl.LIZIZ("Spider_ATM_SDK_Track_Config_Rule_Matched", StringBuilderCache.release(sb));
        int samplingMethod = trackConfig.getSamplingMethod();
        float samplingRate = trackConfig.getSamplingRate();
        SamplingMethod.Companion.getClass();
        SamplingMethod[] samplingMethodArrValues = SamplingMethod.values();
        int length = samplingMethodArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                SamplingMethod samplingMethod2 = samplingMethodArrValues[i];
                if (samplingMethod2.getValue() == samplingMethod) {
                    if (C21427418mb.LIZ[samplingMethod2.ordinal()] == 1) {
                        C21427618md c21427618md = new C21427618md(samplingRate);
                        String str4 = atmLancetModel.LIZ;
                        float f = c21427618md.LIZ;
                        if (f >= 0.0f && f < 1.0f) {
                            float fNextFloat = Random.Default.nextFloat();
                            float f2 = c21427618md.LIZ;
                            InterfaceC547201xz interfaceC547201xz2 = C21428418ml.LIZJ;
                            if (interfaceC547201xz2 != null) {
                                HashMap map2 = new HashMap();
                                if (str4 != null) {
                                    str3 = str4;
                                }
                                map2.put("event_name", str3);
                                map2.put("sampling_rate", Float.valueOf(f2));
                                map2.put("random_value", Float.valueOf(fNextFloat));
                                if (fNextFloat >= f2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                map2.put("is_hit", Boolean.valueOf(z3));
                                interfaceC547201xz2.LIZ("spider_atm_hook_event_sampling", map2);
                            }
                            Lazy lazy2 = ALogProxyImpl.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("simplingRate: ");
                            sb2.append(f2);
                            sb2.append(", random value: ");
                            sb2.append(fNextFloat);
                            sb2.append(", isHit: ");
                            if (fNextFloat >= f2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            sb2.append(z2);
                            ALogProxyImpl.LIZIZ("Spider_ATM_SDK_Track_Config_Event_Sampling", StringBuilderCache.release(sb2));
                            if (fNextFloat >= c21427618md.LIZ) {
                                return true;
                            }
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        try {
            objCreateFailure = new JSONObject(getBusinessData());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat17.CombinedDataStore", "onHookEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            TrackContent content = trackConfig.getContent();
            if (content != null) {
                add = content.getAdd();
            } else {
                add = null;
            }
            C21428118mi.LIZLLL(add, false);
            TrackContent content2 = trackConfig.getContent();
            if (content2 != null) {
                update = content2.getUpdate();
            } else {
                update = null;
            }
            C21428118mi.LIZLLL(update, false);
            TrackContent content3 = trackConfig.getContent();
            if (content3 != null) {
                add2 = content3.getAdd();
            } else {
                add2 = null;
            }
            C21428118mi.LIZJ(add2, jSONObject, false);
            TrackContent content4 = trackConfig.getContent();
            if (content4 != null) {
                update2 = content4.getUpdate();
            } else {
                update2 = null;
            }
            C21428118mi.LIZJ(update2, jSONObject, false);
        }
        TrackContent content5 = trackConfig.getContent();
        if (content5 != null) {
            C21428118mi.LIZ(content5.getAdd(), atmLancetModel.LIZIZ, false);
            C21428118mi.LJIIJ(content5.getUpdate(), atmLancetModel.LIZIZ, false);
            List<String> remove = content5.getRemove();
            JSONObject jSONObject2 = atmLancetModel.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("remove list: ");
            sb3.append(remove);
            sb3.append(", ext: ");
            sb3.append(jSONObject2);
            C21426418mR.LJII("remove", StringBuilderCache.release(sb3));
            if (remove != null && !remove.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z && jSONObject2 != null) {
                Iterator<String> it2 = remove.iterator();
                while (it2.hasNext()) {
                    C21428118mi.LJII(StringsKt__StringsKt.split$default((CharSequence) it2.next(), new String[]{"."}, false, 0, 6, (Object) null), jSONObject2);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "ext.toString()");
                C21426418mR.LJI("remove", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            C21430018n1 c21430018n1 = C21428418ml.LIZLLL;
            if (c21430018n1 != null && c21430018n1.LIZIZ()) {
                Map<String, Object> copy = content5.getCopy();
                JSONObject jSONObject3 = atmLancetModel.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("copy rule: ");
                sb4.append(copy);
                sb4.append(", ext: ");
                sb4.append(jSONObject3);
                C21426418mR.LJII("copy", StringBuilderCache.release(sb4));
                if (copy != null && !copy.isEmpty() && jSONObject3 != null) {
                    C21428118mi.LIZLLL(copy, false);
                    Object obj = copy.get("label");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    Object obj2 = copy.get("tag");
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    Object obj3 = copy.get("refer");
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    Object objValueOf = copy.get("is_ad_event");
                    if (!(objValueOf instanceof String) || objValueOf == null) {
                        Object obj4 = copy.get("is_ad_event");
                        if (!(obj4 instanceof Boolean)) {
                            obj4 = null;
                        }
                        objValueOf = String.valueOf(obj4);
                    }
                    C21428118mi.LJ(copy, jSONObject3);
                    if (Intrinsics.areEqual(objValueOf, "true")) {
                        if (copy.get("ad_extra_data") == null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<String, Object> entry : copy.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (!Intrinsics.areEqual(key, "label") && !Intrinsics.areEqual(key, "tag") && !Intrinsics.areEqual(key, "refer") && !Intrinsics.areEqual(key, "is_ad_event")) {
                                    linkedHashMap.put(key, value);
                                }
                            }
                            if (TypeIntrinsics.isMutableMap(copy)) {
                                copy.clear();
                            }
                            if (TypeIntrinsics.isMutableMap(copy)) {
                                copy.put("label", obj);
                                copy.put("tag", obj2);
                                copy.put("refer", obj3);
                                copy.put("ad_extra_data", linkedHashMap);
                            }
                        }
                        C21428118mi.LJIIIIZZ(copy);
                    } else {
                        if (TypeIntrinsics.isMutableMap(copy)) {
                            copy.put("spider_unique_event_name", obj);
                        }
                        C21428118mi.LJIIIZ(copy);
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "ext.toString()");
                    C21426418mR.LJI("copy", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC21427518mc
    public final void LIZJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((InterfaceC21427518mc) this.LIZ.getValue(this, LIZJ[0])).LIZJ(obj, key);
    }

    @Override // X.InterfaceC21427518mc
    public final void LIZLLL(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((InterfaceC21427518mc) this.LIZ.getValue(this, LIZJ[0])).LIZLLL(obj, key);
    }
}
