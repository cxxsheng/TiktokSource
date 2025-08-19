package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter;

import X.C0IQF;
import X.C11U6;
import X.C120E;
import X.C1921470zza;
import X.C19604711gI;
import X.C19619511ig;
import X.C19634211l3;
import X.C19705111wU;
import X.C19706811wl;
import X.C19710011xH;
import X.C19710411xL;
import X.C19711111xS;
import X.C19712811xj;
import X.C2454809ct;
import X.C826900WPd;
import X.InterfaceC19710211xJ;
import X.InterfaceC19710511xM;
import X.InterfaceC19710611xN;
import X.InterfaceC19710911xQ;
import X.InterfaceC19711311xU;
import X.InterfaceC19711611xX;
import X.InterfaceC19711711xY;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.view.GamePromoteBottomLoadingView;
import com.bytedance.android.gamecp.common.model.GameBizType;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.StrategyFeedPlayController;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.FeedContentType;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteStrategyContentAdapterV2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int u = 0;
    public final Context a;
    public final int b;
    public final String c;
    public final List<GameFeedItem> d;
    public final boolean e;
    public final Store f;
    public final boolean g;
    public final C19711111xS h;
    public final CompositeDisposable i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public GameFeedTabInfo f5492m;
    public int n;
    public Function0<Unit> o;
    public final StrategyFeedPlayController p;
    public InterfaceC19711311xU q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f5493t;

    public final void onPause() {
        IFeedPlayerController iFeedPlayerController = this.p.LIZJ;
        if (iFeedPlayerController != null) {
            iFeedPlayerController.pause();
        }
    }

    public final void onResume() {
        IFeedPlayerController iFeedPlayerController = this.p.LIZJ;
        if (iFeedPlayerController != null) {
            iFeedPlayerController.resume();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i;
        int size = this.d.size();
        if (this.e && this.d.size() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        return size + i;
    }

    public final void onDestroy() {
        ILiveFloatViewService liveFloatViewService;
        this.i.dispose();
        StrategyFeedPlayController strategyFeedPlayController = this.p;
        CompositeDisposable compositeDisposable = strategyFeedPlayController.LJFF;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        strategyFeedPlayController.LJFF = null;
        IFeedPlayerController iFeedPlayerController = strategyFeedPlayController.LIZJ;
        if (iFeedPlayerController != null) {
            iFeedPlayerController.onDestroy();
        }
        strategyFeedPlayController.LJIIJ.dispose();
        C19711111xS c19711111xS = this.h;
        if (c19711111xS != null && (liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService()) != null) {
            liveFloatViewService.removeFloatViewStatusObserver(c19711111xS);
        }
    }

    public final HashMap<String, String> LLLLJI() {
        C19619511ig c19619511ig;
        C19604711gI c19604711gI;
        String str;
        String str2;
        Integer numValueOf;
        String strLJI;
        String str3;
        String str4;
        String str5;
        Store store = this.f;
        Integer num = null;
        if (store != null) {
            c19619511ig = (C19619511ig) store.bl1(C19634211l3.LIZIZ, null);
        } else {
            c19619511ig = null;
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        C0IQF c0iqfLJIIIIZZ = GamecpTracker.LJIIIIZZ(C19712811xj.class);
        if (c0iqfLJIIIIZZ instanceof C19604711gI) {
            c19604711gI = (C19604711gI) c0iqfLJIIIIZZ;
        } else {
            c19604711gI = null;
        }
        HashMap<String, String> map = new HashMap<>();
        String str6 = "";
        if (c19619511ig == null || (str = c19619511ig.LJ) == null) {
            str = "";
        }
        map.put("room_id", str);
        if (c19619511ig == null || (str2 = c19619511ig.LJIIL) == null) {
            str2 = "";
        }
        map.put("video_id", str2);
        map.put("promote_scene", C11U6.LJFF(Integer.valueOf(this.b)));
        C120E c120e = GameBizType.Companion;
        if (c19619511ig != null) {
            numValueOf = Integer.valueOf(c19619511ig.LJIJJLI);
        } else {
            numValueOf = null;
        }
        c120e.getClass();
        map.put("biz_type", C120E.LIZ(numValueOf).toTrackString());
        if (c19619511ig != null) {
            num = c19619511ig.LJJII;
        }
        map.put("biz_mode", String.valueOf(num));
        if (c19604711gI == null) {
            strLJI = "";
        } else {
            strLJI = c19604711gI.LJI();
        }
        map.put("promote_scene_sub", strLJI);
        if (c19619511ig == null || (str3 = c19619511ig.LIZ) == null) {
            str3 = "";
        }
        map.put("promote_game_id", str3);
        if (c19619511ig == null || (str4 = c19619511ig.LJJLIL) == null) {
            str4 = "";
        }
        map.put("promote_game_name", str4);
        if (c19619511ig == null || (str5 = c19619511ig.LJJJJL) == null) {
            str5 = "";
        }
        map.put("location", str5);
        String str7 = this.k;
        if (str7 == null) {
            str7 = "";
        }
        map.put("lv1_label", str7);
        String str8 = this.l;
        if (str8 != null) {
            str6 = str8;
        }
        map.put("lv2_label", str6);
        return map;
    }

    public final String LLLLIL(String str) {
        if (Intrinsics.areEqual(str, "choicenessContent")) {
            return "recommend_content";
        }
        return "strategy_card";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof GameStrategyVideoViewHolder) {
            GameStrategyVideoViewHolder gameStrategyVideoViewHolder = (GameStrategyVideoViewHolder) holder;
            if (this.n == gameStrategyVideoViewHolder.getAdapterPosition()) {
                this.n = -1;
                gameStrategyVideoViewHolder.l2();
            }
        }
    }

    public final int LLLLL(int i) {
        if (i == FeedContentType.VIDEO.getType()) {
            if (this.g) {
                return R.layout.__res_0x7f0d13eb;
            }
            return R.layout.__res_0x7f0d13ea;
        }
        if (i == FeedContentType.IMAGE_TEXT.getType()) {
            if (this.g) {
                return R.layout.__res_0x7f0d13eb;
            }
            return R.layout.__res_0x7f0d13ea;
        }
        if (i == FeedContentType.LIVE_STREAM.getType()) {
            if (this.g) {
                return R.layout.__res_0x7f0d13e2;
            }
            return R.layout.__res_0x7f0d13e1;
        }
        if (this.g) {
            return R.layout.__res_0x7f0d13eb;
        }
        return R.layout.__res_0x7f0d13ea;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.e && i + 1 == getItemCount()) {
            return this.f5493t;
        }
        Integer num = this.d.get(i).a;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof GameStrategyVideoViewHolder) {
            IAwemeCard iAwemeCard = ((GameStrategyVideoViewHolder) holder).e;
            Intrinsics.checkNotNull(iAwemeCard, "null cannot be cast to non-null type com.bytedance.android.gamecp.host_api.strategy.IPlayer");
            iAwemeCard.reset();
            IFeedPlayerController iFeedPlayerController = this.p.LIZJ;
            if (iFeedPlayerController != null) {
                iFeedPlayerController.LJI(false, iAwemeCard);
                return;
            }
            return;
        }
        if (!(holder instanceof C19710011xH)) {
            return;
        }
        InterfaceC19710611xN interfaceC19710611xN = ((C19710011xH) holder).f;
        Intrinsics.checkNotNull(interfaceC19710611xN, "null cannot be cast to non-null type com.bytedance.android.gamecp.host_api.strategy.IPlayer");
        interfaceC19710611xN.reset();
        IFeedPlayerController iFeedPlayerController2 = this.p.LIZJ;
        if (iFeedPlayerController2 == null) {
            return;
        }
        iFeedPlayerController2.LJI(false, interfaceC19710611xN);
    }

    public final void LLLLLIL(List<GameFeedItem> newList) {
        InterfaceC19710211xJ interfaceC19710211xJ;
        InterfaceC19711611xX interfaceC19711611xXLIZLLL;
        Long lValueOf;
        C2454809ct c2454809ct;
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.d.clear();
        this.d.addAll(newList);
        for (GameFeedItem gameFeedItem : this.d) {
            C2454809ct c2454809ct2 = gameFeedItem.b;
            InterfaceC19710211xJ interfaceC19710211xJLIZJ = null;
            if (c2454809ct2 == null || c2454809ct2.c == null) {
                Integer num = gameFeedItem.a;
                int type = FeedContentType.LIVE_STREAM.getType();
                if (num != null && num.intValue() == type) {
                    if (gameFeedItem.b == null) {
                        gameFeedItem.b = new C2454809ct();
                    }
                    Room room = gameFeedItem.c;
                    if (room != null && (interfaceC19711611xXLIZLLL = HostProxy.getHostService().getStrategyService().LIZLLL(room)) != null) {
                        gameFeedItem.d = interfaceC19711611xXLIZLLL;
                        InterfaceC19710511xM strategyService = HostProxy.getHostService().getStrategyService();
                        InterfaceC19711611xX interfaceC19711611xX = gameFeedItem.d;
                        if (interfaceC19711611xX != null) {
                            lValueOf = Long.valueOf(interfaceC19711611xX.getId());
                        } else {
                            lValueOf = null;
                        }
                        String strValueOf = String.valueOf(lValueOf);
                        String json = GsonProtectorUtils.toJson(GsonHelper.get(), gameFeedItem.c);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        InterfaceC19710211xJ interfaceC19710211xJLJ = strategyService.LJ(strValueOf, json);
                        if (interfaceC19710211xJLJ != null && (c2454809ct = gameFeedItem.b) != null) {
                            c2454809ct.c = interfaceC19710211xJLJ;
                        }
                    }
                }
                Integer num2 = gameFeedItem.a;
                int type2 = FeedContentType.VIDEO.getType();
                if (num2 == null || num2.intValue() != type2) {
                    Integer num3 = gameFeedItem.a;
                    int type3 = FeedContentType.IMAGE_TEXT.getType();
                    if (num3 == null || num3.intValue() != type3) {
                    }
                }
                C2454809ct c2454809ct3 = gameFeedItem.b;
                if (c2454809ct3 != null) {
                    String str = c2454809ct3.a;
                    if (str != null) {
                        interfaceC19710211xJLIZJ = HostProxy.getHostService().getStrategyService().LIZJ(str);
                    }
                    c2454809ct3.c = interfaceC19710211xJLIZJ;
                }
            }
        }
        StrategyFeedPlayController strategyFeedPlayController = this.p;
        List<GameFeedItem> list = this.d;
        ArrayList<InterfaceC19710211xJ> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C2454809ct c2454809ct4 = ((GameFeedItem) it.next()).b;
            if (c2454809ct4 != null && (interfaceC19710211xJ = c2454809ct4.c) != null) {
                arrayList.add(interfaceC19710211xJ);
            }
        }
        strategyFeedPlayController.LJIIIZ(arrayList);
        String str2 = C19705111wU.LIZLLL;
        if (str2 != null) {
            StrategyFeedPlayController strategyFeedPlayController2 = this.p;
            strategyFeedPlayController2.getClass();
            strategyFeedPlayController2.LJ = str2;
        }
        notifyDataSetChanged();
    }

    public final void LLLLLJIL(int i, boolean z) {
        this.r = z;
        this.s = i;
        if (this.e && getItemCount() > 0) {
            notifyItemChanged(getItemCount() - 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLJLJLL(X.C19706811wl r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2.LLLLLJLJLL(X.11wl, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == FeedContentType.VIDEO.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), LLLLL(i), parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new GameStrategyVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.g);
        }
        if (i == FeedContentType.IMAGE_TEXT.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), LLLLL(i), parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new GameStrategyVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.c, this.g);
        }
        if (i == FeedContentType.LIVE_STREAM.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), LLLLL(i), parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new C19710011xH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.c, LLLLIL(this.j), this.g);
        }
        if (i == this.f5493t) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1364, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
            C19710411xL c19710411xL = new C19710411xL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            if (this.g) {
                ViewGroup.LayoutParams layoutParams = c19710411xL.b.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = 0;
                }
                ViewGroup.LayoutParams layoutParams2 = c19710411xL.b.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = C826900WPd.LIZIZ(50.0f);
                }
                ViewGroup.LayoutParams layoutParams3 = c19710411xL.a.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = C826900WPd.LIZIZ(50.0f);
                }
                c19710411xL.a.setTextSize(12.0f);
                c19710411xL.a.setMessageTextColor(R.color.__res_0x7f060cd5);
                c19710411xL.a.setErrorTextColor(R.color.__res_0x7f060cd5);
            }
            return c19710411xL;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), LLLLL(i), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
        return new C19710011xH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, this.c, LLLLIL(this.j), this.g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        String str;
        String aid;
        int iIntValue;
        String str2;
        InterfaceC19710211xJ interfaceC19710211xJ;
        InterfaceC19710211xJ interfaceC19710211xJ2;
        int iIntValue2;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z3 = holder instanceof GameStrategyVideoViewHolder;
        if (z3) {
            C2454809ct c2454809ct = this.d.get(i).b;
            if (c2454809ct != null && (interfaceC19710211xJ2 = c2454809ct.c) != null) {
                GameStrategyVideoViewHolder gameStrategyVideoViewHolder = (GameStrategyVideoViewHolder) holder;
                Integer num = this.d.get(i).a;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = -1;
                }
                IFeedPlayerController iFeedPlayerController = this.p.LIZJ;
                String str3 = this.k;
                if (str3 == null) {
                    str3 = "";
                }
                gameStrategyVideoViewHolder.h2(interfaceC19710211xJ2, iIntValue2, iFeedPlayerController, i, str3);
                try {
                    HashMap<String, String> mapLLLLJI = LLLLJI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.c);
                    sb.append('_');
                    sb.append(LLLLIL(this.j));
                    String strRelease = StringBuilderCache.release(sb);
                    IAwemeCard iAwemeCard = ((GameStrategyVideoViewHolder) holder).e;
                    if (iAwemeCard != null) {
                        iAwemeCard.LJIIJJI(strRelease, mapLLLLJI);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.ada.gam163", "obivhol", "java/lang/Exception", ProfileManager.VERSION);
                }
                String str4 = this.d.get(i).e;
                if (str4 != null && str4.length() != 0 && !Intrinsics.areEqual(this.d.get(i).e, "0")) {
                    z = true;
                } else {
                    z = false;
                }
                if (C1921470zza.LIZ.getValue().booleanValue() && z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                IAwemeCard iAwemeCard2 = gameStrategyVideoViewHolder.e;
                if (iAwemeCard2 != null) {
                    iAwemeCard2.LJIIIZ(z2);
                }
            }
            GameStrategyVideoViewHolder gameStrategyVideoViewHolder2 = (GameStrategyVideoViewHolder) holder;
            InterfaceC19711711xY interfaceC19711711xY = new InterfaceC19711711xY() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2.onBindViewHolder.2
                @Override // X.InterfaceC19711711xY
                public final void LIZ() {
                    InterfaceC19711311xU interfaceC19711311xU = GamePromoteStrategyContentAdapterV2.this.q;
                    if (interfaceC19711311xU != null) {
                        interfaceC19711311xU.LIZ();
                    }
                }

                @Override // X.InterfaceC19711711xY
                public final void LIZJ(C19706811wl c19706811wl) {
                    InterfaceC19711311xU interfaceC19711311xU = GamePromoteStrategyContentAdapterV2.this.q;
                    if (interfaceC19711311xU != null) {
                        interfaceC19711311xU.LIZJ(c19706811wl, false);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
                @Override // X.InterfaceC19711711xY
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(int r6, java.lang.String r7) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "aid"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2 r0 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2.this
                        java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r0 = r0.d
                        int r0 = r0.size()
                        if (r0 > 0) goto L10
                        return
                    L10:
                        com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2 r0 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2.this
                        java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r1 = r0.d
                        int r0 = r2
                        java.lang.Object r0 = r1.get(r0)
                        com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem r0 = (com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem) r0
                        X.09ct r0 = r0.b
                        if (r0 == 0) goto L9e
                        X.11xJ r0 = r0.c
                        if (r0 == 0) goto L9e
                        java.lang.String r1 = r0.getMixId()
                        if (r1 == 0) goto L9f
                        int r0 = r1.length()
                        if (r0 != 0) goto L9f
                    L30:
                        X.12CK r1 = X.C12CK.LIZ()
                        java.lang.Class<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi> r0 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi.class
                        java.lang.Object r3 = r1.LIZIZ(r0)
                        com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi r3 = (com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi) r3
                        com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2 r0 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2.this
                        com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo r0 = r0.f5492m
                        if (r0 == 0) goto L46
                        java.lang.String r2 = r0.d
                        if (r2 != 0) goto L48
                    L46:
                        java.lang.String r2 = ""
                    L48:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r0 = 91
                        r1.append(r0)
                        r1.append(r7)
                        r0 = 93
                        r1.append(r0)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r0 = 1
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        io.reactivex.Observable r1 = r3.reportStrategy(r0, r6, r2, r1)
                        if (r1 == 0) goto L9d
                        io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
                        io.reactivex.Observable r4 = r1.observeOn(r0)
                        if (r4 == 0) goto L9d
                        r0 = 147(0x93, float:2.06E-43)
                        kotlin.jvm.internal.AFLambdaS397S0000000_39 r1 = kotlin.jvm.internal.AFLambdaS397S0000000_39.get$arr$(r0)
                        kotlin.jvm.internal.AFLambdaS397S0000000_39 r1 = (kotlin.jvm.internal.AFLambdaS397S0000000_39) r1
                        Y.AConsumerS126S0100000_39 r3 = new Y.AConsumerS126S0100000_39
                        r0 = 72
                        r3.<init>(r1, r0)
                        r0 = 22
                        kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
                        kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r2
                        Y.AConsumerS126S0100000_39 r1 = new Y.AConsumerS126S0100000_39
                        r0 = 72
                        r1.<init>(r2, r0)
                        io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
                        if (r1 == 0) goto L9d
                        com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2 r0 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2.this
                        io.reactivex.disposables.CompositeDisposable r0 = r0.i
                        X.AnonymousClass1208.LIZ(r1, r0)
                    L9d:
                        return
                    L9e:
                        r1 = 0
                    L9f:
                        java.lang.String r0 = "0"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L9d
                        goto L30
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2.AnonymousClass2.LIZIZ(int, java.lang.String):void");
                }
            };
            gameStrategyVideoViewHolder2.getClass();
            gameStrategyVideoViewHolder2.f5494J = interfaceC19711711xY;
        } else if (holder instanceof C19710011xH) {
            InterfaceC19711611xX interfaceC19711611xX = this.d.get(i).d;
            if (interfaceC19711611xX != null) {
                C19710011xH c19710011xH = (C19710011xH) holder;
                Integer num2 = this.d.get(i).a;
                if (num2 != null) {
                    num2.intValue();
                }
                IFeedPlayerController iFeedPlayerController2 = this.p.LIZJ;
                String str5 = this.k;
                if (str5 == null) {
                    str5 = "";
                }
                c19710011xH.h2(interfaceC19711611xX, iFeedPlayerController2, str5);
            }
        } else if (holder instanceof C19710411xL) {
            if (!this.g) {
                C19710411xL c19710411xL = (C19710411xL) holder;
                c19710411xL.a.LIZ();
                if (this.r) {
                    c19710411xL.a.LIZJ();
                    return;
                } else {
                    c19710411xL.a.LIZIZ();
                    return;
                }
            }
            if (this.r) {
                int i2 = this.s;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            C19710411xL c19710411xL2 = (C19710411xL) holder;
                            GamePromoteBottomLoadingView gamePromoteBottomLoadingView = c19710411xL2.a;
                            gamePromoteBottomLoadingView.a.setVisibility(8);
                            gamePromoteBottomLoadingView.b.setVisibility(8);
                            gamePromoteBottomLoadingView.c.setVisibility(0);
                            c19710411xL2.a.setOnRetryClickListener(new ALambdaS870S0100000_39(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                        }
                    } else {
                        GamePromoteBottomLoadingView gamePromoteBottomLoadingView2 = ((C19710411xL) holder).a;
                        gamePromoteBottomLoadingView2.b.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119826));
                        gamePromoteBottomLoadingView2.b.setVisibility(0);
                        gamePromoteBottomLoadingView2.a.setVisibility(8);
                        gamePromoteBottomLoadingView2.c.setVisibility(8);
                    }
                } else {
                    ((C19710411xL) holder).a.LIZJ();
                }
            } else {
                ((C19710411xL) holder).a.LIZIZ();
            }
        }
        if ((holder instanceof C19710011xH) || z3) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            if (Intrinsics.areEqual(this.j, "choicenessContent")) {
                str = "recommend_content_card";
            } else {
                str = "strategy_card";
            }
            Pair[] pairArr = new Pair[6];
            C2454809ct c2454809ct2 = this.d.get(i).b;
            if (c2454809ct2 == null || (interfaceC19710211xJ = c2454809ct2.c) == null || (aid = interfaceC19710211xJ.getAid()) == null) {
                aid = "";
            }
            pairArr[0] = TuplesKt.to("item_id", aid);
            Integer num3 = this.d.get(i).a;
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = -1;
            }
            if (iIntValue == FeedContentType.VIDEO.getType()) {
                str2 = UGCMonitor.TYPE_VIDEO;
            } else if (iIntValue == FeedContentType.IMAGE_TEXT.getType()) {
                str2 = "picture";
            } else if (iIntValue != FeedContentType.LIVE_STREAM.getType()) {
                str2 = "";
            } else {
                str2 = "live";
            }
            pairArr[1] = TuplesKt.to("item_type", str2);
            pairArr[2] = TuplesKt.to("rank", String.valueOf(i));
            String str6 = this.k;
            if (str6 == null) {
                str6 = "";
            }
            pairArr[3] = TuplesKt.to("label", str6);
            String str7 = this.l;
            if (str7 == null) {
                str7 = "";
            }
            pairArr[4] = TuplesKt.to("lv2_label", str7);
            String str8 = this.d.get(i).e;
            if (str8 == null) {
                str8 = "";
            }
            pairArr[5] = TuplesKt.to("mix_id", str8);
            GamecpTracker.LJIIZILJ(itemView, str, MapsKt__MapsKt.mapOf(pairArr), new TrackRegisterStrategy() { // from class: X.11xb
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 3;
                }
            }, false, 48);
        }
    }

    public final void LLLLLILLIL(GameFeedTabInfo tabInfo, String label, String lv2Label) {
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(lv2Label, "lv2Label");
        this.f5492m = tabInfo;
        this.k = label;
        this.l = lv2Label;
        StrategyFeedPlayController strategyFeedPlayController = this.p;
        strategyFeedPlayController.getClass();
        strategyFeedPlayController.LJIIIIZZ = tabInfo;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        BaseBundle baseBundle;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (!(holder instanceof GameStrategyVideoViewHolder)) {
            return;
        }
        Object obj = payloads.get(0);
        if ((obj instanceof Bundle) && (baseBundle = (BaseBundle) obj) != null) {
            for (String str : baseBundle.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                switch (str2.hashCode()) {
                    case -1120985297:
                        if (str2.equals("comment_count")) {
                            GameStrategyVideoViewHolder gameStrategyVideoViewHolder = (GameStrategyVideoViewHolder) holder;
                            long j = baseBundle.getLong("comment_count");
                            if (j >= 0) {
                                InterfaceC19710211xJ interfaceC19710211xJ = gameStrategyVideoViewHolder.D;
                                if (interfaceC19710211xJ != null) {
                                    interfaceC19710211xJ.setCommentCount(j);
                                }
                                gameStrategyVideoViewHolder.p2();
                                break;
                            } else {
                                gameStrategyVideoViewHolder.getClass();
                                break;
                            }
                        } else {
                            break;
                        }
                    case -1118564934:
                        if (str2.equals("collect_count")) {
                            GameStrategyVideoViewHolder gameStrategyVideoViewHolder2 = (GameStrategyVideoViewHolder) holder;
                            i3 = baseBundle.getInt("collect_status");
                            long j2 = baseBundle.getLong("collect_count");
                            gameStrategyVideoViewHolder2.getClass();
                            if (i3 >= 0 || j2 < 0) {
                                break;
                            } else {
                                gameStrategyVideoViewHolder2.H = i3;
                                gameStrategyVideoViewHolder2.G = j2;
                                gameStrategyVideoViewHolder2.o2();
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                    case -121614219:
                        if (str2.equals("digg_count")) {
                            GameStrategyVideoViewHolder gameStrategyVideoViewHolder3 = (GameStrategyVideoViewHolder) holder;
                            i2 = baseBundle.getInt("digg_status");
                            long j3 = baseBundle.getLong("digg_count");
                            gameStrategyVideoViewHolder3.getClass();
                            if (i2 >= 0 || j3 < 0) {
                                break;
                            } else {
                                gameStrategyVideoViewHolder3.F = i2;
                                gameStrategyVideoViewHolder3.E = j3;
                                gameStrategyVideoViewHolder3.q2();
                                break;
                            }
                        } else {
                            break;
                        }
                    case 146319527:
                        if (!str2.equals("collect_status")) {
                            break;
                        } else {
                            GameStrategyVideoViewHolder gameStrategyVideoViewHolder22 = (GameStrategyVideoViewHolder) holder;
                            i3 = baseBundle.getInt("collect_status");
                            long j22 = baseBundle.getLong("collect_count");
                            gameStrategyVideoViewHolder22.getClass();
                            if (i3 >= 0) {
                                break;
                            }
                        }
                    case 987020620:
                        if (!str2.equals("digg_status")) {
                            break;
                        } else {
                            GameStrategyVideoViewHolder gameStrategyVideoViewHolder32 = (GameStrategyVideoViewHolder) holder;
                            i2 = baseBundle.getInt("digg_status");
                            long j32 = baseBundle.getLong("digg_count");
                            gameStrategyVideoViewHolder32.getClass();
                            if (i2 >= 0) {
                                break;
                            }
                        }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.11xS, com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver] */
    public GamePromoteStrategyContentAdapterV2(Context mContext, int i, String mEnterFrom, List dataList, Store store, boolean z, boolean z2, int i2) {
        boolean z3;
        IFeedPlayerController iFeedPlayerController;
        if ((i2 & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        store = (i2 & 32) != 0 ? null : store;
        z = (i2 & 64) != 0 ? false : z;
        z2 = (i2 & 128) != 0 ? true : z2;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.a = mContext;
        this.b = i;
        this.c = mEnterFrom;
        this.d = dataList;
        this.e = z3;
        this.f = store;
        this.g = z;
        ?? r1 = new ILiveFloatViewStatusObserver() { // from class: X.11xS
            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onClick() {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onClose(boolean z4) {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onReturnClick() {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onShow() {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onMuteButtonClick(boolean z4) {
                if (z4) {
                    IFeedPlayerController iFeedPlayerController2 = this.a.p.LIZJ;
                    if (iFeedPlayerController2 != null) {
                        iFeedPlayerController2.unMute();
                        return;
                    }
                    return;
                }
                IFeedPlayerController iFeedPlayerController3 = this.a.p.LIZJ;
                if (iFeedPlayerController3 == null) {
                    return;
                }
                iFeedPlayerController3.mute();
            }
        };
        this.h = r1;
        ILiveFloatViewService liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
        if (liveFloatViewService != 0) {
            liveFloatViewService.removeFloatViewStatusObserver(r1);
        }
        ILiveFloatViewService liveFloatViewService2 = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
        if (liveFloatViewService2 != 0) {
            liveFloatViewService2.addFloatViewStatusObserver(r1);
        }
        this.i = new CompositeDisposable();
        this.j = "";
        this.k = "";
        this.l = "";
        this.n = -1;
        StrategyFeedPlayController strategyFeedPlayController = new StrategyFeedPlayController(mEnterFrom, i);
        if (z && !z2 && (iFeedPlayerController = strategyFeedPlayController.LIZJ) != null) {
            iFeedPlayerController.LIZ();
        }
        strategyFeedPlayController.LJIIJJI = new InterfaceC19710911xQ() { // from class: X.11xT
            @Override // X.InterfaceC19710911xQ
            public final void LIZJ(C19706811wl c19706811wl) {
                InterfaceC19711311xU interfaceC19711311xU = this.LIZ.q;
                if (interfaceC19711311xU != null) {
                    interfaceC19711311xU.LIZJ(c19706811wl, true);
                }
            }

            @Override // X.InterfaceC19710911xQ
            public final void LIZLLL(int i3) {
                InterfaceC19711311xU interfaceC19711311xU;
                if (i3 >= 0 && (interfaceC19711311xU = this.LIZ.q) != null) {
                    interfaceC19711311xU.LIZLLL(i3);
                }
            }

            @Override // X.InterfaceC19710911xQ
            public final void LJFF(C19708111wy c19708111wy) {
                InterfaceC19711311xU interfaceC19711311xU;
                if (c19708111wy != null && (interfaceC19711311xU = this.LIZ.q) != null) {
                    interfaceC19711311xU.LJFF(c19708111wy);
                }
            }

            @Override // X.InterfaceC19710911xQ
            public final void LJ(int i3) {
                if (i3 < 0) {
                    return;
                }
                InterfaceC19711311xU interfaceC19711311xU = this.LIZ.q;
                if (interfaceC19711311xU != null) {
                    interfaceC19711311xU.LJ(i3);
                }
                this.LIZ.n = i3;
            }

            @Override // X.InterfaceC19710911xQ
            public final void LIZIZ(int i3, long j) {
                InterfaceC19711311xU interfaceC19711311xU;
                if (i3 >= 0 && (interfaceC19711311xU = this.LIZ.q) != null) {
                    interfaceC19711311xU.LIZIZ(i3, j);
                }
            }
        };
        this.p = strategyFeedPlayController;
        this.s = 1;
        this.f5493t = -2;
    }
}
