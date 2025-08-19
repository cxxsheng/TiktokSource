package com.bytedance.android.live.liveinteract.voicechat.match.viewmodel;

import X.AbstractC19783912Ly;
import X.C0C58;
import X.C0Q6W;
import X.C12M5;
import X.C1627510sLS;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312780C7t;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.FastMatchV2ResultItem;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.voicechat.api.ChatApi;
import com.bytedance.android.live.liveinteract.voicechat.match.logger.ChatMatchFailReason;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchData;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.config.LiveFastMatchConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS0S0211100_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class ChatMatchViewModel extends C1627510sLS {
    public static final String x = ChatMatchViewModel.class.getSimpleName();
    public final DataCenter b;
    public final List<FastMatchV2ResultItem> c;
    public final MutableLiveData<IFastMatchData> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Integer> g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<Integer> i;
    public final MutableLiveData<IText> j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public IRoom f5970m;
    public boolean n;
    public boolean o;
    public final long p;
    public boolean q;
    public long r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f5971t;
    public Disposable u;
    public boolean v;
    public final CompositeDisposable w;

    public final void release() {
        CompositeDisposable compositeDisposable = this.w;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.d.setValue(null);
        this.g.setValue(null);
        this.e.setValue(Boolean.FALSE);
        ((ArrayList) this.c).clear();
    }

    public final void al1() {
        IRoom value;
        long id;
        JSONArray jSONArray = new JSONArray();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        CompositeDisposable compositeDisposable = this.w;
        if (compositeDisposable != null) {
            LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
            String string = jSONArray.toString();
            if (value != null) {
                id = value.getId();
            } else {
                id = 0;
            }
            Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = linkAudienceApi.getAudienceSettings(string, id);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(audienceSettings.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 207), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(148), 207)), compositeDisposable);
        }
    }

    public final void el1() {
        CompositeDisposable compositeDisposable;
        CompositeDisposable compositeDisposable2;
        Disposable disposable = this.u;
        if (disposable != null && (compositeDisposable2 = this.w) != null) {
            compositeDisposable2.remove(disposable);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        int guideAutoHideDuration = ((LiveFastMatchConfig) C0Q6W.LLD.getValue(null, C0Q6W.LIZ[98])).getGuideAutoHideDuration();
        intRef.element = guideAutoHideDuration;
        if (guideAutoHideDuration <= 0) {
            return;
        }
        Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(1L, 1L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableLIZIZ.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(intRef, this, 47), 207));
        this.u = disposableSubscribe;
        if (disposableSubscribe != null && (compositeDisposable = this.w) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public final void dl1(boolean z) {
        this.o = z;
        this.f.setValue(Boolean.TRUE);
    }

    public ChatMatchViewModel(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        this.c = new ArrayList();
        this.d = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.e = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.f = mutableLiveData2;
        this.g = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(bool);
        this.h = mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(0);
        this.i = mutableLiveData4;
        MutableLiveData<IText> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(null);
        this.j = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        mutableLiveData6.setValue(bool);
        this.k = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        mutableLiveData7.setValue(bool);
        this.l = mutableLiveData7;
        this.p = 3L;
        this.q = true;
        this.w = new CompositeDisposable();
    }

    public final void Zk1(IRoom room) {
        int iLJ;
        Intrinsics.checkNotNullParameter(room, "room");
        if (C309430Bxq.LJ() != 0) {
            iLJ = C309430Bxq.LJ();
        } else {
            iLJ = 5;
        }
        CompositeDisposable compositeDisposable = this.w;
        if (compositeDisposable != null) {
            Single<C12M5<IGetUserWaitingRankResult>> userWaitingRankPosition = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getUserWaitingRankPosition(room.getId(), C0C58.LJIIL().getChannelId(), iLJ, 1);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(userWaitingRankPosition.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 428), 207), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(146), 207)), compositeDisposable);
        }
    }

    public final void bl1(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        CompositeDisposable compositeDisposable = this.w;
        if (compositeDisposable != null) {
            Single<C12M5<IPrepareApplyResult>> singlePrepareApply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApply(room.getId(), 4, 2, ChatMatchWidget.r ? 1 : 0);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(singlePrepareApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 429), 207), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, room, 46), 207)), compositeDisposable);
        }
    }

    public final void cl1(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        CompositeDisposable compositeDisposable = this.w;
        if (compositeDisposable != null) {
            Single<AbstractC19783912Ly> singlePrepareApplyCancel = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApplyCancel(room.getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(singlePrepareApplyCancel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 430), 207), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 431), 207)), compositeDisposable);
        }
    }

    public final void fl1(final int i, final IRoom iRoom, final boolean z) {
        CompositeDisposable compositeDisposable;
        CompositeDisposable compositeDisposable2;
        this.f5970m = iRoom;
        this.h.setValue(Boolean.valueOf(z));
        this.i.setValue(Integer.valueOf(i));
        if (iRoom != null) {
            this.e.setValue(Boolean.TRUE);
            Disposable disposable = this.f5971t;
            if (disposable != null && (compositeDisposable2 = this.w) != null) {
                compositeDisposable2.remove(disposable);
            }
            this.q = true;
            this.r = System.currentTimeMillis();
            Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(1L, 2L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableLIZIZ.compose(new C945080aal()).subscribe(new Consumer() { // from class: X.0Bn2
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    if (((Long) obj).longValue() >= ((Number) C0Q6W.k1.getValue(null, C0Q6W.LIZ[346])).longValue()) {
                        ChatMatchViewModel chatMatchViewModel = this.a;
                        chatMatchViewModel.e.setValue(Boolean.FALSE);
                        CompositeDisposable compositeDisposable3 = chatMatchViewModel.w;
                        if (compositeDisposable3 != null) {
                            compositeDisposable3.clear();
                        }
                        new C302750Bn4(iRoom).LIZIZ(C302890BnI.LIZIZ(Boolean.valueOf(z), Integer.valueOf(i)).getValue(), ChatMatchFailReason.NO_MATCH.getValue());
                        return;
                    }
                    ChatMatchViewModel chatMatchViewModel2 = this.a;
                    IRoom iRoom2 = iRoom;
                    boolean z2 = z;
                    final int i2 = i;
                    chatMatchViewModel2.getClass();
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    CompositeDisposable compositeDisposable4 = chatMatchViewModel2.w;
                    if (compositeDisposable4 == null) {
                        return;
                    }
                    Single<C12M5<IFastMatchData>> singleFastMatch = ((ChatApi) LiveClient.get().getService(ChatApi.class)).fastMatch(iRoom2.getId(), KtExtFunsKt.parseLong(iRoom2.getOwnerUserIdString()), iRoom2.getOwnerUserIdString(), chatMatchViewModel2.q, z2, i2);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    RxUtilKt.LIZIZ(singleFastMatch.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S0211100_6(i2, jCurrentTimeMillis, chatMatchViewModel2, iRoom2, z2, 1), 207), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel$fastMatch$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                            int i3 = i2;
                            long j = jCurrentTimeMillis;
                            talkRoomBusinessFullLinkMonitor.getClass();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("match_type", C312780C7t.LIZJ(i3));
                            jSONObject.put("match_scene", "fast_match");
                            TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.FastMatchApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), th, jSONObject);
                            return Unit.INSTANCE;
                        }
                    }, 207)), compositeDisposable4);
                }
            }, new Consumer() { // from class: X.04Yd
                @Override // io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                }
            });
            this.f5971t = disposableSubscribe;
            if (disposableSubscribe != null && (compositeDisposable = this.w) != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }
}
