package X;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder;

/* renamed from: X.0AKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265250AKy {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig.TempStateGlobalCondition LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig$TempStateGlobalCondition r2 = new com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig$TempStateGlobalCondition
            r2.<init>()
            X.0AKy r0 = com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder.meta_duration_gap
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.durationGap = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder.meta_ignore_strategy_types
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L31:
            r2.ignoreStrategyTypes = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder.meta_allow_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.allowCount = r0
        L47:
            return r2
        L48:
            java.util.List<java.lang.Integer> r0 = r2.ignoreStrategyTypes
            if (r0 != 0) goto L33
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265250AKy.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig$TempStateGlobalCondition");
    }
}
