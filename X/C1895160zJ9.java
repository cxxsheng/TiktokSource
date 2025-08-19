package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895160zJ9 {
    public final ITalkRoomDynamicEmojiFlex LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;

    public C1895160zJ9(ITalkRoomDynamicEmojiFlex emoji, String fromUid, String toUid, boolean z) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        this.LIZ = emoji;
        this.LIZIZ = toUid;
        this.LIZJ = false;
        this.LIZLLL = z;
    }
}
