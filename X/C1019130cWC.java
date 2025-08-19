package X;

import Y.ACallableS118S0200000_23;
import Y.ACallableS12S0310000_23;
import Y.ACallableS3S0200200_23;
import Y.ACallableS410S0100000_23;
import android.util.Pair;
import bolts.Task;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019130cWC extends GeckoUpdateListener {
    public final InterfaceC1019140cWD LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
        super.onCheckServerVersionFail(map, th);
        Task.call(new ACallableS410S0100000_23(this, 23), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
        super.onCheckServerVersionSuccess(map, map2);
        Task.call(new ACallableS118S0200000_23(map2, this, 7), Task.UI_THREAD_EXECUTOR);
    }

    public C1019130cWC(InterfaceC1019140cWD callback, String channel) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ = callback;
        this.LIZIZ = channel;
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
        super.onUpdateFailed(updatePackage, th);
        Task.call(new ACallableS12S0310000_23(this, updatePackage, true, th, 2), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
        super.onUpdateSuccess(updatePackage, j);
        Task.call(new ACallableS12S0310000_23(this, updatePackage, false, null, 2), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onDownloadProgress(UpdatePackage updatePackage, long j, long j2) {
        super.onDownloadProgress(updatePackage, j, j2);
        Task.call(new ACallableS3S0200200_23(this, updatePackage, j, j2, 0), Task.UI_THREAD_EXECUTOR);
    }
}
