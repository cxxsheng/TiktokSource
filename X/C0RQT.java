package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0RQT, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RQT {
    void preloadRecommendInfo(String str, String str2, String str3, String str4, String str5, Function1<? super MusicModel, Unit> function1);

    void preloadRecommendWithSoftBind(String str, String str2, String str3, String str4, String str5, Function1<? super MusicModel, Unit> function1);

    long resolveMusicDuration(AVMusic aVMusic, String str);
}
