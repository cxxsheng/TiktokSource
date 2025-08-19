package X;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.container.AnnieXLiteContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaInterceptor;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534960pwB {
    public static final IContainer LJ(IBDXBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
        if (contextProviderFactory != null) {
            IContainer iContainer = (IContainer) contextProviderFactory.provideInstance(IContainer.class);
            if (iContainer instanceof AnnieXLiteContainer) {
                return iContainer;
            }
            return null;
        }
        return null;
    }

    public static final DialogFragment LJFF(IBDXBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
        if (contextProviderFactory != null && (contextProviderFactory.provideInstance(IContainer.class) instanceof AnnieXLiteContainer)) {
            return (DialogFragment) contextProviderFactory.provideInstance(DialogFragment.class);
        }
        return null;
    }

    public static final KitType LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != -1772600516) {
                if (iHashCode != 3213448) {
                    if (iHashCode == 99617003 && scheme.equals("https")) {
                        return KitType.WEB;
                    }
                } else if (scheme.equals("http")) {
                    return KitType.WEB;
                }
            } else if (scheme.equals("lynxview")) {
                return KitType.LYNX;
            }
        }
        return KitType.UNKNOWN;
    }

    public static final boolean LJI(IContainer pageContainer, C1528280plP annieXContext) {
        AbstractC1510410pIa abstractC1510410pIa;
        Intrinsics.checkNotNullParameter(pageContainer, "pageContainer");
        Intrinsics.checkNotNullParameter(annieXContext, "annieXContext");
        if (!IConditionCallKt.enableLitePageBidExpand() || (abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(pageContainer.getBid(), AbstractC1510410pIa.class)) == null || !abstractC1510410pIa.LJJLIIIJLLLLLLLZ(annieXContext.h, pageContainer)) {
            return false;
        }
        abstractC1510410pIa.LJJLIIJ(annieXContext.h, pageContainer);
        return true;
    }

    public static final SchemaModelUnion LIZ(String bid, Uri schema, String sessionId, C1534920pw7 c1534920pw7) {
        Bundle bundle;
        List<? extends ISchemaInterceptor> list;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        SchemaService companion = SchemaService.Companion.getInstance();
        SchemaConfig schemaConfig = new SchemaConfig();
        if (c1534920pw7 == null || (bundle = c1534920pw7.LIZ) == null) {
            bundle = new Bundle();
        }
        schemaConfig.addInterceptor(new BundleInterceptor(bundle));
        schemaConfig.addInterceptor(new C1526920pjD());
        schemaConfig.addInterceptor(new C1532390ps2(bid));
        schemaConfig.addInterceptor(new SchemaInterceptor() { // from class: X.0plG
            public final String LIZ = "TestFlowInterceptor";

            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public final boolean convert(ISchemaMutableData schemaData) {
                Intrinsics.checkNotNullParameter(schemaData, "schemaData");
                Boolean bool = Boolean.TRUE;
                schemaData.addParam("enable_model_pre_create", new BooleanParam(schemaData, "enable_model_pre_create", bool), true);
                schemaData.addParam("enable_engine_preload", new BooleanParam(schemaData, "enable_engine_preload", bool), true);
                return true;
            }
        });
        if (c1534920pw7 != null && (list = c1534920pw7.LIZIZ) != null) {
            schemaConfig.addInterceptors(list);
        }
        companion.bindConfig(schema, schemaConfig);
        return C1525890phY.LIZIZ(schema, bid, sessionId);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1534970pwC LIZLLL(java.lang.String r8, com.bytedance.android.anniex.base.container.IContainer r9, android.view.View r10, android.content.Context r11, X.C1535570pxA r12) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1534960pwB.LIZLLL(java.lang.String, com.bytedance.android.anniex.base.container.IContainer, android.view.View, android.content.Context, X.0pxA):X.0pwC");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01bf A[PHI: r0
      0x01bf: PHI (r0v25 java.lang.Integer) = (r0v24 java.lang.Integer), (r0v55 java.lang.Integer) binds: [B:36:0x0120, B:41:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1535880pxf LIZJ(java.lang.String r12, com.bytedance.android.anniex.base.container.IContainer r13, android.view.Window r14, android.view.View r15, android.content.Context r16, X.C1535570pxA r17) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1534960pwB.LIZJ(java.lang.String, com.bytedance.android.anniex.base.container.IContainer, android.view.Window, android.view.View, android.content.Context, X.0pxA):X.0pxf");
    }
}
