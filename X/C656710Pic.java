package X;

import Y.ASListenerS8S0100000_15;
import Y.ATListenerS622S0100000_15;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.view.ScrollLyricAdapterV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656710Pic {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final C656890Piu LIZ;
    public final ScrollLyricConfigV2 LIZIZ;
    public final C653050Pci LIZJ;
    public final TransmitHandler LIZLLL;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public final int LJII;
    public Function1<? super Boolean, Unit> LJIIIIZZ;
    public final ATListenerS622S0100000_15 LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public Integer LJIILIIL;
    public final C656720Pid LJIILJJIL;
    public final RunnableC656750Pig LJIILL;

    public final void LIZ(boolean z) {
        if (z) {
            QmiHandler.removeCallbacks2(this.LIZLLL, this.LJIILL);
            return;
        }
        Integer num = this.LJIILIIL;
        if (num == null || num.intValue() != 0 || !this.LJI) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LJIILL);
        this.LIZLLL.postDelayed(this.LJIILL, 2000L);
    }

    public final void LIZIZ(boolean z) {
        ScrollLyricAdapterV2 scrollLyricAdapterV2;
        LinearLayoutManager linearLayoutManager;
        int i = this.LIZJ.LIZLLL;
        if (i != this.LJ || z) {
            this.LIZIZ.LIZIZ(i);
            RecyclerView.Adapter adapter = this.LIZ.getAdapter();
            if ((adapter instanceof ScrollLyricAdapterV2) && (scrollLyricAdapterV2 = (ScrollLyricAdapterV2) adapter) != null) {
                if (!this.LJFF) {
                    if (Math.abs(i - this.LJ) > this.LJII && scrollLyricAdapterV2.a.LIZ > 0) {
                        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            linearLayoutManager.scrollToPositionWithOffset(i, 0);
                        } else {
                            LIZLLL(i);
                        }
                    } else {
                        LIZLLL(i);
                    }
                }
                scrollLyricAdapterV2.notifyDataSetChanged();
            }
            this.LJ = i;
        }
    }

    public final void LIZJ(boolean z) {
        this.LJFF = z;
        ScrollLyricConfigV2 scrollLyricConfigV2 = this.LIZIZ;
        if (scrollLyricConfigV2.LJIILJJIL != z) {
            scrollLyricConfigV2.LJIILJJIL = z;
            RecyclerView.Adapter adapter = this.LIZ.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            Function1<? super Boolean, Unit> function1 = this.LJIIIIZZ;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
        }
        if (z) {
            C656720Pid c656720Pid = this.LJIILJJIL;
            C656890Piu v = this.LIZ;
            c656720Pid.getClass();
            Intrinsics.checkNotNullParameter(v, "v");
            if (!c656720Pid.a) {
                c656720Pid.a = true;
                v.addOnScrollListener(c656720Pid);
                return;
            }
            return;
        }
        C656720Pid c656720Pid2 = this.LJIILJJIL;
        C656890Piu v2 = this.LIZ;
        c656720Pid2.getClass();
        Intrinsics.checkNotNullParameter(v2, "v");
        c656720Pid2.a = false;
        v2.removeOnScrollListener(c656720Pid2);
    }

    public final void LIZLLL(int i) {
        if (this.LIZ.getLayoutManager() == null) {
            return;
        }
        C656720Pid c656720Pid = this.LJIILJJIL;
        int i2 = 0;
        if (c656720Pid.a) {
            C656890Piu v = this.LIZ;
            Intrinsics.checkNotNullParameter(v, "v");
            c656720Pid.a = false;
            v.removeOnScrollListener(c656720Pid);
        }
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() > 0) {
                this.LIZ.smoothScrollToPosition(0);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("KtvScrollController");
                sb.append(" :");
                sb.append("smoothScrollTo: target 0");
                sb.append(", invoke class :");
                sb.append(C656710Pic.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        C656890Piu c656890Piu = this.LIZ;
        if (i > 0) {
            i2 = 0 + i;
        }
        c656890Piu.smoothScrollToPosition(i2);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Pig] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Pid] */
    public C656710Pic(C656890Piu lyricView, ScrollLyricConfigV2 config, C653050Pci displayModel) {
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        this.LIZ = lyricView;
        this.LIZIZ = config;
        this.LIZJ = displayModel;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LyricScrollControllerV2_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = -1;
        this.LJI = true;
        this.LJII = 7;
        this.LJIIIZ = new ATListenerS622S0100000_15(this, 6);
        this.LJIILJJIL = new C656770Pii() { // from class: X.0Pid
            public Integer b;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                this.b = Integer.valueOf(i);
                if (i == 0) {
                    C656710Pic c656710Pic = this.c;
                    RecyclerView.LayoutManager layoutManager = c656710Pic.LIZ.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                    c656710Pic.LJIIJJI = iFindFirstVisibleItemPosition;
                    c656710Pic.LJIIL = iFindFirstVisibleItemPosition;
                    c656710Pic.LJIIJ = 0;
                    Integer value = this.c.LIZIZ.LJIILIIL.getValue();
                    int i2 = this.c.LJIIL;
                    if (value == null || value.intValue() != i2) {
                        C656710Pic c656710Pic2 = this.c;
                        c656710Pic2.LIZIZ.LJIILIIL.setValue(Integer.valueOf(c656710Pic2.LJIIL));
                        InterfaceC653610Pdc.LIZ.getClass();
                    }
                    C656710Pic c656710Pic3 = this.c;
                    c656710Pic3.LIZLLL(c656710Pic3.LJIIL);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.c.LJIIL);
                    sb.append("---");
                    sb.append(i);
                    ALogger.i("onScrollStateChanged", StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Integer num;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                C656710Pic c656710Pic = this.c;
                int i3 = c656710Pic.LJIIJ + i2;
                c656710Pic.LJIIJ = i3;
                int i4 = (i3 / c656710Pic.LIZIZ.LIZ) + c656710Pic.LJIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i4);
                sb.append("---");
                sb.append(i2);
                ALogger.i("onScrollStateChanged", StringBuilderCache.release(sb));
                C653760Pdr c653760Pdr = InterfaceC653610Pdc.LIZ;
                c653760Pdr.getClass();
                C656710Pic c656710Pic2 = this.c;
                if (i4 == c656710Pic2.LJIIJJI) {
                    if (i4 == c656710Pic2.LJIIL) {
                        Integer value = c656710Pic2.LIZIZ.LJIILIIL.getValue();
                        if (value != null && i4 == value.intValue()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i4);
                sb2.append("----");
                sb2.append(this.c.LJIIJJI);
                ALogger.e("onScrollStateChanged", StringBuilderCache.release(sb2));
                Integer value2 = this.c.LIZIZ.LJIILIIL.getValue();
                if ((value2 == null || value2.intValue() != i4) && ((num = this.b) == null || num.intValue() != 2)) {
                    c653760Pdr.getClass();
                    this.c.LIZIZ.LJIILIIL.setValue(Integer.valueOf(i4));
                }
                this.c.LJIIJJI = i4;
            }
        };
        lyricView.addOnScrollListener(new ASListenerS8S0100000_15(this, 2));
        this.LJIILL = new Runnable() { // from class: X.0Pig
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1<? super Boolean, Unit> function1 = this.a.LJIIIIZZ;
                if (function1 != null) {
                    function1.invoke(null);
                }
                this.a.LIZIZ(true);
            }
        };
    }
}
