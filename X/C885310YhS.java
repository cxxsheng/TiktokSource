package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.widget.span.pager.PagerSnapAlignHelper;
import com.ss.android.ugc.aweme.xsearch.horizontallist.ILynxSearchHorizontal;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C885310YhS extends SearchMultiVideoSubHolder {
    public final InterfaceC885490Yhk l;

    /* renamed from: m, reason: collision with root package name */
    public C885120Yh9 f2628m;
    public final Lazy n;
    public C881520YbL o;
    public ILynxSearchHorizontal.ActiveArea p;
    public final Lazy q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder
    public a0 LIZ() {
        return (a0) this.r.getValue();
    }

    public final PagerSnapAlignHelper LIZIZ() {
        return (PagerSnapAlignHelper) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C0YD0 c0yd0;
        C875950YHu c875950YHu;
        super.LJIIIIZZ();
        C885120Yh9 c885120Yh9 = this.f2628m;
        if (c885120Yh9 != null && (c0yd0 = c885120Yh9.LIZ) != null && (c875950YHu = c0yd0.LJIIJJI) != null) {
            c875950YHu.setScene("pause");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C0YD0 c0yd0;
        C875950YHu c875950YHu;
        super.LJIIIZ();
        C885120Yh9 c885120Yh9 = this.f2628m;
        if (c885120Yh9 != null && (c0yd0 = c885120Yh9.LIZ) != null && (c875950YHu = c0yd0.LJIIJJI) != null) {
            c875950YHu.setScene("pause");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        C0YD0 c0yd0;
        C0Y11 c0y11;
        if (this.e && !this.f) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YhR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ().LJIILL();
                }
            });
            this.f = true;
        }
        C885120Yh9 c885120Yh9 = this.f2628m;
        if (c885120Yh9 != null && (c0yd0 = c885120Yh9.LIZ) != null) {
            List<Aweme> awemeList = c0yd0.LIZ.getAwemeList();
            if (awemeList != null && awemeList.size() > 0 && (c0y11 = this.c) != null) {
                c0y11.IU(awemeList.get(0));
            }
            C875950YHu c875950YHu = c0yd0.LJIIJJI;
            if (c875950YHu != null) {
                c875950YHu.LIZ();
                c875950YHu.onFirstFrame();
            }
        }
    }

    public final void LIZLLL(Integer num) {
        if (num != null) {
            num.intValue();
            LIZIZ().LIZJ(num.intValue());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LJ(String str) {
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    LIZIZ().LIZLLL(1);
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    LIZIZ().LIZLLL(0);
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    LIZIZ().LIZLLL(3);
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    LIZIZ().LIZLLL(2);
                    break;
                }
                break;
        }
    }

    public void LIZJ(View view, a0 manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        C881520YbL c881520YbL = new C881520YbL((RecyclerView) view, (SearchScrollStateManager) manager);
        c881520YbL.LJJI(this.p.getX(), this.p.getY(), this.p.getWidth(), this.p.getHeight());
        this.o = c881520YbL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C885310YhS(RecyclerView listView, View itemView, C0Y11 c0y11, InterfaceC872300Y3t interfaceC872300Y3t, boolean z, SearchHorizontalSubHolder updateVideoCardUIListener) {
        super(listView, itemView, c0y11, interfaceC872300Y3t, z);
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(updateVideoCardUIListener, "updateVideoCardUIListener");
        this.l = updateVideoCardUIListener;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(616));
        this.p = new ILynxSearchHorizontal.ActiveArea(0.0f, 0.0f, 0.0f, 0.0f);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(615));
        LIZIZ().attachToRecyclerView(listView);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(listView, this, 98));
    }
}
