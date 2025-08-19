package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.preload.refactor.CacheVideoMethod;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0ceX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1024300ceX {
    boolean LIZ(String str);

    void LIZIZ(CacheVideoMethod cacheVideoMethod, String str);

    String LIZJ(String str);

    Disposable LIZLLL(Video video, Aweme aweme);

    void LJFF();

    String LJI(CacheVideoMethod cacheVideoMethod, String str);

    FamiliarFeedStashType getDownloadType();
}
