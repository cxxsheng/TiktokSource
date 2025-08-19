package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414090G5k implements InterfaceC1340790kt0 {
    public final Aweme LIZ;

    @Override // X.InterfaceC1340790kt0
    public final long LIZIZ() {
        AlbumInfoStruct albumInfoStruct;
        LVideoBriefStruct lVideoBriefStruct = this.LIZ.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            return albumInfoStruct.collectCount;
        }
        return 0L;
    }

    @Override // X.InterfaceC1340790kt0
    public final boolean LIZ() {
        AlbumInfoStruct albumInfoStruct;
        LVideoBriefStruct lVideoBriefStruct = this.LIZ.lvideoBrief;
        if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || albumInfoStruct.isCollect != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1340790kt0
    public final String id() {
        AlbumInfoStruct albumInfoStruct;
        String str;
        LVideoBriefStruct lVideoBriefStruct = this.LIZ.lvideoBrief;
        if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
            return "";
        }
        return str;
    }

    public C414090G5k(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }
}
