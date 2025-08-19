package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20918116me extends AbstractC20915216mB {
    public final IBattleShellConfig LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20918116me(int i, PlayMode playMode, IBattleShellConfig iBattleShellConfig) {
        super(playMode);
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LIZIZ = iBattleShellConfig;
    }
}
