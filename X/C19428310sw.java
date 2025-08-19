package X;

import android.app.Activity;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19428310sw {
    public final Activity LIZ;
    public final View LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final Function1<Boolean, Unit> LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19428310sw(Activity activity, View anchor, String title, String subTitle, String button, String defaultToastText, String type, boolean z, Function1<? super Boolean, Unit> dismissCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(defaultToastText, "defaultToastText");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dismissCallBack, "dismissCallBack");
        this.LIZ = activity;
        this.LIZIZ = anchor;
        this.LIZJ = title;
        this.LIZLLL = subTitle;
        this.LJ = button;
        this.LJFF = defaultToastText;
        this.LJI = type;
        this.LJII = z;
        this.LJIIIIZZ = dismissCallBack;
    }
}
