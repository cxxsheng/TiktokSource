package com.bytedance.android.livesdk.chatroom.replay.paid;

import X.AbstractC1711206gF;
import X.AnonymousClass0758;
import X.AnonymousClass0759;
import X.C06JH;
import X.C071I;
import X.C073I;
import X.C075A;
import X.C1704406f9;
import X.C1704906fE;
import X.C1706406fT;
import X.C1706906fY;
import X.C1708206fl;
import X.C1721806hx;
import X.C1724606iP;
import X.C1741306l6;
import X.C1819006xd;
import X.C1819406xh;
import X.C18354070r;
import X.C18404072p;
import X.C18479075m;
import X.C1HSX;
import X.C2452309cU;
import X.C2513809mP;
import X.C2556109tE;
import X.C941030aUE;
import X.InterfaceC1162704Zy;
import X.InterfaceC1679906bC;
import X.InterfaceC1702406ep;
import X.InterfaceC1732506jg;
import X.InterfaceC1739106kk;
import X.InterfaceC18375071m;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayManager;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayPaidApi;
import com.bytedance.android.livesdk.chatroom.vs_base.base.paid.PrivilegeClarityEventHub;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.replay.paid.ReplayUpdatePaidData;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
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
import kotlin.jvm.internal.ALambdaS31S0301000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS58S0201000_3;
import kotlin.jvm.internal.ALambdaS84S0400000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidReplayManager implements InterfaceC1732506jg, InterfaceC18375071m {
    public final C071I a;
    public Context b;
    public Activity c;
    public final C1819406xh d;
    public Episode e;
    public long f;
    public final VideoContext g;
    public Disposable h;
    public final long i;
    public Disposable j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6304m;
    public Disposable n;
    public final CompositeDisposable o;
    public String p;
    public final AObjectS143S0100000_3 q;
    public int r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C073I f6305t;

    @Override // X.InterfaceC18375071m
    public final void Vy() {
    }

    @Override // X.InterfaceC1732506jg
    public final C1819406xh LIZLLL() {
        return this.d;
    }

    public final C2556109tE LJII() {
        IMainEpisode iMainEpisode;
        Map<Integer, C2556109tE> privilegeInfo;
        Episode episode = this.e;
        if (episode == null || (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) == null || (privilegeInfo = iMainEpisode.getPrivilegeInfo()) == null) {
            return null;
        }
        return privilegeInfo.get(Integer.valueOf(this.r));
    }

    public final void LJIIJJI() {
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(this.a.LIZLLL);
        if (interfaceC1679906bCLIZ != null) {
            Disposable disposableSubscribe = interfaceC1679906bCLIZ.getPlayList().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3((List) new ArrayList(), (List<Long>) this, (PaidReplayManager) 45), 177), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(198), 177));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.o);
            }
        }
    }

    public final void LJIILJJIL() {
        Episode episode;
        ILiveLogFilter iLiveLogFilterLIZJ;
        C1819006xd c1819006xdLIZ = C06JH.LIZ();
        if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null && (iLiveLogFilterLIZJ = C1721806hx.LIZ(this.a.LIZLLL).LIZJ(ReplayEpisodeLog.class)) != null) {
            ReplayEpisodeLog replayEpisodeLogLIZ = AnonymousClass0758.LIZ(episode);
            String strLJIIIIZZ = LJIIIIZZ();
            Intrinsics.checkNotNullParameter(strLJIIIIZZ, "<set-?>");
            replayEpisodeLogLIZ.LJJIFFI = strLJIIIIZZ;
            iLiveLogFilterLIZJ.setData(replayEpisodeLogLIZ);
        }
    }

    @Override // X.InterfaceC1732506jg
    public final void LIZIZ() {
        VideoContext.getVideoContext(this.b).unregisterVideoPlayListener(this.f6305t);
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(this.a.LIZLLL);
        if (interfaceC1679906bCLIZ != null) {
            interfaceC1679906bCLIZ.unregisterReplaySwitchListener(this);
        }
        LJI(null, false);
        this.a.LJIIIZ.LJIIZILJ.removeObserver(this.q);
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
        Disposable disposable2 = this.f6304m;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.f6304m = null;
        Disposable disposable3 = this.n;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.n = null;
        this.b = null;
        this.c = null;
    }

    public final String LJIIIIZZ() {
        Boolean value = this.d.LJ.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(this.d.LIZLLL.getValue(), bool)) {
            return "regular";
        }
        if (Intrinsics.areEqual(this.d.LIZ.getValue(), bool) && Intrinsics.areEqual(this.d.LIZIZ.getValue(), Boolean.FALSE)) {
            return "try";
        }
        if (Intrinsics.areEqual(this.d.LIZIZ.getValue(), bool) && Intrinsics.areEqual(this.d.LJ.getValue(), Boolean.FALSE)) {
            return "try_end";
        }
        return "err";
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        this.d.LIZIZ.setValue(Boolean.FALSE);
        VideoContext.getVideoContext(this.b).unregisterVideoPlayListener(this.f6305t);
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LIZ(this.a.LJIIJJI);
    }

    @Override // X.InterfaceC1732506jg
    public final Map<String, String> LJFF(Episode episode) {
        String string;
        String strLIZ;
        String string2;
        String string3;
        String ticketCategoryLogStr;
        String string4;
        Long lValueOf;
        IMainEpisode iMainEpisode;
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        IMainEpisode iMainEpisode2;
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        String str;
        IMainEpisode iMainEpisode3;
        ReplayPaidInfo replayPaidInfo2;
        TicketData ticketData2;
        IMainEpisode iMainEpisode4;
        ReplayPaidInfo replayPaidInfo3;
        TicketData ticketData3;
        IMainEpisode iMainEpisode5;
        ReplayPaidInfo replayPaidInfo4;
        IMainEpisode iMainEpisode6;
        ReplayPaidInfo replayPaidInfo5;
        TicketData ticketData4;
        if (episode == null) {
            episode = this.e;
        }
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("from_content_type", "live_replay");
        String strLIZ2 = "";
        if (episode == null || (string = Long.valueOf(episode.getId()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("from_content_id", string);
        if (episode == null) {
            strLIZ = "";
        } else {
            strLIZ = C1708206fl.LIZ(episode);
        }
        pairArr[2] = TuplesKt.to("from_author_id", strLIZ);
        if (episode == null || (iMainEpisode6 = (IMainEpisode) episode.castTo(IMainEpisode.class)) == null || (replayPaidInfo5 = iMainEpisode6.getReplayPaidInfo()) == null || (ticketData4 = replayPaidInfo5.getTicketData()) == null || (string2 = Long.valueOf(ticketData4.ticketId).toString()) == null) {
            string2 = "";
        }
        pairArr[3] = TuplesKt.to("ticket_id", string2);
        if (episode == null || (iMainEpisode5 = (IMainEpisode) episode.castTo(IMainEpisode.class)) == null || (replayPaidInfo4 = iMainEpisode5.getReplayPaidInfo()) == null || (string3 = Long.valueOf(replayPaidInfo4.getFreeDuration()).toString()) == null) {
            string3 = "";
        }
        pairArr[4] = TuplesKt.to("try_duration", string3);
        if (episode == null || (iMainEpisode4 = (IMainEpisode) episode.castTo(IMainEpisode.class)) == null || (replayPaidInfo3 = iMainEpisode4.getReplayPaidInfo()) == null || (ticketData3 = replayPaidInfo3.getTicketData()) == null || (ticketCategoryLogStr = ticketData3.getTicketCategoryLogStr()) == null) {
            ticketCategoryLogStr = "";
        }
        pairArr[5] = TuplesKt.to("ticket_type", ticketCategoryLogStr);
        if (episode == null || (iMainEpisode3 = (IMainEpisode) episode.castTo(IMainEpisode.class)) == null || (replayPaidInfo2 = iMainEpisode3.getReplayPaidInfo()) == null || (ticketData2 = replayPaidInfo2.getTicketData()) == null || (string4 = Long.valueOf(ticketData2.ticketId).toString()) == null) {
            string4 = "";
        }
        pairArr[6] = TuplesKt.to("select_ticket_id", string4);
        pairArr[7] = TuplesKt.to("ticket_ids", this.p);
        if (episode != null && (iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode2.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null && (str = ticketData.price) != null) {
            lValueOf = Long.valueOf((long) (Float.parseFloat(str) * 100));
        } else {
            lValueOf = null;
        }
        pairArr[8] = TuplesKt.to("pay_num", String.valueOf(lValueOf));
        if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo = iMainEpisode.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(Integer.valueOf(this.r))) != null) {
            strLIZ2 = c2556109tE.LIZ();
        }
        pairArr[9] = TuplesKt.to("vs_privilege_id", strLIZ2);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void LIZ(Episode episode) {
        IMainEpisode iMainEpisode;
        IMainEpisode iMainEpisode2;
        long freeDuration;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        IMainEpisode iMainEpisode3;
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        IMainEpisode iMainEpisode4;
        ReplayPaidInfo replayPaidInfo2;
        Episode episode2;
        IMainEpisode iMainEpisode5;
        ReplayPaidInfo replayPaidInfo3;
        TicketData ticketData2;
        IMainEpisode iMainEpisode6;
        ReplayPaidInfo replayPaidInfo4;
        TicketData ticketData3;
        C2513809mP c2513809mP;
        IMainEpisode iMainEpisode7;
        boolean z5;
        boolean z6;
        boolean z7;
        C2513809mP c2513809mP2;
        C2513809mP c2513809mP3;
        C2513809mP c2513809mP4;
        IMainEpisode iMainEpisode8;
        ReplayPaidInfo replayPaidInfo5;
        IMainEpisode iMainEpisode9;
        ReplayPaidInfo replayPaidInfo6;
        IMainEpisode iMainEpisode10;
        ReplayPaidInfo replayPaidInfo7;
        IMainEpisode iMainEpisode11;
        ReplayPaidInfo replayPaidInfo8;
        LJI(episode, true);
        if (episode == null) {
            return;
        }
        this.e = episode;
        this.f6304m = C1706406fT.LIZ().registerJsEventSubscriber(this.k).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 317), 177), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(186), 177));
        this.n = C1706406fT.LIZ().registerJsEventSubscriber(this.l).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 318), 177), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(189), 177));
        IMainEpisode iMainEpisode12 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if ((iMainEpisode12 != null && iMainEpisode12.isPaidReplay()) || (((iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && iMainEpisode.isPaidCameraReplay()) || ((iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && iMainEpisode2.isPrivilegeCameraReplay()))) {
            Episode episode3 = this.e;
            if (episode3 != null && (iMainEpisode11 = (IMainEpisode) episode3.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo8 = iMainEpisode11.getReplayPaidInfo()) != null) {
                freeDuration = replayPaidInfo8.getFreeDuration();
            } else {
                freeDuration = 60;
            }
            this.f = freeDuration * 1000;
            MutableLiveData<Boolean> mutableLiveData = this.d.LIZ;
            Episode episode4 = this.e;
            if (episode4 != null && (iMainEpisode10 = (IMainEpisode) episode4.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo7 = iMainEpisode10.getReplayPaidInfo()) != null && !replayPaidInfo7.hasViewRight()) {
                z = true;
            } else {
                z = false;
            }
            mutableLiveData.setValue(Boolean.valueOf(z));
            MutableLiveData<Boolean> mutableLiveData2 = this.d.LIZLLL;
            Episode episode5 = this.e;
            if (episode5 != null && (iMainEpisode9 = (IMainEpisode) episode5.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo6 = iMainEpisode9.getReplayPaidInfo()) != null && !replayPaidInfo6.hasViewRight()) {
                z2 = true;
            } else {
                z2 = false;
            }
            mutableLiveData2.setValue(Boolean.valueOf(!z2));
            MutableLiveData<Boolean> mutableLiveData3 = this.d.LJ;
            Episode episode6 = this.e;
            if (episode6 != null && (iMainEpisode8 = (IMainEpisode) episode6.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo5 = iMainEpisode8.getReplayPaidInfo()) != null && replayPaidInfo5.isDelivery()) {
                z3 = true;
            } else {
                z3 = false;
            }
            mutableLiveData3.setValue(Boolean.valueOf(z3));
            IMainEpisode iMainEpisode13 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode13 != null && iMainEpisode13.isPrivilegeCameraReplay()) {
                this.r = 6;
                MutableLiveData<Boolean> mutableLiveData4 = this.d.LIZ;
                C2556109tE c2556109tELJII = LJII();
                if (c2556109tELJII != null && (c2513809mP4 = c2556109tELJII.d) != null && !c2513809mP4.LIZ()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                mutableLiveData4.setValue(Boolean.valueOf(z5));
                MutableLiveData<Boolean> mutableLiveData5 = this.d.LIZLLL;
                C2556109tE c2556109tELJII2 = LJII();
                if (c2556109tELJII2 != null && (c2513809mP3 = c2556109tELJII2.d) != null && !c2513809mP3.LIZ()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                mutableLiveData5.setValue(Boolean.valueOf(!z6));
                MutableLiveData<Boolean> mutableLiveData6 = this.d.LJ;
                C2556109tE c2556109tELJII3 = LJII();
                if (c2556109tELJII3 != null && (c2513809mP2 = c2556109tELJII3.d) != null && c2513809mP2.c == 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                mutableLiveData6.setValue(Boolean.valueOf(z7));
            } else {
                this.r = 0;
            }
            NextLiveData<Boolean> nextLiveData = this.d.LIZIZ;
            Boolean bool = Boolean.FALSE;
            nextLiveData.setValue(bool);
            this.d.LIZJ.setValue(bool);
            VideoContext.getVideoContext(this.b).registerVideoPlayListener(this.f6305t);
            Episode episode7 = this.e;
            if (episode7 != null && (iMainEpisode7 = (IMainEpisode) episode7.castToOrNull(IMainEpisode.class)) != null && iMainEpisode7.isPrivilegeCameraReplay()) {
                z4 = true;
            } else {
                z4 = false;
            }
            Long lValueOf = null;
            if (z4) {
                C2556109tE c2556109tELJII4 = LJII();
                if (c2556109tELJII4 != null && (c2513809mP = c2556109tELJII4.d) != null && c2513809mP.b == 0 && c2513809mP.c == 0) {
                    C2556109tE c2556109tELJII5 = LJII();
                    if (c2556109tELJII5 != null) {
                        lValueOf = Long.valueOf(c2556109tELJII5.a);
                    }
                    LJIIJ(AFLambdaS355S0000000_3.get$arr$(192), String.valueOf(lValueOf), AFLambdaS299S0000000_3.get$arr$(123));
                } else {
                    C2556109tE c2556109tELJII6 = LJII();
                    if (c2556109tELJII6 != null) {
                        LJIIIZ(4, String.valueOf(c2556109tELJII6.a), AFLambdaS355S0000000_3.get$arr$(193), AFLambdaS299S0000000_3.get$arr$(124));
                    }
                }
                this.h = Observable.timer(this.i, TimeUnit.SECONDS).repeat(Long.MAX_VALUE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 321), 177), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(195), 177), new Action() { // from class: X.075D
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                });
            } else {
                Episode episode8 = this.e;
                if (episode8 != null && (iMainEpisode4 = (IMainEpisode) episode8.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo2 = iMainEpisode4.getReplayPaidInfo()) != null && replayPaidInfo2.needDelivery() && (episode2 = this.e) != null && (iMainEpisode5 = (IMainEpisode) episode2.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo3 = iMainEpisode5.getReplayPaidInfo()) != null && (ticketData2 = replayPaidInfo3.getTicketData()) != null && Long.valueOf(ticketData2.ticketId) != null) {
                    Episode episode9 = this.e;
                    if (episode9 != null && (iMainEpisode6 = (IMainEpisode) episode9.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo4 = iMainEpisode6.getReplayPaidInfo()) != null && (ticketData3 = replayPaidInfo4.getTicketData()) != null) {
                        lValueOf = Long.valueOf(ticketData3.ticketId);
                    }
                    LJIIJ(AFLambdaS355S0000000_3.get$arr$(196), String.valueOf(lValueOf), AFLambdaS299S0000000_3.get$arr$(126));
                } else {
                    Episode episode10 = this.e;
                    if (episode10 != null && (iMainEpisode3 = (IMainEpisode) episode10.castTo(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode3.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
                        LJIIIZ(4, String.valueOf(ticketData.ticketId), AFLambdaS355S0000000_3.get$arr$(197), AFLambdaS299S0000000_3.get$arr$(NitaOptAB.OPEN_ALL));
                    }
                }
                this.h = Observable.timer(this.i, TimeUnit.SECONDS).repeat(Long.MAX_VALUE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 320), 177), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(191), 177), new Action() { // from class: X.075C
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                });
            }
            LJIIJJI();
            return;
        }
        this.d.LJ.setValue(Boolean.TRUE);
    }

    public final void LJI(Episode episode, boolean z) {
        Integer numValueOf;
        Window window;
        Window window2;
        IMainEpisode iMainEpisode;
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        IMainEpisode iMainEpisode2;
        ReplayPaidInfo replayPaidInfo2;
        IMainEpisode iMainEpisode3;
        boolean z2 = false;
        if (z && episode != null && (iMainEpisode3 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && iMainEpisode3.isPaidReplay() && ReplayConfigSettingKeys.LIVE_PAID_REPLAY_BAN_SCREEN_RECORD.getValue().booleanValue()) {
            z2 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeRecordingStatus in replay: paid type ");
        Long lValueOf = null;
        if (episode != null && (iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo2 = iMainEpisode2.getReplayPaidInfo()) != null) {
            numValueOf = Integer.valueOf(replayPaidInfo2.getPaidType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", forbid ");
        sb.append(z);
        sb.append(",  ticket id ");
        if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
            lValueOf = Long.valueOf(ticketData.ticketId);
        }
        sb.append(lValueOf);
        sb.append(",  setting ");
        sb.append(ReplayConfigSettingKeys.LIVE_PAID_REPLAY_BAN_SCREEN_RECORD.getValue());
        ALogger.d("PaidReplayLogTag", StringBuilderCache.release(sb));
        if (z2) {
            Activity activity = this.c;
            if (activity != null && (window2 = activity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 8192, 8192);
                return;
            }
            return;
        }
        Activity activity2 = this.c;
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
    }

    @Override // X.InterfaceC1732506jg
    public final void LJ(Episode episode, Map map) {
        InterfaceC1739106kk value;
        IMainEpisode iMainEpisode;
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        String str;
        C2556109tE c2556109tEPrivilegeCameraReplayInfo;
        C2452309cU c2452309cU;
        boolean z;
        String queryParameter;
        String string;
        Long lValueOf;
        Boolean boolValueOf;
        Integer numValueOf;
        String strValueOf;
        IMainEpisode iMainEpisode2;
        ReplayPaidInfo replayPaidInfo2;
        Map linkedHashMap;
        Map linkedHashMap2;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        Uri.Builder builderBuildUpon2;
        Uri.Builder builderAppendQueryParameter2;
        Map<String, String> map2;
        Map<String, String> map3;
        IMainEpisode iMainEpisode3;
        IMainEpisode iMainEpisode4;
        IMainEpisode iMainEpisode5;
        ReplayPaidInfo replayPaidInfo3;
        TicketData ticketData2;
        IMainEpisode iMainEpisode6;
        Episode episode2;
        IMainEpisode iMainEpisode7;
        ReplayPaidInfo replayPaidInfo4;
        TicketData ticketData3;
        IMainEpisode iMainEpisode8;
        IMainEpisode iMainEpisode9;
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        C2452309cU c2452309cU2;
        PrivilegeClarityEventHub eventHub;
        NextLiveData<PrivilegeClarityEventHub.State> nextLiveData;
        PrivilegeClarityEventHub.State value2;
        InterfaceC1702406ep<InterfaceC1739106kk> interfaceC1702406epGl1;
        LJIIJJI();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.a.LIZLLL;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epGl1 = replayDataContextLIZIZ.gl1()) != null) {
            value = interfaceC1702406epGl1.getValue();
        } else {
            value = null;
        }
        if (value != null && (eventHub = value.getEventHub()) != null && (nextLiveData = eventHub.LIZ) != null && (value2 = nextLiveData.getValue()) != null && value2.isActive()) {
            value.LIZJ(map, false);
            return;
        }
        if (episode == null) {
            Episode episode3 = this.e;
            if (episode3 != null && (iMainEpisode8 = (IMainEpisode) episode3.castToOrNull(IMainEpisode.class)) != null && iMainEpisode8.isPrivilegeCameraReplay()) {
                Episode episode4 = this.e;
                if (episode4 != null && (iMainEpisode9 = (IMainEpisode) episode4.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo = iMainEpisode9.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(Integer.valueOf(this.r))) != null && (c2452309cU2 = c2556109tE.e) != null) {
                    str = c2452309cU2.a;
                } else {
                    return;
                }
            } else {
                Episode episode5 = this.e;
                if (episode5 != null && (iMainEpisode6 = (IMainEpisode) episode5.castToOrNull(IMainEpisode.class)) != null && !iMainEpisode6.isPrivilegeCameraReplay() && (episode2 = this.e) != null && (iMainEpisode7 = (IMainEpisode) episode2.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo4 = iMainEpisode7.getReplayPaidInfo()) != null && (ticketData3 = replayPaidInfo4.getTicketData()) != null) {
                    str = ticketData3.ticketPanelJumpUrlV2;
                } else {
                    return;
                }
            }
        } else {
            IMainEpisode iMainEpisode10 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode10 != null && iMainEpisode10.isPrivilegeCameraReplay()) {
                IMainEpisode iMainEpisode11 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
                if (iMainEpisode11 != null && (c2556109tEPrivilegeCameraReplayInfo = iMainEpisode11.privilegeCameraReplayInfo()) != null && (c2452309cU = c2556109tEPrivilegeCameraReplayInfo.e) != null) {
                    str = c2452309cU.a;
                } else {
                    return;
                }
            } else {
                IMainEpisode iMainEpisode12 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
                if ((iMainEpisode12 == null || !iMainEpisode12.isPrivilegeCameraReplay()) && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
                    str = ticketData.ticketPanelJumpUrlV2;
                } else {
                    return;
                }
            }
        }
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            if (uri != null && (queryParameter = uri.getQueryParameter("url")) != null && queryParameter.length() != 0) {
                z = false;
            } else {
                z = true;
                queryParameter = str;
            }
            boolean z2 = !z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open paid panel url ");
            sb.append(str);
            ALogger.i("PaidReplayLogTag", StringBuilderCache.release(sb));
            Uri uriBuild = Uri.parse(queryParameter);
            if (episode == null) {
                episode = this.e;
            }
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("from_content_type", "live_replay");
            String strLIZ = "";
            if (episode == null || (string = Long.valueOf(episode.getId()).toString()) == null) {
                string = "";
            }
            pairArr[1] = TuplesKt.to("from_content_id", string);
            if (episode != null) {
                strLIZ = C1708206fl.LIZ(episode);
            }
            pairArr[2] = TuplesKt.to("from_author_id", strLIZ);
            pairArr[3] = TuplesKt.to("is_creator_anchor", ProfileManager.VERSION);
            pairArr[4] = TuplesKt.to("action_type", "click");
            if (episode != null && (iMainEpisode5 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo3 = iMainEpisode5.getReplayPaidInfo()) != null && (ticketData2 = replayPaidInfo3.getTicketData()) != null) {
                lValueOf = Long.valueOf(ticketData2.ticketId);
            } else {
                lValueOf = null;
            }
            pairArr[5] = TuplesKt.to("select_ticket_id", String.valueOf(lValueOf));
            if (episode != null && (iMainEpisode4 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null) {
                boolValueOf = Boolean.valueOf(iMainEpisode4.isPrivilegeCameraReplay());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                strValueOf = "6";
            } else {
                if (episode != null && (iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo2 = iMainEpisode2.getReplayPaidInfo()) != null) {
                    numValueOf = Integer.valueOf(replayPaidInfo2.getPaidType());
                } else {
                    numValueOf = null;
                }
                strValueOf = String.valueOf(numValueOf);
            }
            pairArr[6] = TuplesKt.to("paid_live_type", strValueOf);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (episode == null || (iMainEpisode3 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) == null || !iMainEpisode3.isPrivilegeCameraReplay()) {
                mapMutableMapOf.put("ticket_ids", this.p);
            }
            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(this.a.LIZLLL).LIZJ(ReplayEpisodeLog.class);
            if (iLiveLogFilterLIZJ == null || (map3 = iLiveLogFilterLIZJ.getMap()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map3)) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            mapMutableMapOf.putAll(linkedHashMap);
            ILiveLogFilter iLiveLogFilterLIZJ2 = C1721806hx.LIZ(this.a.LIZLLL).LIZJ(C18354070r.class);
            if (iLiveLogFilterLIZJ2 == null || (map2 = iLiveLogFilterLIZJ2.getMap()) == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(map2)) == null) {
                linkedHashMap2 = new LinkedHashMap();
            }
            mapMutableMapOf.putAll(linkedHashMap2);
            if (map != null) {
                mapMutableMapOf.putAll(map);
            }
            for (String str2 : mapMutableMapOf.keySet()) {
                if (uriBuild != null && (builderBuildUpon2 = uriBuild.buildUpon()) != null && (builderAppendQueryParameter2 = builderBuildUpon2.appendQueryParameter(str2, (String) mapMutableMapOf.get(str2))) != null) {
                    uriBuild = builderAppendQueryParameter2.build();
                } else {
                    uriBuild = null;
                }
            }
            Uri uri2 = Uri.parse(str);
            if (z2) {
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
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("open paid panel final url ");
            sb2.append(uriBuild);
            ALogger.i("PaidReplayLogTag", StringBuilderCache.release(sb2));
            C18479075m c18479075mLIZ = C1724606iP.LIZ();
            Context context = this.b;
            String string2 = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            c18479075mLIZ.LLIIII(context, string2);
        }
    }

    public final void LJIIJ(Function1 successAction, String ticketId, Function0 errorCallback) {
        Intrinsics.checkNotNullParameter(ticketId, "ticketId");
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        LJIIIZ(5, ticketId, successAction, errorCallback);
    }

    @Override // X.InterfaceC1732506jg
    public final boolean LIZJ(Boolean bool, Boolean bool2, boolean z) {
        int i;
        Boolean value = this.d.LJ.getValue();
        Boolean bool3 = Boolean.FALSE;
        if (Intrinsics.areEqual(value, bool3)) {
            Boolean bool4 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool4) || Intrinsics.areEqual(this.d.LIZIZ.getValue(), bool4)) {
                if (z) {
                    if (!Intrinsics.areEqual(this.d.LIZLLL.getValue(), bool4)) {
                        i = R.string.__res_0x7f11adbc;
                    } else {
                        i = R.string.__res_0x7f11adbd;
                    }
                    C1741306l6.LIZ(i);
                }
                if (Intrinsics.areEqual(bool2, bool4)) {
                    ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                    if (!((C18404072p) ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class)).LJIILLIIL()) {
                        Context context = this.b;
                        if (context != null) {
                            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
                            DataCenter dataCenter = this.a.LIZLLL;
                            ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 319);
                            abstractC1711206gFLIZ.getClass();
                            ReplayOrientationControlUIState.LJIILLIIL(context, bool3, dataCenter, aLambdaS887S0100000_3);
                            return true;
                        }
                        return true;
                    }
                    LJ(null, null);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.073I] */
    public PaidReplayManager(C071I session, Context context, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        this.b = context;
        this.c = fragmentActivity;
        this.d = new C1819406xh();
        this.f = -1L;
        this.g = VideoContext.getVideoContext(this.b);
        SettingKey<C075A> settingKey = ReplayConfigSettingKeys.REPLAY_PAID_CONFIG;
        this.i = settingKey.getValue().LIZIZ();
        settingKey.getValue().getClass();
        this.k = "ticket_buy_success";
        this.l = "ticket_has_paid";
        this.o = new CompositeDisposable();
        this.p = "";
        AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 57);
        this.q = aObjectS143S0100000_3;
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(BuildConfig.VERSION_CODE));
        Episode value = session.LJIIIZ.LJIIZILJ.getValue();
        if (value != null) {
            LIZ(value);
        } else {
            session.LJIIIZ.LJIIZILJ.observeForever(aObjectS143S0100000_3);
        }
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(session.LIZLLL);
        if (interfaceC1679906bCLIZ != null) {
            interfaceC1679906bCLIZ.registerReplaySwitchListener(this, false);
        }
        this.f6305t = new C1HSX() { // from class: X.073I
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                boolean z;
                PaidReplayManager paidReplayManager = this.a;
                if (paidReplayManager.f >= 0 && Intrinsics.areEqual(paidReplayManager.d.LIZ.getValue(), Boolean.TRUE) && i >= this.a.f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!Intrinsics.areEqual(this.a.d.LIZIZ.getValue(), Boolean.valueOf(z))) {
                    this.a.d.LIZIZ.setValue(Boolean.valueOf(z));
                    this.a.LJIILJJIL();
                }
                Boolean value2 = this.a.d.LIZIZ.getValue();
                Boolean bool = Boolean.TRUE;
                if ((Intrinsics.areEqual(value2, bool) || Intrinsics.areEqual(this.a.d.LIZJ.getValue(), bool)) && Intrinsics.areEqual(this.a.d.LJ.getValue(), Boolean.FALSE)) {
                    VideoContext videoContext = this.a.g;
                    if (videoContext != null && !videoContext.isPlaying()) {
                        return;
                    }
                    VideoContext videoContext2 = this.a.g;
                    if (videoContext2 != null) {
                        videoContext2.pause();
                    }
                    this.a.LJIILJJIL();
                }
            }
        };
    }

    public static void LJIIL(PaidReplayManager paidReplayManager, Integer num, Integer num2) {
        Long lValueOf;
        boolean z;
        Observable<List<EpisodeGroup>> playList;
        long jLongValue;
        int viewRight;
        IMainEpisode iMainEpisodeLIZ;
        ReplayPaidInfo replayPaidInfo;
        IMainEpisode iMainEpisodeLIZ2;
        ReplayPaidInfo replayPaidInfo2;
        Episode episode;
        boolean z2;
        boolean z3;
        IMainEpisode iMainEpisodeLIZ3;
        ReplayPaidInfo replayPaidInfo3;
        IMainEpisode iMainEpisodeLIZ4;
        ReplayPaidInfo replayPaidInfo4;
        InterfaceC1162704Zy<Episode> episode2;
        IMainEpisode iMainEpisodeLIZ5;
        ReplayPaidInfo replayPaidInfo5;
        TicketData ticketData;
        IMainEpisode iMainEpisode;
        InterfaceC1162704Zy<Episode> episode3;
        Episode value;
        IMainEpisode iMainEpisode2;
        ReplayPaidInfo replayPaidInfo6;
        TicketData ticketData2;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = paidReplayManager.a.LIZLLL;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        Long lValueOf2 = null;
        if (replayDataContextLIZIZ != null && (episode3 = replayDataContextLIZIZ.getEpisode()) != null && (value = episode3.getValue()) != null && (iMainEpisode2 = (IMainEpisode) value.castTo(IMainEpisode.class)) != null && (replayPaidInfo6 = iMainEpisode2.getReplayPaidInfo()) != null && (ticketData2 = replayPaidInfo6.getTicketData()) != null) {
            lValueOf = Long.valueOf(ticketData2.ticketId);
        } else {
            lValueOf = null;
        }
        Episode episode4 = paidReplayManager.e;
        boolean z4 = true;
        int delivery = 0;
        if (episode4 != null && (iMainEpisode = (IMainEpisode) episode4.castToOrNull(IMainEpisode.class)) != null && iMainEpisode.isPrivilegeCameraReplay()) {
            paidReplayManager.LJIILIIL(0, num, num2);
            return;
        }
        C1819006xd c1819006xdLIZ = C06JH.LIZ();
        if (c1819006xdLIZ != null && c1819006xdLIZ.a != null) {
            C1819006xd c1819006xdLIZ2 = C06JH.LIZ();
            if (c1819006xdLIZ2 != null && (iMainEpisodeLIZ5 = c1819006xdLIZ2.LIZ()) != null && (replayPaidInfo5 = iMainEpisodeLIZ5.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo5.getTicketData()) != null) {
                lValueOf2 = Long.valueOf(ticketData.ticketId);
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                if (num != null && num2 != null) {
                    int iIntValue = num2.intValue();
                    int iIntValue2 = num.intValue();
                    C1819006xd c1819006xdLIZ3 = C06JH.LIZ();
                    if (c1819006xdLIZ3 != null) {
                        c1819006xdLIZ3.LIZIZ(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
                    }
                }
                C1819006xd c1819006xdLIZ4 = C06JH.LIZ();
                if (c1819006xdLIZ4 == null || (episode = c1819006xdLIZ4.a) == null) {
                    return;
                }
                DataCenter dataCenter2 = paidReplayManager.a.LIZLLL;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter2);
                if (replayDataContextLIZIZ2 != null && (episode2 = replayDataContextLIZIZ2.getEpisode()) != null) {
                    episode2.setValue(episode);
                }
                paidReplayManager.a.LIZIZ(episode);
                paidReplayManager.a.LIZLLL.lambda$put$1("data_vs_episode_data", episode);
                paidReplayManager.e = episode;
                MutableLiveData<Boolean> mutableLiveData = paidReplayManager.d.LIZLLL;
                C1819006xd c1819006xdLIZ5 = C06JH.LIZ();
                if (c1819006xdLIZ5 != null && (iMainEpisodeLIZ4 = c1819006xdLIZ5.LIZ()) != null && (replayPaidInfo4 = iMainEpisodeLIZ4.getReplayPaidInfo()) != null && replayPaidInfo4.hasViewRight()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mutableLiveData.setValue(Boolean.valueOf(z2));
                MutableLiveData<Boolean> mutableLiveData2 = paidReplayManager.d.LJ;
                C1819006xd c1819006xdLIZ6 = C06JH.LIZ();
                if (c1819006xdLIZ6 != null && (iMainEpisodeLIZ3 = c1819006xdLIZ6.LIZ()) != null && (replayPaidInfo3 = iMainEpisodeLIZ3.getReplayPaidInfo()) != null && !replayPaidInfo3.isDelivery()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                mutableLiveData2.setValue(Boolean.valueOf(!z3));
                paidReplayManager.LJIILJJIL();
            } else {
                InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(paidReplayManager.a.LIZLLL);
                if (interfaceC1679906bCLIZ != null && (playList = interfaceC1679906bCLIZ.getPlayList()) != null) {
                    RxUtilKt.LJII(playList, new ALambdaS84S0400000_3(num, num2, interfaceC1679906bCLIZ, lValueOf, 0));
                }
            }
            MutableLiveData<ReplayUpdatePaidData> mutableLiveData3 = paidReplayManager.d.LJFF;
            ReplayUpdatePaidData replayUpdatePaidData = new ReplayUpdatePaidData();
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
            replayUpdatePaidData.LIZIZ = jLongValue;
            C1819006xd c1819006xdLIZ7 = C06JH.LIZ();
            if (c1819006xdLIZ7 != null && (iMainEpisodeLIZ2 = c1819006xdLIZ7.LIZ()) != null && (replayPaidInfo2 = iMainEpisodeLIZ2.getReplayPaidInfo()) != null) {
                viewRight = replayPaidInfo2.getViewRight();
            } else {
                viewRight = 0;
            }
            replayUpdatePaidData.LJ = viewRight;
            C1819006xd c1819006xdLIZ8 = C06JH.LIZ();
            if (c1819006xdLIZ8 != null && (iMainEpisodeLIZ = c1819006xdLIZ8.LIZ()) != null && (replayPaidInfo = iMainEpisodeLIZ.getReplayPaidInfo()) != null) {
                delivery = replayPaidInfo.getDelivery();
            }
            replayUpdatePaidData.LIZLLL = delivery;
            mutableLiveData3.setValue(replayUpdatePaidData);
            return;
        }
        MutableLiveData<Boolean> mutableLiveData4 = paidReplayManager.d.LIZLLL;
        if (num != null && num.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        mutableLiveData4.setValue(Boolean.valueOf(z));
        MutableLiveData<Boolean> mutableLiveData5 = paidReplayManager.d.LJ;
        if (num2 != null && num2.intValue() == 0) {
            z4 = false;
        }
        mutableLiveData5.setValue(Boolean.valueOf(z4));
    }

    public final void LJIILIIL(int i, Integer num, Integer num2) {
        boolean z;
        Episode episode;
        boolean z2;
        boolean z3;
        long j;
        int i2;
        int i3;
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        C2513809mP c2513809mP;
        Map<Integer, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE2;
        C2513809mP c2513809mP2;
        Observable<List<EpisodeGroup>> playList;
        Map<Integer, C2556109tE> privilegeInfo3;
        C2556109tE c2556109tE3;
        C2513809mP c2513809mP3;
        Map<Integer, C2556109tE> privilegeInfo4;
        C2556109tE c2556109tE4;
        C2513809mP c2513809mP4;
        IMainEpisode iMainEpisode;
        Map<Integer, C2556109tE> privilegeInfo5;
        C2556109tE c2556109tE5;
        C2513809mP c2513809mP5;
        IMainEpisode iMainEpisode2;
        Map<Integer, C2556109tE> privilegeInfo6;
        C2556109tE c2556109tE6;
        C2513809mP c2513809mP6;
        int i4 = i;
        if (i4 == 0) {
            i4 = this.r;
        }
        C1819006xd c1819006xdLIZ = C06JH.LIZ();
        boolean z4 = false;
        if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null) {
            if (num != null && (iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo6 = iMainEpisode2.getPrivilegeInfo()) != null && (c2556109tE6 = privilegeInfo6.get(Integer.valueOf(i4))) != null && (c2513809mP6 = c2556109tE6.d) != null) {
                c2513809mP6.b = num.intValue();
            }
            if (num2 != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo5 = iMainEpisode.getPrivilegeInfo()) != null && (c2556109tE5 = privilegeInfo5.get(Integer.valueOf(i4))) != null && (c2513809mP5 = c2556109tE5.d) != null) {
                c2513809mP5.c = num2.intValue();
            }
            this.a.LIZIZ(episode);
            this.a.LIZLLL.lambda$put$1("data_vs_episode_data", episode);
            this.e = episode;
            MutableLiveData<Boolean> mutableLiveData = this.d.LIZLLL;
            IMainEpisode iMainEpisode3 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode3 != null && (privilegeInfo4 = iMainEpisode3.getPrivilegeInfo()) != null && (c2556109tE4 = privilegeInfo4.get(Integer.valueOf(i4))) != null && (c2513809mP4 = c2556109tE4.d) != null && c2513809mP4.LIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            mutableLiveData.setValue(Boolean.valueOf(z2));
            MutableLiveData<Boolean> mutableLiveData2 = this.d.LJ;
            IMainEpisode iMainEpisode4 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode4 != null && (privilegeInfo3 = iMainEpisode4.getPrivilegeInfo()) != null && (c2556109tE3 = privilegeInfo3.get(Integer.valueOf(i4))) != null && (c2513809mP3 = c2556109tE3.d) != null && c2513809mP3.c != 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            mutableLiveData2.setValue(Boolean.valueOf(!z3));
            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(this.a.LIZLLL).LIZJ(ReplayEpisodeLog.class);
            if (iLiveLogFilterLIZJ != null) {
                ReplayEpisodeLog replayEpisodeLogLIZ = AnonymousClass0758.LIZ(episode);
                String strLJIIIIZZ = LJIIIIZZ();
                Intrinsics.checkNotNullParameter(strLJIIIIZZ, "<set-?>");
                replayEpisodeLogLIZ.LJJIFFI = strLJIIIIZZ;
                iLiveLogFilterLIZJ.setData(replayEpisodeLogLIZ);
            }
            InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(this.a.LIZLLL);
            if (interfaceC1679906bCLIZ != null && (playList = interfaceC1679906bCLIZ.getPlayList()) != null) {
                RxUtilKt.LJII(playList, new ALambdaS31S0301000_3(i4, num, num2, interfaceC1679906bCLIZ, 0));
            }
            MutableLiveData<ReplayUpdatePaidData> mutableLiveData3 = this.d.LJFF;
            ReplayUpdatePaidData replayUpdatePaidData = new ReplayUpdatePaidData();
            replayUpdatePaidData.LIZ = 2;
            C2556109tE c2556109tELJII = LJII();
            if (c2556109tELJII != null) {
                j = c2556109tELJII.a;
            } else {
                j = 0;
            }
            replayUpdatePaidData.LIZIZ = j;
            IMainEpisode iMainEpisode5 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode5 != null && (privilegeInfo2 = iMainEpisode5.getPrivilegeInfo()) != null && (c2556109tE2 = privilegeInfo2.get(Integer.valueOf(i4))) != null && (c2513809mP2 = c2556109tE2.d) != null) {
                i2 = c2513809mP2.b;
            } else {
                i2 = 0;
            }
            replayUpdatePaidData.LJ = i2;
            IMainEpisode iMainEpisode6 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode6 != null && (privilegeInfo = iMainEpisode6.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(Integer.valueOf(i4))) != null && (c2513809mP = c2556109tE.d) != null) {
                i3 = c2513809mP.c;
            } else {
                i3 = 0;
            }
            replayUpdatePaidData.LIZLLL = i3;
            mutableLiveData3.setValue(replayUpdatePaidData);
            C1819006xd c1819006xdLIZ2 = C06JH.LIZ();
            if (c1819006xdLIZ2 != null) {
                c1819006xdLIZ2.a = episode;
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        MutableLiveData<Boolean> mutableLiveData4 = this.d.LIZLLL;
        if (num != null && num.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        mutableLiveData4.setValue(Boolean.valueOf(z));
        MutableLiveData<Boolean> mutableLiveData5 = this.d.LJ;
        if (num2 == null || num2.intValue() != 0) {
            z4 = true;
        }
        mutableLiveData5.setValue(Boolean.valueOf(z4));
    }

    public final void LJIIIZ(final int i, String ticketId, final Function1 successAction, final Function0 errorCallback) {
        long j;
        IMainEpisode iMainEpisode;
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        final boolean z = true;
        Intrinsics.checkNotNullParameter(ticketId, "ticketId");
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping  ticket id : ");
        sb.append(ticketId);
        sb.append(" , type : ");
        sb.append(i);
        ALogger.i("PaidReplayLogTag", StringBuilderCache.release(sb));
        ReplayPaidApi replayPaidApi = (ReplayPaidApi) this.s.getValue();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Episode episode = this.e;
        if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo = iMainEpisode.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(Integer.valueOf(this.r))) != null) {
            j = c2556109tE.a;
        } else {
            j = 0;
        }
        this.j = AnonymousClass0759.LIZ(replayPaidApi, ticketId, i, jCurrentTimeMillis, this.r, j, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new Function1<C941030aUE<PaidLivePingV2Response>, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayManager$paidStatusPing$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C941030aUE<com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response> r11) {
                /*
                    Method dump skipped, instructions count: 414
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayManager$paidStatusPing$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 177), new AConsumerS91S0100000_3((Function1) new ALambdaS58S0201000_3(i, (int) this, (PaidReplayManager) errorCallback, (Function0<Unit>) 0), 177));
    }
}
