package X;

import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ApI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195371ApI extends AbstractC2195271Ap8 {
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2195371ApI(int i, String trackId, String trackTitle, String trackInfo) {
        super(MusicCardExtensionDialogItemType.ITEM_MUSIC_DETAIL_PLAYLIST_MUSIC);
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(trackTitle, "trackTitle");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        this.LIZLLL = i;
        this.LJ = trackId;
        this.LJFF = trackTitle;
        this.LJI = trackInfo;
    }
}
