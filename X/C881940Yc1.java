package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881940Yc1 extends SearchMultiVideoSubHolder {
    public final InterfaceC881440YbD l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2611m;
    public C881640YbX n;
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        super.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder
    public final a0 LIZ() {
        return (a0) this.f2611m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        if (this.e) {
            this.f = true;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Yc2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ().LJIILL();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881940Yc1(RecyclerView listView, View itemView, C0Y11 c0y11, InterfaceC872300Y3t interfaceC872300Y3t, C881990Yc6 backFromDetailPositionGetter) {
        super(listView, itemView, c0y11, interfaceC872300Y3t, true);
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(backFromDetailPositionGetter, "backFromDetailPositionGetter");
        this.l = backFromDetailPositionGetter;
        this.f2611m = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(listView, this, 96));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(616));
    }
}
