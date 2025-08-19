package X;

import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.discovery.adapter.TeenAlbumViewHolder;
import kotlin.Lazy;

/* renamed from: X.0k0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307170k0m {
    public static void LIZ(GeneralCard generalCard) {
        TeenAlbumCard albumCard;
        TeenAlbumInfo albumInfo;
        if (!C1295300jhd.LIZ() && generalCard != null && generalCard.getCardType() == 2 && (albumCard = generalCard.getAlbumCard()) != null && (albumInfo = albumCard.getAlbumInfo()) != null) {
            Lazy<int[]> lazy = TeenAlbumViewHolder.q;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(albumInfo.getClipCover()));
            lightenImageRequestBuilderLoad.LIZLLL(TeenAlbumViewHolder.q.getValue());
            lightenImageRequestBuilderLoad.callerId("TEEN_PRELOAD_ALBUM_COVER_TAG");
            lightenImageRequestBuilderLoad.loadBitmap();
        }
    }
}
