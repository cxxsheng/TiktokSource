package X;

import com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider;

/* renamed from: X.0Ytx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C893060Ytx extends GenericDynamicDataProvider {
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object LJII(X.C893960YvP r6, com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r7) {
        /*
            r5 = this;
            java.lang.String r0 = "dynamicData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = 0
            if (r7 == 0) goto L5e
            com.ss.android.ugc.aweme.search.channelmob.ChannelLogData r0 = r7.getChannelLogData()
            if (r0 == 0) goto L50
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            com.ss.android.ugc.aweme.search.channelmob.ChannelLogData r0 = r7.getChannelLogData()
            X.C888350YmM.LIZ(r4, r0)
        L1a:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.settings.SearchLynxCardUGRouteOutSettings.LIZ
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp.LIZIZ
            if (r0 == 0) goto L44
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.settings.SearchLynxCardUGRouteOutSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L2c:
            if (r0 == 0) goto L43
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r6.LJ
            if (r1 == 0) goto L38
            java.lang.String r0 = "ug_route_out_params"
            java.lang.Object r3 = r1.get(r0)
        L38:
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L43
            if (r3 == 0) goto L43
            java.lang.String r0 = "biz_report_params"
            r4.put(r0, r3)
        L43:
            return r4
        L44:
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r1 = "search_lynx_ug_route_out"
            r0 = 1
            boolean r0 = r2.getBooleanValue(r1, r0)
            goto L2c
        L50:
            if (r7 == 0) goto L5e
            java.util.Map r0 = r7.getServerLogData()
            if (r0 == 0) goto L5e
            java.util.Map r4 = kotlin.collections.MapsKt.toMutableMap(r0)
            if (r4 != 0) goto L1a
        L5e:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C893060Ytx.LJII(X.0YvP, com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData):java.lang.Object");
    }
}
