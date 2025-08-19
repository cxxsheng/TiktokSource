package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import java.util.Map;

/* renamed from: X.168n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207682168n {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final PoiTradeGoodsLifeComment LIZJ;
    public final AnchorType LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;
    public final Integer LJI;
    public final Boolean LJII;

    public C207682168n(Aweme aweme, String str, AnchorType anchorType, PoiTradeGoodsLifeComment poiTradeGoodsLifeComment, String str2, Map map, Integer num, Boolean bool, int i) {
        aweme = (i & 1) != 0 ? null : aweme;
        str = (i & 2) != 0 ? null : str;
        anchorType = (i & 4) != 0 ? null : anchorType;
        poiTradeGoodsLifeComment = (i & 8) != 0 ? null : poiTradeGoodsLifeComment;
        str2 = (i & 64) != 0 ? null : str2;
        map = (i & 128) != 0 ? null : map;
        num = (i & 256) != 0 ? null : num;
        bool = (i & 512) != 0 ? null : bool;
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = poiTradeGoodsLifeComment;
        this.LIZLLL = anchorType;
        this.LJ = str2;
        this.LJFF = map;
        this.LJI = num;
        this.LJII = bool;
    }
}
