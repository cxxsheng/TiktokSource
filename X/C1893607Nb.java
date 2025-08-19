package X;

import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.commonui.VS_PRIVILEGE;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1893607Nb implements C07V8 {
    public final IPaidSceneScope a;
    public final String b;
    public String c;
    public final String d;
    public boolean e;
    public Disposable f;
    public Disposable g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public String LIZ() {
        return this.b;
    }

    public final InterfaceC1893807Nd LIZJ() {
        return (InterfaceC1893807Nd) C07NN.LIZIZ(this.a).Kg(InterfaceC1893807Nd.class);
    }

    public final DataCenter getDataCenter() {
        return this.a.getPaidScopeDataProvider().getDataCenter();
    }

    public final IMainEpisode LIZIZ() {
        Episode episode = getEpisode();
        if (episode != null) {
            return (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        }
        return null;
    }

    public final ReplayPaidInfo LIZLLL() {
        ReplayPaidInfo replayPaidInfo;
        IMainEpisode iMainEpisodeLIZIZ = LIZIZ();
        if (iMainEpisodeLIZIZ == null || (replayPaidInfo = iMainEpisodeLIZIZ.getReplayPaidInfo()) == null) {
            return this.a.getPaidScopeDataProvider().getReplayPaidInfo();
        }
        return replayPaidInfo;
    }

    public final Episode getEpisode() {
        return this.a.getPaidScopeDataProvider().getEpisode().invoke();
    }

    @Override // X.C07V8
    public final void reset() {
        this.e = false;
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    @Override // X.C07V8
    public final String vq0() {
        ReplayPaidInfo replayPaidInfoLIZLLL;
        TicketData ticketData;
        String str = this.c;
        if (str.length() != 0 || ((replayPaidInfoLIZLLL = LIZLLL()) != null && (ticketData = replayPaidInfoLIZLLL.getTicketData()) != null && (str = ticketData.paidConversionJumpUrl) != null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load paid conversion card paidRoomConversionJumpUrl = ");
            sb.append(str);
            LJII(StringBuilderCache.release(sb));
            Map<String, String> mapLJFF = LJFF();
            Uri uriLJFF = Uri.parse(str);
            String queryParameter = uriLJFF.getQueryParameter("url");
            if (queryParameter != null && queryParameter.length() != 0) {
                String strLIZ = C1915807Vp.LIZ(uriLJFF.getQueryParameter("url"), mapLJFF);
                if (strLIZ != null) {
                    uriLJFF = C1915807Vp.LJFF(uriLJFF, strLIZ);
                }
            } else {
                String strLIZ2 = C1915807Vp.LIZ(str, mapLJFF);
                if (strLIZ2 != null) {
                    uriLJFF = Uri.parse(strLIZ2);
                }
            }
            String string = uriLJFF.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        LJII("paid conversion card url is empty");
        return "";
    }

    public Map<String, String> LJFF() {
        String string;
        String string2;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        String str;
        String str2;
        TicketData ticketData;
        String str3;
        EpisodeBasicInfo episodeBasicInfo;
        EpisodeBasicInfo episodeBasicInfo2;
        EpisodeBasicInfo episodeBasicInfo3;
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        Object obj;
        String strMa;
        Map<Integer, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE2;
        C07U1 c07u1;
        Map<String, String> mapLIZLLL;
        Map<String, String> mapLIZLLL2;
        HashMap map = new HashMap();
        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF != null && (mapLIZLLL2 = interfaceC1894107NgLJFF.LIZLLL(getDataCenter(), ReplayEpisodeLog.class)) != null) {
            map.putAll(mapLIZLLL2);
        }
        InterfaceC1894107Ng interfaceC1894107NgLJFF2 = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF2 != null && (mapLIZLLL = interfaceC1894107NgLJFF2.LIZLLL(getDataCenter(), C18354070r.class)) != null) {
            map.putAll(mapLIZLLL);
        }
        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        if (episodeInvoke != null) {
            map.put("room_id", String.valueOf(episodeInvoke.roomId));
            map.put("anchor_id", C1708206fl.LIZ(episodeInvoke));
            map.put("from_content_id", String.valueOf(episodeInvoke.getId()));
            map.put("from_author_id", C1708206fl.LIZ(episodeInvoke));
        }
        map.put("from_content_type", "live_replay");
        ReplayPaidInfo replayPaidInfoLIZLLL = LIZLLL();
        String str4 = "0";
        if (replayPaidInfoLIZLLL == null || (string = Integer.valueOf(replayPaidInfoLIZLLL.getPaidType()).toString()) == null) {
            string = "0";
        }
        map.put("paid_replay_type", string);
        ReplayPaidInfo replayPaidInfoLIZLLL2 = LIZLLL();
        if (replayPaidInfoLIZLLL2 == null || (string2 = Integer.valueOf(replayPaidInfoLIZLLL2.getViewRight()).toString()) == null) {
            string2 = "0";
        }
        map.put("view_right", string2);
        int i = C1894007Nf.LIZ[this.a.getSceneEnum().ordinal()];
        if (i != 1) {
            if (i != 2) {
                String strLIZ = "";
                if (i != 3) {
                    if (i == 4) {
                        map.put("ticket_entrance", "clarity_try_go_buy_card");
                        if (!VS_PRIVILEGE.INSTANCE.getValue().LIZ()) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        map.put("resolution_free_trial", obj);
                        InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZLLL(this.a.getPaidScopeDataProvider().getDataCenter()).Pg(this.a.getSceneEnum());
                        if (interfaceC1910407TnPg == null || (c07u1 = (C07U1) interfaceC1910407TnPg.getAbility(C07U1.class)) == null || (strMa = c07u1.Ma()) == null) {
                            strMa = "";
                        }
                        map.put("resolution_info", strMa);
                        map.put("ticket_buy_state", "2");
                        IMainEpisode iMainEpisodeLIZIZ = LIZIZ();
                        if (iMainEpisodeLIZIZ != null && (privilegeInfo2 = iMainEpisodeLIZIZ.getPrivilegeInfo()) != null && (c2556109tE2 = privilegeInfo2.get(6)) != null) {
                            strLIZ = c2556109tE2.LIZ();
                        }
                        map.put("vs_privilege_id", strLIZ);
                        map.put("paid_live_type", "4");
                    }
                } else {
                    map.put("ticket_entrance", "live_machine_go_buy_card");
                    map.put("ticket_buy_state", "2");
                    IMainEpisode iMainEpisodeLIZIZ2 = LIZIZ();
                    if (iMainEpisodeLIZIZ2 != null && (privilegeInfo = iMainEpisodeLIZIZ2.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(6)) != null) {
                        strLIZ = c2556109tE.LIZ();
                    }
                    map.put("vs_privilege_id", strLIZ);
                    map.put("paid_live_type", "6");
                }
            } else {
                map.put("ticket_entrance", "live_machine_go_buy_card");
                Episode episode = getEpisode();
                Long lValueOf4 = null;
                if (episode != null && (episodeBasicInfo3 = episode.episodeBasicInfo) != null) {
                    lValueOf = Long.valueOf(episodeBasicInfo3.getReplayCameraId());
                } else {
                    lValueOf = null;
                }
                map.put("vs_machine_id", String.valueOf(lValueOf));
                Episode episode2 = getEpisode();
                if (episode2 != null && (episodeBasicInfo2 = episode2.episodeBasicInfo) != null) {
                    lValueOf2 = Long.valueOf(episodeBasicInfo2.getReplayCameraId());
                } else {
                    lValueOf2 = null;
                }
                Episode episode3 = getEpisode();
                if (episode3 != null && (episodeBasicInfo = episode3.episodeBasicInfo) != null) {
                    lValueOf3 = Long.valueOf(episodeBasicInfo.getOriginEpisodeId());
                } else {
                    lValueOf3 = null;
                }
                if (Intrinsics.areEqual(lValueOf2, lValueOf3)) {
                    str = "major";
                } else {
                    str = "others";
                }
                map.put("vs_machine_type", str);
                Episode episode4 = getEpisode();
                if (episode4 != null) {
                    str2 = episode4.title;
                } else {
                    str2 = null;
                }
                map.put("vs_machine_title", String.valueOf(str2));
                ReplayPaidInfo replayPaidInfoLIZLLL3 = LIZLLL();
                if (replayPaidInfoLIZLLL3 != null && (ticketData = replayPaidInfoLIZLLL3.getTicketData()) != null && (str3 = ticketData.price) != null) {
                    lValueOf4 = Long.valueOf((long) (Float.parseFloat(str3) * 100));
                }
                map.put("pay_num", String.valueOf(lValueOf4));
            }
        } else {
            map.put("ticket_entrance", "paidlive_try_buyticket_card");
        }
        map.putAll(C07NN.LIZLLL(getDataCenter()).Ng(this.a.getSceneEnum()));
        if (!this.a.getSceneContext().al1().getValue().isTempWatching()) {
            str4 = ProfileManager.VERSION;
        }
        map.put("is_finished", str4);
        return map;
    }

    public final void LJII(String str) {
        String strLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        ALogger.d(strLIZ, StringBuilderCache.release(sb));
    }

    @Override // X.C07V8
    public final void mf(long j) {
        InterfaceC1893807Nd interfaceC1893807NdLIZJ;
        if (this.e && (interfaceC1893807NdLIZJ = LIZJ()) != null) {
            interfaceC1893807NdLIZJ.b5(this.a.getSceneEnum(), j);
        }
    }

    public C1893607Nb(IPaidSceneScope attachScene) {
        ReplayDataContext replayDataContextLJFF;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.a = attachScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayRoomTempWatchCard[");
        sb.append(hashCode());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = "";
        this.d = "ticket_open_panel_portrait";
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(getDataCenter())) != null && (interfaceC1162204ZtVl1 = replayDataContextLJFF.vl1()) != null && (observableOnValueChanged = interfaceC1162204ZtVl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(attachScene.getPaidScopeDataProvider().LIZ()))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 929), 612));
        }
    }

    @Override // X.C07V8
    public final void FJ0(boolean z) {
        InterfaceC1893807Nd interfaceC1893807NdLIZJ;
        if (z) {
            long jLongValue = this.a.getSceneContext().hl1().getValue().getThird().longValue();
            if (this.a.getSceneContext().al1().getValue().isTempWatching() && jLongValue > 2) {
                if (LIZJ() != null) {
                    ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                    if (!((C18404072p) ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class)).LJIILL(getDataCenter())) {
                        LJII("updateCardVisiblity: canShowTicketCard != true, return");
                        return;
                    }
                }
            } else {
                return;
            }
        }
        InterfaceC1893807Nd interfaceC1893807NdLIZJ2 = LIZJ();
        if (interfaceC1893807NdLIZJ2 != null && z == interfaceC1893807NdLIZJ2.ug(this.a.getSceneEnum()) && this.e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCardVisiblity same visiblity:");
            sb.append(z);
            sb.append(", skip");
            LJII(StringBuilderCache.release(sb));
            return;
        }
        if (z && !this.e && (interfaceC1893807NdLIZJ = LIZJ()) != null) {
            interfaceC1893807NdLIZJ.M8(this.a.getSceneEnum(), this);
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.g = ((InterfaceC918970Zue) ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(this.d).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this.a.getPaidScopeDataProvider().LIZ()))).LIZ(new AConsumerS91S0100000_3(this, 613));
            Disposable disposable2 = this.f;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            Observable<Integer> observableObserveOn = MatchRoomLandScapeAnimUtil.LJ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            this.f = RxUtilKt.LJII(observableObserveOn, new ALambdaS887S0100000_3(this, 930));
            this.e = true;
        }
        InterfaceC1893807Nd interfaceC1893807NdLIZJ3 = LIZJ();
        if (interfaceC1893807NdLIZJ3 != null) {
            interfaceC1893807NdLIZJ3.d3(this.a.getSceneEnum(), z);
        }
    }
}
