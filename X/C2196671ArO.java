package X;

import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ArO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196671ArO extends AbstractC2195271Ap8 {
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2196671ArO(String title, String subTitle, String str) {
        super(MusicCardExtensionDialogItemType.TYPE_MUSIC_DETAIL_PLAYLIST_HEAD);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.LIZLLL = title;
        this.LJ = subTitle;
        this.LJFF = str;
    }
}
