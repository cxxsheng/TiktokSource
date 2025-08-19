package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.preload.PreloadScene;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;

/* renamed from: X.10mB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public interface InterfaceC19386410mB {
    void LIZ(String str, String str2, int i, int i2, String str3, PreloadScene preloadScene);

    void LIZIZ(PreloadScene preloadScene);

    void LIZJ(PreloadScene preloadScene);

    void LIZLLL(PreloadScene preloadScene, PreloadType preloadType);

    FeedItemList LJ(String str, String str2, PreloadScene preloadScene, long j, long j2);

    boolean LJFF(String str, String str2, PreloadScene preloadScene, PreloadType preloadType);

    void LJI(String str, String str2, Aweme aweme, String str3, PreloadScene preloadScene);

    UserResponse LJII(String str, String str2, PreloadScene preloadScene, long j, long j2);

    void LJIIIIZZ(String str, String str2, int i, PreloadScene preloadScene, PreloadType preloadType);

    FeedItemList LJIIIZ(String str, PreloadType preloadType, long j, long j2);
}
