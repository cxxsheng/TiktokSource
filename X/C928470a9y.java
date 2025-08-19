package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928470a9y {
    public final String LIZ;
    public final String LIZIZ;

    public /* synthetic */ C928470a9y(String str, String str2) {
        this(str, str2, "default");
    }

    public C928470a9y(String roomId, String playId, String reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(playId, "playId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = playId;
        this.LIZIZ = reason;
    }
}
