package X;

import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DMO, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DMO {
    public final AwemeSearchMusicList.MusicSearchCorrectInfo LIZ;
    public final String LIZIZ;

    public C1DMO(AwemeSearchMusicList.MusicSearchCorrectInfo correctInfo, String keyword) {
        Intrinsics.checkNotNullParameter(correctInfo, "correctInfo");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = correctInfo;
        this.LIZIZ = keyword;
    }
}
