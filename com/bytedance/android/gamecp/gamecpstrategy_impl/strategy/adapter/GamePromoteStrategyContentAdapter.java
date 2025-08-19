package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter;

import X.AbstractC19782412Lj;
import X.AnonymousClass1208;
import X.C0IQF;
import X.C11U6;
import X.C120E;
import X.C12CK;
import X.C1921470zza;
import X.C19604711gI;
import X.C19619511ig;
import X.C19634211l3;
import X.C19706811wl;
import X.C19710011xH;
import X.C19710711xO;
import X.C19711011xR;
import X.C19712811xj;
import X.C2454809ct;
import X.InterfaceC19710211xJ;
import X.InterfaceC19710611xN;
import X.InterfaceC19710911xQ;
import X.InterfaceC19711511xW;
import X.InterfaceC19711611xX;
import X.InterfaceC19711711xY;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.model.GameBizType;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.StrategyFeedPlayController;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.FeedContentType;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteStrategyContentAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final int b;
    public final String c;
    public final List<GameFeedItem> d;
    public final boolean e;
    public final Store f;
    public final C19711011xR g;
    public final CompositeDisposable h;
    public final String i;
    public String j;
    public String k;
    public GameFeedTabInfo l;

    /* renamed from: m, reason: collision with root package name */
    public int f5491m;
    public final StrategyFeedPlayController n;
    public InterfaceC19711511xW o;
    public boolean p;
    public final int q;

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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof GameStrategyVideoViewHolder) {
            GameStrategyVideoViewHolder gameStrategyVideoViewHolder = (GameStrategyVideoViewHolder) holder;
            if (this.f5491m == gameStrategyVideoViewHolder.getAdapterPosition()) {
                this.f5491m = -1;
                gameStrategyVideoViewHolder.l2();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.e && i + 1 == getItemCount()) {
            return this.q;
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
            IFeedPlayerController iFeedPlayerController = this.n.LIZJ;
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
        IFeedPlayerController iFeedPlayerController2 = this.n.LIZJ;
        if (iFeedPlayerController2 == null) {
            return;
        }
        iFeedPlayerController2.LJI(false, interfaceC19710611xN);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == FeedContentType.VIDEO.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13ea, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new GameStrategyVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, false);
        }
        if (i == FeedContentType.IMAGE_TEXT.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13ea, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new GameStrategyVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.c, false);
        }
        String str = "recommend_content";
        if (i == FeedContentType.LIVE_STREAM.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13e1, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            String str2 = this.c;
            if (!Intrinsics.areEqual(this.i, "choicenessContent")) {
                str = "strategy_card";
            }
            return new C19710011xH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, str2, str, false);
        }
        if (i == this.q) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1364, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
            return new C19710711xO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13e1, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
        String str3 = this.c;
        if (!Intrinsics.areEqual(this.i, "choicenessContent")) {
            str = "strategy_card";
        }
        return new C19710011xH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, str3, str, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String aid;
        int iIntValue;
        String str;
        InterfaceC19710211xJ interfaceC19710211xJ;
        InterfaceC19710211xJ interfaceC19710211xJ2;
        InterfaceC19710211xJ interfaceC19710211xJ3;
        int iIntValue2;
        C19619511ig c19619511ig;
        C19604711gI c19604711gI;
        String str2;
        String str3;
        Integer numValueOf;
        Integer num;
        String strLJI;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z3 = holder instanceof GameStrategyVideoViewHolder;
        String str8 = "strategy_card";
        if (z3) {
            C2454809ct c2454809ct = this.d.get(i).b;
            final String mixId = null;
            if (c2454809ct != null && (interfaceC19710211xJ3 = c2454809ct.c) != null) {
                GameStrategyVideoViewHolder gameStrategyVideoViewHolder = (GameStrategyVideoViewHolder) holder;
                Integer num2 = this.d.get(i).a;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = -1;
                }
                IFeedPlayerController iFeedPlayerController = this.n.LIZJ;
                String str9 = this.j;
                if (str9 == null) {
                    str9 = "";
                }
                gameStrategyVideoViewHolder.h2(interfaceC19710211xJ3, iIntValue2, iFeedPlayerController, i, str9);
                Store store = this.f;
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
                HashMap map = new HashMap();
                if (c19619511ig == null || (str2 = c19619511ig.LJ) == null) {
                    str2 = "";
                }
                map.put("room_id", str2);
                if (c19619511ig == null || (str3 = c19619511ig.LJIIL) == null) {
                    str3 = "";
                }
                map.put("video_id", str3);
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
                } else {
                    num = null;
                }
                map.put("biz_mode", String.valueOf(num));
                if (c19604711gI == null) {
                    strLJI = "";
                } else {
                    strLJI = c19604711gI.LJI();
                }
                map.put("promote_scene_sub", strLJI);
                if (c19619511ig == null || (str4 = c19619511ig.LIZ) == null) {
                    str4 = "";
                }
                map.put("promote_game_id", str4);
                if (c19619511ig == null || (str5 = c19619511ig.LJJLIL) == null) {
                    str5 = "";
                }
                map.put("promote_game_name", str5);
                if (c19619511ig == null || (str6 = c19619511ig.LJJJJL) == null) {
                    str6 = "";
                }
                map.put("location", str6);
                String str10 = this.j;
                if (str10 == null) {
                    str10 = "";
                }
                map.put("lv1_label", str10);
                String str11 = this.k;
                if (str11 == null) {
                    str11 = "";
                }
                map.put("lv2_label", str11);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append('_');
                if (!Intrinsics.areEqual(this.i, "choicenessContent")) {
                    str7 = "strategy_card";
                } else {
                    str7 = "recommend_content";
                }
                sb.append(str7);
                String strRelease = StringBuilderCache.release(sb);
                IAwemeCard iAwemeCard = gameStrategyVideoViewHolder.e;
                if (iAwemeCard != null) {
                    iAwemeCard.LJIIJJI(strRelease, map);
                }
                String str12 = this.d.get(i).e;
                if (str12 != null && str12.length() != 0 && !Intrinsics.areEqual(this.d.get(i).e, "0")) {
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
            C2454809ct c2454809ct2 = this.d.get(i).b;
            if (c2454809ct2 != null && (interfaceC19710211xJ2 = c2454809ct2.c) != null) {
                mixId = interfaceC19710211xJ2.getMixId();
            }
            GameStrategyVideoViewHolder gameStrategyVideoViewHolder2 = (GameStrategyVideoViewHolder) holder;
            InterfaceC19711711xY interfaceC19711711xY = new InterfaceC19711711xY() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapter.onBindViewHolder.2
                @Override // X.InterfaceC19711711xY
                public final void LIZ() {
                }

                @Override // X.InterfaceC19711711xY
                public final void LIZJ(C19706811wl c19706811wl) {
                }

                @Override // X.InterfaceC19711711xY
                public final void LIZIZ(int i2, String aid2) {
                    String str13;
                    Observable<AbstractC19782412Lj> observableObserveOn;
                    Disposable disposableSubscribe;
                    Intrinsics.checkNotNullParameter(aid2, "aid");
                    String str14 = mixId;
                    if ((str14 != null && str14.length() == 0) || Intrinsics.areEqual(mixId, "0")) {
                        GamePromoteStrategyApi gamePromoteStrategyApi = (GamePromoteStrategyApi) C12CK.LIZ().LIZIZ(GamePromoteStrategyApi.class);
                        GameFeedTabInfo gameFeedTabInfo = this.l;
                        if (gameFeedTabInfo == null || (str13 = gameFeedTabInfo.d) == null) {
                            str13 = "";
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(aid2);
                        sb2.append(']');
                        Observable<AbstractC19782412Lj> observableReportStrategy = gamePromoteStrategyApi.reportStrategy(1, i2, str13, StringBuilderCache.release(sb2));
                        if (observableReportStrategy != null && (observableObserveOn = observableReportStrategy.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(146), 71), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(21), 71))) != null) {
                            AnonymousClass1208.LIZ(disposableSubscribe, this.h);
                        }
                    }
                }
            };
            gameStrategyVideoViewHolder2.getClass();
            gameStrategyVideoViewHolder2.f5494J = interfaceC19711711xY;
        } else if (holder instanceof C19710011xH) {
            InterfaceC19711611xX interfaceC19711611xX = this.d.get(i).d;
            if (interfaceC19711611xX != null) {
                C19710011xH c19710011xH = (C19710011xH) holder;
                Integer num3 = this.d.get(i).a;
                if (num3 != null) {
                    num3.intValue();
                }
                IFeedPlayerController iFeedPlayerController2 = this.n.LIZJ;
                String str13 = this.j;
                if (str13 == null) {
                    str13 = "";
                }
                c19710011xH.h2(interfaceC19711611xX, iFeedPlayerController2, str13);
            }
        } else if (holder instanceof C19710711xO) {
            C19710711xO c19710711xO = (C19710711xO) holder;
            c19710711xO.a.LIZ();
            if (this.p) {
                c19710711xO.a.LIZJ();
            } else {
                c19710711xO.a.LIZIZ();
            }
        }
        if ((holder instanceof C19710011xH) || z3) {
            GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            if (Intrinsics.areEqual(this.i, "choicenessContent")) {
                str8 = "recommend_content_card";
            }
            Pair[] pairArr = new Pair[6];
            C2454809ct c2454809ct3 = this.d.get(i).b;
            if (c2454809ct3 == null || (interfaceC19710211xJ = c2454809ct3.c) == null || (aid = interfaceC19710211xJ.getAid()) == null) {
                aid = "";
            }
            pairArr[0] = TuplesKt.to("item_id", aid);
            Integer num4 = this.d.get(i).a;
            if (num4 != null) {
                iIntValue = num4.intValue();
            } else {
                iIntValue = -1;
            }
            if (iIntValue == FeedContentType.VIDEO.getType()) {
                str = UGCMonitor.TYPE_VIDEO;
            } else if (iIntValue == FeedContentType.IMAGE_TEXT.getType()) {
                str = "picture";
            } else if (iIntValue != FeedContentType.LIVE_STREAM.getType()) {
                str = "";
            } else {
                str = "live";
            }
            pairArr[1] = TuplesKt.to("item_type", str);
            pairArr[2] = TuplesKt.to("rank", String.valueOf(i));
            String str14 = this.j;
            if (str14 == null) {
                str14 = "";
            }
            pairArr[3] = TuplesKt.to("label", str14);
            String str15 = this.k;
            if (str15 == null) {
                str15 = "";
            }
            pairArr[4] = TuplesKt.to("lv2_label", str15);
            String str16 = this.d.get(i).e;
            if (str16 == null) {
                str16 = "";
            }
            pairArr[5] = TuplesKt.to("mix_id", str16);
            GamecpTracker.LJIIZILJ(itemView, str8, MapsKt__MapsKt.mapOf(pairArr), new TrackRegisterStrategy() { // from class: X.11xa
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 3;
                }
            }, false, 48);
        }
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
    /* JADX WARN: Type inference failed for: r1v0, types: [X.11xR, com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver] */
    public GamePromoteStrategyContentAdapter(Context mContext, int i, List dataList, Store store) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.a = mContext;
        this.b = i;
        this.c = "promote_detail_walkthrough";
        this.d = dataList;
        this.e = true;
        this.f = store;
        ?? r1 = new ILiveFloatViewStatusObserver() { // from class: X.11xR
            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onClick() {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onClose(boolean z) {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onReturnClick() {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onShow() {
            }

            @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
            public final void onMuteButtonClick(boolean z) {
                if (z) {
                    IFeedPlayerController iFeedPlayerController = this.a.n.LIZJ;
                    if (iFeedPlayerController != null) {
                        iFeedPlayerController.unMute();
                        return;
                    }
                    return;
                }
                IFeedPlayerController iFeedPlayerController2 = this.a.n.LIZJ;
                if (iFeedPlayerController2 == null) {
                    return;
                }
                iFeedPlayerController2.mute();
            }
        };
        this.g = r1;
        ILiveFloatViewService liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
        if (liveFloatViewService != 0) {
            liveFloatViewService.removeFloatViewStatusObserver(r1);
        }
        ILiveFloatViewService liveFloatViewService2 = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
        if (liveFloatViewService2 != 0) {
            liveFloatViewService2.addFloatViewStatusObserver(r1);
        }
        this.h = new CompositeDisposable();
        this.i = "";
        this.j = "";
        this.k = "";
        this.f5491m = -1;
        StrategyFeedPlayController strategyFeedPlayController = new StrategyFeedPlayController("promote_detail_walkthrough", i);
        strategyFeedPlayController.LJIIJJI = new InterfaceC19710911xQ() { // from class: X.11xV
            @Override // X.InterfaceC19710911xQ
            public final void LIZJ(C19706811wl c19706811wl) {
                InterfaceC19711511xW interfaceC19711511xW = this.LIZ.o;
                if (interfaceC19711511xW != null) {
                    interfaceC19711511xW.LIZJ(c19706811wl);
                }
            }

            @Override // X.InterfaceC19710911xQ
            public final void LIZLLL(int i2) {
                InterfaceC19711511xW interfaceC19711511xW;
                if (i2 >= 0 && (interfaceC19711511xW = this.LIZ.o) != null) {
                    interfaceC19711511xW.LIZLLL(i2);
                }
            }

            @Override // X.InterfaceC19710911xQ
            public final void LJFF(C19708111wy c19708111wy) {
                InterfaceC19711511xW interfaceC19711511xW;
                if (c19708111wy != null && (interfaceC19711511xW = this.LIZ.o) != null) {
                    interfaceC19711511xW.LJFF(c19708111wy);
                }
            }

            @Override // X.InterfaceC19710911xQ
            public final void LJ(int i2) {
                if (i2 < 0) {
                    return;
                }
                InterfaceC19711511xW interfaceC19711511xW = this.LIZ.o;
                if (interfaceC19711511xW != null) {
                    interfaceC19711511xW.LJ(i2);
                }
                this.LIZ.f5491m = i2;
            }

            @Override // X.InterfaceC19710911xQ
            public final void LIZIZ(int i2, long j) {
                InterfaceC19711511xW interfaceC19711511xW;
                if (i2 >= 0 && (interfaceC19711511xW = this.LIZ.o) != null) {
                    interfaceC19711511xW.LIZIZ(i2, j);
                }
            }
        };
        this.n = strategyFeedPlayController;
        this.q = -2;
    }
}
