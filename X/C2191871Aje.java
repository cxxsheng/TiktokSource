package X;

import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Aje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191871Aje {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        List<AnchorPublishStruct> anchorList;
        Object next;
        String title;
        IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
        if (iAnchorListManagerLJIIIIZZ != null && (anchorList = iAnchorListManagerLJIIIIZZ.getAnchorList()) != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.MUSIC_PLAYLIST.getTYPE()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
            if (anchorPublishStruct != null && (title = anchorPublishStruct.getTitle()) != null) {
                return title;
            }
            return "歌单";
        }
        return "歌单";
    }

    public static void LIZ(SongListInfo songListInfo) {
        List<AnchorPublishStruct> anchorList;
        if (songListInfo != null && songListInfo.getType() == 0 && songListInfo.getSongCount() > 0 && songListInfo.getPrivacyStatus() == 2) {
            IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
            if (iAnchorListManagerLJIIIIZZ != null && (anchorList = iAnchorListManagerLJIIIIZZ.getAnchorList()) != null && (!(anchorList instanceof Collection) || !anchorList.isEmpty())) {
                Iterator<T> it = anchorList.iterator();
                while (it.hasNext()) {
                    if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.MUSIC_PLAYLIST.getTYPE()) {
                        return;
                    }
                }
            }
            AnchorListService.LJIIIIZZ().LIZLLL(null);
        }
    }
}
