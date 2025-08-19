package com.bytedance.android.dynamic;

import X.C949300ahZ;
import X.C950360ajH;
import X.InterfaceC948580agP;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes16.dex */
public final class UtilsReportKt {
    public static final void LIZ(String eventName, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", eventName), TuplesKt.to("params", params));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C949300ahZ.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(32));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    public static final void LIZIZ(String eventName, Map<String, Object> other_params, InterfaceC948580agP interfaceC948580agP) {
        String anchorId;
        String userId;
        String enterFromMerge;
        String anchorId2;
        String str;
        String enterMethod;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(other_params, "other_params");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? linkedHashMap = new LinkedHashMap();
        objectRef.element = linkedHashMap;
        String str2 = "";
        if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("anchor_id", anchorId);
        Map map = (Map) objectRef.element;
        if (interfaceC948580agP == null || (userId = interfaceC948580agP.getUserId()) == null) {
            userId = "";
        }
        C950360ajH.LJ(map, "user_id", userId);
        Map map2 = (Map) objectRef.element;
        if (interfaceC948580agP == null || (enterFromMerge = interfaceC948580agP.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        C950360ajH.LJ(map2, "enter_from_merge", enterFromMerge);
        Map map3 = (Map) objectRef.element;
        if (interfaceC948580agP != null && (enterMethod = interfaceC948580agP.getEnterMethod()) != null) {
            str2 = enterMethod;
        }
        C950360ajH.LJ(map3, "enter_method", str2);
        Map map4 = (Map) objectRef.element;
        String userId2 = null;
        if (interfaceC948580agP != null) {
            anchorId2 = interfaceC948580agP.getAnchorId();
            userId2 = interfaceC948580agP.getUserId();
        } else {
            anchorId2 = null;
        }
        if (Intrinsics.areEqual(anchorId2, userId2)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C950360ajH.LJ(map4, "is_anchor", str);
        C950360ajH.LIZIZ(other_params, new ALambdaS959S0100000_22(objectRef, (Ref.ObjectRef<Map<String, Object>>) 6));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", eventName), TuplesKt.to("params", objectRef.element));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C949300ahZ.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(33));
    }
}
