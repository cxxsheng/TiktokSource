package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20918016md extends AbstractC20915216mB {
    public final ICustomConfig LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20918016md(int i, PlayMode playMode, ICustomConfig iCustomConfig) {
        super(playMode);
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LIZIZ = iCustomConfig;
    }
}
