package X;

import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IRemoteCall;

/* renamed from: X.12RB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RB implements IRemoteCall {
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IRemoteCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void callRemote(org.json.JSONObject r6) throws org.json.JSONException {
        /*
            r5 = this;
            if (r6 == 0) goto L43
            java.lang.String r0 = "target"
            java.lang.String r1 = r6.optString(r0)
        L8:
            r3 = 1
            if (r1 == 0) goto L3b
            java.lang.String r0 = "onRtcNetworkQuality"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "didReceiveGroupChat"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3b
        L1b:
            boolean r0 = com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper.LIZ()
            if (r0 == 0) goto L38
            boolean r0 = com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper.LJIIIIZZ
            if (r0 == 0) goto L38
        L25:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "callFe:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.VBridgeLogger.d(r0)
        L38:
            if (r6 != 0) goto L45
            return
        L3b:
            boolean r0 = X.C12R8.LJIIJJI(r6)
            if (r0 != 0) goto L1b
            r3 = 0
            goto L25
        L43:
            r1 = 0
            goto L8
        L45:
            com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity r0 = X.C12R8.LIZJ
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.hamlet.impl.view.HamletMenuLynxView r2 = r0.d
            if (r2 == 0) goto L64
            com.bytedance.android.anniex.ui.AnnieXLynxView r0 = r2.d
            if (r0 != 0) goto L5a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ
            java.lang.String r1 = r2.a
            java.lang.String r0 = "LynxView has not been initialized!"
            com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZIZ(r1, r0)
        L5a:
            com.bytedance.android.anniex.ui.AnnieXLynxView r2 = r2.d
            if (r2 == 0) goto L64
            java.lang.String r1 = "HamletNativeEvent"
            r0 = 1
            r2.sendEvent(r1, r6, r0)
        L64:
            if (r3 != 0) goto L79
            boolean r0 = X.C12TL.LIZJ()
            if (r0 == 0) goto L79
            java.lang.String r4 = "Send"
            java.lang.String r3 = "FE"
            r2 = 0
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
            r0 = 1
            com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor.monitorVBridge(r0, r4, r3, r2, r1)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12RB.callRemote(org.json.JSONObject):void");
    }
}
