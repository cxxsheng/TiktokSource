package X;

import android.content.Context;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.bytedance.timon_monitor_api.pipeline.TrackerImplType;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;
import com.bytedance.timon_monitor_impl.call.stastics.ActionSender;
import com.bytedance.timon_monitor_impl.call.stastics.ApiStatisticsEventHandler;
import com.bytedance.timon_monitor_impl.call.stastics.ApiStatisticsEventHandlerV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iOJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244880iOJ implements TimonSystem {
    public final Context LIZ;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ApiStatisticSystem";
    }

    public C1244880iOJ(Context context) {
        this.LIZ = context;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C1244790iOA c1244790iOALIZ;
        Integer numValueOf;
        Integer numValueOf2;
        List<UIActionData> list;
        UIActionData uIActionData;
        Integer num;
        Map<String, Object> linkedHashMap;
        JSBInfoData jSBInfoData;
        String str;
        List<String> listSplit$default;
        int iIntValue;
        int iIntValue2;
        Integer second;
        Integer first;
        TrackerImplType trackerImplType;
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
        if (c0itfLIZLLL != null) {
            PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
            if (privacyEvent instanceof PrivacyEventLegacy) {
                c1244790iOALIZ = ApiStatisticsEventHandler.Companion.LIZ((PrivacyEventLegacy) privacyEvent, false);
            } else {
                C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(C1246130iQK.class);
                if (c0itfLIZLLL2 != null) {
                    c1244790iOALIZ = ApiStatisticsEventHandlerV2.Companion.LIZ(privacyEvent, (C1246130iQK) c0itfLIZLLL2, false);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                }
            }
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245170iOm.class);
            String str2 = null;
            if (!(c0itfLIZIZ instanceof C1245170iOm)) {
                c0itfLIZIZ = null;
            }
            C1245170iOm c1245170iOm = (C1245170iOm) c0itfLIZIZ;
            if (c1245170iOm != null) {
                numValueOf = Integer.valueOf(c1245170iOm.a);
            } else {
                numValueOf = null;
            }
            c1244790iOALIZ.LJJIJIIJI(numValueOf);
            C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245170iOm.class);
            if (!(c0itfLIZIZ2 instanceof C1245170iOm)) {
                c0itfLIZIZ2 = null;
            }
            C1245170iOm c1245170iOm2 = (C1245170iOm) c0itfLIZIZ2;
            if (c1245170iOm2 != null && (trackerImplType = c1245170iOm2.b) != null) {
                numValueOf2 = Integer.valueOf(trackerImplType.getType());
            } else {
                numValueOf2 = null;
            }
            c1244790iOALIZ.LJJIJIIJIL(numValueOf2);
            C0ITF c0itfLIZIZ3 = timonEntity.LIZIZ(C1244920iON.class);
            if (!(c0itfLIZIZ3 instanceof C1244920iON)) {
                c0itfLIZIZ3 = null;
            }
            C1244920iON c1244920iON = (C1244920iON) c0itfLIZIZ3;
            if (c1244920iON != null) {
                list = c1244920iON.a;
            } else {
                list = null;
            }
            c1244790iOALIZ.LJJJLIIL(list);
            C0ITF c0itfLIZIZ4 = timonEntity.LIZIZ(C1244920iON.class);
            if (!(c0itfLIZIZ4 instanceof C1244920iON)) {
                c0itfLIZIZ4 = null;
            }
            C1244920iON c1244920iON2 = (C1244920iON) c0itfLIZIZ4;
            if (c1244920iON2 != null) {
                uIActionData = c1244920iON2.b;
            } else {
                uIActionData = null;
            }
            c1244790iOALIZ.LJJJJI(uIActionData);
            C0ITF c0itfLIZIZ5 = timonEntity.LIZIZ(C1244970iOS.class);
            if ((c0itfLIZIZ5 instanceof C1244970iOS) && c0itfLIZIZ5 != null) {
                num = 0;
            } else {
                num = null;
            }
            c1244790iOALIZ.LJJJJJ(num);
            C0ITF c0itfLIZIZ6 = timonEntity.LIZIZ(C1244890iOK.class);
            if (!(c0itfLIZIZ6 instanceof C1244890iOK)) {
                c0itfLIZIZ6 = null;
            }
            C1244890iOK c1244890iOK = (C1244890iOK) c0itfLIZIZ6;
            if (c1244890iOK != null) {
                String str3 = c1244890iOK.a;
                if (str3 == null) {
                    str3 = "";
                }
                c1244790iOALIZ.LJJIIZI(str3);
                c1244790iOALIZ.LJJ(c1244890iOK.c);
                c1244790iOALIZ.LJJI(c1244890iOK.d);
                c1244790iOALIZ.LJJIFFI(c1244890iOK.e);
                Pair<Integer, Integer> pair = c1244890iOK.g;
                if (pair != null && (first = pair.getFirst()) != null) {
                    iIntValue = first.intValue();
                } else {
                    iIntValue = 0;
                }
                c1244790iOALIZ.LJJIJLIJ(iIntValue);
                Pair<Integer, Integer> pair2 = c1244890iOK.g;
                if (pair2 != null && (second = pair2.getSecond()) != null) {
                    iIntValue2 = second.intValue();
                } else {
                    iIntValue2 = 0;
                }
                c1244790iOALIZ.LJJIJL(iIntValue2);
            }
            if (c1244790iOALIZ.LJFF().length() > 0) {
                c1244790iOALIZ.LJJJJL("");
            }
            C0ITF c0itfLIZIZ7 = timonEntity.LIZIZ(C1244900iOL.class);
            if (!(c0itfLIZIZ7 instanceof C1244900iOL)) {
                c0itfLIZIZ7 = null;
            }
            C1244900iOL c1244900iOL = (C1244900iOL) c0itfLIZIZ7;
            if (c1244900iOL == null || (linkedHashMap = c1244900iOL.a) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            c1244790iOALIZ.LJJIIZ(linkedHashMap);
            C0ITF c0itfLIZIZ8 = timonEntity.LIZIZ(C1244890iOK.class);
            if (!(c0itfLIZIZ8 instanceof C1244890iOK)) {
                c0itfLIZIZ8 = null;
            }
            C1244890iOK c1244890iOK2 = (C1244890iOK) c0itfLIZIZ8;
            if (c1244890iOK2 != null) {
                jSBInfoData = c1244890iOK2.b;
            } else {
                jSBInfoData = null;
            }
            c1244790iOALIZ.LJJIJIL(jSBInfoData);
            C0ITF c0itfLIZIZ9 = timonEntity.LIZIZ(C1244890iOK.class);
            if (!(c0itfLIZIZ9 instanceof C1244890iOK)) {
                c0itfLIZIZ9 = null;
            }
            C1244890iOK c1244890iOK3 = (C1244890iOK) c0itfLIZIZ9;
            if (c1244890iOK3 != null) {
                str = c1244890iOK3.f;
            } else {
                str = null;
            }
            c1244790iOALIZ.LJJJJJL(str);
            C0ITF c0itfLIZIZ10 = timonEntity.LIZIZ(C1244940iOP.class);
            if (!(c0itfLIZIZ10 instanceof C1244940iOP)) {
                c0itfLIZIZ10 = null;
            }
            C1244940iOP c1244940iOP = (C1244940iOP) c0itfLIZIZ10;
            if (c1244940iOP != null) {
                c1244790iOALIZ.LJJIII(Long.valueOf(c1244940iOP.a));
                c1244790iOALIZ.LJJJLL(Boolean.valueOf(c1244940iOP.b));
            }
            if (C1244540iNl.LJ) {
                if (ArraysKt___ArraysKt.contains(new int[]{102600, 102601}, c1244790iOALIZ.LIZ())) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Object obj = c1244790iOALIZ.LJIILL().get("extra_parameter_permissions");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str4 = (String) obj;
                    if (str4 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                        for (String str5 : listSplit$default) {
                            if (linkedHashMap2.get(str5) == null) {
                                InterfaceC832770Weu interfaceC832770Weu = C1244820iOD.LIZ;
                                linkedHashMap2.put(str5, new C959060axJ(ApiStatisticsEventHandler.Companion.LIZIZ(C1244820iOD.LIZ(this.LIZ, str5)), 0));
                            }
                        }
                    }
                    c1244790iOALIZ.LJJIZ(linkedHashMap2);
                }
                if (ArraysKt___ArraysKt.contains(new int[]{102611, 102612}, c1244790iOALIZ.LIZ())) {
                    C0ITF c0itfLIZIZ11 = timonEntity.LIZIZ(C1244950iOQ.class);
                    if (!(c0itfLIZIZ11 instanceof C1244950iOQ)) {
                        c0itfLIZIZ11 = null;
                    }
                    C1244950iOQ c1244950iOQ = (C1244950iOQ) c0itfLIZIZ11;
                    if (c1244950iOQ != null) {
                        c1244790iOALIZ.LJJJJIZL(Long.valueOf(c1244950iOQ.b));
                        if (c1244950iOQ.a) {
                            c1244790iOALIZ.LJJIJ(Boolean.TRUE);
                        }
                    }
                }
            }
            C0ITF c0itfLIZIZ12 = timonEntity.LIZIZ(C1244930iOO.class);
            if (!(c0itfLIZIZ12 instanceof C1244930iOO)) {
                c0itfLIZIZ12 = null;
            }
            C1244930iOO c1244930iOO = (C1244930iOO) c0itfLIZIZ12;
            HandlerC1244670iNy handlerC1244670iNy = ActionSender.LIZ;
            if (c1244930iOO != null) {
                str2 = c1244930iOO.a;
            }
            C1244770iO8 c1244770iO8LIZ = ActionSender.LIZ(c1244790iOALIZ, str2);
            if (c1244930iOO == null) {
                timonEntity.LIZ(C1244930iOO.class, new C1244930iOO(c1244770iO8LIZ.LIZJ()));
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        C1244790iOA c1244790iOALIZ;
        Integer numValueOf;
        List<UIActionData> list;
        UIActionData uIActionData;
        Integer num;
        Map<String, Object> linkedHashMap;
        JSBInfoData jSBInfoData;
        String str;
        List<String> listSplit$default;
        int iIntValue;
        int iIntValue2;
        Integer second;
        Integer first;
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
        if (c0itfLIZLLL != null) {
            PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
            if (privacyEvent instanceof PrivacyEventLegacy) {
                c1244790iOALIZ = ApiStatisticsEventHandler.Companion.LIZ((PrivacyEventLegacy) privacyEvent, true);
            } else {
                C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(C1246130iQK.class);
                if (c0itfLIZLLL2 != null) {
                    c1244790iOALIZ = ApiStatisticsEventHandlerV2.Companion.LIZ(privacyEvent, (C1246130iQK) c0itfLIZLLL2, true);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                }
            }
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245170iOm.class);
            String str2 = null;
            if (!(c0itfLIZIZ instanceof C1245170iOm)) {
                c0itfLIZIZ = null;
            }
            C1245170iOm c1245170iOm = (C1245170iOm) c0itfLIZIZ;
            if (c1245170iOm != null) {
                numValueOf = Integer.valueOf(c1245170iOm.a);
            } else {
                numValueOf = null;
            }
            c1244790iOALIZ.LJJIJIIJI(numValueOf);
            C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1244920iON.class);
            if (!(c0itfLIZIZ2 instanceof C1244920iON)) {
                c0itfLIZIZ2 = null;
            }
            C1244920iON c1244920iON = (C1244920iON) c0itfLIZIZ2;
            if (c1244920iON != null) {
                list = c1244920iON.a;
            } else {
                list = null;
            }
            c1244790iOALIZ.LJJJLIIL(list);
            C0ITF c0itfLIZIZ3 = timonEntity.LIZIZ(C1244920iON.class);
            if (!(c0itfLIZIZ3 instanceof C1244920iON)) {
                c0itfLIZIZ3 = null;
            }
            C1244920iON c1244920iON2 = (C1244920iON) c0itfLIZIZ3;
            if (c1244920iON2 != null) {
                uIActionData = c1244920iON2.b;
            } else {
                uIActionData = null;
            }
            c1244790iOALIZ.LJJJJI(uIActionData);
            C0ITF c0itfLIZIZ4 = timonEntity.LIZIZ(C1244970iOS.class);
            if (!(c0itfLIZIZ4 instanceof C1244970iOS)) {
                c0itfLIZIZ4 = null;
            }
            if (c0itfLIZIZ4 != null) {
                num = 0;
            } else {
                num = null;
            }
            c1244790iOALIZ.LJJJJJ(num);
            C0ITF c0itfLIZIZ5 = timonEntity.LIZIZ(C1244890iOK.class);
            if (!(c0itfLIZIZ5 instanceof C1244890iOK)) {
                c0itfLIZIZ5 = null;
            }
            C1244890iOK c1244890iOK = (C1244890iOK) c0itfLIZIZ5;
            if (c1244890iOK != null) {
                String str3 = c1244890iOK.a;
                if (str3 == null) {
                    str3 = "";
                }
                c1244790iOALIZ.LJJIIZI(str3);
                c1244790iOALIZ.LJJ(c1244890iOK.c);
                c1244790iOALIZ.LJJI(c1244890iOK.d);
                c1244790iOALIZ.LJJIFFI(c1244890iOK.e);
                Pair<Integer, Integer> pair = c1244890iOK.g;
                if (pair != null && (first = pair.getFirst()) != null) {
                    iIntValue = first.intValue();
                } else {
                    iIntValue = 0;
                }
                c1244790iOALIZ.LJJIJLIJ(iIntValue);
                Pair<Integer, Integer> pair2 = c1244890iOK.g;
                if (pair2 != null && (second = pair2.getSecond()) != null) {
                    iIntValue2 = second.intValue();
                } else {
                    iIntValue2 = 0;
                }
                c1244790iOALIZ.LJJIJL(iIntValue2);
            }
            if (c1244790iOALIZ.LJFF().length() > 0) {
                c1244790iOALIZ.LJJJJL("");
            }
            C0ITF c0itfLIZIZ6 = timonEntity.LIZIZ(C1244900iOL.class);
            if (!(c0itfLIZIZ6 instanceof C1244900iOL)) {
                c0itfLIZIZ6 = null;
            }
            C1244900iOL c1244900iOL = (C1244900iOL) c0itfLIZIZ6;
            if (c1244900iOL == null || (linkedHashMap = c1244900iOL.a) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            c1244790iOALIZ.LJJIIZ(linkedHashMap);
            C0ITF c0itfLIZIZ7 = timonEntity.LIZIZ(C1244890iOK.class);
            if (!(c0itfLIZIZ7 instanceof C1244890iOK)) {
                c0itfLIZIZ7 = null;
            }
            C1244890iOK c1244890iOK2 = (C1244890iOK) c0itfLIZIZ7;
            if (c1244890iOK2 != null) {
                jSBInfoData = c1244890iOK2.b;
            } else {
                jSBInfoData = null;
            }
            c1244790iOALIZ.LJJIJIL(jSBInfoData);
            C0ITF c0itfLIZIZ8 = timonEntity.LIZIZ(C1244890iOK.class);
            if (!(c0itfLIZIZ8 instanceof C1244890iOK)) {
                c0itfLIZIZ8 = null;
            }
            C1244890iOK c1244890iOK3 = (C1244890iOK) c0itfLIZIZ8;
            if (c1244890iOK3 != null) {
                str = c1244890iOK3.f;
            } else {
                str = null;
            }
            c1244790iOALIZ.LJJJJJL(str);
            C0ITF c0itfLIZIZ9 = timonEntity.LIZIZ(C1244940iOP.class);
            if (!(c0itfLIZIZ9 instanceof C1244940iOP)) {
                c0itfLIZIZ9 = null;
            }
            C1244940iOP c1244940iOP = (C1244940iOP) c0itfLIZIZ9;
            if (c1244940iOP != null) {
                c1244790iOALIZ.LJJIII(Long.valueOf(c1244940iOP.a));
                c1244790iOALIZ.LJJJLL(Boolean.valueOf(c1244940iOP.b));
            }
            if (C1244540iNl.LJ) {
                if (ArraysKt___ArraysKt.contains(new int[]{102600, 102601}, c1244790iOALIZ.LIZ())) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Object obj = c1244790iOALIZ.LJIILL().get("extra_parameter_permissions");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str4 = (String) obj;
                    if (str4 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                        for (String str5 : listSplit$default) {
                            if (linkedHashMap2.get(str5) == null) {
                                InterfaceC832770Weu interfaceC832770Weu = C1244820iOD.LIZ;
                                linkedHashMap2.put(str5, new C959060axJ(ApiStatisticsEventHandler.Companion.LIZIZ(C1244820iOD.LIZ(this.LIZ, str5)), 0));
                            }
                        }
                    }
                    c1244790iOALIZ.LJJIZ(linkedHashMap2);
                }
                if (ArraysKt___ArraysKt.contains(new int[]{102611, 102612}, c1244790iOALIZ.LIZ())) {
                    C0ITF c0itfLIZIZ10 = timonEntity.LIZIZ(C1244950iOQ.class);
                    if (!(c0itfLIZIZ10 instanceof C1244950iOQ)) {
                        c0itfLIZIZ10 = null;
                    }
                    C1244950iOQ c1244950iOQ = (C1244950iOQ) c0itfLIZIZ10;
                    if (c1244950iOQ != null) {
                        c1244790iOALIZ.LJJJJIZL(Long.valueOf(c1244950iOQ.b));
                        if (c1244950iOQ.a) {
                            c1244790iOALIZ.LJJIJ(Boolean.TRUE);
                        }
                    }
                }
            }
            C0ITF c0itfLIZIZ11 = timonEntity.LIZIZ(C1244930iOO.class);
            if (!(c0itfLIZIZ11 instanceof C1244930iOO)) {
                c0itfLIZIZ11 = null;
            }
            C1244930iOO c1244930iOO = (C1244930iOO) c0itfLIZIZ11;
            HandlerC1244670iNy handlerC1244670iNy = ActionSender.LIZ;
            if (c1244930iOO != null) {
                str2 = c1244930iOO.a;
            }
            C1244770iO8 c1244770iO8LIZ = ActionSender.LIZ(c1244790iOALIZ, str2);
            if (c1244930iOO == null) {
                timonEntity.LIZ(C1244930iOO.class, new C1244930iOO(c1244770iO8LIZ.LIZJ()));
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
    }
}
