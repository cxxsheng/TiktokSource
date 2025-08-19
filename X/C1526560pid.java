package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526560pid {
    public static String LJIIIIZZ(SchemaModelUnion schemaModelUnion) {
        String strLJ = LJ(schemaModelUnion, "forest_download_engine");
        if (strLJ == null) {
            return "ttnet";
        }
        return strLJ;
    }

    public static String LJIIZILJ(SchemaModelUnion schemaModelUnion) {
        String strLJ = LJ(schemaModelUnion, "enable_preload");
        if (strLJ == null) {
            return "disable";
        }
        return strLJ;
    }

    public static String LJIJI(BulletContext bulletContext) {
        if (bulletContext != null) {
            return bulletContext.getSessionId();
        }
        return null;
    }

    public static boolean LIZJ(SchemaModelUnion schemaModelUnion) {
        String strLJ = LJ(schemaModelUnion, "delay_preload");
        if (strLJ == null) {
            strLJ = "0";
        }
        return Intrinsics.areEqual(strLJ, ProfileManager.VERSION);
    }

    public static String LJIIIZ(LynxResourceRequest.LynxResourceType lynxResourceType) {
        if (lynxResourceType != null) {
            int i = C1564540qht.LIZ[lynxResourceType.ordinal()];
            if (i != 1) {
                if (i != 4) {
                    if (i == 5) {
                        return "template";
                    }
                    return "sub_resource";
                }
                return "component";
            }
            return "external_js";
        }
        return "sub_resource";
    }

    public static C1529640pnb LJIIJJI(Response response) {
        C1529640pnb c1529640pnb;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!(response instanceof C1529640pnb) || (c1529640pnb = (C1529640pnb) response) == null || !c1529640pnb.LJIL || c1529640pnb.LJIJ() == null) {
            return null;
        }
        return c1529640pnb;
    }

    public static BDXContainerModel LJIJ(BulletContext bulletContext) {
        ISchemaModel iSchemaModel;
        SchemaModelUnion schemaModelUnion;
        if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null) {
            iSchemaModel = schemaModelUnion.LIZIZ;
        } else {
            iSchemaModel = null;
        }
        if (!(iSchemaModel instanceof BDXContainerModel)) {
            return null;
        }
        return (BDXContainerModel) iSchemaModel;
    }

    public static boolean LIZ(Uri uri) {
        Object queryParameter = null;
        if (uri != null) {
            try {
                queryParameter = uri.getQueryParameter("delay_preload");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.for2.for5", "del1pre", "java/lang/Throwable", ProfileManager.VERSION);
                queryParameter = ResultKt.createFailure(th);
                Result.m1866constructorimpl(queryParameter);
            }
        }
        Result.m1866constructorimpl(queryParameter);
        if (Result.m1872isFailureimpl(queryParameter) || queryParameter == null) {
            queryParameter = "0";
        }
        return Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
    }

    public static boolean LIZIZ(BulletContext bulletContext) {
        BDXContainerModel bDXContainerModelLJIJ = LJIJ(bulletContext);
        if (bDXContainerModelLJIJ != null) {
            BooleanParam booleanParam = bDXContainerModelLJIJ.LJIJJLI;
            if (booleanParam != null) {
                Boolean value = booleanParam.getValue();
                if (value != null) {
                    return value.booleanValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("forestDelayPreload");
            }
        }
        String strLIZLLL = LIZLLL(bulletContext, "delay_preload");
        if (strLIZLLL == null) {
            strLIZLLL = "0";
        }
        return Intrinsics.areEqual(strLIZLLL, ProfileManager.VERSION);
    }

    public static String LJFF(Uri uri) {
        Object queryParameter;
        Object obj = null;
        if (uri == null) {
            queryParameter = null;
        } else {
            try {
                queryParameter = uri.getQueryParameter("forest_download_engine");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.for2.for5", "for5doweng", "java/lang/Throwable", ProfileManager.VERSION);
                queryParameter = ResultKt.createFailure(th);
                Result.m1866constructorimpl(queryParameter);
            }
        }
        Result.m1866constructorimpl(queryParameter);
        if (!Result.m1872isFailureimpl(queryParameter)) {
            obj = queryParameter;
        }
        String str = (String) obj;
        if (str == null) {
            return "ttnet";
        }
        return str;
    }

    public static String LJI(BulletContext bulletContext) {
        BDXContainerModel bDXContainerModelLJIJ = LJIJ(bulletContext);
        if (bDXContainerModelLJIJ != null) {
            StringParam stringParam = bDXContainerModelLJIJ.LJIL;
            if (stringParam != null) {
                String value = stringParam.getValue();
                if (value != null) {
                    return value;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("forestDownloadEngine");
            }
        }
        String strLIZLLL = LIZLLL(bulletContext, "forest_download_engine");
        if (strLIZLLL == null) {
            return "ttnet";
        }
        return strLIZLLL;
    }

    public static boolean LJIIL(BulletContext bulletContext) {
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if ((!loaderUtil.isNotNullOrEmpty(LIZLLL(bulletContext, "channel")) || !loaderUtil.isNotNullOrEmpty(LIZLLL(bulletContext, "bundle"))) && !loaderUtil.isNotNullOrEmpty(LIZLLL(bulletContext, "prefix"))) {
            return false;
        }
        return true;
    }

    public static boolean LJIILJJIL(SchemaModelUnion schemaModelUnion) {
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if ((!loaderUtil.isNotNullOrEmpty(LJ(schemaModelUnion, "channel")) || !loaderUtil.isNotNullOrEmpty(LJ(schemaModelUnion, "bundle"))) && !loaderUtil.isNotNullOrEmpty(LJ(schemaModelUnion, "prefix"))) {
            return false;
        }
        return true;
    }

    public static String LJIILL(Uri uri) {
        Object queryParameter;
        Object obj = null;
        if (uri == null) {
            queryParameter = null;
        } else {
            try {
                queryParameter = uri.getQueryParameter("enable_preload");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.for2.for5", "presco1", "java/lang/Throwable", ProfileManager.VERSION);
                queryParameter = ResultKt.createFailure(th);
                Result.m1866constructorimpl(queryParameter);
            }
        }
        Result.m1866constructorimpl(queryParameter);
        if (!Result.m1872isFailureimpl(queryParameter)) {
            obj = queryParameter;
        }
        String str = (String) obj;
        if (str == null) {
            return "disable";
        }
        return str;
    }

    public static String LJIILLIIL(BulletContext bulletContext) {
        BDXContainerModel bDXContainerModelLJIJ = LJIJ(bulletContext);
        if (bDXContainerModelLJIJ != null) {
            StringParam stringParam = bDXContainerModelLJIJ.LJIJJ;
            if (stringParam != null) {
                String value = stringParam.getValue();
                if (value != null) {
                    return value;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("forestPreloadScope");
            }
        }
        String strLIZLLL = LIZLLL(bulletContext, "enable_preload");
        if (strLIZLLL == null) {
            return "disable";
        }
        return strLIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b A[PHI: r2
      0x001b: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:9:0x0019, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIL(com.bytedance.ies.bullet.core.BulletContext r3) {
        /*
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r0 = LJIJ(r3)
            r1 = 0
            if (r0 == 0) goto L13
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r0.LJIJI
            if (r0 == 0) goto L32
            java.lang.Object r2 = r0.getValue()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L1b
        L13:
            java.lang.String r0 = "loader_name"
            java.lang.String r2 = LIZLLL(r3, r0)
            if (r2 == 0) goto L2b
        L1b:
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L2b:
            java.lang.String r0 = "forest"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            return r0
        L32:
            java.lang.String r0 = "loaderName"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1526560pid.LJIL(com.bytedance.ies.bullet.core.BulletContext):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021 A[PHI: r2
      0x0021: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:14:0x001f, B:12:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJI(com.bytedance.ies.bullet.service.schema.SchemaModelUnion r4) {
        /*
            r3 = 0
            if (r4 == 0) goto L3e
            com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r4.LIZIZ
        L5:
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.service.schema.model.BDXContainerModel
            if (r0 == 0) goto L19
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r1 = (com.bytedance.ies.bullet.service.schema.model.BDXContainerModel) r1
            if (r1 == 0) goto L19
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r1.LJIJI
            if (r0 == 0) goto L38
            java.lang.Object r2 = r0.getValue()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L21
        L19:
            java.lang.String r0 = "loader_name"
            java.lang.String r2 = LJ(r4, r0)
            if (r2 == 0) goto L31
        L21:
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r3 = r2.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        L31:
            java.lang.String r0 = "forest"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            return r0
        L38:
            java.lang.String r0 = "loaderName"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L19
        L3e:
            r1 = r3
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1526560pid.LJJI(com.bytedance.ies.bullet.service.schema.SchemaModelUnion):boolean");
    }

    public static Scene LJIIJ(LynxResourceRequest.LynxResourceType lynxResourceType) {
        if (lynxResourceType != null) {
            switch (C1564540qht.LIZ[lynxResourceType.ordinal()]) {
                case 1:
                    return Scene.LYNX_EXTERNAL_JS;
                case 2:
                    return Scene.LYNX_FONT;
                case 3:
                    return Scene.LYNX_IMAGE;
                case 4:
                    return Scene.LYNX_COMPONENT;
                case 5:
                    return Scene.LYNX_TEMPLATE;
                case 6:
                    return Scene.LYNX_LOTTIE;
                case 7:
                    return Scene.LYNX_SVG;
                case 8:
                    return Scene.LYNX_VIDEO;
                case 9:
                    return Scene.LYNX_I18N;
            }
        }
        return Scene.LYNX_CHILD_RESOURCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIJJLI(android.net.Uri r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L4
            goto L6
        L4:
            r1 = r5
            goto L1e
        L6:
            java.lang.String r0 = "loader_name"
            java.lang.String r2 = r6.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L4
            java.util.Locale r1 = java.util.Locale.ROOT     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = r2.toLowerCase(r1)     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L22
        L1e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L22
            goto L35
        L22:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.bul.for2.for5"
            java.lang.String r2 = "usefor5"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L35:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L3c
            r5 = r1
        L3c:
            java.lang.String r0 = "forest"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1526560pid.LJIJJLI(android.net.Uri):boolean");
    }

    public static String LIZLLL(BulletContext bulletContext, String str) {
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        Map<String, String> queryItems;
        if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null && (queryItems = iSchemaData.getQueryItems()) != null) {
            return queryItems.get(str);
        }
        return null;
    }

    public static String LJ(SchemaModelUnion schemaModelUnion, String str) {
        ISchemaData iSchemaData;
        Map<String, String> queryItems;
        if (schemaModelUnion != null && (iSchemaData = schemaModelUnion.LIZ) != null && (queryItems = iSchemaData.getQueryItems()) != null) {
            return queryItems.get(str);
        }
        return null;
    }

    public static String LJII(ForestInfoHelper forestInfoHelper, IServiceToken iServiceToken) {
        BulletContext bulletContext;
        if (iServiceToken != null) {
            bulletContext = (BulletContext) iServiceToken.getDependency(BulletContext.class);
        } else {
            bulletContext = null;
        }
        return forestInfoHelper.forestDownloadEngine(bulletContext);
    }

    public static boolean LJIILIIL(ForestInfoHelper forestInfoHelper, IServiceToken iServiceToken) {
        BulletContext bulletContext;
        if (iServiceToken != null) {
            bulletContext = (BulletContext) iServiceToken.getDependency(BulletContext.class);
        } else {
            bulletContext = null;
        }
        return forestInfoHelper.hasGeckoModelInfo(bulletContext);
    }

    public static String LJIJJ(ForestInfoHelper forestInfoHelper, IServiceToken iServiceToken) {
        BulletContext bulletContext;
        if (iServiceToken != null) {
            bulletContext = (BulletContext) iServiceToken.getDependency(BulletContext.class);
        } else {
            bulletContext = null;
        }
        return forestInfoHelper.sessionID(bulletContext);
    }

    public static boolean LJJ(ForestInfoHelper forestInfoHelper, IServiceToken iServiceToken) {
        BulletContext bulletContext;
        if (iServiceToken != null) {
            bulletContext = (BulletContext) iServiceToken.getDependency(BulletContext.class);
        } else {
            bulletContext = null;
        }
        return forestInfoHelper.useForest(bulletContext);
    }
}
