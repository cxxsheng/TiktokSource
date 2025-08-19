package X;

import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0wzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806270wzm implements BdpShareCallback {
    public final BdpShareCallback LIZ;
    public final BdpAppContext LIZIZ;
    public String LIZJ;

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onCancel(String str) {
        C482310Ip0.LJJIL(this.LIZIZ, "close", this.LIZJ);
        this.LIZ.onCancel(str);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onProcess(BdpShareCallback.ProcessResult processResult) {
        Intrinsics.checkNotNullParameter(processResult, "processResult");
        this.LIZ.onProcess(processResult);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onFail(String str, JSONArray jSONArray) {
        C482310Ip0.LJJIL(this.LIZIZ, "fail", this.LIZJ);
        this.LIZ.onFail(str, jSONArray);
    }

    public C1806270wzm(BdpShareCallback shareCallback, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = shareCallback;
        this.LIZIZ = appContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess(java.lang.String r12, org.json.JSONArray r13) {
        /*
            r11 = this;
            if (r12 == 0) goto Laa
            java.lang.String r9 = "1"
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "tra2d"
            java.lang.String r1 = "c.mi.me.m.ms.ims9"
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L16
            r0.<init>(r12)     // Catch: org.json.JSONException -> L16
            goto L1e
        L16:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r3, r9)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L1f
        L1e:
            r5 = r0
        L1f:
            java.lang.String r0 = "data"
            org.json.JSONArray r4 = r5.optJSONArray(r0)
            com.byted.mgl.merge.service.api.share.ShareImCallbackInfo$Companion r0 = com.byted.mgl.merge.service.api.share.ShareImCallbackInfo.Companion
            boolean r0 = r0.isInviteChannel(r5)
            if (r0 == 0) goto Laa
            if (r4 == 0) goto Laa
            int r0 = r4.length()
            if (r0 <= 0) goto Laa
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r11.LIZIZ
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            boolean r10 = r0.isInnerApp()
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r11.LIZIZ
            r0.getApplicationContext()
            r7 = 2
            java.lang.Enum[] r8 = new java.lang.Enum[r7]
            com.minigame.merge.miniapp.settings.keys.GameSettings r0 = com.minigame.merge.miniapp.settings.keys.GameSettings.MGL_INVITE_INFO
            r4 = 0
            r8[r4] = r0
            com.minigame.merge.miniapp.settings.keys.GameSettings$InviteConfigResult r0 = com.minigame.merge.miniapp.settings.keys.GameSettings.InviteConfigResult.INVITE_CALLBACK_UID
            r6 = 1
            r8[r6] = r0
            org.json.JSONArray r8 = X.C485420Iu1.LIZJ(r8)
            if (r8 == 0) goto L6e
            int r0 = r8.length()
            if (r0 != 0) goto L6e
            org.json.JSONArray r8 = new org.json.JSONArray     // Catch: org.json.JSONException -> L65
            java.lang.String r0 = "[\"tt943ee2830b056c3e\"]"
            r8.<init>(r0)     // Catch: org.json.JSONException -> L65
            goto L6e
        L65:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r3, r9)
            org.json.JSONArray r8 = new org.json.JSONArray
            r8.<init>()
        L6e:
            r12 = 0
            if (r8 == 0) goto Lbc
            int r0 = r8.length()
            if (r0 <= 0) goto Lbc
            int r3 = r8.length()
            r2 = 0
        L7c:
            if (r2 >= r3) goto Lbc
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getString(r8, r2)
            if (r1 == 0) goto Lb9
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r11.LIZIZ
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            if (r0 != 0) goto L92
            java.lang.String r0 = ""
        L92:
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r7, r12)
            if (r0 != r6) goto Lb9
            r0 = 1
        L99:
            if (r10 == 0) goto L9e
            if (r0 == 0) goto L9e
            r4 = 1
        L9e:
            com.byted.mgl.merge.service.api.share.ShareImCallbackInfo$Companion r0 = com.byted.mgl.merge.service.api.share.ShareImCallbackInfo.Companion
            com.byted.mgl.merge.service.api.share.ShareImCallbackInfo r0 = r0.praseData(r5)
            if (r0 == 0) goto Laa
            java.lang.String r12 = r0.clipData(r4)
        Laa:
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = r11.LIZIZ
            java.lang.String r1 = "success"
            java.lang.String r0 = r11.LIZJ
            X.C482310Ip0.LJJIL(r2, r1, r0)
            com.byted.mgl.merge.service.api.share.BdpShareCallback r0 = r11.LIZ
            r0.onSuccess(r12, r13)
            return
        Lb9:
            int r2 = r2 + 1
            goto L7c
        Lbc:
            r0 = 0
            goto L99
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1806270wzm.onSuccess(java.lang.String, org.json.JSONArray):void");
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onPublishResponseFinish(boolean z, String str, boolean z2, String str2, boolean z3, String str3) {
        this.LIZ.onPublishResponseFinish(z, str, z2, str2, z3, str3);
    }
}
