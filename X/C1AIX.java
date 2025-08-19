package X;

import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIX, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AIX implements C1AIY {
    public final /* synthetic */ C1AIY LIZ;

    @Override // X.C1AIY
    public final C1327810kY4 LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C1AIY
    public final Function1<Rect, Unit> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.C1AIY
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.C1AIY
    public final C1BDC LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.C1AIY
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.C1AIY
    public final Fragment getFragment() {
        return this.LIZ.getFragment();
    }

    @Override // X.C1AIY
    public final FeedScene getScene() {
        return this.LIZ.getScene();
    }

    @Override // X.C1AIY
    public final boolean isDarkMode() {
        return this.LIZ.isDarkMode();
    }

    public C1AIX(PageContext pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.LIZ = pageContext;
    }
}
