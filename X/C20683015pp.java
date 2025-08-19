package X;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20683015pp {
    public final Activity LIZ;
    public final User LIZIZ;
    public final boolean LIZJ;
    public Handler LIZLLL;
    public List<? extends Aweme> LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public HashMap<String, String> LJIIIIZZ;
    public Bundle LJIIIZ;

    public C20683015pp(Activity activity, User user, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = user;
        this.LIZJ = z;
    }
}
