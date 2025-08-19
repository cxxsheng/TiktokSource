package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.radio.DuxRadio;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383360lzf extends RecyclerView.ViewHolder {
    public final View a;
    public final Function2<C1383360lzf, String, Unit> b;
    public final Function1<String, Pair<Boolean, Boolean>> c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public final void h2(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Pair<Boolean, Boolean> pairInvoke = this.c.invoke(aid);
        boolean zBooleanValue = pairInvoke.getFirst().booleanValue();
        boolean zBooleanValue2 = pairInvoke.getSecond().booleanValue();
        DuxRadio duxRadio = (DuxRadio) this.j.getValue();
        if (duxRadio != null) {
            duxRadio.setChecked(zBooleanValue);
        }
        TextView textView = (TextView) this.j.getValue();
        if (textView != null) {
            textView.setEnabled(!zBooleanValue2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383360lzf(View view, Function1 hasSelectJudge, Function2 onSelectListener) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onSelectListener, "onSelectListener");
        Intrinsics.checkNotNullParameter(hasSelectJudge, "hasSelectJudge");
        this.a = view;
        this.b = onSelectListener;
        this.c = hasSelectJudge;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 695));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 696));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 701));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 697));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 698));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 699));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 700));
    }
}
