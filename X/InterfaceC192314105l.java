package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.105l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public interface InterfaceC192314105l {
    void LIZ();

    void LIZIZ();

    void LIZJ(RecyclerView.Adapter<?> adapter, Function1<? super Context, ? extends RecyclerView> function1);

    View getView();

    boolean isInit();

    void setAdapter(RecyclerView.Adapter<?> adapter);

    void setOnScrollChangedListener(Function0<Unit> function0);

    void setOnScrollListener(Function0<Unit> function0);

    void setRecommendCardAnimationStatus(boolean z);
}
