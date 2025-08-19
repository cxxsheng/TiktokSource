package X;

import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793500Uxl {
    public static NetworkException LIZ(Scene scene, Step step) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        return new NetworkException(-1, "no data", scene, step, null, null);
    }
}
