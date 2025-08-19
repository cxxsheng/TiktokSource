package X;

import Y.AConsumerS269S0200000_3;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS230S0000000_3;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMShareContactType;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS118S0400000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06y2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1821506y2 extends BaseElement<C1867907De> {
    public final InterfaceC1822806yF LIZJ;
    public final ElementType LIZLLL;
    public boolean LJ;
    public ViewGroup LJFF;
    public ViewGroup LJI;
    public View LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public ViewGroup LJIIJ;
    public final CompositeDisposable LJIIJJI;
    public Map<String, String> LJIIL;
    public long LJIILIIL;

    @Override // X.C07DV
    public final void LJFF() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
    public final Integer LJII() {
        return null;
    }

    @Override // X.InterfaceC1868607Dl
    public final void onRecycle() {
        this.LJ = true;
    }

    @Override // X.InterfaceC1868607Dl
    public final ElementType LJ() {
        return this.LIZLLL;
    }

    public final DataCenter LJIIIZ() {
        return this.LIZJ.getDataCenter();
    }

    @Override // X.C07DV
    public final void release() {
        this.LJ = false;
        this.LJIIL = null;
        this.LJIILIIL = 0L;
        this.LJIIJJI.clear();
    }

    public final Room LJIIJ() {
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZ = this.LIZJ.LIZ();
        if (roomContextLIZ != null && (room = roomContextLIZ.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    public final void LJIILL() {
        String labels;
        if (System.currentTimeMillis() - this.LJIILIIL >= 2000) {
            this.LJIILIIL = System.currentTimeMillis();
            Room roomLJIIJ = LJIIJ();
            if (roomLJIIJ != null) {
                long id = roomLJIIJ.getId();
                Room roomLJIIJ2 = LJIIJ();
                if (roomLJIIJ2 != null) {
                    labels = roomLJIIJ2.getLabels();
                } else {
                    labels = null;
                }
                GenerateApiMap generateApiMap = new GenerateApiMap();
                generateApiMap.putIfNotNull("target_id", String.valueOf(C1HO5.LIZ("chat_merge")));
                generateApiMap.putIfNotNull("share_type", String.valueOf(1));
                generateApiMap.putIfNotNull("common_label_list", String.valueOf(labels));
                HashMap<String, String> map = generateApiMap.getMap();
                C1713006gX.LIZLLL().getClass();
                Observable<C941030aUE<ShareReportResult>> observableSendShare = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).sendShare(id, map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ObservableSource observableSourceCompose = observableSendShare.compose(new C945080aal());
                final RoomContext roomContextLIZ = this.LIZJ.LIZ();
                final DataCenter dataCenterLJIIIZ = LJIIIZ();
                observableSourceCompose.subscribe(new Observer<C941030aUE<ShareReportResult>>() { // from class: X.05vV
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendShare error: ");
                        sb.append(e.getMessage());
                        ALogger.e("MoreMixSharePanel", StringBuilderCache.release(sb));
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        InterfaceC1702306eo<CompositeDisposable> interfaceC1702306eoOl1;
                        CompositeDisposable value;
                        Intrinsics.checkNotNullParameter(d, "d");
                        RoomContext roomContext = roomContextLIZ;
                        if (roomContext != null && (interfaceC1702306eoOl1 = roomContext.ol1()) != null && (value = interfaceC1702306eoOl1.getValue()) != null) {
                            value.add(d);
                        }
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(C941030aUE<ShareReportResult> c941030aUE) {
                        Room value;
                        DataCenter dataCenter;
                        IMessageManager iMessageManager;
                        InterfaceC1162204Zt<Room> room;
                        C941030aUE<ShareReportResult> t2 = c941030aUE;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        RoomContext roomContext = roomContextLIZ;
                        if (roomContext != null && (room = roomContext.getRoom()) != null) {
                            value = room.getValue();
                        } else {
                            value = null;
                        }
                        ShareReportResult shareReportResult = t2.data;
                        if (shareReportResult != null && shareReportResult.getDeltaIntimacy() > 0 && value != null && (dataCenter = dataCenterLJIIIZ) != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
                            iMessageManager.insertMessage(C2572909vw.LJ(value.getId(), shareReportResult.getDisplayText(), roomContextLIZ.getUser().getValue()), true);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1821506y2(InterfaceC1822806yF session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZJ = session;
        this.LIZLLL = ElementType.ShareIM;
        this.LJIIJJI = new CompositeDisposable();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
    public final View LJI(ViewGroup parent) throws Throwable {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3f96, parent, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x3q);
        } else {
            viewGroup = null;
        }
        this.LJIIJ = viewGroup;
        if (viewGroup != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tg7)) != null) {
            Intrinsics.checkNotNull(layoutInflaterFrom);
            int iLJJI = C1621630sBy.LJJI() - UtilityKotlinExtentionsKt.LJIIJ(10);
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(68);
            int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(12);
            int i = (int) (((iLJJI + iLJIIJ2) / (iLJIIJ + iLJIIJ2)) + 1.0d);
            for (int i2 = 0; i2 < i; i2++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3f97, viewGroup2, true);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
    public final void LJIIIIZZ(View elementView) {
        Intrinsics.checkNotNullParameter(elementView, "elementView");
        if (this.LJFF == null) {
            this.LJFF = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(elementView, R.id.x2w);
        }
        if (this.LJI == null) {
            this.LJI = (ViewGroup) this.LIZJ.LIZIZ(R.id.lb9);
        }
        if (this.LJII == null) {
            this.LJII = this.LIZJ.LIZIZ(R.id.lcf);
        }
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = this.LIZJ.LIZIZ(R.id.lb__res_0x7f0a4d2b);
        }
        if (this.LJIIIZ == null) {
            this.LJIIIZ = this.LIZJ.LIZIZ(R.id.rj__res_0x7f0a7434);
        }
    }

    @Override // X.C07DV
    public final void LIZJ(InterfaceC1867507Da interfaceC1867507Da) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int id;
        C078W c078wLJIILIIL;
        final C1819606xj c1819606xj;
        Single singleJust;
        Disposable disposableSubscribe;
        C07DT model = (C07DT) interfaceC1867507Da;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!this.LJ && (viewGroup = this.LJFF) != null && (viewGroup2 = this.LJI) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            Activity activityLIZ = C1295704vQ.LIZ(viewGroup.getContext());
            if (activityLIZ != null && (id = (int) ToolbarButton.IM_LIST_VIRTUAL.getId()) != -1) {
                ArrayList<T> arrayList = model.LIZIZ;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((InterfaceC1825806yj) it.next()).getButton().h));
                }
                if (arrayList2.contains(Integer.valueOf(id))) {
                    C078W c078wLJIILIIL2 = C1673506aA.LIZJ().LJIILIIL(ToolbarButton.SHARE);
                    String bcmChainInfo = null;
                    if (!(c078wLJIILIIL2 instanceof C1819606xj) || (c1819606xj = (C1819606xj) c078wLJIILIIL2) == null) {
                        C078V c078vLJFF = C1673506aA.LJFF();
                        if ((c078vLJFF instanceof C078V) && c078vLJFF != null) {
                            c078wLJIILIIL = c078vLJFF.LJIILIIL(ToolbarButton.SHARE);
                        } else {
                            c078wLJIILIIL = null;
                        }
                        if (!(c078wLJIILIIL instanceof C1819606xj) || (c1819606xj = (C1819606xj) c078wLJIILIIL) == null) {
                            ALogger.e("MoreMixSharePanel", "IM toolbarShareBehavior is null");
                            return;
                        }
                    }
                    RoomContext roomContext = c1819606xj.f;
                    if (roomContext != null) {
                        c1819606xj.a = roomContext.getRoom().getValue();
                        c1819606xj.d = c1819606xj.f.getUser().getValue();
                    }
                    Room room = c1819606xj.a;
                    if (room == null) {
                        singleJust = Single.error(new Exception("room is null"));
                    } else {
                        final C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(room);
                        if (C1790306t0.LIZ.getValue().booleanValue()) {
                            bcmChainInfo = ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).getBcmChainInfo();
                        }
                        String str = (String) c1819606xj.i.get("log_action_type", "");
                        final HashMap map = new HashMap();
                        if (C1819606xj.LIZ()) {
                            singleJust = C1789606st.LIZ(DataCenterExtensionsKt.room(c1819606xj.i).getId(), DataCenterExtensionsKt.room(c1819606xj.i).getOwnerUserIdString(), bcmChainInfo, c1819606xj.a.lifeShareId, "livebroadcasting", LiveRoomEventParamUtils.getLiveRoomEnterMethod(), LiveRoomEventParamUtils.getLiveRoomEnterFromMerge(), str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).onErrorReturn(new AFunctionS230S0000000_3(2)).doOnSuccess(new AConsumerS269S0200000_3(map, c20675715oeBuildUponRoom, 12)).map(new Function() { // from class: X.06xx
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj) {
                                    C1819606xj c1819606xj2 = c1819606xj;
                                    C20675715oe c20675715oe = c20675715oeBuildUponRoom;
                                    c1819606xj2.LJ(c20675715oe, map);
                                    return c20675715oe.LIZ();
                                }
                            });
                        } else {
                            c1819606xj.LJ(c20675715oeBuildUponRoom, map);
                            singleJust = Single.just(c20675715oeBuildUponRoom.LIZ());
                        }
                    }
                    if (singleJust != null && (disposableSubscribe = singleJust.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS118S0400000_42(this, activityLIZ, viewGroup, viewGroup2, 0), 393), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(407), 393))) != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIJJI);
                    }
                }
            }
        }
    }

    public final void LJIILJJIL(List<? extends InterfaceC1821606y3> list) throws JSONException {
        String idString;
        IUser iUserAuthor;
        String idString2;
        Long lValueOf;
        IUser iUserAuthor2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long lValueOf2 = null;
        if (list.isEmpty()) {
            LJIIJJI(C1822006y7.LIZ(LJIIJ(), null), this.LJIIL);
        } else {
            for (InterfaceC1821606y3 interfaceC1821606y3 : list) {
                linkedHashMap.clear();
                String str = "";
                if (interfaceC1821606y3 instanceof InterfaceC1821806y5) {
                    InterfaceC1821806y5 interfaceC1821806y5 = (InterfaceC1821806y5) interfaceC1821606y3;
                    String id = interfaceC1821806y5.getId();
                    if (id != null) {
                        str = id;
                    }
                    linkedHashMap.put("to_user_id", str);
                    linkedHashMap.putAll(C1822006y7.LIZ(LJIIJ(), interfaceC1821806y5.getId()));
                } else if (interfaceC1821606y3 instanceof InterfaceC1821706y4) {
                    String conversationId = ((InterfaceC1821706y4) interfaceC1821606y3).getConversationId();
                    if (conversationId != null) {
                        str = conversationId;
                    }
                    linkedHashMap.put("conversation_id", str);
                    linkedHashMap.putAll(C1822006y7.LIZ(LJIIJ(), null));
                }
                LJIIJJI(linkedHashMap, this.LJIIL);
            }
        }
        if (DouPlusUtil.LIZJ(LJIIIZ())) {
            JSONObject jSONObject = new JSONObject();
            try {
                Room roomLJIIJ = LJIIJ();
                if (roomLJIIJ != null && (iUserAuthor2 = roomLJIIJ.author()) != null) {
                    idString2 = iUserAuthor2.getIdString();
                } else {
                    idString2 = null;
                }
                jSONObject.put("anchor_id", idString2);
                Room roomLJIIJ2 = LJIIJ();
                if (roomLJIIJ2 != null) {
                    lValueOf = Long.valueOf(roomLJIIJ2.getId());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("room_id", String.valueOf(lValueOf));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.morepanel.bu.el.AudienceShareIMElement", "logLiveAdShare", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C18452074l.LJFF(jSONObject);
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            if (iLiveDouPlusService != null) {
                Mob.Extra extraObtain = Mob.Extra.obtain();
                extraObtain.putAdExtra(jSONObject);
                extraObtain.putAll(DouPlusUtil.LJ(LJIIIZ()));
                iLiveDouPlusService.logEvent(true, "live_ad", "live_share", extraObtain.map());
            }
        }
        if (DouPlusUtil.LIZLLL(LJIIIZ())) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                Room roomLJIIJ3 = LJIIJ();
                if (roomLJIIJ3 != null && (iUserAuthor = roomLJIIJ3.author()) != null) {
                    idString = iUserAuthor.getIdString();
                } else {
                    idString = null;
                }
                jSONObject2.put("anchor_id", idString);
                Room roomLJIIJ4 = LJIIJ();
                if (roomLJIIJ4 != null) {
                    lValueOf2 = Long.valueOf(roomLJIIJ4.getId());
                }
                jSONObject2.put("room_id", String.valueOf(lValueOf2));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.to.morepanel.bu.el.AudienceShareIMElement", "logLiveAdShare", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            C18452074l.LJFF(jSONObject2);
            ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            if (iLiveDouPlusService2 != null) {
                Mob.Extra extraObtain2 = Mob.Extra.obtain();
                extraObtain2.putAdExtra(jSONObject2);
                extraObtain2.putAll(DouPlusUtil.LJFF(LJIIIZ()));
                iLiveDouPlusService2.logEvent(true, "live_ad", "live_share", extraObtain2.map());
            }
        }
    }

    public final void LJIIJJI(Map map, Map map2) {
        boolean zAreEqual;
        Object obj;
        Object obj2;
        HashMap map3 = new HashMap();
        map3.putAll(map);
        map3.put("share_platform", "chat_merge");
        if (TextUtils.equals("chat_merge", "share_to_story")) {
            map3.put("share_platform", "share_to_diary");
        }
        map3.put("is_pyramid_sale", "0");
        map3.put("type", "link");
        map3.put("share_type", "link");
        map3.put("request_page", "live_room");
        DataCenter dataCenter = this.LIZJ.getDataCenter();
        if (dataCenter != null) {
            Boolean bool = Boolean.TRUE;
            zAreEqual = Intrinsics.areEqual(dataCenter.get("data_is_portrait", (String) bool), bool);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        if (!C07NN.LIZLLL(LJIIIZ()).ch()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map3.put("is_paidlive", obj2);
        map3.put("watch_paidlive_status", C07NN.LIZLLL(LJIIIZ()).LIZJ().LJIIJ(LJIIIZ()));
        map3.put("is_from_shopping_guide", "0");
        map3.put("shopping_guide_id", "");
        map3.put("is_vr_machine", VrUtils.LJIIJJI(LJIIIZ()));
        map3.put("room_orientation", obj);
        if (map2 != null) {
            HashMap map4 = (HashMap) map2;
            if (map4.containsKey("locallife_live_params")) {
                String str = (String) map4.get("locallife_live_params");
                Room roomLJIIJ = LJIIJ();
                HashMap map5 = new HashMap();
                if (str != null && str.length() != 0) {
                    if (roomLJIIJ != null) {
                        try {
                            map5.put("life_share_id", roomLJIIJ.lifeShareId);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.morepanel.bu.el.AudienceShareIMElement", "gloclifshp", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    String strOptString = new JSONObject(str).optString("share_info");
                    if (!TextUtils.isEmpty(strOptString)) {
                        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
                        if (iLiveShareService != null) {
                            Intrinsics.checkNotNull(strOptString);
                            Map<String, String> localLifeShareParams = iLiveShareService.getLocalLifeShareParams(strOptString);
                            if (localLifeShareParams != null && !localLifeShareParams.isEmpty()) {
                                map5.putAll(localLifeShareParams);
                            }
                        }
                    }
                }
                map3.putAll(map5);
            }
        }
        map3.put("enter_from", "share_panel");
        C2359291HGy.LIZLLL().sendLog("share", map3, new C274780Aj3(), Room.class, LiveAdLog.inst());
    }

    public static void LJIIL(LiveIMShareContactType liveIMShareContactType, InterfaceC1821606y3 interfaceC1821606y3, boolean z) {
        int i = C1822406yB.LIZ[liveIMShareContactType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJIILIIL(null, null, false, null, true);
                    return;
                }
                return;
            }
            LJIILIIL(null, null, true, null, false);
            return;
        }
        if (interfaceC1821606y3 instanceof InterfaceC1821806y5) {
            LJIILIIL(((InterfaceC1821806y5) interfaceC1821606y3).getId(), Boolean.valueOf(z), false, null, false);
        } else {
            if (!(interfaceC1821606y3 instanceof InterfaceC1821706y4)) {
                return;
            }
            LJIILIIL(null, Boolean.valueOf(z), false, ((InterfaceC1821706y4) interfaceC1821606y3).getConversationId(), false);
        }
    }

    public static void LJIILIIL(String str, Boolean bool, boolean z, String str2, boolean z2) {
        Object obj;
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("to_user_id", str);
        }
        if (str2 != null) {
            linkedHashMap.put("conversation_id", str2);
        }
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                str3 = "select";
            } else {
                str3 = "cancel";
            }
            linkedHashMap.put("after_status", str3);
        }
        String str4 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_more_click", obj);
        if (!z2) {
            str4 = "0";
        }
        linkedHashMap.put("is_recent_click", str4);
        C2359291HGy.LIZLLL().sendLog("livesdk_share_panel_head_click", linkedHashMap, Room.class, C274780Aj3.class);
    }
}
