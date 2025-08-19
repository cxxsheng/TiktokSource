package X;

import android.util.Pair;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.ConflatedBroadcastChannel;

/* renamed from: X.0qcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561370qcm extends GeckoUpdateListener {
    public final ConflatedBroadcastChannel<Integer> LIZ;
    public final CancellableContinuation<UpdatePackage> LIZIZ;

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateStart(UpdatePackage updatePackage) {
        String channel;
        super.onUpdateStart(updatePackage);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateStart(");
        if (updatePackage == null) {
            channel = null;
        } else {
            channel = updatePackage.getChannel();
        }
        sb.append((Object) channel);
        sb.append(')');
        C1561240qcZ.LIZ("GeckoUpdateListener", StringBuilderCache.release(sb));
    }

    public C1561370qcm(ConflatedBroadcastChannel stateFlow, CancellableContinuationImpl cancellableContinuationImpl) {
        Intrinsics.checkNotNullParameter(stateFlow, "stateFlow");
        this.LIZ = stateFlow;
        this.LIZIZ = cancellableContinuationImpl;
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
        super.onCheckServerVersionFail(map, th);
        C1561240qcZ.LIZ("GeckoUpdateListener", "onCheckServerVersionFail");
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
        super.onCheckServerVersionSuccess(map, map2);
        C1561240qcZ.LIZ("GeckoUpdateListener", "onCheckServerVersionSuccess");
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
        String channel;
        super.onUpdateFailed(updatePackage, th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateFailed(");
        if (updatePackage == null) {
            channel = null;
        } else {
            channel = updatePackage.getChannel();
        }
        sb.append((Object) channel);
        sb.append(')');
        C1561240qcZ.LIZ("GeckoUpdateListener", StringBuilderCache.release(sb));
        CancellableContinuation<UpdatePackage> cancellableContinuation = this.LIZIZ;
        if (cancellableContinuation != null) {
            Result.m1866constructorimpl(null);
            cancellableContinuation.resumeWith(null);
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
        String channel;
        super.onUpdateSuccess(updatePackage, j);
        if (this.LIZ.getValue().intValue() == 1) {
            CancellableContinuation<UpdatePackage> cancellableContinuation = this.LIZIZ;
            if (cancellableContinuation != null) {
                Result.m1866constructorimpl(updatePackage);
                cancellableContinuation.resumeWith(updatePackage);
            } else {
                this.LIZ.offer(2);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateSuccess(");
        if (updatePackage == null) {
            channel = null;
        } else {
            channel = updatePackage.getChannel();
        }
        sb.append((Object) channel);
        sb.append(')');
        C1561240qcZ.LIZ("GeckoUpdateListener", StringBuilderCache.release(sb));
    }
}
