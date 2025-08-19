package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211940hXB extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1211940hXB(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openHalfDialog";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r13, X.InterfaceC537170KvI r14) throws org.json.JSONException {
        /*
            r12 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            android.content.Context r5 = r12.getContext()
            boolean r1 = r5 instanceof android.app.Activity
            r0 = 0
            if (r1 == 0) goto L1e
            android.app.Activity r5 = (android.app.Activity) r5
        L15:
            r1 = 0
            if (r5 != 0) goto L20
            java.lang.String r0 = "activity is null"
            r14.onFailed(r1, r0)
            return
        L1e:
            r5 = r0
            goto L15
        L20:
            com.google.gson.JsonParser r1 = new com.google.gson.JsonParser
            r1.<init>()
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r13)
            com.google.gson.JsonElement r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.parse(r1, r0)
            com.google.gson.JsonObject r2 = r0.getAsJsonObject()
            java.lang.String r0 = "height"
            com.google.gson.JsonElement r0 = r2.get(r0)
            int r0 = r0.getAsInt()
            int r6 = com.ss.android.ugc.aweme.base.utils.UnitUtils.csspx2px(r5, r0)
            java.lang.String r0 = "schema"
            com.google.gson.JsonElement r0 = r2.get(r0)
            java.lang.String r7 = r0.getAsString()
            java.lang.String r0 = "getAsString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            java.lang.String r0 = "borderRadius"
            com.google.gson.JsonElement r1 = r2.get(r0)
            if (r1 == 0) goto L7d
            boolean r0 = r1.isJsonNull()
            if (r0 != 0) goto L7d
            int r0 = r1.getAsInt()
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.csspx2px(r5, r0)
        L64:
            float r8 = (float) r0
            r9 = 1
            java.lang.String r0 = "bgColor"
            com.google.gson.JsonElement r1 = r2.get(r0)
            if (r1 == 0) goto L84
            boolean r0 = r1.isJsonNull()
            if (r0 != 0) goto L84
            java.lang.String r0 = r1.getAsString()
            int r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            goto L85
        L7d:
            r0 = 4620693217682128896(0x4020000000000000, double:8.0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            goto L64
        L84:
            r10 = -1
        L85:
            java.lang.String r0 = "animation_type"
            com.google.gson.JsonElement r0 = r2.get(r0)     // Catch: java.lang.UnsupportedOperationException -> L98
            if (r0 == 0) goto La7
            int r0 = r0.getAsInt()     // Catch: java.lang.UnsupportedOperationException -> L98
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.UnsupportedOperationException -> L98
            if (r0 == 0) goto La7
            goto La9
        L98:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bul.br.fra1.ope102"
            java.lang.String r2 = "ganity"
            java.lang.String r1 = "java/lang/UnsupportedOperationException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        La7:
            r11 = 0
            goto Lad
        La9:
            int r11 = r0.intValue()
        Lad:
            com.ss.android.ugc.aweme.commerce.profile.UserDataDialog r4 = new com.ss.android.ugc.aweme.commerce.profile.UserDataDialog
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r4)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "code"
            r1.put(r0, r9)
            r14.onRawSuccess(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1211940hXB.handle(org.json.JSONObject, X.0KvI):void");
    }
}
