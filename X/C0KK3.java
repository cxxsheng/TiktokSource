package X;

import android.app.Activity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KK3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KK3 {
    public final String LIZ;
    public final Activity LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final InterfaceC500250Jcq LJIIJJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0KK3) {
            return CheckNpe.checkEqual(((C0KK3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishHighlightVideoData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0KK3(String mp4Url, Activity activity, String mentionUserId, String mentionUserNickname, String highlightId, String roomId, String authorId, String hashtag, String body, C1585070rF0 callback) {
        Intrinsics.checkNotNullParameter(mp4Url, "mp4Url");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mentionUserId, "mentionUserId");
        Intrinsics.checkNotNullParameter(mentionUserNickname, "mentionUserNickname");
        Intrinsics.checkNotNullParameter(highlightId, "highlightId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(hashtag, "hashtag");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = mp4Url;
        this.LIZIZ = activity;
        this.LIZJ = "live_detail";
        this.LIZLLL = "live_detail";
        this.LJ = mentionUserId;
        this.LJFF = mentionUserNickname;
        this.LJI = highlightId;
        this.LJII = roomId;
        this.LJIIIIZZ = authorId;
        this.LJIIIZ = hashtag;
        this.LJIIJ = body;
        this.LJIIJJI = callback;
    }
}
