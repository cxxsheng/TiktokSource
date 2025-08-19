package com.bytedance.android.live.broadcast.bgbroadcast.game.window;

import X.C04QJ;
import X.C04YG;
import X.C07IB;
import X.C0B0G;
import X.C0XNL;
import X.C12M5;
import X.C1456350ntO;
import X.C1458420nwj;
import X.C1458430nwk;
import X.C1458450nwm;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C2549609sB;
import X.C274780Aj3;
import X.C934340aJR;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1452750nna;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import X.InterfaceC289780BHh;
import Y.AConsumerS117S0100000_30;
import Y.ASListenerS20S0100000_30;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.gamepromote.GameStageType;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorGamePromoteApi;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesData;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesInfo;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.GamePropInfo;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS131S0101000_30;
import kotlin.jvm.internal.ALambdaS23S1101000_30;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveGamePromoteView extends LinearLayout {
    public final Room a;
    public final boolean b;
    public Disposable c;
    public final CompositeDisposable d;
    public final ArrayList<AnchorPromotionGamesInfo> e;
    public final ArrayList<C2549609sB> f;
    public final ArrayList<GamePropInfo> g;
    public final ArrayList<C1458430nwk> h;
    public final ArrayList<C1458430nwk> i;
    public final ArrayList<C1458430nwk> j;
    public ArrayList<C1458430nwk> k;
    public C1458420nwj l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f5592m;
    public final TabLayout n;
    public final TabLayout.Tab o;
    public final TabLayout.Tab p;
    public final TabLayout.Tab q;
    public final TextView r;
    public final TextView s;

    /* renamed from: t, reason: collision with root package name */
    public final LoadingStatusView f5593t;
    public boolean u;
    public InterfaceC289780BHh v;
    public InterfaceC1452750nna w;
    public boolean x;

    public final RecyclerView getRecyclerView() {
        return this.f5592m;
    }

    private final String getAnchorId() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        return String.valueOf(currentUserIdStr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Disposable disposable;
        super.onDetachedFromWindow();
        Disposable disposable2 = this.c;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.c) != null) {
            disposable.dispose();
        }
        this.d.clear();
    }

    public final void LIZ() {
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.i.clear();
        this.k.clear();
        this.x = false;
        this.j.clear();
    }

    public final void LJII() {
        Long lValueOf;
        Observable<C12M5<AnchorPromotionGamesData>> observableObserveOn;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        if (this.u) {
            return;
        }
        FloatWindowTrace.LJII(0, "game_float_window_window_game_cp_action", "requestPromoteList");
        LoadingStatusView loadingStatusView = this.f5593t;
        if (loadingStatusView != null) {
            UtilityKotlinExtentionsKt.LJIL(loadingStatusView);
        }
        LoadingStatusView loadingStatusView2 = this.f5593t;
        if (loadingStatusView2 != null) {
            loadingStatusView2.LIZLLL();
        }
        RecyclerView recyclerView = this.f5592m;
        if (recyclerView != null) {
            UtilityKotlinExtentionsKt.LJIJI(recyclerView);
        }
        TextView textView = this.s;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
        TabLayout tabLayout = this.n;
        if (tabLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(tabLayout);
        }
        TextView textView2 = this.r;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView2);
        }
        this.u = true;
        AnchorGamePromoteApi anchorGamePromoteApi = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
        Room value = this.a;
        Disposable disposableSubscribe = null;
        if (value != null || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null)) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        Observable<C12M5<AnchorPromotionGamesData>> promoteGameList = anchorGamePromoteApi.getPromoteGameList(String.valueOf(lValueOf), 0);
        if (promoteGameList != null && (observableObserveOn = promoteGameList.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 5), 59), new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 6), 59));
        }
        this.c = disposableSubscribe;
    }

    public final void setMultiTab(boolean z) {
        this.x = z;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.f5592m = recyclerView;
    }

    public final void setOnGamePromoteClickListener(InterfaceC289780BHh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.v = listener;
    }

    public final void setOnRvDrawCompleteListener(InterfaceC1452750nna listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.w = listener;
    }

    public final void LJ(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition;
        RecyclerView recyclerView = this.f5592m;
        if (recyclerView != null) {
            viewHolderFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i);
        } else {
            viewHolderFindViewHolderForLayoutPosition = null;
        }
        Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.window.adapter.SimpleViewHolder");
        C1458450nwm c1458450nwm = (C1458450nwm) viewHolderFindViewHolderForLayoutPosition;
        ProgressBar progressBar = c1458450nwm.e;
        if (progressBar != null) {
            UtilityKotlinExtentionsKt.LJIJI(progressBar);
        }
        TextView textView = c1458450nwm.c;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
    }

    public final void LJIIIZ(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition;
        RecyclerView recyclerView = this.f5592m;
        if (recyclerView != null) {
            viewHolderFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i);
        } else {
            viewHolderFindViewHolderForLayoutPosition = null;
        }
        Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.window.adapter.SimpleViewHolder");
        C1458450nwm c1458450nwm = (C1458450nwm) viewHolderFindViewHolderForLayoutPosition;
        ProgressBar progressBar = c1458450nwm.e;
        if (progressBar != null) {
            UtilityKotlinExtentionsKt.LJIL(progressBar);
        }
        TextView textView = c1458450nwm.c;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
    }

    public final void setItemPromoting(int i) {
        ArrayList<C1458430nwk> arrayList = this.k;
        arrayList.set(i, C1458430nwk.LIZ(arrayList.get(i), null, Boolean.TRUE, 3583));
        C1458420nwj c1458420nwj = this.l;
        if (c1458420nwj != null) {
            c1458420nwj.notifyDataSetChanged();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.liv214", "com_bytedance_android_live_broadcast_bgbroadcast_game_window_LiveGamePromoteView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGamePromoteStorage(long j) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(getContext(), "js_kv_methods_20191113", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorGameCPIntroduceDuration_");
        sb.append(getAnchorId());
        editorEdit.putString(StringBuilderCache.release(sb), String.valueOf(j)).apply();
    }

    public final String LIZLLL(String str) {
        long j;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(getContext(), "js_kv_methods_20191113", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorGameCPIntroduceDuration_");
        sb.append(str);
        String string = sharedPreferences.getString(StringBuilderCache.release(sb), "");
        if (!TextUtils.isEmpty(string)) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intrinsics.checkNotNull(string);
                j = (jCurrentTimeMillis - Long.parseLong(string)) / 1000;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.liv214", "gdu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            j = 0;
        }
        return String.valueOf(j);
    }

    public final void setItemIntroducing(int i) {
        for (ArrayList arrayList : CollectionsKt__CollectionsKt.mutableListOf(this.h, this.i, this.j)) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    Object obj = arrayList.get(i2);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    C1458430nwk c1458430nwk = (C1458430nwk) obj;
                    if (TextUtils.equals(c1458430nwk.LIZLLL, "3")) {
                        arrayList.set(i2, C1458430nwk.LIZ(c1458430nwk, ProfileManager.VERSION, null, 4087));
                        LJFF(i2, false);
                        break;
                    }
                    i2++;
                }
            }
        }
        ArrayList<C1458430nwk> arrayList2 = this.k;
        arrayList2.set(i, C1458430nwk.LIZ(arrayList2.get(i), "3", null, 4087));
        C1458420nwj c1458420nwj = this.l;
        if (c1458420nwj != null) {
            c1458420nwj.notifyDataSetChanged();
        }
    }

    public final void LJIIIIZZ(int i) {
        Object objValueOf;
        String str;
        ViewGroup.LayoutParams layoutParams;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.k = this.j;
                    }
                } else {
                    this.k = this.h;
                }
            } else {
                this.k = this.i;
            }
        } else {
            this.k = this.h;
        }
        if (this.k.size() > 5 && !this.b) {
            RecyclerView recyclerView = this.f5592m;
            if (recyclerView != null) {
                layoutParams = recyclerView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = C1621630sBy.LIZJ(218.0f);
                }
            } else {
                layoutParams = null;
            }
            RecyclerView recyclerView2 = this.f5592m;
            if (recyclerView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams);
            }
        }
        if (this.l == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.l = new C1458420nwj(context, this.b);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            RecyclerView recyclerView3 = this.f5592m;
            if (recyclerView3 != null) {
                recyclerView3.setLayoutManager(linearLayoutManager);
            }
            RecyclerView recyclerView4 = this.f5592m;
            if (recyclerView4 != null) {
                recyclerView4.setAdapter(this.l);
            }
            C1458420nwj c1458420nwj = this.l;
            if (c1458420nwj != null) {
                c1458420nwj.f = new InterfaceC289780BHh() { // from class: X.0nwi
                    /* JADX WARN: Removed duplicated region for block: B:112:0x02ba  */
                    @Override // X.InterfaceC289780BHh
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(int r22) {
                        /*
                            Method dump skipped, instructions count: 872
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1458410nwi.LIZ(int):void");
                    }
                };
            }
        }
        C1458420nwj c1458420nwj2 = this.l;
        if (c1458420nwj2 != null) {
            ArrayList<C1458430nwk> dataList = this.k;
            boolean z = this.x;
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            c1458420nwj2.c = dataList;
            c1458420nwj2.d = i;
            c1458420nwj2.e = z;
        }
        RecyclerView recyclerView5 = this.f5592m;
        if (recyclerView5 != null) {
            UtilityKotlinExtentionsKt.LJIL(recyclerView5);
        }
        C1458420nwj c1458420nwj3 = this.l;
        if (c1458420nwj3 != null) {
            c1458420nwj3.notifyDataSetChanged();
        }
        char c = 0;
        if (i != 1) {
            if (i != 3) {
                if (i == 4) {
                    Map<String, String> mapLJ = C1456350ntO.LJ();
                    mapLJ.put("btn_type", "gameplay_tab");
                    C2359291HGy.LIZLLL().sendLog("livesdk_suspension_window_btn_click", mapLJ, new Object[0]);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clickMenuTab:");
                    sb.append(mapLJ);
                    FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
                    Map<String, String> mapLJ2 = C1456350ntO.LJ();
                    mapLJ2.put("window_type", "gameplay_tab");
                    C2359291HGy.LIZLLL().sendLog("livesdk_suspension_window_show", mapLJ2, new Object[0]);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showMenuPanel:");
                    sb2.append(mapLJ2);
                    FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb2));
                }
            } else {
                Iterator<C1458430nwk> it = this.k.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C1458430nwk next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C1458430nwk c1458430nwk = next;
                    Pair[] pairArr = new Pair[2];
                    pairArr[c] = TuplesKt.to("current_page", "gamelive_recording");
                    pairArr[1] = TuplesKt.to("current_module", C934340aJR.LIZIZ("gamelive_recording_operator"));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(pairArr)));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "game_card", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", c1458430nwk.LIZ)), 40);
                    if (Intrinsics.areEqual(c1458430nwk.LJIIIZ, Boolean.FALSE)) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"), TuplesKt.to("current_module", C934340aJR.LIZIZ("gamelive_recording_operator", "game_card")))));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                        C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "promote", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", c1458430nwk.LIZ)), 40);
                    }
                    LIZJ("show_promote_tip", c1458430nwk.LIZ);
                    c = 0;
                }
            }
        } else {
            Iterator<C1458430nwk> it2 = this.k.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                C1458430nwk next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                C1458430nwk c1458430nwk2 = next2;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"), TuplesKt.to("current_module", C934340aJR.LIZIZ("gamelive_recording_operator")))));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
                C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "game_card", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", c1458430nwk2.LIZ)), 40);
                if (!c1458430nwk2.LJIIJ) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"), TuplesKt.to("current_module", C934340aJR.LIZIZ("gamelive_recording_operator", "game_card")))));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, "toString(...)");
                    C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, "introduce", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", c1458430nwk2.LIZ)), 40);
                }
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            Room room = this.a;
            if (room != null) {
                objValueOf = Long.valueOf(room.getLiveRoomMode());
            } else {
                objValueOf = "";
            }
            jSONObject.put("live_type", objValueOf);
            jSONObject.put("source", "float_ball");
            if (i != 1) {
                if (i == 4) {
                    str = "team";
                } else {
                    str = "prop";
                }
            } else {
                str = "game";
            }
            jSONObject.put("tab_name", str);
            C0B0G.LIZ(600, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.liv214", "sd", "java/lang/Exception", ProfileManager.VERSION);
        }
        RecyclerView recyclerView6 = this.f5592m;
        if (recyclerView6 != null) {
            TimonTransmit.android_view_View_post(recyclerView6, new Runnable() { // from class: X.0nnb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1452750nna interfaceC1452750nna = this.a.w;
                    if (interfaceC1452750nna != null) {
                        interfaceC1452750nna.onComplete();
                    }
                }
            });
        }
    }

    public static void LIZJ(String str, String str2) {
        ILiveGameTraceMonitor gameTraceMonitor;
        InterfaceC1162204Zt<Room> room;
        Room value;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (gameTraceMonitor = liveService.getGameTraceMonitor()) != null) {
            Long lValueOf = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getId());
            }
            gameTraceMonitor.reportTraceEvent("live_promote", "promote_in_live", str, null, String.valueOf(lValueOf), null, C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("promote_status", "0"))), null, C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("game_id", str2), TuplesKt.to("location", "gamelive_recording_operator"))));
        }
    }

    public final void LJFF(int i, boolean z) {
        Integer numValueOf;
        String str;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        LiveMode value;
        Long lValueOf;
        String str2;
        String str3;
        String str4;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl12;
        LiveMode value2;
        C1458420nwj c1458420nwj = this.l;
        if (c1458420nwj != null) {
            numValueOf = Integer.valueOf(c1458420nwj.d);
        } else {
            numValueOf = null;
        }
        String str5 = "others";
        long roomId = 0;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                AnchorPromotionGamesInfo anchorPromotionGamesInfo = this.e.get(i);
                Intrinsics.checkNotNullExpressionValue(anchorPromotionGamesInfo, "get(...)");
                AnchorPromotionGamesInfo anchorPromotionGamesInfo2 = anchorPromotionGamesInfo;
                String anchorId = getAnchorId();
                C04YG c04yg = RoomContext.R9;
                Room room = this.a;
                if (room != null) {
                    roomId = room.getRoomId();
                }
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(roomId, null);
                HashMap map = new HashMap();
                map.put("anchor_id", anchorId);
                Room room2 = this.a;
                if (room2 != null) {
                    lValueOf = Long.valueOf(room2.getRoomId());
                } else {
                    lValueOf = null;
                }
                map.put("room_id", String.valueOf(lValueOf));
                if (roomContextLIZ != null && (interfaceC1702306eoYl12 = roomContextLIZ.Yl1()) != null && (value2 = interfaceC1702306eoYl12.getValue()) != null) {
                    int i2 = C04QJ.LIZ[value2.ordinal()];
                    if (i2 == 1) {
                        str5 = "voice_live";
                    } else if (i2 == 2) {
                        str5 = "video_live";
                    } else if (i2 == 3) {
                        str5 = "game";
                    }
                }
                map.put("live_type", str5);
                C2549609sB c2549609sB = anchorPromotionGamesInfo2.a;
                if (c2549609sB != null) {
                    str2 = c2549609sB.b;
                } else {
                    str2 = null;
                }
                map.put("game_name", String.valueOf(str2));
                C2549609sB c2549609sB2 = anchorPromotionGamesInfo2.a;
                if (c2549609sB2 != null) {
                    str3 = c2549609sB2.a;
                } else {
                    str3 = null;
                }
                map.put("game_id", String.valueOf(str3));
                map.put("prorate_min", String.valueOf(anchorPromotionGamesInfo2.d));
                map.put("prorate_max", String.valueOf(anchorPromotionGamesInfo2.c));
                map.put("enter_from", "hover");
                if (!z) {
                    map.put("duration", LIZLLL(anchorId));
                    str4 = "livesdk_game_promote_anchor_ad_duration";
                } else {
                    str4 = "livesdk_game_promote_anchor_ad_set";
                }
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck(str4, true, false, map, Room.class, C274780Aj3.class);
                return;
            }
            if (numValueOf == null || numValueOf.intValue() != 2) {
                return;
            }
            C1458430nwk c1458430nwk = this.i.get(i);
            Intrinsics.checkNotNullExpressionValue(c1458430nwk, "get(...)");
            C1458430nwk c1458430nwk2 = c1458430nwk;
            String anchorId2 = getAnchorId();
            C04YG c04yg2 = RoomContext.R9;
            Room room3 = this.a;
            if (room3 != null) {
                roomId = room3.getRoomId();
            }
            c04yg2.getClass();
            Long lValueOf2 = null;
            RoomContext roomContextLIZ2 = C04YG.LIZ(roomId, null);
            HashMap map2 = new HashMap();
            map2.put("anchor_id", anchorId2);
            Room room4 = this.a;
            if (room4 != null) {
                lValueOf2 = Long.valueOf(room4.getRoomId());
            }
            map2.put("room_id", String.valueOf(lValueOf2));
            if (roomContextLIZ2 != null && (interfaceC1702306eoYl1 = roomContextLIZ2.Yl1()) != null && (value = interfaceC1702306eoYl1.getValue()) != null) {
                int i3 = C04QJ.LIZ[value.ordinal()];
                if (i3 == 1) {
                    str5 = "voice_live";
                } else if (i3 == 2) {
                    str5 = "video_live";
                } else if (i3 == 3) {
                    str5 = "game";
                }
            }
            map2.put("live_type", str5);
            map2.put("game_name", c1458430nwk2.LJ);
            map2.put("game_id", c1458430nwk2.LIZ);
            map2.put("prop_name", c1458430nwk2.LJI);
            map2.put("prop_id", c1458430nwk2.LJII);
            map2.put("enter_from", "hover");
            if (!z) {
                map2.put("promote_duration", LIZLLL(anchorId2));
                str = "livesdk_gcom_anchor_prop_not_promote_click";
            } else {
                str = "livesdk_gcom_anchor_prop_promote_click";
            }
            C2359291HGy.LIZLLL().sendLogWithPrefixCheck(str, true, false, map2, Room.class, C274780Aj3.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(int r6, java.lang.String r7, boolean r8) throws org.json.JSONException {
        /*
            r5 = this;
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r5.a
            if (r0 == 0) goto L6e
            long r1 = r0.getRoomId()
        La:
            r3.getClass()
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r1, r0)
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            if (r8 == 0) goto L6b
            java.lang.String r2 = "1"
        L1b:
            if (r0 == 0) goto L29
            X.06eo r0 = r0.Yl1()
            if (r0 == 0) goto L29
            java.lang.Object r1 = r0.getValue()
            if (r1 != 0) goto L2b
        L29:
            java.lang.String r1 = "others"
        L2b:
            java.lang.String r0 = "live_type"
            r4.put(r0, r1)
            java.lang.String r0 = "game_id"
            r4.put(r0, r7)
            java.lang.String r0 = "state"
            r4.put(r0, r2)
            java.lang.String r1 = "err_code"
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r4.put(r1, r0)
            java.lang.String r1 = "source"
            java.lang.String r0 = "float_ball"
            r4.put(r1, r0)
            X.0nwj r3 = r5.l
            r2 = 1
            if (r3 == 0) goto L68
            int r1 = r3.d
            r0 = 4
            if (r1 != r0) goto L61
            java.lang.String r1 = "team"
        L56:
            java.lang.String r0 = "tab_name"
            r4.put(r0, r1)
            r0 = 604(0x25c, float:8.46E-43)
            X.C0B0G.LIZ(r0, r4)
            return
        L61:
            int r0 = r3.d
            if (r0 != r2) goto L68
            java.lang.String r1 = "game"
            goto L56
        L68:
            java.lang.String r1 = "prop"
            goto L56
        L6b:
            java.lang.String r2 = "0"
            goto L1b
        L6e:
            r1 = 0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView.LJI(int, java.lang.String, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveGamePromoteView(final Context context, Room room, boolean z) {
        float fLIZIZ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAo1;
        Observable<String> observableOnValueChanged;
        Observable<String> observableObserveOn;
        Disposable disposableSubscribe;
        float fLIZIZ2;
        float fLIZIZ3;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = room;
        this.b = z;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        this.e = new ArrayList<>();
        this.f = new ArrayList<>();
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
        setOrientation(1);
        if (z) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4280, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d427f, this);
        }
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0rm_res_0x7f0aae2a);
        this.n = tabLayout;
        this.f5592m = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wnu);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xu_);
        LoadingStatusView loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.px6);
        this.f5593t = loadingStatusView;
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2bn_res_0x7f0ab84c);
        if (z) {
            setBackground(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
        } else {
            setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086323));
        }
        DouyinLoadingLayout douyinLoadingLayout = new DouyinLoadingLayout(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(douyinLoadingLayout, R.id.ek7);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = C1621630sBy.LIZJ(24.0f);
            layoutParams.height = C1621630sBy.LIZJ(24.0f);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        if (loadingStatusView != null) {
            C07IB c07ibLIZ = C07IB.LIZ(context);
            c07ibLIZ.LIZIZ = douyinLoadingLayout;
            loadingStatusView.setBuilder(c07ibLIZ);
        }
        RecyclerView recyclerView = this.f5592m;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS20S0100000_30(this, 0));
        }
        if (tabLayout != null) {
            TabLayout.Tab tabNewTab = tabLayout.newTab();
            TextView textView = new TextView(context);
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1198f6));
            if (z) {
                textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861eb));
                textView.setTextAppearance(context, R.style.__res_0x7f120c08);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
                layoutParams2.topMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams2.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams2.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams2.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                textView.setGravity(17);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                textView.setTextAppearance(context, R.style.__res_0x7f120c0b);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.topMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams3.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams3.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams3.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
            }
            tabNewTab.setCustomView(textView);
            tabLayout.addTab(tabNewTab, 0, true);
            this.o = tabNewTab;
            TabLayout.TabView tabView = tabNewTab.view;
            if ((tabView instanceof LinearLayout) && tabView != null) {
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(C1621630sBy.LIZJ(44.0f), C1621630sBy.LIZJ(24.0f));
                if (z) {
                    fLIZIZ2 = C1621630sBy.LIZIZ(0.0f);
                } else {
                    fLIZIZ2 = C1621630sBy.LIZIZ(16.0f);
                }
                layoutParams4.topMargin = (int) fLIZIZ2;
                if (z) {
                    fLIZIZ3 = C1621630sBy.LIZIZ(0.0f);
                } else {
                    fLIZIZ3 = C1621630sBy.LIZIZ(4.0f);
                }
                layoutParams4.leftMargin = (int) fLIZIZ3;
                layoutParams4.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams4.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabView, layoutParams4);
            }
            if (z) {
                TabLayout.Tab tabNewTab2 = tabLayout.newTab();
                TextView textView2 = new TextView(context);
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1198f8));
                textView2.setTextAppearance(context, R.style.__res_0x7f120c09);
                textView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861ec));
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -1);
                layoutParams5.topMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams5.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams5.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams5.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams5);
                textView2.setGravity(17);
                textView2.setTypeface(Typeface.DEFAULT_BOLD);
                tabNewTab2.setCustomView(textView2);
                tabLayout.addTab(tabNewTab2, 1, false);
                this.q = tabNewTab2;
                TabLayout.TabView tabView2 = tabNewTab2.view;
                if ((tabView2 instanceof LinearLayout) && tabView2 != null) {
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(C1621630sBy.LIZJ(56.0f), C1621630sBy.LIZJ(24.0f));
                    layoutParams6.topMargin = (int) C1621630sBy.LIZIZ(0.0f);
                    layoutParams6.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
                    layoutParams6.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                    layoutParams6.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabView2, layoutParams6);
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtAo1 = roomContextLIZLLL.Ao1()) != null && (observableOnValueChanged = interfaceC1162204ZtAo1.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null) {
                    final ALambdaS889S0100000_5 aLambdaS889S0100000_5 = new ALambdaS889S0100000_5(this, 4);
                    Observable<String> observableFilter = observableObserveOn.filter(new Predicate(aLambdaS889S0100000_5) { // from class: X.0nwn
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS889S0100000_5, "function");
                            this.a = aLambdaS889S0100000_5;
                        }

                        @Override // io.reactivex.functions.Predicate
                        public final /* synthetic */ boolean test(Object obj) {
                            return ((Boolean) this.a.invoke(obj)).booleanValue();
                        }
                    });
                    if (observableFilter != null && (disposableSubscribe = observableFilter.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 100), 59))) != null) {
                        compositeDisposable.add(disposableSubscribe);
                    }
                }
            }
            TabLayout.Tab tabNewTab3 = tabLayout.newTab();
            TextView textView3 = new TextView(context);
            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1198f7));
            if (z) {
                textView3.setTextAppearance(context, R.style.__res_0x7f120c09);
                textView3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861ec));
                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -1);
                layoutParams7.topMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams7.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams7.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams7.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams7);
                textView3.setGravity(17);
                textView3.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                textView3.setTextAppearance(context, R.style.__res_0x7f120c0c);
                LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams8.topMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams8.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams8.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams8.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams8);
            }
            tabNewTab3.setCustomView(textView3);
            if (z) {
                tabLayout.addTab(tabNewTab3, 2, false);
            } else {
                tabLayout.addTab(tabNewTab3, 1, false);
            }
            this.p = tabNewTab3;
            TabLayout.TabView tabView3 = tabNewTab3.view;
            if ((tabView3 instanceof LinearLayout) && tabView3 != null) {
                LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(C1621630sBy.LIZJ(44.0f), C1621630sBy.LIZJ(24.0f));
                if (z) {
                    fLIZIZ = C1621630sBy.LIZIZ(0.0f);
                } else {
                    fLIZIZ = C1621630sBy.LIZIZ(16.0f);
                }
                layoutParams9.topMargin = (int) fLIZIZ;
                layoutParams9.leftMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams9.bottomMargin = (int) C1621630sBy.LIZIZ(0.0f);
                layoutParams9.rightMargin = (int) C1621630sBy.LIZIZ(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabView3, layoutParams9);
            }
            tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0nwl
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(TabLayout.Tab tab) {
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabSelected(TabLayout.Tab tab) {
                    TextView textView4;
                    View customView;
                    TextView textView5;
                    View customView2 = null;
                    if (this.a.b) {
                        if (tab != null) {
                            customView = tab.getCustomView();
                        } else {
                            customView = null;
                        }
                        if ((customView instanceof TextView) && (textView5 = (TextView) customView) != null) {
                            textView5.setTextAppearance(context, R.style.__res_0x7f120c08);
                        }
                        if (tab != null) {
                            customView2 = tab.getCustomView();
                        }
                        if ((customView2 instanceof TextView) && customView2 != null) {
                            customView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861eb));
                        }
                    } else {
                        if (tab != null) {
                            customView2 = tab.getCustomView();
                        }
                        if ((customView2 instanceof TextView) && (textView4 = (TextView) customView2) != null) {
                            textView4.setTextAppearance(context, R.style.__res_0x7f120c0b);
                        }
                    }
                    if (Intrinsics.areEqual(tab, this.a.o)) {
                        this.a.LJIIIIZZ(1);
                    } else if (Intrinsics.areEqual(tab, this.a.p)) {
                        this.a.LJIIIIZZ(2);
                    } else {
                        if (!Intrinsics.areEqual(tab, this.a.q)) {
                            return;
                        }
                        this.a.LJIIIIZZ(4);
                    }
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(TabLayout.Tab tab) {
                    TextView textView4;
                    View customView;
                    TextView textView5;
                    View customView2 = null;
                    if (this.a.b) {
                        if (tab != null) {
                            customView = tab.getCustomView();
                        } else {
                            customView = null;
                        }
                        if ((customView instanceof TextView) && (textView5 = (TextView) customView) != null) {
                            textView5.setTextAppearance(context, R.style.__res_0x7f120c09);
                        }
                        if (tab != null) {
                            customView2 = tab.getCustomView();
                        }
                        if ((customView2 instanceof TextView) && customView2 != null) {
                            customView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861ec));
                            return;
                        }
                        return;
                    }
                    if (tab != null) {
                        customView2 = tab.getCustomView();
                    }
                    if (!(customView2 instanceof TextView) || (textView4 = (TextView) customView2) == null) {
                        return;
                    }
                    textView4.setTextAppearance(context, R.style.__res_0x7f120c0c);
                }
            });
        }
    }

    public final void LIZIZ(long j, String gameId, String iconUrl, String name) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        TabLayout tabLayout = this.n;
        if (tabLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(tabLayout);
        }
        if (this.b) {
            RecyclerView recyclerView = this.f5592m;
            if (recyclerView != null) {
                recyclerView.setPadding(0, C1621630sBy.LIZJ(12.0f), 0, 0);
            }
            TextView textView = this.r;
            if (textView != null) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            }
            TextView textView2 = this.r;
            if (textView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView2);
            }
        } else {
            TextView textView3 = this.r;
            if (textView3 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView3);
            }
        }
        LIZ();
        this.h.add(new C1458430nwk(gameId, iconUrl, name, "", name, null, null, null, j, Boolean.FALSE, false, false, 3296));
        LJIIIIZZ(3);
    }

    public final void LJIIJ(String str, int i, GameStageType gameStageType, boolean z) {
        Long lValueOf;
        Observable<C941030aUE<AnchorPromotionGamesData>> observableObserveOn;
        Long lValueOf2;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Long lValueOf3;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtQo1;
        RoomContext roomContextLIZLLL2;
        InterfaceC1162204Zt<Room> room2;
        RoomContext roomContextLIZLLL3;
        InterfaceC1162204Zt<Room> room3;
        if (this.u) {
            return;
        }
        LJIIIZ(i);
        this.u = true;
        AnchorGamePromoteApi anchorGamePromoteApi = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
        Room value2 = this.a;
        Disposable disposableSubscribe = null;
        if (value2 != null || ((roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room3 = roomContextLIZLLL3.getRoom()) != null && (value2 = room3.getValue()) != null)) {
            lValueOf = Long.valueOf(value2.getRoomId());
        } else {
            lValueOf = null;
        }
        Observable<C941030aUE<AnchorPromotionGamesData>> observableStartPromoteIntroduce = anchorGamePromoteApi.startPromoteIntroduce(String.valueOf(lValueOf), str);
        if (z) {
            AnchorGamePromoteApi anchorGamePromoteApi2 = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
            Room value3 = this.a;
            if (value3 != null || ((roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room2 = roomContextLIZLLL2.getRoom()) != null && (value3 = room2.getValue()) != null)) {
                lValueOf3 = Long.valueOf(value3.getRoomId());
            } else {
                lValueOf3 = null;
            }
            String strValueOf = String.valueOf(lValueOf3);
            RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL4 == null || (interfaceC1162204ZtQo1 = roomContextLIZLLL4.qo1()) == null || (value = interfaceC1162204ZtQo1.getValue()) == null) {
                value = "";
            }
            observableStartPromoteIntroduce = anchorGamePromoteApi2.startTeamApplyIntroduce(strValueOf, str, 7, value);
        }
        if (gameStageType == GameStageType.RESERVATION) {
            AnchorGamePromoteApi anchorGamePromoteApi3 = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
            Room value4 = this.a;
            if (value4 != null || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value4 = room.getValue()) != null)) {
                lValueOf2 = Long.valueOf(value4.getRoomId());
            } else {
                lValueOf2 = null;
            }
            observableStartPromoteIntroduce = anchorGamePromoteApi3.startReservePromoteIntroduce(String.valueOf(lValueOf2), str);
        }
        if (observableStartPromoteIntroduce != null && (observableObserveOn = observableStartPromoteIntroduce.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS23S1101000_30(this, i, str, 0), 59), new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(this, i, 3), 59));
        }
        this.c = disposableSubscribe;
    }

    public final void LJIIJJI(String str, int i, GameStageType gameStageType, boolean z) {
        Long lValueOf;
        Observable<C941030aUE<AnchorPromotionGamesData>> observableObserveOn;
        Long lValueOf2;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Long lValueOf3;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtQo1;
        RoomContext roomContextLIZLLL2;
        InterfaceC1162204Zt<Room> room2;
        RoomContext roomContextLIZLLL3;
        InterfaceC1162204Zt<Room> room3;
        if (this.u) {
            return;
        }
        this.u = true;
        LJIIIZ(i);
        AnchorGamePromoteApi anchorGamePromoteApi = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
        Room value2 = this.a;
        Disposable disposableSubscribe = null;
        if (value2 != null || ((roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room3 = roomContextLIZLLL3.getRoom()) != null && (value2 = room3.getValue()) != null)) {
            lValueOf = Long.valueOf(value2.getRoomId());
        } else {
            lValueOf = null;
        }
        Observable<C941030aUE<AnchorPromotionGamesData>> observableStopPromoteIntroduce = anchorGamePromoteApi.stopPromoteIntroduce(String.valueOf(lValueOf), str);
        if (z) {
            AnchorGamePromoteApi anchorGamePromoteApi2 = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
            Room value3 = this.a;
            if (value3 != null || ((roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room2 = roomContextLIZLLL2.getRoom()) != null && (value3 = room2.getValue()) != null)) {
                lValueOf3 = Long.valueOf(value3.getRoomId());
            } else {
                lValueOf3 = null;
            }
            String strValueOf = String.valueOf(lValueOf3);
            RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL4 != null && (interfaceC1162204ZtQo1 = roomContextLIZLLL4.qo1()) != null) {
                value = interfaceC1162204ZtQo1.getValue();
            } else {
                value = null;
            }
            observableStopPromoteIntroduce = anchorGamePromoteApi2.stopTeamPlayIntroduce(strValueOf, str, 7, value);
        }
        if (gameStageType == GameStageType.RESERVATION) {
            AnchorGamePromoteApi anchorGamePromoteApi3 = (AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class);
            Room value4 = this.a;
            if (value4 != null || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value4 = room.getValue()) != null)) {
                lValueOf2 = Long.valueOf(value4.getRoomId());
            } else {
                lValueOf2 = null;
            }
            observableStopPromoteIntroduce = anchorGamePromoteApi3.stopReservePromoteIntroduce(String.valueOf(lValueOf2), str);
        }
        if (observableStopPromoteIntroduce != null && (observableObserveOn = observableStopPromoteIntroduce.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS23S1101000_30(this, i, str, 2), 59), new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(this, i, 5), 59));
        }
        this.c = disposableSubscribe;
    }
}
