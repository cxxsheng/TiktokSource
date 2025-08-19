package X;

import com.ss.android.ugc.aweme.sticker.repository.api.FavoriteModifyFrom;
import com.ss.android.ugc.aweme.sticker.repository.internals.favorite.DefaultFavoriteStickerEditor;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import io.reactivex.Single;
import java.util.List;

/* renamed from: X.0G7E, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0G7E {
    Single<List<String>> LIZJ(Effect effect, boolean z, FavoriteModifyFrom favoriteModifyFrom);

    Single<FetchFavoriteListResponse> LJ(boolean z, C0G50 c0g50);

    void LJIIIIZZ(boolean z);

    boolean LJIIJ(Effect effect);

    boolean LJIILIIL(String str);

    DefaultFavoriteStickerEditor LJIJJLI();
}
