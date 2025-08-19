package X;

import android.util.Pair;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0cLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012320cLD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        if (!GeckoUtils.checkIsExists("poi_concern_feed_goodscard")) {
            C2401111IsM.LIZIZ.LJIIJJI("poi_concern_feed_goodscard");
            String strLIZ = C1532150pre.LJ.LIZ();
            GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
            if (geckoClientFromRegister != null) {
                geckoClientFromRegister.checkUpdateMulti("", new GeckoUpdateListener() { // from class: X.01UX
                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onActivateSuccess(UpdatePackage updatePackage) {
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onDownloadSuccess(UpdatePackage updatePackage) {
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                        super.onUpdateSuccess(updatePackage, j);
                        CrashlyticsWrapper.log("CardResourcesUtils", "onUpdateSuccess() called");
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                        super.onUpdateFailed(updatePackage, th);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onUpdateFailed() called with ");
                        sb.append(th);
                        CrashlyticsWrapper.log("CardResourcesUtils", StringBuilderCache.release(sb));
                    }
                }, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strLIZ, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel("poi_concern_feed_goodscard")))));
            }
        }
    }
}
