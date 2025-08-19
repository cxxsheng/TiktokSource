package X;

import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;

/* renamed from: X.1Aq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195821Aq1 extends BaseMusicCardPlaylistViewModel {
    public final int v = 7;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final int gl1() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final C2195261Ap7 Zk1(SongListInfo songListInfo) {
        String str;
        C2195261Ap7 c2195261Ap7 = new C2195261Ap7() { // from class: X.1Aq0
            {
                MusicCardExtensionDialogItemType musicCardExtensionDialogItemType = MusicCardExtensionDialogItemType.TYPE_LISTEN_LATER_HEAD;
            }
        };
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.d;
        String str2 = null;
        if (musicCardExtensionDialogContext != null) {
            str = musicCardExtensionDialogContext.g;
            str2 = musicCardExtensionDialogContext.h;
        } else {
            str = null;
        }
        c2195261Ap7.LIZIZ = new C2195831Aq2(songListInfo, str, str2);
        return c2195261Ap7;
    }
}
