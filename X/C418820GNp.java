package X;

import android.view.View;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418820GNp {
    public final Function1<C417810GJs, Unit> LIZ;
    public final Function2<AigcClickType, Function0<Unit>, Unit> LIZIZ;
    public final Function1<View, Unit> LIZJ;
    public final Function1<View, Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C418820GNp(Function1 function1, Function2 function2, Function1 function12, Function1 function13, Function0 function0, int i) {
        Function0 function02 = function0;
        this((Function0) null, (i & 32) != 0 ? null : function02, function1, function12, (i & 8) != 0 ? null : function13, function2);
    }

    public C418820GNp(Function0 function0, Function0 function02, Function1 clickRetryBtn, Function1 clickBackView, Function1 function1, Function2 clickNoticeBtn) {
        Intrinsics.checkNotNullParameter(clickRetryBtn, "clickRetryBtn");
        Intrinsics.checkNotNullParameter(clickNoticeBtn, "clickNoticeBtn");
        Intrinsics.checkNotNullParameter(clickBackView, "clickBackView");
        this.LIZ = clickRetryBtn;
        this.LIZIZ = clickNoticeBtn;
        this.LIZJ = clickBackView;
        this.LIZLLL = function1;
        this.LJ = function0;
        this.LJFF = function02;
    }
}
