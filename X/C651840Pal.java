package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651840Pal {
    public final MusicPanel LIZ;
    public final C649430PSo LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C651840Pal) {
            return CheckNpe.checkEqual(((C651840Pal) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvRoomPendingListViewBinder$KtvRoomPendingMusicData:%s,%s", LIZ());
    }

    public C651840Pal(MusicPanel musicPanel, C649430PSo extraMusicData) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(extraMusicData, "extraMusicData");
        this.LIZ = musicPanel;
        this.LIZIZ = extraMusicData;
    }
}
