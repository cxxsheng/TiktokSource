package com.bytedance.android.livesdk.chatroom.replay.paid.privilegeClarity;

import X.AbstractC1711206gF;
import X.AnonymousClass0711;
import X.AnonymousClass0759;
import X.C071I;
import X.C075J;
import X.C075K;
import X.C075L;
import X.C1696306dq;
import X.C1704906fE;
import X.C1706406fT;
import X.C1706906fY;
import X.C1708206fl;
import X.C1721806hx;
import X.C1724606iP;
import X.C1810506wG;
import X.C18354070r;
import X.C18404072p;
import X.C18479075m;
import X.C2452309cU;
import X.C2513809mP;
import X.C2556109tE;
import X.C289860BHp;
import X.InterfaceC1144304Sw;
import X.InterfaceC1679906bC;
import X.InterfaceC1739106kk;
import X.InterfaceC18375071m;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.commonui.VS_PRIVILEGE;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayPaidApi;
import com.bytedance.android.livesdk.chatroom.vs_base.base.paid.PrivilegeClarityEventHub;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS109S0101000_3;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS17S0310000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPrivilegeClarityManager implements InterfaceC1739106kk, InterfaceC18375071m {
    public final C071I a;
    public final Context b;
    public InterfaceC1144304Sw<AnonymousClass0711> c;
    public final Lazy d;
    public final Lazy e;
    public Disposable f;
    public Disposable g;
    public Episode h;
    public Disposable i;
    public final Lazy j;
    public final AObjectS143S0100000_3 k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6308m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public String r;
    public final CountDownTimer s;

    /* renamed from: t, reason: collision with root package name */
    public final C075K f6309t;
    public final PrivilegeClarityEventHub u;

    @Override // X.InterfaceC18375071m
    public final void Vy() {
    }

    @Override // X.InterfaceC1739106kk
    public final PrivilegeClarityEventHub getEventHub() {
        return this.u;
    }

    @Override // X.InterfaceC1739106kk
    public final String Ma() {
        return this.f6309t.LIZLLL();
    }

    public final C075J LJFF() {
        return (C075J) this.f6308m.getValue();
    }

    public final boolean LJIIIIZZ() {
        C2513809mP c2513809mP;
        C2556109tE c2556109tELJI = LJI();
        if (c2556109tELJI == null || (c2513809mP = c2556109tELJI.d) == null || c2513809mP.b == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1739106kk
    public final Map<String, String> LIZLLL() {
        C2556109tE c2556109tELJI = LJI();
        if (c2556109tELJI != null) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("vs_privilege_id", c2556109tELJI.LIZ()), TuplesKt.to("ticket_entrance", "clarity_panel"));
        }
        return null;
    }

    public final C2556109tE LJI() {
        IMainEpisode iMainEpisode;
        Map<Integer, C2556109tE> privilegeInfo;
        Episode episode = this.h;
        if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo = iMainEpisode.getPrivilegeInfo()) != null) {
            return privilegeInfo.get(4);
        }
        return null;
    }

    public final void LJIIJ() {
        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.a.LIZLLL);
        Map<String, String> mapLJII = LJII();
        mapLJII.put("buyticket_module_form", "live_machine_try_buyticket_bar");
        mapLJII.put("ticket_entrance", this.r);
        c1721806hxLIZ.LJ("livesdk_clarity_buyticket_module_show", mapLJII, new Object[0]);
    }

    public final void LJIIJJI() {
        this.s.LIZ();
        this.u.LIZ.setValue(PrivilegeClarityEventHub.State.NONE);
        this.n = false;
        this.a.LIZLLL.removeObserver((Observer) this.l.getValue());
    }

    @Override // X.InterfaceC1739106kk
    public final void LIZIZ() {
        Disposable disposable;
        Disposable disposable2;
        this.u.LIZIZ.setValue("");
        this.u.LIZJ.setValue("");
        this.u.LIZ.setValue(PrivilegeClarityEventHub.State.NONE);
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(this.a.LIZLLL);
        if (interfaceC1679906bCLIZ != null) {
            interfaceC1679906bCLIZ.unregisterReplaySwitchListener(this);
        }
        Disposable disposable3 = this.f;
        if ((disposable3 == null || !disposable3.isDisposed()) && (disposable = this.f) != null) {
            disposable.dispose();
        }
        Disposable disposable4 = this.g;
        if ((disposable4 == null || !disposable4.isDisposed()) && (disposable2 = this.g) != null) {
            disposable2.dispose();
        }
        this.c = null;
    }

    public final Map<String, String> LJII() {
        Episode episode = this.h;
        if (episode == null) {
            return new LinkedHashMap();
        }
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("from_content_type", "live_replay");
        String string = Long.valueOf(episode.getId()).toString();
        if (string == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("from_content_id", string);
        pairArr[2] = TuplesKt.to("from_author_id", C1708206fl.LIZ(episode));
        pairArr[3] = TuplesKt.to("paid_live_type", "4");
        String str = ProfileManager.VERSION;
        pairArr[4] = TuplesKt.to("is_creator_anchor", ProfileManager.VERSION);
        pairArr[5] = TuplesKt.to("action_type", "click");
        if (!VS_PRIVILEGE.INSTANCE.getValue().LIZ()) {
            str = "0";
        }
        pairArr[6] = TuplesKt.to("resolution_free_trial", str);
        pairArr[7] = TuplesKt.to("resolution_info", Ma());
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void LJIIL() {
        long j;
        AFLambdaS355S0000000_3 successAction = AFLambdaS355S0000000_3.get$arr$(201);
        AFLambdaS299S0000000_3 errorCallback = AFLambdaS299S0000000_3.get$arr$(135);
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        C2556109tE c2556109tELJI = LJI();
        if (c2556109tELJI != null) {
            j = c2556109tELJI.a;
        } else {
            j = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping , id = ");
        sb.append(j);
        sb.append(" type : ");
        sb.append(6);
        C075L.LIZ(StringBuilderCache.release(sb));
        this.i = AnonymousClass0759.LIZ((ReplayPaidApi) this.j.getValue(), String.valueOf(j), 6, System.currentTimeMillis() / 1000, 4, j, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS17S0310000_3((Function1) successAction, (Function1<? super PaidLivePingV2Response, Unit>) true, (boolean) this, (ReplayPrivilegeClarityManager) errorCallback, (Function0<Unit>) 1), 178), new AConsumerS91S0100000_3((Function1) new ALambdaS109S0101000_3(6, (int) errorCallback, (Function0<Unit>) 1), 178));
    }

    public final void LJIILIIL() {
        Episode episode;
        IMainEpisode iMainEpisode;
        ReplayPaidInfo replayPaidInfo;
        String string;
        int iIntValue;
        IMainEpisode iMainEpisode2;
        if (this.p && this.o && !this.q) {
            this.q = true;
            Episode episode2 = this.h;
            if ((episode2 != null && (iMainEpisode2 = (IMainEpisode) episode2.castToOrNull(IMainEpisode.class)) != null && !iMainEpisode2.isPaidReplay()) || ((episode = this.h) != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) != null && replayPaidInfo.isDelivery())) {
                if (LJIIIIZZ()) {
                    C075L.LIZ("already has clarity view right");
                    return;
                }
                Episode episode3 = this.h;
                if (episode3 != null) {
                    String strValueOf = String.valueOf(episode3.getId());
                    C2556109tE c2556109tELJI = LJI();
                    if (c2556109tELJI != null && (string = Long.valueOf(c2556109tELJI.a).toString()) != null) {
                        Map map = (Map) ((C289860BHp) this.e.getValue()).LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strValueOf);
                        sb.append(string);
                        if (map.get(StringBuilderCache.release(sb)) == null) {
                            if (!this.f6309t.LIZJ()) {
                                return;
                            }
                            CountDownTimer countDownTimer = this.s;
                            Integer numLIZIZ = LJFF().LIZIZ();
                            if (numLIZIZ != null) {
                                iIntValue = numLIZIZ.intValue();
                            } else {
                                iIntValue = 10;
                            }
                            countDownTimer.LIZJ(iIntValue, this.a, new ALambdaS834S0100000_3(this, 144));
                            return;
                        }
                    }
                }
                C075L.LIZ("frequency check failed already showed before");
                return;
            }
            C075L.LIZ("cur video not available");
        }
    }

    public final void LJIIIZ(String str) {
        C075L.LIZ(str);
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        this.s.LIZ();
        LJIIJJI();
        Episode episode = c1706906fY.LIZ;
        if (episode != null) {
            LJ(episode);
        }
    }

    public final void LJ(Episode episode) {
        C075J c075jLJFF;
        C075L.LIZ("bind episode");
        this.h = episode;
        if (LJI() != null && (c075jLJFF = LJFF()) != null && c075jLJFF.LIZJ() != null) {
            C075J c075jLJFF2 = LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init extra info definition = ");
            sb.append(c075jLJFF2.LIZ());
            C075L.LIZ(StringBuilderCache.release(sb));
            if (c075jLJFF2.LIZJ() != null) {
                C075K c075k = this.f6309t;
                String strLIZ = LJFF().LIZ();
                if (strLIZ == null) {
                    strLIZ = "4k";
                }
                c075k.LIZIZ(strLIZ, episode);
            }
            this.o = true;
            LJIILIIL();
            this.f = C1706406fT.LIZ().registerJsEventSubscriber("ticket_has_paid").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 329), 178), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 330), 178));
            this.g = C1706406fT.LIZ().registerJsEventSubscriber("ticket_buy_success").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 331), 178), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 178));
        }
    }

    @Override // X.InterfaceC1739106kk
    public final void LIZ(String entrance, Function0<Unit> onViewRight) {
        C2513809mP c2513809mP;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(onViewRight, "onViewRight");
        if (LJIIIIZZ()) {
            C2556109tE c2556109tELJI = LJI();
            if (c2556109tELJI != null && (c2513809mP = c2556109tELJI.d) != null && c2513809mP.c == 0) {
                LJIIL();
                return;
            } else {
                onViewRight.invoke();
                return;
            }
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (!((C18404072p) ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class)).LJIILLIIL()) {
            Context context = this.b;
            if (context == null) {
                return;
            }
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
            Boolean bool = Boolean.FALSE;
            DataCenter dataCenter = this.a.LIZLLL;
            ALambdaS129S1100000_3 aLambdaS129S1100000_3 = new ALambdaS129S1100000_3(this, entrance, 8);
            abstractC1711206gFLIZ.getClass();
            ReplayOrientationControlUIState.LJIILLIIL(context, bool, dataCenter, aLambdaS129S1100000_3);
            return;
        }
        LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("ticket_entrance", entrance), TuplesKt.to("buyticket_module_form", entrance)), false);
    }

    @Override // X.InterfaceC1739106kk
    public final void LIZJ(Map<String, String> map, boolean z) {
        C2452309cU c2452309cU;
        String str;
        String queryParameter;
        boolean z2;
        Map<? extends String, ? extends String> linkedHashMap;
        Map<? extends String, ? extends String> linkedHashMap2;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        Uri.Builder builderBuildUpon2;
        Uri.Builder builderAppendQueryParameter2;
        Map<String, String> map2;
        Map<String, String> map3;
        if (!C1696306dq.LIZ().isLogin()) {
            C075L.LIZ("user not login, open login page");
            C1696306dq.LIZ().LIZLLL(this.b, null, null, null, null, null, 0).subscribe(new LiveEmptyObserver());
            return;
        }
        C2556109tE c2556109tELJI = LJI();
        if (c2556109tELJI != null && (c2452309cU = c2556109tELJI.e) != null && (str = c2452309cU.a) != null) {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("url");
            } else {
                queryParameter = null;
            }
            if (queryParameter != null && queryParameter.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
                queryParameter = str;
            }
            boolean z3 = true ^ z2;
            Uri uriBuild = Uri.parse(queryParameter);
            Map<String, String> mapLJII = LJII();
            C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.a.LIZLLL);
            Intrinsics.checkNotNullExpressionValue(c1721806hxLIZ, "get(...)");
            ILiveLogFilter iLiveLogFilterLIZJ = c1721806hxLIZ.LIZJ(ReplayEpisodeLog.class);
            if (iLiveLogFilterLIZJ == null || (map3 = iLiveLogFilterLIZJ.getMap()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map3)) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            mapLJII.putAll(linkedHashMap);
            ILiveLogFilter iLiveLogFilterLIZJ2 = c1721806hxLIZ.LIZJ(C18354070r.class);
            if (iLiveLogFilterLIZJ2 == null || (map2 = iLiveLogFilterLIZJ2.getMap()) == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(map2)) == null) {
                linkedHashMap2 = new LinkedHashMap<>();
            }
            mapLJII.putAll(linkedHashMap2);
            if (map != null) {
                mapLJII.putAll(map);
            }
            if (z) {
                mapLJII.put("ticket_entrance", this.r);
                mapLJII.put("buyticket_module_form", this.r);
            }
            for (String str2 : mapLJII.keySet()) {
                if (uriBuild != null && (builderBuildUpon2 = uriBuild.buildUpon()) != null && (builderAppendQueryParameter2 = builderBuildUpon2.appendQueryParameter(str2, mapLJII.get(str2))) != null) {
                    uriBuild = builderAppendQueryParameter2.build();
                } else {
                    uriBuild = null;
                }
            }
            Uri uri2 = Uri.parse(str);
            if (z3) {
                uriBuild = new Uri.Builder().scheme(uri2.getScheme()).authority(uri2.getAuthority()).path(uri2.getPath()).appendQueryParameter("url", uriBuild.toString()).build();
            }
            for (String str3 : uri2.getQueryParameterNames()) {
                if (!str3.equals("url")) {
                    if (uriBuild != null && (builderBuildUpon = uriBuild.buildUpon()) != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(str3, uri2.getQueryParameter(str3))) != null) {
                        uriBuild = builderAppendQueryParameter.build();
                    } else {
                        uriBuild = null;
                    }
                }
            }
            C18479075m c18479075mLIZ = C1724606iP.LIZ();
            Context context = this.b;
            String string = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            c18479075mLIZ.LLIIII(context, string);
        }
    }

    public ReplayPrivilegeClarityManager(C071I session, Context context, C1810506wG c1810506wG) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        this.b = context;
        this.c = c1810506wG;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(132));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(133));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(134));
        AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 59);
        AObjectS143S0100000_3 aObjectS143S0100000_32 = new AObjectS143S0100000_3(this, 60);
        this.k = new AObjectS143S0100000_3(this, 61);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 143));
        this.f6308m = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 140));
        this.r = "";
        this.s = new CountDownTimer();
        this.f6309t = new C075K(context, session.LIZLLL);
        Episode value = session.LJIIIZ.LJIIZILJ.getValue();
        if (value != null) {
            LJ(value);
        } else {
            session.LJIIIZ.LJIIZILJ.observeForever(aObjectS143S0100000_3);
        }
        if (Intrinsics.areEqual(session.LJIIIZ.LIZIZ.getValue(), Boolean.TRUE)) {
            this.p = true;
            LJIILIIL();
        } else {
            session.LJIIIZ.LIZIZ.observeForever(aObjectS143S0100000_32);
        }
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(session.LIZLLL);
        if (interfaceC1679906bCLIZ != null) {
            interfaceC1679906bCLIZ.registerReplaySwitchListener(this, false);
        }
        this.u = new PrivilegeClarityEventHub();
    }
}
