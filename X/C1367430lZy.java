package X;

import android.view.View;
import android.widget.SeekBar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367430lZy {
    public final Function1<? super C0QZ3, Unit> LIZ;
    public final boolean LIZIZ;
    public final Function1<? super SeekBar, Unit> LIZJ;
    public final Function1<? super TabLayout, Unit> LIZLLL;
    public final Function1<? super View, Unit> LJ;
    public final C1361800lQt LJFF;
    public final Function1<? super View, Unit> LJI;

    public C1367430lZy(Function1 function1, Function1 function12, Function1 function13, C1361800lQt c1361800lQt, Function1 function14, int i) {
        boolean z;
        Function1 function15 = function14;
        C1361800lQt filterListViewConfig = c1361800lQt;
        function1 = (i & 1) != 0 ? null : function1;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
            defaultItemAnimator.setMoveDuration(80L);
            defaultItemAnimator.setChangeDuration(80L);
            defaultItemAnimator.setAddDuration(80L);
            defaultItemAnimator.setRemoveDuration(80L);
        }
        function12 = (i & 16) != 0 ? null : function12;
        function13 = (i & 32) != 0 ? null : function13;
        filterListViewConfig = (i & 64) != 0 ? new C1361800lQt(0, null, null, false, 255) : filterListViewConfig;
        function15 = (i & 128) != 0 ? null : function15;
        Intrinsics.checkNotNullParameter(filterListViewConfig, "filterListViewConfig");
        this.LIZ = function1;
        this.LIZIZ = z;
        this.LIZJ = null;
        this.LIZLLL = function12;
        this.LJ = function13;
        this.LJFF = filterListViewConfig;
        this.LJI = function15;
    }
}
