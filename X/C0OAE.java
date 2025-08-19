package X;

import android.app.Activity;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OAE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OAE {
    public final Activity LIZ;
    public final Keva LIZIZ;
    public C0OAA LIZJ;

    public C0OAE(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        Keva repo = Keva.getRepo("record_dock_bar");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZIZ = repo;
    }
}
