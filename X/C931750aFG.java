package X;

import X.C933160aHX;
import Y.AObjectS157S0100000_19;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.xtab.newtab.component.LivePasterComponent$observeData$2;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptEnhancedSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.LiveTabCommonLayoutManager;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.ui.LiveTabCommonRecyclerView;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0aFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931750aFG extends AbstractC933230aHe {
    public final InterfaceC931920aFX c;
    public final String d;
    public FrameLayout e;
    public LiveTabCommonRecyclerView f;
    public C930510aDG g;
    public final List<C930450aDA> h;
    public LiveTabCommonLayoutManager i;
    public C931820aFN j;

    @Override // X.AbstractC933230aHe
    public final void onDestroy() {
        C931820aFN c931820aFN = this.j;
        if (c931820aFN != null) {
            c931820aFN.dispose();
        }
    }

    public final void LJIJ() {
        boolean zBooleanValue;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!C932210aG0.LIZIZ(zBooleanValue)) {
            return;
        }
        LiveTabCommonLayoutManager liveTabCommonLayoutManager = this.i;
        if (liveTabCommonLayoutManager != null) {
            iFindFirstVisibleItemPosition = liveTabCommonLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
        }
        LiveTabCommonLayoutManager liveTabCommonLayoutManager2 = this.i;
        if (liveTabCommonLayoutManager2 != null) {
            iFindLastVisibleItemPosition = liveTabCommonLayoutManager2.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = -1;
        }
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || iFindLastVisibleItemPosition > CollectionsKt__CollectionsKt.getLastIndex(this.h) || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJII((C930450aDA) ((ArrayList) this.h).get(iFindFirstVisibleItemPosition));
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0aFr] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0aDI, X.0aFN, com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider, java.lang.Object] */
    public final void LJIJI() {
        final LiveTabCommonRecyclerView liveTabCommonRecyclerView;
        if (LiveTabPerformanceOptSetting.LIZ(128) && (liveTabCommonRecyclerView = this.f) != null && this.g != null && this.j == null) {
            Intrinsics.checkNotNull(liveTabCommonRecyclerView);
            final C930510aDG adapter = this.g;
            Intrinsics.checkNotNull(adapter);
            int iLJ = LiveTabPerformanceOptSetting.LIZIZ().LJ();
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            liveTabCommonRecyclerView.getRecycledViewPool().setMaxRecycledViews(0, iLJ);
            final ?? r0 = new InterfaceC932330aGC() { // from class: X.0aFr
                @Override // X.InterfaceC932330aGC
                public final RecyclerView.ViewHolder LIZ(int i) {
                    if (i == 0) {
                        return adapter.createViewHolder(liveTabCommonRecyclerView, i);
                    }
                    return null;
                }

                @Override // X.InterfaceC932330aGC
                public final void LIZIZ(int i, RecyclerView.ViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRelease, type:");
                    sb.append(i);
                    sb.append(", viewHolder:");
                    sb.append(viewHolder);
                    C932530aGW.LIZ("LiveTabMultiTabViewHolderProvider", StringBuilderCache.release(sb));
                    liveTabCommonRecyclerView.getRecycledViewPool().putRecycledView(viewHolder);
                }
            };
            ?? r3 = new AbsLiveTabViewHolderPreloadProvider(r0) { // from class: X.0aFN
                @Override // X.InterfaceC930530aDI
                public final String LLJLLIL() {
                    return "LiveTabPasterViewHolderProvider";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(r0);
                    Intrinsics.checkNotNullParameter(r0, "preloadHelper");
                }
            };
            r3.LIZIZ(new C931970aFc(0, iLJ));
            this.j = r3;
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPreloadProvider ");
            sb.append((Object) r3);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            C930510aDG c930510aDG = this.g;
            if (c930510aDG != null) {
                c930510aDG.f = r3;
            }
            r3.LIZ();
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJFF(boolean z) {
        LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C931750aFG(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = liveTabChannelContext;
        this.d = "LivePasterComponent";
        this.h = new ArrayList();
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) throws Throwable {
        LiveTabCommonRecyclerView liveTabCommonRecyclerView;
        LiveData liveData;
        InterfaceC931810aFM interfaceC931810aFM;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o9l);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d23a3, this.e, true);
        FrameLayout frameLayout = this.e;
        if (frameLayout != null && (liveTabCommonRecyclerView = (LiveTabCommonRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.o9m)) != null) {
            liveTabCommonRecyclerView.setCommonVM(LIZLLL());
        } else {
            liveTabCommonRecyclerView = null;
        }
        this.f = liveTabCommonRecyclerView;
        this.g = new C930510aDG(this.c);
        this.i = new LiveTabCommonLayoutManager(this.c.getContext());
        LiveTabCommonRecyclerView liveTabCommonRecyclerView2 = this.f;
        if (liveTabCommonRecyclerView2 != null) {
            liveTabCommonRecyclerView2.setAdapter(this.g);
        }
        LiveTabCommonRecyclerView liveTabCommonRecyclerView3 = this.f;
        if (liveTabCommonRecyclerView3 != null) {
            liveTabCommonRecyclerView3.setLayoutManager(this.i);
        }
        LiveTabCommonRecyclerView liveTabCommonRecyclerView4 = this.f;
        if (liveTabCommonRecyclerView4 != null) {
            final C931780aFJ c931780aFJ = new C931780aFJ(this);
            liveTabCommonRecyclerView4.addItemDecoration(new RecyclerView.ItemDecoration(c931780aFJ) { // from class: X.0QRi
                public final InterfaceC674580QRh a;
                public final int b;
                public final int c;
                public final int d;

                {
                    Intrinsics.checkNotNullParameter(c931780aFJ, "callback");
                    this.a = c931780aFJ;
                    this.b = (int) UIUtils.dip2Px(c931780aFJ.LIZIZ(), 12.0f);
                    this.c = (int) UIUtils.dip2Px(c931780aFJ.LIZIZ(), 3.0f);
                    this.d = (int) UIUtils.dip2Px(c931780aFJ.LIZIZ(), 12.0f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Pair pair;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    if (childAdapterPosition == 0) {
                        pair = new Pair(Integer.valueOf(this.b), Integer.valueOf(this.c));
                    } else if (childAdapterPosition == this.a.LIZ() - 1) {
                        pair = new Pair(Integer.valueOf(this.c), Integer.valueOf(this.d));
                    } else {
                        pair = new Pair(Integer.valueOf(this.c), Integer.valueOf(this.c));
                    }
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    outRect.left = iIntValue;
                    outRect.right = iIntValue2;
                }
            });
        }
        if (!LiveTabPerformanceOptEnhancedSetting.LIZ().LJ()) {
            LJIJI();
        } else {
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (liveData = (LiveData) liveTabFeedCommonViewModelLIZLLL.B.getValue()) != null && (interfaceC931810aFM = (InterfaceC931810aFM) liveData.getValue()) != null) {
                interfaceC931810aFM.LIZ(new AbstractRunnableC939990aSY() { // from class: X.0aFL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.d.LJIJI();
                    }

                    {
                        super("paster");
                    }
                });
            }
        }
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LivePasterComponent$observeData$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIIIZZ;
                }
            }, new LivePasterComponent$observeData$2(this, null));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.e) != null) {
            mutableLiveData.observe(LJ(), new AObjectS157S0100000_19(this, 104));
        }
    }
}
