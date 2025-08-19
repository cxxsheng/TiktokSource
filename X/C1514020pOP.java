package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pOP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514020pOP extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openFeedback";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1514020pOP(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    public final Activity LIZIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZIZ(((ContextWrapper) context).getBaseContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035 A[PHI: r2
      0x0035: PHI (r2v5 java.lang.String) = (r2v1 java.lang.String), (r2v3 java.lang.String), (r2v6 java.lang.String), (r2v7 java.lang.String) binds: [B:25:0x0079, B:20:0x0060, B:11:0x0033, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r4, X.InterfaceC537170KvI r5) {
        /*
            r3 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.ies.bullet.core.container.IBulletContainer r1 = r3.getKitContainerApi()
            r2 = 0
            if (r1 == 0) goto L8c
            java.lang.Class<com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle> r0 = com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle.class
            com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r1.extraSchemaModelOfType(r0)
            com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle r1 = (com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle) r1
            if (r1 == 0) goto L8c
        L1b:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle r1 = (com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle) r1
            java.lang.String r2 = r1.LIZIZ()
            int r0 = r2.length()
            if (r0 != 0) goto L35
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r1.LIZLLL()
            java.lang.String r2 = r0.toString()
        L33:
            if (r2 == 0) goto L4c
        L35:
            int r0 = r2.length()
            if (r0 <= 0) goto L4c
            android.content.Context r0 = r3.getContext()
            android.app.Activity r1 = r3.LIZIZ(r0)
            X.0qJe r0 = X.C1033090csi.LIZ
            X.0qJ8 r0 = r0.LIZ()
            r0.LIZLLL(r1, r2)
        L4c:
            java.lang.String r0 = "success"
            r5.onSuccess(r0)
            return
        L52:
            boolean r0 = r1 instanceof X.C1548480qHz
            if (r0 == 0) goto L6b
            X.0qHz r1 = (X.C1548480qHz) r1
            java.lang.String r2 = r1.LJFF()
            int r0 = r2.length()
            if (r0 != 0) goto L35
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r1.LJII()
            java.lang.String r2 = r0.toString()
            goto L33
        L6b:
            boolean r0 = r1 instanceof X.C1548490qI0
            if (r0 == 0) goto L4c
            X.0qI0 r1 = (X.C1548490qI0) r1
            java.lang.String r2 = r1.LIZJ()
            int r0 = r2.length()
            if (r0 != 0) goto L35
            X.0pLr r0 = r1.LIZLLL()
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L4c
            java.lang.String r2 = r0.toString()
            goto L33
        L8c:
            com.bytedance.ies.bullet.core.container.IBulletContainer r1 = r3.getKitContainerApi()
            if (r1 == 0) goto L9e
            java.lang.Class<X.0qHz> r0 = X.C1548480qHz.class
            com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r1.extraSchemaModelOfType(r0)
            X.0qHz r1 = (X.C1548480qHz) r1
            if (r1 == 0) goto L9e
            goto L1b
        L9e:
            com.bytedance.ies.bullet.core.container.IBulletContainer r1 = r3.getKitContainerApi()
            if (r1 == 0) goto Lae
            java.lang.Class<X.0qI0> r0 = X.C1548490qI0.class
            com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r1.extraSchemaModelOfType(r0)
            X.0qI0 r1 = (X.C1548490qI0) r1
            goto L1b
        Lae:
            r1 = r2
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1514020pOP.handle(org.json.JSONObject, X.0KvI):void");
    }
}
