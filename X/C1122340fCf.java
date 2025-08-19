package X;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportResourceFinder;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.knadapt.UseKNPlatform;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.io.File;
import java.net.URI;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122340fCf {
    @JvmStatic
    public static final void LIZ(String requirement, final String modelName, final InterfaceC1098810eai listener) {
        Intrinsics.checkNotNullParameter(requirement, "requirement");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        DownloadableModelSupport.getInstance().fetchResourcesByRequirementsAndModelNames(new String[]{requirement}, MapsKt__MapsKt.mutableMapOf(new Pair(requirement, CollectionsKt__CollectionsKt.mutableListOf(modelName))), new IFetchResourceListener() { // from class: X.0fCe
            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
            public final void onFailure(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                InterfaceC1098810eai interfaceC1098810eai = listener;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchResourcesByRequirementsAndModelNames onFailure: ");
                sb.append(Log.getStackTraceString(exception));
                interfaceC1098810eai.onFail(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
            public final void onSuccess(long j) {
                String strFindResourceUri;
                try {
                    if (UseKNPlatform.enableKNPlatform) {
                        strFindResourceUri = AlgorithmResourceManager.Companion.getInstance().getResourceFinder().findResourceUri(modelName);
                    } else {
                        strFindResourceUri = DownloadableModelSupportResourceFinder.findResourceUri(null, modelName);
                    }
                    String str = "";
                    try {
                        String path = URI.create(strFindResourceUri).getPath();
                        if (!TextUtils.isEmpty(path) && new File(path).exists()) {
                            Intrinsics.checkNotNull(path);
                            str = path;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.lens.ModelDownloadHelper$downloadModel$1", "trgfipat2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (str.length() == 0) {
                        listener.onFail("fetchResourcesByRequirementsAndModelNames success, but tryGetFilePatch empty");
                    } else {
                        listener.onSuccess(str);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.lens.ModelDownloadHelper$downloadModel$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    listener.onFail("fetchResourcesByRequirementsAndModelNames success, but getResourceFinder appear exception " + e2);
                }
            }
        });
    }
}
