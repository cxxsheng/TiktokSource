package X;

import com.ss.android.ugc.aweme.favorites.api.MediumApi;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19458210xl {
    @JvmStatic
    public static C19458110xk LIZ(int i, long j, String uid, String secUid) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        C19458110xk c19458110xk = MediumApi.LIZ.getMediumList(uid, secUid, j, i).get();
        Intrinsics.checkNotNullExpressionValue(c19458110xk, "get(...)");
        return c19458110xk;
    }
}
