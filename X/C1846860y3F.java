package X;

import android.view.View;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846860y3F {
    public final View LIZ;
    public final LinearLayout LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Function0<Unit> LJFF;
    public final String LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;
    public SharePackage LJIIIZ;
    public Aweme LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public Function0<Unit> LJIILIIL;

    public C1846860y3F(View mRootView, LinearLayout mIMLayout, String enterFrom, String enterMethod, String moreEnterMethod, Function0<Unit> closeDialog, String scene) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        Intrinsics.checkNotNullParameter(mIMLayout, "mIMLayout");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(moreEnterMethod, "moreEnterMethod");
        Intrinsics.checkNotNullParameter(closeDialog, "closeDialog");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = mRootView;
        this.LIZIZ = mIMLayout;
        this.LIZJ = enterFrom;
        this.LIZLLL = enterMethod;
        this.LJ = moreEnterMethod;
        this.LJFF = closeDialog;
        this.LJI = scene;
        this.LJII = true;
        this.LJIIIIZZ = true;
    }
}
