package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfigStoreModel;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763310TqA {
    public static final Keva LIZ = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME");
    public static final long LIZIZ;
    public static final long LIZJ;
    public static volatile PublicationExamineConfigStoreModel LIZLLL;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        LIZIZ = timeUnit.toMillis(1L);
        LIZJ = timeUnit.toMillis(2L);
    }

    public static void LIZ() {
        Object objFromJson;
        if (LIZLLL == null) {
            String string = LIZ.getString("PublicationExamineConfigStoreKey", "");
            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
            if (string != null && string.length() != 0) {
                try {
                    objFromJson = gson.fromJson(string, PublicationExamineConfigStoreModel.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pub12.pub13.pub55", "res7", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                objFromJson = null;
            }
            LIZLLL = (PublicationExamineConfigStoreModel) objFromJson;
        }
    }

    public static void LIZIZ(PublicationExamineConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCache count:");
        sb.append(config.getRemainCount());
        String strRelease = StringBuilderCache.release(sb);
        publicationExamineController.getClass();
        PublicationExamineController.LJIIIZ(strRelease);
        LIZLLL = new PublicationExamineConfigStoreModel(config, System.currentTimeMillis());
        PublicationExamineConfigStoreModel publicationExamineConfigStoreModel = LIZLLL;
        Intrinsics.checkNotNull(publicationExamineConfigStoreModel);
        LIZ.storeString("PublicationExamineConfigStoreKey", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), publicationExamineConfigStoreModel));
    }
}
