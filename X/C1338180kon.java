package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338180kon implements InterfaceC1338190koo {
    public static final C1338180kon LIZIZ = new C1338180kon();
    public final /* synthetic */ InterfaceC1338190koo LIZ = C1337690ko0.LIZIZ.LIZIZ();

    @Override // X.InterfaceC1338190koo
    public final boolean LIZ(Bundle bundle, String str) {
        return this.LIZ.LIZ(bundle, str);
    }

    @Override // X.InterfaceC1338190koo
    public final void LIZIZ(Bundle bundle, JSONObject jSONObject, List<? extends Aweme> list) {
        this.LIZ.LIZIZ(bundle, jSONObject, list);
    }

    @Override // X.InterfaceC1338190koo
    public final String LIZJ(Aweme aweme) {
        return this.LIZ.LIZJ(aweme);
    }

    @Override // X.InterfaceC1338190koo
    public final InterfaceC1668680tPr LIZLLL(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LIZLLL(feedParam, bundle);
    }

    @Override // X.InterfaceC1338190koo
    public final InterfaceC1668680tPr LJ(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJ(feedParam, bundle);
    }
}
