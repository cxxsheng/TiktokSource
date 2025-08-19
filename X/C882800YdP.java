package X;

import Y.ACallableS408S0100000_21;
import Y.ACallableS55S0300000_21;
import Y.AObjectS501S0100000_21;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.preload.LightenImagePreLoadManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0YdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882800YdP<T, E> {
    public final Function0<List<E>> LIZ;
    public final RecyclerView.LayoutManager LIZIZ;
    public final InterfaceC882820YdR<T, E> LIZJ;
    public final Integer LIZLLL;
    public int LJ;
    public int LJFF;
    public final TransmitHandler LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public C884720YgV LJIIIZ;
    public int LJIIJ;
    public final Lazy LJIIJJI;

    public final void LIZ(Integer num, final boolean z) {
        int iIntValue;
        int spanCount;
        int i;
        final int i2;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = this.LJ + 1;
        if (num != null) {
            intRef.element = num.intValue() + 1;
        }
        if (intRef.element == -1) {
            return;
        }
        int i3 = this.LJ;
        if (this.LJII) {
            Integer num2 = this.LIZLLL;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                RecyclerView.LayoutManager layoutManager = this.LIZIZ;
                if (layoutManager instanceof GridLayoutManager) {
                    spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                    i = this.LJIIIIZZ;
                } else if (!(layoutManager instanceof LinearLayoutManager) && (layoutManager instanceof StaggeredGridLayoutManager)) {
                    spanCount = ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
                    i = this.LJIIIIZZ;
                } else {
                    iIntValue = this.LJIIIIZZ;
                }
                iIntValue = spanCount * i;
            }
            int i4 = this.LJ - this.LJFF;
            if (i4 > 0 && !z) {
                iIntValue -= i4;
            }
            List<E> listInvoke = this.LIZ.invoke();
            if (listInvoke != null) {
                int size = listInvoke.size();
                if (i3 + iIntValue > size - 1) {
                    if (size > this.LJIIJ) {
                        this.LJIIJ = size;
                        if (C882750YdK.LIZLLL) {
                            Task.callInBackground(new ACallableS408S0100000_21(this, 8));
                        }
                    }
                    i2 = (-1) + (size - i3);
                } else {
                    i2 = iIntValue;
                }
                if (i2 > 0) {
                    this.LJI.post(new Runnable(this, intRef, i2, z) { // from class: X.0YdQ
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ C882800YdP<T, E> a;
                        public final /* synthetic */ Ref.IntRef b;
                        public final /* synthetic */ int c;

                        {
                            this.a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            List list = (List) this.a.LIZ.invoke();
                            if (list != null && this.b.element + this.c <= list.size()) {
                                int i5 = this.b.element;
                                List listSubList = list.subList(i5, this.c + i5);
                                int i6 = this.c;
                                Ref.IntRef intRef2 = this.b;
                                C882800YdP<T, E> c882800YdP = this.a;
                                Task.callInBackground(new ACallableS55S0300000_21(c882800YdP, listSubList, intRef2, 1));
                                c882800YdP.LJ = RangesKt___RangesKt.coerceAtLeast(c882800YdP.LJ, (intRef2.element + i6) - 1);
                            }
                        }
                    });
                }
            }
        }
    }

    public C882800YdP(AObjectS501S0100000_21 dataProvider, RecyclerView.LayoutManager layoutManager, LightenImagePreLoadManager preLoadListener, Integer num) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(preLoadListener, "preLoadListener");
        this.LIZ = dataProvider;
        this.LIZIZ = layoutManager;
        this.LIZJ = preLoadListener;
        this.LIZLLL = num;
        this.LJ = 3;
        this.LJFF = 3;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreloadHelper_<init>_mainHandler");
        this.LJI = transmitHandler;
        this.LJII = true;
        this.LJIIIIZZ = 1;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, (C882800YdP<Object, Object>) 506));
        LIZ(3, false);
    }
}
