package X;

import com.ss.android.ugc.aweme.web.jsbridge.musicaction.entity.PlayStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Apk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195651Apk {
    public final String LIZ;
    public final String LIZIZ;
    public final PlayStatus LIZJ;

    public C2195651Apk(String queueId, String songId, PlayStatus state) {
        Intrinsics.checkNotNullParameter(queueId, "queueId");
        Intrinsics.checkNotNullParameter(songId, "songId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = queueId;
        this.LIZIZ = songId;
        this.LIZJ = state;
    }
}
