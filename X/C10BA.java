package X;

import O.O;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BA, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10BA extends AbstractC1334170kiK {
    public ChannelPageResponse A;
    public ChannelPageResponse B;
    public int C;
    public int D;
    public int E;
    public C10CJ F;
    public int G;
    public RecyclerView.ItemDecoration H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f3880J;
    public int K;
    public final TransmitHandler L;
    public final C10BB M;
    public final C10BC N;

    /* renamed from: O, reason: collision with root package name */
    public final C10BD f3881O;
    public final C10BE P;
    public final C10CJ v;
    public final String w;
    public final RecyclerView x;
    public final ChannelDataViewModel y;
    public final Context z;

    public RecyclerView.ItemDecoration LLLLLZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemCount() {
        return LLLLLZIL(this.A);
    }

    public void LLLLZI() {
        QmiHandler.removeCallbacks2(this.L, this.M);
        QmiHandler.removeCallbacks2(this.L, this.N);
        QmiHandler.removeCallbacks2(this.L, this.f3881O);
        QmiHandler.removeCallbacks2(this.L, this.P);
    }

    public final void LLLLLZL() {
        try {
            if (!this.x.isComputingLayout() && this.x.getScrollState() == 0) {
                this.A = this.B;
                notifyItemRangeInserted(this.I, this.f3880J);
                notifyItemChanged(this.K);
            } else {
                C109X.LJ("BaseGridRecyclerViewAdapter", "recyclerView is computing layout or scrolling,post delay");
                this.L.postDelayed(this.N, 50L);
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.ada.bas29", "noferanchasaf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("BaseGridRecyclerViewAdapter", O.C("cannot notify dataset change:", e.getMessage()));
        }
    }

    public final void LLLLZ() {
        try {
            if (!this.x.isComputingLayout() && this.x.getScrollState() == 0) {
                this.A = this.B;
                notifyItemChanged(this.K);
            } else {
                C109X.LJ("BaseGridRecyclerViewAdapter", "recyclerView is computing layout or scrolling,post delay");
                this.L.postDelayed(this.f3881O, 50L);
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.ada.bas29", "nosec3refsaf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("BaseGridRecyclerViewAdapter", O.C("cannot notify dataset change:", e.getMessage()));
        }
    }

    public final void LLLLZIL() {
        try {
            if (!this.x.isComputingLayout() && this.x.getScrollState() == 0) {
                RecyclerView.ItemDecoration itemDecoration = this.H;
                if (itemDecoration != null) {
                    this.x.removeItemDecoration(itemDecoration);
                }
                RecyclerView.ItemDecoration itemDecorationLLLLLZ = LLLLLZ();
                if (itemDecorationLLLLLZ != null) {
                    this.x.addItemDecoration(itemDecorationLLLLLZ);
                } else {
                    itemDecorationLLLLLZ = null;
                }
                this.H = itemDecorationLLLLLZ;
                return;
            }
            C109X.LJ("BaseGridRecyclerViewAdapter", "recyclerView is computing layout or scrolling,post delay");
            this.L.postDelayed(this.P, 50L);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.ada.bas29", "res6itdec4saf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("BaseGridRecyclerViewAdapter", O.C("cannot resetItemDecoration:", e.getMessage()));
        }
    }

    public final void notifyDataSetChangeSafely() {
        try {
            if (!this.x.isComputingLayout() && this.x.getScrollState() == 0) {
                this.A = this.B;
                notifyDataSetChanged();
            } else {
                C109X.LJ("BaseGridRecyclerViewAdapter", "recyclerView is computing layout or scrolling,post delay");
                this.L.postDelayed(this.M, 50L);
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.ada.bas29", "nodsechasaf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("BaseGridRecyclerViewAdapter", O.C("cannot notify dataset change:", e.getMessage()));
        }
    }

    public void LLLLZLL(int i) {
        this.E = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        LLLLZI();
    }

    public static int LLLLLZIL(ChannelPageResponse channelPageResponse) {
        ArrayList<C19244910Aq> sectionList;
        int size = 0;
        if (channelPageResponse == null || (sectionList = channelPageResponse.getSectionList()) == null || sectionList.isEmpty()) {
            return 0;
        }
        int size2 = sectionList.size();
        if (sectionList.get(sectionList.size() - 1).LJIIJJI() == PadChannelSectionType.FEED.getType() || sectionList.get(sectionList.size() - 1).LJIIJJI() == PadChannelSectionType.FILTER.getType()) {
            ArrayList<C19244810Ap> arrayListLIZJ = sectionList.get(sectionList.size() - 1).LIZJ();
            if (arrayListLIZJ != null) {
                size = arrayListLIZJ.size();
            }
            return size2 + size;
        }
        return size2;
    }

    public void LLLLZLLIL(C10BH response) {
        ArrayList<C19244910Aq> sectionList;
        int iLLLLLZIL;
        Intrinsics.checkNotNullParameter(response, "response");
        LLLLZI();
        int itemCount = getItemCount();
        ChannelPageResponse channelPageResponseLIZ = response.LIZ.LIZ();
        this.B = channelPageResponseLIZ;
        int i = response.LIZJ;
        this.C = i;
        if (i >= 0) {
            if (channelPageResponseLIZ != null && (sectionList = channelPageResponseLIZ.getSectionList()) != null && response.LIZJ + 1 == sectionList.size()) {
                if (this.mShowFooter) {
                    iLLLLLZIL = LLLLLZIL(this.B) + 1;
                } else {
                    iLLLLLZIL = LLLLLZIL(this.B);
                }
                if (iLLLLLZIL == itemCount) {
                    return;
                }
                this.I = itemCount - 1;
                this.f3880J = iLLLLLZIL - itemCount;
                this.K = iLLLLLZIL - 1;
                LLLLLZL();
                return;
            }
            this.K = response.LIZJ;
            LLLLZ();
            return;
        }
        this.D++;
        notifyDataSetChangeSafely();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.10BC] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.10BD] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.10BE] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.10BB] */
    public C10BA(C10CJ pageKey, String str, RecyclerView recyclerView, ChannelDataViewModel mainViewModel, Context ctx) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.v = pageKey;
        this.w = str;
        this.x = recyclerView;
        this.y = mainViewModel;
        this.z = ctx;
        this.C = -1;
        this.F = C10CJ.LJIILJJIL;
        this.G = 4;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseGridRecyclerViewAdapter_<init>_mHandler");
        this.L = transmitHandler;
        this.M = new Runnable() { // from class: X.10BB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.notifyDataSetChangeSafely();
            }
        };
        this.N = new Runnable() { // from class: X.10BC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLLLZL();
            }
        };
        this.f3881O = new Runnable() { // from class: X.10BD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLLZ();
            }
        };
        this.P = new Runnable() { // from class: X.10BE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLLZIL();
            }
        };
    }
}
