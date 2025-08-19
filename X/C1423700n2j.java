package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423700n2j {
    public final String LIZ;
    public final String LIZIZ;

    public C1423700n2j() {
        this(null, null, 7);
    }

    public C1423700n2j(String effectId, String songId, int i) {
        effectId = (i & 1) != 0 ? "" : effectId;
        songId = (i & 2) != 0 ? "" : songId;
        String musicRequestInfo = (i & 4) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(songId, "songId");
        Intrinsics.checkNotNullParameter(musicRequestInfo, "musicRequestInfo");
        this.LIZ = effectId;
        this.LIZIZ = songId;
    }
}
