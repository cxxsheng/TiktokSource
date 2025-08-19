package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550820qLl extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getAdUserProfile";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1550820qLl(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0156 A[PHI: r13
      0x0156: PHI (r13v5 java.lang.String) = (r13v2 java.lang.String), (r13v6 java.lang.String) binds: [B:125:0x01eb, B:90:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0159 A[PHI: r12 r13
      0x0159: PHI (r12v2 java.lang.String) = (r12v4 java.lang.String), (r12v5 java.lang.String) binds: [B:92:0x0157, B:90:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r13v3 java.lang.String) = (r13v5 java.lang.String), (r13v6 java.lang.String) binds: [B:92:0x0157, B:90:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r20, X.InterfaceC537170KvI r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1550820qLl.handle(org.json.JSONObject, X.0KvI):void");
    }
}
