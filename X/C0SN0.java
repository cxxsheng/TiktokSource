package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.ugc.android.editor.components.base.console.ConsoleItemType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SN0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SN0 {
    public final Function1<C0SN4, Unit> LIZ;
    public final Function2<View, ConsoleItemType, Unit> LIZIZ;
    public final Function1<Integer, ViewGroup> LIZJ;

    public C0SN0(Function1 onUIInitFinish, Function1 onGetCacheView, Function2 onItemClick) {
        Intrinsics.checkNotNullParameter(onUIInitFinish, "onUIInitFinish");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onGetCacheView, "onGetCacheView");
        this.LIZ = onUIInitFinish;
        this.LIZIZ = onItemClick;
        this.LIZJ = onGetCacheView;
    }
}
