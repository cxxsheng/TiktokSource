package X;

import com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy;
import com.bytedance.android.livesdkapi.depend.model.PermeateEffectType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427460n8n {
    public final PermeateStickerStrategy LIZ;
    public final PermeateEffectType LIZIZ;
    public PermeateStickerStrategy.InsertEffectReadyStatus LIZJ;
    public long LIZLLL;

    public C1427460n8n(PermeateStickerStrategy strategy, PermeateEffectType permeateEffectType) {
        PermeateStickerStrategy.InsertEffectReadyStatus insertEffectInfoReadyStatus = PermeateStickerStrategy.InsertEffectReadyStatus.WAITING;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(permeateEffectType, "permeateEffectType");
        Intrinsics.checkNotNullParameter(insertEffectInfoReadyStatus, "insertEffectInfoReadyStatus");
        this.LIZ = strategy;
        this.LIZIZ = permeateEffectType;
        this.LIZJ = insertEffectInfoReadyStatus;
        this.LIZLLL = -1L;
    }
}
