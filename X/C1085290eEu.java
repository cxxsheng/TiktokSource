package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085290eEu implements InterfaceC1085420eF7 {
    public final Activity LIZ;
    public final Aweme LIZIZ;
    public final Fragment LIZJ;
    public SceneType LIZLLL;
    public int LJ;
    public String LJFF;

    @Override // X.InterfaceC1085420eF7
    public final String LIZ() {
        return this.LJFF;
    }

    public C1085290eEu(Activity activity, Aweme aweme, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZLLL = SceneType.initial;
        this.LJ = 1;
        this.LJFF = "";
        this.LIZ = activity;
        this.LIZIZ = aweme;
        this.LIZJ = fragment;
    }
}
