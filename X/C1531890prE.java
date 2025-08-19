package X;

import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.ResLoadUtils;
import java.io.File;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0prE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531890prE {
    public static final Set<GeckoUpdateListener> LIZ = new CopyOnWriteArraySet();

    public static void LIZ(GeckoUpdateListener geckoUpdateListener, UpdatePackage updatePackage, Throwable th) {
        if (geckoUpdateListener != null) {
            geckoUpdateListener.onUpdateFailed(updatePackage, th);
            geckoUpdateListener.onUpdateFailed(updatePackage.getChannel(), th);
        }
    }

    public static void LIZIZ(GeckoUpdateListener geckoUpdateListener, String str, String str2, long j) {
        if (geckoUpdateListener != null) {
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            String channelPath = ResLoadUtils.getChannelPath(new File(geckoGlobalManagerInst.getAccessKeyDirs().get(str)), str, str2, j);
            LocalPackageModel localPackageModel = new LocalPackageModel(str, str2);
            localPackageModel.setLatestVersion(j);
            localPackageModel.setChannelPath(channelPath);
            geckoUpdateListener.onLocalNewestVersion(localPackageModel);
        }
    }
}
