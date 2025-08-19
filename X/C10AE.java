package X;

import O.O;
import Y.AContinuationS683S0100000_38;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10AE, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10AE extends RecyclerView.Adapter<AbstractC19245310Au> implements C10AG, C09H8 {
    public C19245410Av a;
    public SectionInteractType b;
    public PadChannelSectionType c;
    public String d;
    public C10CJ e;
    public Function0<C10BG> f;
    public ArrayList<C19244810Ap> g;
    public C10CJ h;
    public C10AH i;
    public boolean j;
    public final C10AP k;
    public final ArrayList<C19244810Ap> l;

    /* renamed from: m, reason: collision with root package name */
    public C109M f3878m;
    public RecyclerView n;
    public final TransmitHandler o;
    public final C10AO p;
    public int q;
    public int r;
    public Function1<? super ViewGroup, ? extends AbstractC19245310Au> s;

    /* renamed from: t, reason: collision with root package name */
    public Function2<Object, ? super Integer, Unit> f3879t;
    public Function2<Object, ? super Integer, Unit> u;
    public Function2<Object, ? super Integer, Unit> v;

    public C10AE() {
        this(null);
    }

    @Override // X.C09H8
    public final List<String> getAwemeIdList() {
        return null;
    }

    @Override // X.C10AG
    public final List<C19244810Ap> LLLILZJ() {
        return this.g;
    }

    @Override // X.C09H8
    public final boolean LLLLIIL() {
        return this.j;
    }

    @Override // X.C10AG
    public final void clearData() {
        this.l.clear();
        ArrayList<C19244810Ap> arrayList = this.g;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // X.C09H8
    public final List<String> LJJIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator<C19244810Ap> it = this.l.iterator();
        while (it.hasNext()) {
            C19244810Ap next = it.next();
            C10CE.LIZ.getClass();
            arrayList.add(C10CE.LIZLLL(next));
        }
        return arrayList;
    }

    public final void LLLLIL() {
        try {
            RecyclerView recyclerView = this.n;
            if (recyclerView != null) {
                if (!recyclerView.isComputingLayout() && recyclerView.getScrollState() == 0) {
                    notifyItemRangeChanged(0, this.l.size());
                } else {
                    C109X.LJ("PadTheaterChannelAdapter", "recyclerView is computing layout or scrolling,post delay");
                    this.o.postDelayed(this.p, 50L);
                }
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.car.ada.pad36", "noitrancha1saf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("PadTheaterChannelAdapter", O.C("cannot notify dataset change:", e.getMessage()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        Integer numLJ;
        int iIntValue;
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        C10AH c10ah = this.i;
        if (c10ah != null && (numLJ = c10ah.LJ()) != null) {
            int iIntValue2 = numLJ.intValue();
            Integer numLIZJ = c10ah.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 1;
            }
            int iMin = Math.min(iIntValue2 * iIntValue, this.l.size());
            if (iMin != -1 && iMin > 0) {
                return iMin;
            }
        }
        C109M c109m = this.f3878m;
        if (c109m != null) {
            return Math.min(c109m.LIZ() * (breakPointClassLJIIIZ.LIZIZ.LIZ / c109m.LIZIZ()), this.l.size());
        }
        return Math.min(this.l.size(), this.q * this.r);
    }

    @Override // X.C10AG
    public final void LJJII(boolean z) {
        LLLLL(z);
    }

    @Override // X.C10AG
    public final void LLIFFJFJJ(C19245410Av c19245410Av) {
        LLLLLIL(c19245410Av);
    }

    @Override // X.C10AG
    public final void LLJJIJIL(C10AH c10ah) {
        LLLLLJIL(c10ah);
    }

    public final void LLLLL(boolean z) {
        this.j = z;
    }

    public final void LLLLLIL(C19245410Av c19245410Av) {
        this.a = c19245410Av;
    }

    public final void LLLLLJIL(C10AH c10ah) {
        this.i = c10ah;
    }

    @Override // X.C10AG
    public final void LLJZIJLIL(Function0<C10BG> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f = callback;
    }

    public final void LLLLLILLIL(C10CJ c10cj) {
        Intrinsics.checkNotNullParameter(c10cj, "<set-?>");
        this.h = c10cj;
    }

    public final void LLLLLJLJLL(SectionInteractType sectionInteractType) {
        Intrinsics.checkNotNullParameter(sectionInteractType, "<set-?>");
        this.b = sectionInteractType;
    }

    public final void LLLLLL(C10CJ c10cj) {
        Intrinsics.checkNotNullParameter(c10cj, "<set-?>");
        this.e = c10cj;
    }

    public final void LLLLLLJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void LLLLLLL(PadChannelSectionType padChannelSectionType) {
        Intrinsics.checkNotNullParameter(padChannelSectionType, "<set-?>");
        this.c = padChannelSectionType;
    }

    @Override // X.C10AG
    public final void LJLLJ(PadChannelSectionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LLLLLLL(type);
    }

    @Override // X.C10AG
    public final void LLF(C10CJ pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        LLLLLL(pageKey);
    }

    @Override // X.C10AG
    public final void LLIIII(SectionInteractType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LLLLLJLJLL(type);
    }

    @Override // X.C10AG
    public final void LLL(C10CJ fromPage) {
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        LLLLLILLIL(fromPage);
    }

    @Override // X.C10AG
    public final void LLLII(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LLLLLLJ(name);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.l.get(i).LJ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.n = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.n = null;
        QmiHandler.removeCallbacks2(this.o, this.p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.10AV, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    @Override // X.C10AU
    public final void LLIIIL(Function0<Unit> mobCallback) {
        Intrinsics.checkNotNullParameter(mobCallback, "mobCallback");
        final C10AP c10ap = this.k;
        c10ap.getClass();
        c10ap.LIZ = null;
        C10AV c10av = c10ap.LIZIZ;
        if (c10av != null) {
            unregisterAdapterDataObserver(c10av);
        }
        c10ap.LIZ = mobCallback;
        ?? r0 = new RecyclerView.AdapterDataObserver() { // from class: X.10AV
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                Task.delay(500L).continueWith(new AContinuationS683S0100000_38(c10ap, 13));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
                Task.delay(500L).continueWith(new AContinuationS683S0100000_38(c10ap, 14));
            }
        };
        c10ap.LIZIZ = r0;
        registerAdapterDataObserver(r0);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.10AO] */
    public C10AE(Object obj) {
        SectionInteractType mSectionInteractType = SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL;
        PadChannelSectionType mSectionSType = PadChannelSectionType.NORMAL;
        C10CJ mSectionPageKey = C10CJ.LJIILJJIL;
        Intrinsics.checkNotNullParameter(mSectionInteractType, "mSectionInteractType");
        Intrinsics.checkNotNullParameter(mSectionSType, "mSectionSType");
        Intrinsics.checkNotNullParameter(mSectionPageKey, "mSectionPageKey");
        this.a = null;
        this.b = mSectionInteractType;
        this.c = mSectionSType;
        this.d = "";
        this.e = mSectionPageKey;
        this.f = null;
        this.g = null;
        this.h = mSectionPageKey;
        this.i = null;
        this.j = false;
        this.k = new C10AP();
        this.l = new ArrayList<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PadChannelCardItemAdapter_<init>_handler");
        this.o = transmitHandler;
        this.p = new Runnable() { // from class: X.10AO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLLIL();
            }
        };
        this.q = -1;
        this.r = -2147483647;
    }

    public final void LLLLJI(List<C19244810Ap> list) {
        QmiHandler.removeCallbacks2(this.o, this.p);
        if (list != null) {
            int size = this.l.size();
            this.l.clear();
            if (list.size() <= size) {
                this.l.addAll(list);
            } else {
                for (int i = 0; i < size; i++) {
                    this.l.add(list.get(i));
                }
            }
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            ArrayList<C19244810Ap> arrayList = this.g;
            if (arrayList != null) {
                arrayList.clear();
            }
            ArrayList<C19244810Ap> arrayList2 = this.g;
            if (arrayList2 != null) {
                arrayList2.addAll(list);
            }
            LLLLIL();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC19245310Au holder = (AbstractC19245310Au) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C19244810Ap c19244810Ap = this.l.get(i);
        Intrinsics.checkNotNullExpressionValue(c19244810Ap, "get(...)");
        holder.l2(new C192426109t(c19244810Ap, this.a, this.b, this.c, this.e, this.d, this.h));
        Function2<Object, ? super Integer, Unit> function2 = this.f3879t;
        if (function2 != null) {
            function2.invoke(this.l.get(i).LIZJ(), Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        AbstractC19245310Au abstractC19245310AuLIZIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Function1<? super ViewGroup, ? extends AbstractC19245310Au> function1 = this.s;
        if (function1 == null || (abstractC19245310AuLIZIZ = function1.invoke(parent)) == null) {
            int i2 = C19245610Ax.LIZ;
            abstractC19245310AuLIZIZ = C19245610Ax.LIZIZ(this.e, this.h, parent, i, this.f, this);
        }
        Function2<Object, ? super Integer, Unit> function2 = this.u;
        if (function2 != null) {
            abstractC19245310AuLIZIZ.e = function2;
        }
        Function2<Object, ? super Integer, Unit> function22 = this.v;
        if (function22 != null) {
            abstractC19245310AuLIZIZ.f = function22;
        }
        return abstractC19245310AuLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C10AG
    public final void LLLJ(int i, List list) {
        QmiHandler.removeCallbacks2(this.o, this.p);
        if (list != null) {
            if (i < 0 || list.size() <= i) {
                this.l.addAll(list);
            } else {
                for (int i2 = 0; i2 < i; i2++) {
                    this.l.add(list.get(i2));
                }
            }
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            ArrayList<C19244810Ap> arrayList = this.g;
            if (arrayList != null) {
                arrayList.addAll(list);
            }
            LLLLIL();
        }
    }
}
