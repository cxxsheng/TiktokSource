package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qMW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551290qMW extends AbstractC1506330pC0 {
    public final String a;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1551290qMW(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "sendLog";
        setAccess(C1551300qMX.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052 A[PHI: r3
      0x0052: PHI (r3v2 boolean) = (r3v0 boolean), (r3v4 boolean), (r3v4 boolean), (r3v4 boolean) binds: [B:27:0x00a1, B:7:0x0044, B:9:0x004a, B:11:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r20, X.InterfaceC537170KvI r21) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            r19 = this;
            java.lang.String r0 = "params"
            r2 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "iReturn"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r5 = ""
            r4 = 0
            java.lang.String r0 = "eventName"
            java.lang.String r7 = r2.optString(r0)
            java.lang.String r0 = "labelName"
            java.lang.String r8 = r2.optString(r0)
            java.lang.String r0 = "value"
            java.lang.String r9 = r2.optString(r0)
            java.lang.String r0 = "extValue"
            java.lang.String r11 = r2.optString(r0)
            java.lang.String r0 = "extJson"
            org.json.JSONObject r0 = r2.optJSONObject(r0)
            if (r0 == 0) goto La0
            java.lang.String r6 = "is_ad_event"
            boolean r2 = r0.has(r6)
            if (r2 == 0) goto La0
            java.lang.String r3 = "1"
            java.lang.String r2 = r0.optString(r6)
            boolean r2 = android.text.TextUtils.equals(r3, r2)
            r3 = 1
            if (r2 != 0) goto L52
            int r2 = r0.optInt(r6)
            if (r2 == r3) goto L52
            boolean r2 = r0.optBoolean(r6)
            if (r2 == 0) goto La0
        L52:
            java.lang.String r2 = "category"
            java.lang.String r12 = r0.optString(r2)
        L58:
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            r16 = 0
            if (r2 != 0) goto L9d
            long r14 = java.lang.Long.parseLong(r9)
        L64:
            boolean r2 = android.text.TextUtils.isEmpty(r11)
            if (r2 != 0) goto L6e
            long r16 = java.lang.Long.parseLong(r11)
        L6e:
            android.content.Context r10 = r19.getContext()
            if (r10 == 0) goto Le8
            java.lang.String r2 = "click"
            boolean r2 = android.text.TextUtils.equals(r2, r8)
            if (r2 == 0) goto La5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            r10 = 0
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r12 = r10
            r14 = r10
            X.12Zc r2 = X.C19818012Zb.LIZJ(r7, r8, r9, r10, r11, r12, r13, r14)
            r2.LJIIJ(r0)
            r2.LJIIIZ()
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            r1.onSuccess(r0)
            return
        L9d:
            r14 = 0
            goto L64
        La0:
            r3 = 0
            if (r0 != 0) goto L52
            r12 = 0
            goto L58
        La5:
            if (r3 == 0) goto Ld0
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r6 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            java.lang.String r9 = java.lang.String.valueOf(r14)
            r10 = 0
            X.12Zc r2 = r6.LIZ(r7, r8, r9, r10, r11, r12)
            if (r0 != 0) goto Lc1
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        Lc1:
            r2.LJIIJ(r0)
            r2.LJIIIZ()
        Lc7:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            r1.onSuccess(r0)
            return
        Ld0:
            boolean r2 = android.text.TextUtils.isEmpty(r12)
            if (r2 == 0) goto Ldf
            r11 = r10
            r12 = r7
            r13 = r8
            r18 = r0
            X.C19818512Zg.onEvent(r11, r12, r13, r14, r16, r18)
            goto Lc7
        Ldf:
            r11 = r12
            r12 = r7
            r13 = r8
            r18 = r0
            X.C19818512Zg.onEvent(r10, r11, r12, r13, r14, r16, r18)
            goto Lc7
        Le8:
            r1.onFailed(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1551290qMW.handle(org.json.JSONObject, X.0KvI):void");
    }
}
