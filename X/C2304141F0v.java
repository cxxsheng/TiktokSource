package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.Dex2oatOptConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304141F0v {
    public static final Dex2oatOptConfig LIZ(Keva repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return new Dex2oatOptConfig(repo.getInt("enable", 0), repo.getInt("installCount", 0), repo.getFloat("failureRate", 0.0f), repo.getInt("loadDexTime", 0), repo.getInt("failureCount", 0), repo.getString("strategyConfig", null));
    }
}
