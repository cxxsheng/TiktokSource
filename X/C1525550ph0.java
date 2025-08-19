package X;

import android.net.Uri;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.ss.ttm.player.MediaPlayer;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ph0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525550ph0 implements ForestInfoHelper {
    public static final /* synthetic */ int a = 0;

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(BulletContext bulletContext) {
        return C1526560pid.LIZIZ(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIIIZZ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String getResTag(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIIZ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final Scene getSceneType(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIJ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final C1529640pnb<TemplateBundle> getTemplateBundleResponse(Response response) {
        return C1526560pid.LJIIJJI(response);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIILJJIL(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIZILJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(BulletContext bulletContext) {
        return C1526560pid.LJIJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(BulletContext bulletContext) {
        return C1526560pid.LJIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(Uri uri) {
        return C1526560pid.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(Uri uri) {
        return C1526560pid.LJFF(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(BulletContext bulletContext) {
        return C1526560pid.LJIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(BulletContext bulletContext) {
        return C1526560pid.LJIILLIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(IServiceToken iServiceToken) {
        return C1526560pid.LJIJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(Uri uri) {
        return C1526560pid.LJIJJLI(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LIZJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(BulletContext bulletContext) {
        return C1526560pid.LJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(IServiceToken iServiceToken) {
        return C1526560pid.LJIILIIL(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(Uri uri) {
        return C1526560pid.LJIILL(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJJI(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    public static void LIZ(Uri uri, String str, boolean z, BulletContext bulletContext) {
        ISchemaData schemaData;
        String value;
        KitType kitType;
        PreloadType preloadType;
        if (!C1526560pid.LJIL(bulletContext)) {
            return;
        }
        String strLJIILLIIL = C1526560pid.LJIILLIIL(bulletContext);
        if (Intrinsics.areEqual(strLJIILLIIL, "disable")) {
            return;
        }
        if (C1526560pid.LIZIZ(bulletContext)) {
            if (!z) {
                return;
            }
        } else if (z) {
            return;
        }
        if (uri == null || (value = uri.toString()) == null) {
            if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
                value = new StringParam(schemaData, "url", null).getValue();
            } else {
                return;
            }
        }
        if (value != null && value.length() != 0 && bulletContext != null) {
            ForestLoader forestLoader = ForestLoader.INSTANCE;
            boolean zAreEqual = Intrinsics.areEqual(strLJIILLIIL, "all");
            String sessionId = bulletContext.getSessionId();
            C1224980hsD uriIdentifier = bulletContext.getUriIdentifier();
            if (uriIdentifier != null) {
                kitType = uriIdentifier.getKitType();
            } else {
                kitType = null;
            }
            if (kitType == KitType.LYNX) {
                preloadType = PreloadType.LYNX;
            } else {
                preloadType = PreloadType.WEB;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(C1526560pid.LJI(bulletContext), "ttnet");
            TaskConfig taskConfig = new TaskConfig("");
            String bid = bulletContext.getBid();
            if (bid == null) {
                bid = "";
            }
            taskConfig.setBid(bid);
            taskConfig.setInjectedUserAgent(str);
            ForestLoader.LJ(forestLoader, null, value, zAreEqual, sessionId, preloadType, zAreEqual2, "schema", taskConfig, true, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
        }
    }

    public static void LIZIZ(SchemaModelUnion schemaModelUnion, Uri uri, String str, String str2, PreloadType type, String str3, boolean z) {
        ISchemaData iSchemaData;
        String value;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!C1526560pid.LJJI(schemaModelUnion)) {
            return;
        }
        String strLJIIZILJ = C1526560pid.LJIIZILJ(schemaModelUnion);
        if (Intrinsics.areEqual(strLJIIZILJ, "disable")) {
            return;
        }
        boolean zLIZJ = C1526560pid.LIZJ(schemaModelUnion);
        HybridLogger.INSTANCE.i(GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG, "perform preload", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri), TuplesKt.to("delay_preload", Boolean.valueOf(zLIZJ))), null);
        if (zLIZJ) {
            if (!z) {
                return;
            }
        } else if (z) {
            return;
        }
        if (uri == null || (value = uri.toString()) == null) {
            if (schemaModelUnion != null && (iSchemaData = schemaModelUnion.LIZ) != null) {
                value = new StringParam(iSchemaData, "url", null).getValue();
            } else {
                return;
            }
        }
        if (value != null && value.length() != 0 && schemaModelUnion != null) {
            ForestLoader forestLoader = ForestLoader.INSTANCE;
            boolean zAreEqual = Intrinsics.areEqual(strLJIIZILJ, "all");
            boolean zAreEqual2 = Intrinsics.areEqual(C1526560pid.LJIIIIZZ(schemaModelUnion), "ttnet");
            TaskConfig taskConfig = new TaskConfig("");
            if (str4 == null) {
                str4 = "";
            }
            taskConfig.setBid(str4);
            taskConfig.setInjectedUserAgent(str3);
            ForestLoader.LJ(forestLoader, null, value, zAreEqual, str, type, zAreEqual2, "schema", taskConfig, true, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
        }
    }
}
