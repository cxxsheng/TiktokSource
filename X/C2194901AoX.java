package X;

import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.playlist.PlayListDetailScene;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musiccard.socialrelation.MusicSocialRelationFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194901AoX extends BaseMusicCardPlaylistViewModel {
    public MusicSocialRelationFragment.SocialRelationInfo v;
    public C2195351ApG w;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final String fl1() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final int gl1() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final PlayListDetailScene dl1() {
        return PlayListDetailScene.SOCIAL_RELATION;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final String el1() {
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.d;
        if (musicCardExtensionDialogContext != null) {
            return musicCardExtensionDialogContext.f;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel, X.AbstractC2194971Aoe
    public final boolean Yk1() {
        List<C2195261Ap7> list;
        C2194301AnZ value = this.p.getValue();
        if (value == null || (list = value.LIZ) == null || list.size() <= 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final List<NetMedia> cl1() {
        String str;
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.d;
        if (musicCardExtensionDialogContext == null || (str = musicCardExtensionDialogContext.c) == null || str.length() <= 0) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new NetMedia(str, NetMediaType.TRACK));
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel, X.AbstractC2194971Aoe
    public final void refresh() {
        ArrayList arrayList = new ArrayList();
        C2195261Ap7 c2195261Ap7Zk1 = this.w;
        if (c2195261Ap7Zk1 == null) {
            c2195261Ap7Zk1 = Zk1(null);
        }
        arrayList.add(c2195261Ap7Zk1);
        int i = 1;
        do {
            C2195261Ap7 c2195261Ap7 = new C2195261Ap7() { // from class: X.1Ap5
                {
                    MusicCardExtensionDialogItemType musicCardExtensionDialogItemType = MusicCardExtensionDialogItemType.TYPE_EMPTY_V2_ITEM;
                }
            };
            c2195261Ap7.LIZIZ = Integer.valueOf(i);
            arrayList.add(c2195261Ap7);
            i++;
        } while (i < 11);
        this.p.postValue(new C2194301AnZ(arrayList, true, true));
        il1(false, false);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Ap7, X.1ApG] */
    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final C2195261Ap7 Zk1(SongListInfo songListInfo) {
        ?? r1 = new C2195261Ap7() { // from class: X.1ApG
            {
                MusicCardExtensionDialogItemType musicCardExtensionDialogItemType = MusicCardExtensionDialogItemType.TYPE_MUSIC_SOCIAL_RELATION_HEAD;
            }
        };
        r1.LIZIZ = this.v;
        this.w = r1;
        return r1;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final int bl1(ArrayList<C2195261Ap7> arrayList) {
        Object objLIZ;
        C2195261Ap7 c2195261Ap7Previous;
        C2194731AoG c2194731AoG;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        ListIterator<C2195261Ap7> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            objLIZ = null;
            if (listIterator.hasPrevious()) {
                c2195261Ap7Previous = listIterator.previous();
                if (c2195261Ap7Previous.LIZ == MusicCardExtensionDialogItemType.ITEM_SOCIAL_RELATION_MUSIC) {
                    break;
                }
            } else {
                c2195261Ap7Previous = null;
                break;
            }
        }
        C2195261Ap7 c2195261Ap7 = c2195261Ap7Previous;
        if (c2195261Ap7 != null) {
            objLIZ = c2195261Ap7.LIZ();
        }
        if (!(objLIZ instanceof C2194731AoG) || (c2194731AoG = (C2194731AoG) objLIZ) == null) {
            return 0;
        }
        return c2194731AoG.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final C2195261Ap7 al1(C2194521Anv dataSource, int i) {
        MDLunaDataSource mDLunaDataSource;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!(dataSource instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) dataSource) == null) {
            return null;
        }
        C2195261Ap7 c2195261Ap7 = new C2195261Ap7() { // from class: X.1Ap6
            {
                MusicCardExtensionDialogItemType musicCardExtensionDialogItemType = MusicCardExtensionDialogItemType.ITEM_SOCIAL_RELATION_MUSIC;
            }
        };
        c2195261Ap7.LIZIZ = new C2194731AoG(mDLunaDataSource, i, null);
        return c2195261Ap7;
    }
}
