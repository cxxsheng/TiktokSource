package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService;
import com.ss.android.ugc.aweme.choosemusic.searchmusic.impl.SearchMusicServiceImpl;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.network.bean.SearchMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344710kzK implements ISearchMusicService {
    public static final C1344710kzK LIZIZ = new C1344710kzK();
    public final /* synthetic */ ISearchMusicService LIZ;

    @Override // com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService
    public final AbstractC1344790kzS LIZIZ(Fragment fragment, C1344900kzd callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.LIZ.LIZIZ(fragment, callback);
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService
    public final C0ZGB LIZJ(SearchMusic searchMusic, LogPbBean logPb, String logPbStr) {
        Intrinsics.checkNotNullParameter(searchMusic, "searchMusic");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(logPbStr, "logPbStr");
        return this.LIZ.LIZJ(searchMusic, logPb, logPbStr);
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    public C1344710kzK() {
        ISearchMusicService searchMusicServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchMusicService.class, false);
        if (serviceFromMap != null) {
            searchMusicServiceImpl = (ISearchMusicService) serviceFromMap;
        } else {
            searchMusicServiceImpl = new SearchMusicServiceImpl();
        }
        this.LIZ = searchMusicServiceImpl;
    }
}
