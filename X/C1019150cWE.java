package X;

import Y.ACallableS118S0200000_23;
import Y.ACallableS12S0310000_23;
import Y.ACallableS3S0200200_23;
import Y.ACallableS410S0100000_23;
import android.util.Pair;
import bolts.Task;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019150cWE extends GeckoUpdateListener {
    public final InterfaceC1019160cWF LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
        Task.call(new ACallableS410S0100000_23(this, 26), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
        super.onCheckServerVersionFail(map, th);
        Task.call(new ACallableS410S0100000_23(this, 25), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
        super.onCheckServerVersionSuccess(map, map2);
        Task.call(new ACallableS118S0200000_23(map2, this, 9), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
        super.onUpdateFailed(updatePackage, th);
        Task.call(new ACallableS12S0310000_23(this, updatePackage, true, th, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
        super.onUpdateSuccess(updatePackage, j);
        Task.call(new ACallableS12S0310000_23(this, updatePackage, false, null, 3), Task.UI_THREAD_EXECUTOR);
    }

    public C1019150cWE(C1500060p1t callback, String channel, String accessKey) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        this.LIZ = callback;
        this.LIZIZ = channel;
        this.LIZJ = accessKey;
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onDownloadProgress(UpdatePackage updatePackage, long j, long j2) {
        super.onDownloadProgress(updatePackage, j, j2);
        Task.call(new ACallableS3S0200200_23(this, updatePackage, j, j2, 1), Task.UI_THREAD_EXECUTOR);
    }
}
