package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab;

import X.AbstractC1443570nYm;
import X.C0PCZ;
import X.C0PS0;
import X.C0PWP;
import X.C0XF0;
import X.C0XNL;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C268680AYd;
import X.C269530Aaa;
import X.C269660Aan;
import X.C270280Abn;
import X.C270670AcQ;
import X.C270760AcZ;
import X.C270930Acq;
import X.C271160AdD;
import X.C298690BgW;
import X.C307620Buv;
import X.C310600Bzj;
import X.C645140PCb;
import X.C648300POf;
import X.C648350POk;
import X.C649370PSi;
import X.C649690PTo;
import X.C650330PWa;
import X.C651780Paf;
import X.C651840Pal;
import X.C651850Pam;
import X.C651860Pan;
import X.C651870Pao;
import X.C651890Paq;
import X.C655690Pgy;
import X.C849740XEz;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1429805bx;
import X.InterfaceC1616790s4A;
import X.InterfaceC271390Ada;
import X.InterfaceC649100PRh;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC655010Pfs;
import X.InterfaceC655050Pfw;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import Y.AObserverS245S0100000_15;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.PlayListContainerView;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PlayListContainerView extends FrameLayout implements InterfaceC649100PRh, InterfaceC655050Pfw, InterfaceC1429805bx {
    public final InterfaceC271390Ada a;
    public final InterfaceC655010Pfs b;
    public final List<Object> c;
    public final LifecycleRegistry d;
    public final C270930Acq e;
    public boolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6693m;
    public final C649370PSi n;
    public final Map<Long, Boolean> o;
    public final Lazy p;
    public final Lazy q;

    @Override // X.InterfaceC649100PRh
    public final void LJ() {
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.d;
    }

    @Override // X.InterfaceC655050Pfw
    public final void LIZIZ() {
        this.e.LIZ = false;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC655050Pfw
    public final void resetData() {
        ((LinkedHashMap) this.o).clear();
    }

    private final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.f6693m.getValue();
    }

    private final DataCenter getDataCenter() {
        return (DataCenter) this.g.getValue();
    }

    private final KtvCommonEmptyView getEmptyView() {
        return (KtvCommonEmptyView) this.l.getValue();
    }

    private final C655690Pgy getItemExposureCheckHelper() {
        return (C655690Pgy) this.p.getValue();
    }

    private final C270670AcQ getItemExposureListener() {
        return (C270670AcQ) this.q.getValue();
    }

    private final ConstraintLayout getSelectedListContainer() {
        return (ConstraintLayout) this.i.getValue();
    }

    private final RecyclerView getSelectedListRv() {
        return (RecyclerView) this.j.getValue();
    }

    private final FloatingBottomView getSelfMusicFloatBottomView() {
        return (FloatingBottomView) this.k.getValue();
    }

    public final C849740XEz getAdapter() {
        return (C849740XEz) this.h.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // X.InterfaceC649100PRh
    public int getOnlineLinkMicCount() {
        List list;
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null && (list = (List) dataCenter.get("data_online_changed_list", (String) new ArrayList())) != null) {
            return list.size();
        }
        return 0;
    }

    public final KtvRoomSelectedMusicViewHolder getSingingMusicItem() {
        int itemCount = getAdapter().getItemCount();
        int i = 0;
        while (true) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (i >= itemCount) {
                return null;
            }
            RecyclerView selectedListRv = getSelectedListRv();
            if (selectedListRv != null) {
                viewHolderFindViewHolderForAdapterPosition = selectedListRv.findViewHolderForAdapterPosition(i);
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof KtvRoomSelectedMusicViewHolder) {
                return (KtvRoomSelectedMusicViewHolder) viewHolderFindViewHolderForAdapterPosition;
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getCompositeDisposable().clear();
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null) {
            value.M61(this.n);
        }
        this.d.setCurrentState(Lifecycle.State.DESTROYED);
    }

    private final void getWaitingRankState() {
        DataCenterCommonFields dataCenterCommonFieldsMiddlewareCommon;
        IRoom room;
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null && (dataCenterCommonFieldsMiddlewareCommon = DataCenterMiddlewareExKt.middlewareCommon(dataCenter)) != null && (room = dataCenterCommonFieldsMiddlewareCommon.getRoom()) != null) {
            long id = room.getId();
            Single<C12M5<IGetUserWaitingRankResult>> userWaitingRankPosition = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getUserWaitingRankPosition(id, id, 9);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = userWaitingRankPosition.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 453), 195), new AConsumerS102S0100000_15((Function1) AFLambdaS354S0000000_2.get$arr$(73), 195));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            getCompositeDisposable().add(disposableSubscribe);
        }
    }

    @Override // X.InterfaceC655050Pfw
    public final void LJI() {
        DataCenter dataCenter;
        DataCenterCommonFields dataCenterCommonFieldsMiddlewareCommon;
        getItemExposureCheckHelper().LIZ(false);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f && (((dataCenter = getDataCenter()) == null || (dataCenterCommonFieldsMiddlewareCommon = DataCenterMiddlewareExKt.middlewareCommon(dataCenter)) == null || !dataCenterCommonFieldsMiddlewareCommon.isAnchor()) && new SSettingKey<Boolean>() { // from class: X.0Olv
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue())) {
            getWaitingRankState();
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0PSj
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2 = this.a.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    C0PRG.LIZIZ.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "ordered_music", MapsKt__MapsKt.emptyMap());
                }
            });
        }
    }

    public final void LJIIIIZZ() {
        boolean zBooleanValue;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Boolean value;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        KtvContext.L1.getClass();
        if (!C0PWP.LJIIIZ() && !C270760AcZ.LJIIIIZZ()) {
            if (zBooleanValue) {
                KtvCommonEmptyView emptyView = getEmptyView();
                if (emptyView != null) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ee1);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119ee2);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    emptyView.LIZ(strLJJIII, strLJJIII2);
                }
                KtvCommonEmptyView emptyView2 = getEmptyView();
                if (emptyView2 != null) {
                    emptyView2.LIZJ(0);
                    return;
                }
                return;
            }
            KtvCommonEmptyView emptyView3 = getEmptyView();
            if (emptyView3 != null) {
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119ee1);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                emptyView3.LIZ(strLJJIII3, "");
            }
            KtvCommonEmptyView emptyView4 = getEmptyView();
            if (emptyView4 == null) {
                return;
            }
            emptyView4.LIZJ(8);
        }
    }

    public final void LJIIJJI() throws Throwable {
        C0PS0 c0ps0Ij1;
        KtvCommonEmptyView emptyView;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Observable<AbstractC1443570nYm<Boolean>> observableOnValueChanged;
        Disposable disposableSubscribe;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe2;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl12;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged2;
        Disposable disposableSubscribe3;
        C0PS0 c0ps0Ij12;
        Disposable disposableJl1;
        InterfaceC649360PSh value;
        C645140PCb c645140PCbLJIIJJI;
        this.d.setCurrentState(Lifecycle.State.CREATED);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3d9d, this, true);
        KtvCommonEmptyView emptyView2 = getEmptyView();
        if (emptyView2 != null) {
            emptyView2.LIZJ(0);
        }
        KtvCommonEmptyView emptyView3 = getEmptyView();
        if (emptyView3 != null) {
            emptyView3.setGoSelectMusicAction(new ALambdaS846S0100000_15(this, 337));
        }
        RecyclerView selectedListRv = getSelectedListRv();
        if (selectedListRv != null) {
            selectedListRv.setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        }
        C849740XEz adapter = getAdapter();
        adapter.LLLLJI(C651850Pam.class, new C0XF0<C651850Pam, KtvRoomSelectedMusicViewHolder>(this) { // from class: X.0Pah
            public final InterfaceC649100PRh b;

            @Override // X.C0XF0
            public final void LJ(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            {
                Intrinsics.checkNotNullParameter(this, "cb");
                this.b = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new KtvRoomSelectedMusicViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3db5, parent, false)) { // from class: X.0Pad
                    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder
                    public final void s2() {
                        int i = KtvOrderSongThemeManager.LIZ;
                        KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJIILL, this.D);
                        TextView textViewM2 = m2();
                        Intrinsics.checkNotNullExpressionValue(textViewM2, "<get-musicUserName>(...)");
                        int i2 = KtvOrderSongThemeManager.LIZ;
                        KtvOrderSongThemeManager.LIZLLL(i2, textViewM2);
                        m2().setMaxWidth(C1621630sBy.LIZJ(78.0f));
                        TextView textView = (TextView) this.p.getValue();
                        if (textView != null) {
                            KtvOrderSongThemeManager.LIZLLL(i2, textView);
                        }
                        TextView textViewJ2 = j2();
                        if (textViewJ2 != null) {
                            KtvOrderSongThemeManager.LIZLLL(10, textViewJ2);
                        }
                        TextView textViewL2 = l2();
                        Intrinsics.checkNotNullExpressionValue(textViewL2, "<get-musicName>(...)");
                        KtvOrderSongThemeManager.LIZLLL(10, textViewL2);
                        TextView textViewP2 = p2();
                        Intrinsics.checkNotNullExpressionValue(textViewP2, "<get-sequenceNum>(...)");
                        KtvOrderSongThemeManager.LIZLLL(i2, textViewP2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(view);
                        Intrinsics.checkNotNull(view);
                    }
                };
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C651850Pam c651850Pam) {
                KtvRoomSelectedMusicViewHolder holder = (KtvRoomSelectedMusicViewHolder) viewHolder;
                C651850Pam item = c651850Pam;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                MusicPanel musicPanel = item.LIZ;
                int adapterPosition = holder.getAdapterPosition();
                List<?> list = this.a.a;
                Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                int i = 0;
                for (int i2 = 0; i2 < adapterPosition; i2++) {
                    if (i2 < list.size()) {
                        if (list.get(i2) instanceof C651850Pam) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                holder.h2(musicPanel, false, adapterPosition - i, this.b);
            }
        });
        KtvContext.L1.getClass();
        if (C0PWP.LJIIIZ()) {
            adapter.LLLLJI(C651840Pal.class, new C0XF0<C651840Pal, KtvRoomSelectedMusicViewHolder>(this) { // from class: X.0Pai
                public final InterfaceC649100PRh b;

                @Override // X.C0XF0
                public final void LJ(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                {
                    Intrinsics.checkNotNullParameter(this, "cb");
                    this.b = this;
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C651840Pal c651840Pal) {
                    KtvRoomSelectedMusicViewHolder holder = (KtvRoomSelectedMusicViewHolder) viewHolder;
                    C651840Pal item = c651840Pal;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.h2(item.LIZ, true, holder.getAdapterPosition(), this.b);
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3db5, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new KtvRoomSelectedMusicViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            });
            adapter.LLLLJI(C651780Paf.class, new C0XF0<C651780Paf, C651860Pan>() { // from class: X.0Pag
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3db2, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C651860Pan(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C651780Paf c651780Paf) {
                    boolean zBooleanValue;
                    String strLJJIIJ;
                    C651860Pan holder = (C651860Pan) viewHolder;
                    C651780Paf item = c651780Paf;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    if (item.LIZIZ) {
                        ((TextView) holder.a.getValue()).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119eda, Integer.valueOf(item.LIZ)));
                        return;
                    }
                    Boolean boolIsAnchor = C313670CBe.LJ().isAnchor();
                    if (boolIsAnchor != null) {
                        zBooleanValue = boolIsAnchor.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (!KtvUtilsKt.LJIIIZ() && !zBooleanValue) {
                        int i = item.LIZ;
                        if (i == 0) {
                            strLJJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f119ed6);
                        } else {
                            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119ed8, Integer.valueOf(i));
                        }
                        ((TextView) holder.a.getValue()).setText(strLJJIIJ);
                        return;
                    }
                    ((TextView) holder.a.getValue()).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ed7, Integer.valueOf(item.LIZ)));
                }
            });
            adapter.LLLLJI(C651890Paq.class, new C0XF0<Object, C651870Pao>() { // from class: X.0Pak
                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder holder, Object item) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3db3, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Pao
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        }
                    };
                }
            });
        }
        RecyclerView selectedListRv2 = getSelectedListRv();
        if (selectedListRv2 != null) {
            selectedListRv2.setAdapter(getAdapter());
        }
        RecyclerView selectedListRv3 = getSelectedListRv();
        if (selectedListRv3 != null) {
            selectedListRv3.setNestedScrollingEnabled(true);
        }
        List<MusicPanel> listAl1 = null;
        if (C310600Bzj.LIZJ()) {
            C648350POk.f.getClass();
            C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
            if (c0pczLIZIZ != null) {
                c645140PCbLJIIJJI = c0pczLIZIZ.LJIIJJI();
            } else {
                c645140PCbLJIIJJI = null;
            }
            LJIIJ(c645140PCbLJIIJJI);
            C0PCZ c0pczLIZIZ2 = C648300POf.LIZIZ();
            if (c0pczLIZIZ2 != null) {
                c0pczLIZIZ2.LJIIIIZZ(this, new AObserverS245S0100000_15(this, 9));
            }
        }
        KtvContext ktvContextLJI = C0PWP.LJI();
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1 = ktvContextLJI.ol1();
        if (interfaceC1162704ZyOl1 != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (value instanceof BaseCoreViewModel)) {
            value.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state"), this.n, false);
        }
        InterfaceC655010Pfs interfaceC655010Pfs = this.b;
        if (interfaceC655010Pfs != null && (c0ps0Ij12 = interfaceC655010Pfs.ij1()) != null && (disposableJl1 = c0ps0Ij12.jl1(null, false, new AConsumerS102S0100000_15(this, 193))) != null) {
            RxUtilKt.LIZIZ(disposableJl1, getCompositeDisposable());
        }
        C271160AdD c271160AdD = C298690BgW.f;
        AConsumerS102S0100000_15 aConsumerS102S0100000_15 = new AConsumerS102S0100000_15(this, 194);
        c271160AdD.getClass();
        Disposable disposableLJII = C271160AdD.LJII(aConsumerS102S0100000_15);
        if (disposableLJII != null) {
            RxUtilKt.LIZIZ(disposableLJII, getCompositeDisposable());
        }
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) ktvContextLJI.W.LIZ(ktvContextLJI, KtvContext.P1[35])).onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 454), 195)), getCompositeDisposable());
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl12 = c307620BuvLIZIZ.al1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyAl12.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 455), 195))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, getCompositeDisposable());
        }
        C648350POk.f.getClass();
        C0PCZ c0pczLIZIZ3 = C648300POf.LIZIZ();
        if (c0pczLIZIZ3 != null) {
            c0pczLIZIZ3.LJIIZILJ(this, new AObserverS245S0100000_15(this, 10));
        }
        C271160AdD.LJIIIZ(this, new AObjectS153S0100000_15(this, 122));
        if (C269530Aaa.LIZLLL()) {
            C307620Buv c307620BuvLIZIZ2 = C269530Aaa.LIZIZ();
            if (c307620BuvLIZIZ2 != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ2.al1()) != null) {
                listAl1 = interfaceC1162704ZyAl1.getValue();
            }
            LJIIIZ(2, LJII(listAl1));
        } else {
            InterfaceC655010Pfs interfaceC655010Pfs2 = this.b;
            if (interfaceC655010Pfs2 != null && (c0ps0Ij1 = interfaceC655010Pfs2.ij1()) != null) {
                listAl1 = c0ps0Ij1.al1();
            }
            LJIIIZ(1, LJII(listAl1));
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe2 = observableObserveCurrentUserAttr.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 456), 195))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, getCompositeDisposable());
        }
        getItemExposureCheckHelper().LIZIZ(getSelectedListRv(), getItemExposureListener());
        LJIIIIZZ();
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null && (observableOnValueChanged = interfaceC1162704ZyJl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 457), 195))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, getCompositeDisposable());
        }
        if (KtvUtilsKt.LJJ() && (emptyView = getEmptyView()) != null) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ee1);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119e08);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            emptyView.LIZ(strLJJIII, strLJJIII2);
        }
    }

    @Override // X.InterfaceC649100PRh
    public final void LIZ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        InterfaceC655010Pfs interfaceC655010Pfs = this.b;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.AR(musicPanel);
        }
    }

    public final void LJIILIIL(IGetUserWaitingRankResult iGetUserWaitingRankResult) {
        FloatingBottomView selfMusicFloatBottomView = getSelfMusicFloatBottomView();
        if (selfMusicFloatBottomView != null) {
            selfMusicFloatBottomView.LIZLLL((int) iGetUserWaitingRankResult.getTotalCount());
        }
    }

    @Override // X.InterfaceC649100PRh
    public final void LJJIZ(MusicPanel music) {
        Intrinsics.checkNotNullParameter(music, "music");
        InterfaceC655010Pfs interfaceC655010Pfs = this.b;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.LJJIZ(music);
        }
    }

    public final void LJIIJ(C645140PCb c645140PCb) {
        if (c645140PCb == null) {
            return;
        }
        if (c645140PCb.LIZ == 3) {
            KtvRoomSelectedMusicViewHolder singingMusicItem = getSingingMusicItem();
            if (singingMusicItem != null) {
                singingMusicItem.v2(true);
                return;
            }
            return;
        }
        KtvRoomSelectedMusicViewHolder singingMusicItem2 = getSingingMusicItem();
        if (singingMusicItem2 == null) {
            return;
        }
        singingMusicItem2.v2(false);
    }

    public static List LJII(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            KtvContext.L1.getClass();
            if (C0PWP.LJIIIZ()) {
                arrayList.addAll(list);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!((MusicPanel) obj).isSelfSeeing()) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC649100PRh
    public final void LIZLLL(MusicPanel musicPanel) {
        ModeType modeTypeN41;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        KtvMusicControlManager ktvMusicControlManagerLIZ = C270280Abn.LIZ();
        InterfaceC655010Pfs interfaceC655010Pfs = this.b;
        if (interfaceC655010Pfs == null || (modeTypeN41 = interfaceC655010Pfs.n41()) == null) {
            modeTypeN41 = ModeType.KTV_MODE;
        }
        ktvMusicControlManagerLIZ.LIZLLL(new CutMusicControlNode(musicPanel, false, modeTypeN41), null);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.ktvmode.v.secondleveltab.PlayListContainerView", "com_bytedance_android_livesdk_ktvimpl_base_karaokestation_ktvmode_view_secondleveltab_PlayListContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIL(C269660Aan c269660Aan) {
        KtvMusic music;
        String topUserIdString;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        KtvMusic music2;
        MusicPanel musicPanel;
        KtvMusic music3;
        MusicPanel musicPanel2 = c269660Aan.LIZ;
        if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null) {
            long jLJIILIIL = music.LJIILIIL();
            MusicPanel musicPanel3 = c269660Aan.LIZ;
            if (musicPanel3 == null || (topUserIdString = musicPanel3.getTopUserIdString()) == null) {
                topUserIdString = "";
            }
            int itemCount = getAdapter().getItemCount();
            for (int i = 0; i < itemCount; i++) {
                RecyclerView selectedListRv = getSelectedListRv();
                if (selectedListRv != null) {
                    viewHolderFindViewHolderForAdapterPosition = selectedListRv.findViewHolderForAdapterPosition(i);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if (viewHolderFindViewHolderForAdapterPosition instanceof KtvRoomSelectedMusicViewHolder) {
                    KtvRoomSelectedMusicViewHolder ktvRoomSelectedMusicViewHolder = (KtvRoomSelectedMusicViewHolder) viewHolderFindViewHolderForAdapterPosition;
                    ktvRoomSelectedMusicViewHolder.getClass();
                    MusicPanel musicPanel4 = ktvRoomSelectedMusicViewHolder.E;
                    if (musicPanel4 != null && (music2 = musicPanel4.getMusic()) != null && music2.LJIILIIL() == jLJIILIIL && (musicPanel = ktvRoomSelectedMusicViewHolder.E) != null && (music3 = musicPanel.getMusic()) != null && music3.LJJIJ(topUserIdString)) {
                        ktvRoomSelectedMusicViewHolder.u2(c269660Aan.LIZIZ);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC649100PRh
    public final void LJFF(MusicPanel musicPanel, boolean z) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (C310600Bzj.LIZJ()) {
            KtvComponentOrderSongDataContext.f.getClass();
            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ != null) {
                interfaceC655010PfsLIZ.n5(z);
                return;
            }
            return;
        }
        KtvContext.L1.getClass();
        InterfaceC649820PUb value = C0PWP.LJI().vl1().getValue();
        if (value != null) {
            value.n5(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r16, java.util.List r17) {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.PlayListContainerView.LJIIIZ(int, java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0PSi] */
    public PlayListContainerView(InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = interfaceC271390Ada;
        this.b = interfaceC655010Pfs;
        this.c = new ArrayList();
        this.d = new LifecycleRegistry(this);
        this.e = new C270930Acq();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(162));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 335));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 339));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 340));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 341));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 336));
        this.f6693m = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(161));
        this.n = new C649690PTo() { // from class: X.0PSi
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> transition) {
                C645140PCb c645140PCbLJIIJJI;
                Intrinsics.checkNotNullParameter(transition, "transition");
                PlayListContainerView playListContainerView = this.LIZ;
                KtvRoomSelectedMusicViewHolder singingMusicItem = playListContainerView.getSingingMusicItem();
                if (C310600Bzj.LIZJ()) {
                    C648350POk.f.getClass();
                    C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
                    if (c0pczLIZIZ != null) {
                        c645140PCbLJIIJJI = c0pczLIZIZ.LJIIJJI();
                    } else {
                        c645140PCbLJIIJJI = null;
                    }
                    playListContainerView.LJIIJ(c645140PCbLJIIJJI);
                    return;
                }
                if (transition.LIZJ instanceof C0PWB) {
                    if (singingMusicItem == null) {
                        return;
                    }
                    singingMusicItem.v2(true);
                } else {
                    if (singingMusicItem == null) {
                        return;
                    }
                    singingMusicItem.v2(false);
                }
            }
        };
        this.o = new LinkedHashMap();
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(163));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 338));
    }
}
