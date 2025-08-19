package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.DynamicType;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.settings.ForestSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528570pls {
    public static final Scene[] LIZIZ = {Scene.LYNX_TEMPLATE, Scene.WEB_MAIN_DOCUMENT};
    public static final boolean LIZJ;
    public final C1528630ply<C1526900pjB, C1526890pjA> LIZ = new C1528630ply<>();

    static {
        ForestSettingsConfig forestSettingsConfig;
        boolean zAreEqual = false;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (forestSettingsConfig = (ForestSettingsConfig) iBulletSettingsService.obtainSettings(ForestSettingsConfig.class)) != null) {
            zAreEqual = Intrinsics.areEqual(forestSettingsConfig.LJFF(), Boolean.TRUE);
        }
        LIZJ = zAreEqual;
    }

    public static void LIZJ(RequestParams requestParams, Uri uri) {
        boolean zAsWaitGeckoUpdate;
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("dynamic");
        if (queryParameter != null) {
            try {
                zAsWaitGeckoUpdate = DynamicType.INSTANCE.asWaitGeckoUpdate(Integer.parseInt(queryParameter));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.for2.for67", "fetdyi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            zAsWaitGeckoUpdate = false;
        }
        requestParams.setWaitGeckoUpdate(zAsWaitGeckoUpdate);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0229 A[PHI: r4
      0x0229: PHI (r4v7 java.lang.String) = (r4v6 java.lang.String), (r4v15 java.lang.String) binds: [B:95:0x01ba, B:105:0x01d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023b A[PHI: r1
      0x023b: PHI (r1v176 java.lang.Integer) = (r1v137 java.lang.Integer), (r1v178 java.lang.Integer) binds: [B:217:0x036c, B:136:0x0239] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1526890pjA LIZ(java.lang.String r21, boolean r22, java.lang.String r23, com.bytedance.forest.model.Scene r24, java.lang.String r25, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r26) {
        /*
            Method dump skipped, instructions count: 1373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1528570pls.LIZ(java.lang.String, boolean, java.lang.String, com.bytedance.forest.model.Scene, java.lang.String, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig):X.0pjA");
    }
}
