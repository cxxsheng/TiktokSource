package X;

import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314521Fbz {
    public final RemoteAssetModel LIZ;
    public final INetworkClient LIZIZ;
    public final EffectConfig LIZJ;

    public C2314521Fbz(RemoteAssetModel assetModel, INetworkClient netWorker, EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(assetModel, "assetModel");
        Intrinsics.checkNotNullParameter(netWorker, "netWorker");
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.LIZ = assetModel;
        this.LIZIZ = netWorker;
        this.LIZJ = effectConfig;
    }
}
