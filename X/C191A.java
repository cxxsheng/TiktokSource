package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.191A, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191A {
    @JvmStatic
    public static final void LIZ(C146D c146d, String failReason, String refer) {
        View rootView;
        Context context;
        Aweme aweme;
        AnonymousClass1939 anonymousClass1939LIZ;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (c146d == null || (rootView = c146d.getRootView()) == null || (context = rootView.getContext()) == null || (aweme = c146d.getAweme()) == null || (anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ()) == null) {
            return;
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "othershow_fail";
        anonymousClass1922.LIZJ = refer;
        anonymousClass1922.LIZLLL = failReason;
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LJI = false;
        anonymousClass1922.LIZIZ(anonymousClass1939LIZ.LIZJ(aweme));
        anonymousClass1922.LJIIIIZZ = anonymousClass1939LIZ.LJIILIIL(aweme);
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_mannor", Boolean.TRUE)));
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_scroll_back", Boolean.valueOf(MannorSlideBackExperiment.LIZ(c146d)))));
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_direct_show", Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(c146d, true)))));
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
    }
}
