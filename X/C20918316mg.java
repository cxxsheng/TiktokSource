package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20918316mg extends AbstractC20915216mB {
    public final ISpecifyGiftConfig LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20918316mg(int i, PlayMode playMode, ISpecifyGiftConfig iSpecifyGiftConfig) {
        super(playMode);
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LIZIZ = iSpecifyGiftConfig;
    }
}
