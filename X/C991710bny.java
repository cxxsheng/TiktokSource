package X;

import Y.ASListenerS14S0100000_23;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991710bny {
    public final GuessLikeRecyclerView LIZ;
    public final C991430bnW LIZIZ;
    public final LifecycleOwner LIZJ;
    public OScrollStateHelper LIZLLL;
    public final List<InterfaceC1002100c4j> LJ;
    public final List<InterfaceC991700bnx> LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final MutableLiveData<Direction> LJIILJJIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C991710bny(final GuessLikeRecyclerView recyclerView, C991430bnW guessLikeContext, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = recyclerView;
        this.LIZIZ = guessLikeContext;
        this.LIZJ = lifecycleOwner;
        ArrayList arrayList = new ArrayList();
        this.LJ = arrayList;
        this.LJFF = new ArrayList();
        this.LJIIIZ = 5;
        this.LJIIJJI = true;
        this.LJIIL = -1;
        this.LJIILJJIL = new MutableLiveData<>(Direction.DOWN);
        Integer num = null;
        Object[] objArr = 0;
        if (ViewCompat.isAttachedToWindow(recyclerView)) {
            OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(num, objArr == true ? 1 : 0, lifecycleOwner, 3);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                oScrollStateHelper.LIZ((InterfaceC1002100c4j) it.next());
            }
            ((ArrayList) this.LJ).clear();
            this.LIZLLL = oScrollStateHelper;
            oScrollStateHelper.LIZJ(recyclerView);
            OScrollStateHelper oScrollStateHelper2 = this.LIZLLL;
            if (oScrollStateHelper2 != null) {
                oScrollStateHelper2.e = new C991730bo0(this.LIZ);
            }
            recyclerView.addOnChildAttachStateChangeListener(new C991740bo1(this));
            OScrollStateHelper oScrollStateHelper3 = this.LIZLLL;
            if (oScrollStateHelper3 != null) {
                oScrollStateHelper3.LIZIZ(new ASListenerS14S0100000_23(this, 10));
            }
            this.LIZIZ.a.getLifeCycleOwner().getLifecycle().addObserver(new C991650bns(this));
            InterfaceC991760bo3 scrollStrategy = recyclerView.getScrollStrategy();
            if (scrollStrategy != null) {
                scrollStrategy.LIZ(new C991630bnq(this));
            }
        } else {
            recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0bnz
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    recyclerView.removeOnAttachStateChangeListener(this);
                    C991710bny c991710bny = this;
                    OScrollStateHelper oScrollStateHelper4 = new OScrollStateHelper(null, null, this.LIZJ, 3);
                    Iterator it2 = ((ArrayList) this.LJ).iterator();
                    while (it2.hasNext()) {
                        oScrollStateHelper4.LIZ((InterfaceC1002100c4j) it2.next());
                    }
                    ((ArrayList) this.LJ).clear();
                    c991710bny.LIZLLL = oScrollStateHelper4;
                    OScrollStateHelper oScrollStateHelper5 = this.LIZLLL;
                    if (oScrollStateHelper5 != null) {
                        oScrollStateHelper5.LIZJ(recyclerView);
                    }
                    C991710bny c991710bny2 = this;
                    OScrollStateHelper oScrollStateHelper6 = c991710bny2.LIZLLL;
                    if (oScrollStateHelper6 != null) {
                        oScrollStateHelper6.e = new C991730bo0(c991710bny2.LIZ);
                    }
                    recyclerView.addOnChildAttachStateChangeListener(new C991740bo1(this));
                    C991710bny c991710bny3 = this;
                    OScrollStateHelper oScrollStateHelper7 = c991710bny3.LIZLLL;
                    if (oScrollStateHelper7 != null) {
                        oScrollStateHelper7.LIZIZ(new ASListenerS14S0100000_23(c991710bny3, 10));
                    }
                    this.LIZIZ.a.getLifeCycleOwner().getLifecycle().addObserver(new C991650bns(this));
                    InterfaceC991760bo3 scrollStrategy2 = recyclerView.getScrollStrategy();
                    if (scrollStrategy2 != null) {
                        scrollStrategy2.LIZ(new C991630bnq(this));
                    }
                }
            });
        }
        if (!ViewCompat.isAttachedToWindow(recyclerView)) {
            OScrollStateHelper oScrollStateHelper4 = this.LIZLLL;
            if (oScrollStateHelper4 != null) {
                oScrollStateHelper4.LJIILIIL();
            }
            this.LIZLLL = null;
            return;
        }
        recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0bo2
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                recyclerView.removeOnAttachStateChangeListener(this);
                OScrollStateHelper oScrollStateHelper5 = this.LIZLLL;
                if (oScrollStateHelper5 != null) {
                    oScrollStateHelper5.LJIILIIL();
                }
                this.LIZLLL = null;
            }
        });
    }
}
