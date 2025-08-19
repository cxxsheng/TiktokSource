package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.movie.api.MovieDetailAPi;
import io.reactivex.Observable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2C, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2C {
    @JvmStatic
    public static Observable LIZ(int i, String templates, String cutSameVersion, String str, String effectSdkVersion, String featureBits) {
        Intrinsics.checkNotNullParameter(templates, "templates");
        Intrinsics.checkNotNullParameter(cutSameVersion, "cutSameVersion");
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        Intrinsics.checkNotNullParameter(featureBits, "featureBits");
        return ((MovieDetailAPi.MvDetail) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(MovieDetailAPi.LIZ).build().create(MovieDetailAPi.MvDetail.class)).getMergedMvDetail(templates, cutSameVersion, str, i, effectSdkVersion, false, false, featureBits);
    }
}
