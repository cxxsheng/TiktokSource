package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import org.json.JSONObject;

/* renamed from: X.0D72, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D72 extends ECBaseBridgeMethod {
    public final String a = "setMegaObject";
    public String b;
    public JSONObject c;

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CPY
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0033  */
    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r6, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn r7) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "id"
            java.lang.String r0 = r6.optString(r0)
            r5.b = r0
            java.lang.String r0 = "object"
            org.json.JSONObject r0 = r6.optJSONObject(r0)
            r5.c = r0
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r3 = r5.b
            java.lang.String r2 = "code"
            if (r3 == 0) goto L33
            com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils r1 = com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils.INSTANCE
            org.json.JSONObject r0 = r5.c
            r1.setMegaObjectById(r3, r0)
            r0 = 0
            org.json.JSONObject r0 = r4.put(r2, r0)
            if (r0 != 0) goto L37
        L33:
            r0 = 1
            r4.put(r2, r0)
        L37:
            r7.onRawSuccess(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D72.handle(org.json.JSONObject, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn):void");
    }
}
