package com.bytedance.android.live.ktv.common.search.view;

import X.C0XF0;
import X.C0XNL;
import X.C270860Acj;
import X.C655670Pgw;
import X.C849740XEz;
import X.InterfaceC655600Pgp;
import X.InterfaceC655620Pgr;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS470S0000000_5;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CommonSearchResultView extends FrameLayout {
    public InterfaceC655620Pgr a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    private final InterfaceC655600Pgp getCommonSearchViewModel() {
        return (InterfaceC655600Pgp) this.b.getValue();
    }

    private final KtvCommonEmptyView getEmptyView() {
        return (KtvCommonEmptyView) this.d.getValue();
    }

    private final DialogLoadingView getLoadingAnimView() {
        return (DialogLoadingView) this.e.getValue();
    }

    private final CommonSongListView getMusicListRecyclerView() {
        return (CommonSongListView) this.c.getValue();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.sea.v.CommonSearchResultView", "com_bytedance_android_live_ktv_common_search_view_CommonSearchResultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<MusicPanel> musicList) {
        boolean z;
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        C270860Acj c270860Acj = new C270860Acj(0, 0, 65535);
        c270860Acj.LJFF.addAll(musicList);
        c270860Acj.LIZ = "search";
        InterfaceC655600Pgp commonSearchViewModel = getCommonSearchViewModel();
        if (commonSearchViewModel != null && commonSearchViewModel.kb1()) {
            z = true;
        } else {
            z = false;
        }
        c270860Acj.LJIIIZ = z;
        AFLambdaS470S0000000_5 aFLambdaS470S0000000_5 = AFLambdaS470S0000000_5.get$arr$(1);
        CommonSongListView musicListRecyclerView = getMusicListRecyclerView();
        if (musicListRecyclerView != null) {
            musicListRecyclerView.LJJI(c270860Acj, aFLambdaS470S0000000_5);
        }
        List<MusicPanel> list = c270860Acj.LJFF;
        if (list != null && !list.isEmpty()) {
            CommonSongListView musicListRecyclerView2 = getMusicListRecyclerView();
            if (musicListRecyclerView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(musicListRecyclerView2);
            }
            KtvCommonEmptyView emptyView = getEmptyView();
            if (emptyView != null) {
                UtilityKotlinExtentionsKt.LJIJI(emptyView);
                return;
            }
            return;
        }
        CommonSongListView musicListRecyclerView3 = getMusicListRecyclerView();
        if (musicListRecyclerView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(musicListRecyclerView3);
        }
        KtvCommonEmptyView emptyView2 = getEmptyView();
        if (emptyView2 != null) {
            UtilityKotlinExtentionsKt.LJIL(emptyView2);
        }
        KtvCommonEmptyView emptyView3 = getEmptyView();
        if (emptyView3 == null) {
            return;
        }
        emptyView3.LIZIZ(c270860Acj.LIZ, false);
    }

    public final void setOuterCallback(InterfaceC655620Pgr outerInject) {
        C0XF0<MusicPanel, RecyclerView.ViewHolder> c0xf0We;
        CommonSongListView musicListRecyclerView;
        Intrinsics.checkNotNullParameter(outerInject, "outerInject");
        this.a = outerInject;
        Function1<C655670Pgw, Unit> function1Ve = outerInject.Ve(getLoadingAnimView());
        if (function1Ve != null && (musicListRecyclerView = getMusicListRecyclerView()) != null) {
            musicListRecyclerView.setHandleLoadMoreAction(function1Ve);
        }
        CommonSongListView musicListRecyclerView2 = getMusicListRecyclerView();
        Function1<C849740XEz, Unit> function1Re = null;
        if (musicListRecyclerView2 != null) {
            InterfaceC655620Pgr interfaceC655620Pgr = this.a;
            if (interfaceC655620Pgr != null) {
                c0xf0We = interfaceC655620Pgr.We();
            } else {
                c0xf0We = null;
            }
            musicListRecyclerView2.setCommonSongListItemViewBinder(c0xf0We);
        }
        CommonSongListView musicListRecyclerView3 = getMusicListRecyclerView();
        if (musicListRecyclerView3 != null) {
            InterfaceC655620Pgr interfaceC655620Pgr2 = this.a;
            if (interfaceC655620Pgr2 != null) {
                function1Re = interfaceC655620Pgr2.Re();
            }
            musicListRecyclerView3.setCustomItemViewBinderAction(function1Re);
        }
        CommonSongListView musicListRecyclerView4 = getMusicListRecyclerView();
        if (musicListRecyclerView4 != null) {
            musicListRecyclerView4.LJIJJLI();
        }
        InterfaceC655620Pgr interfaceC655620Pgr3 = this.a;
        if (interfaceC655620Pgr3 != null) {
            interfaceC655620Pgr3.Se(getMusicListRecyclerView());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSearchResultView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 106));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 109));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 107));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 108));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3d7d, this);
    }
}
