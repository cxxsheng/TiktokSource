package X;

import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724960SPb {
    public final Function0<Unit> LIZ;
    public final Function1<BottomBarMenu, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C724960SPb(Function0<Unit> onUIInitFinish, Function1<? super BottomBarMenu, Unit> changeMenu) {
        Intrinsics.checkNotNullParameter(onUIInitFinish, "onUIInitFinish");
        Intrinsics.checkNotNullParameter(changeMenu, "changeMenu");
        this.LIZ = onUIInitFinish;
        this.LIZIZ = changeMenu;
    }
}
