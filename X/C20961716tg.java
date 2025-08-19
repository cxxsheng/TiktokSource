package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS0S0400100_43;
import Y.AObjectS2S0200100_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenuelink.connect.ConnectDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20961716tg implements InterfaceC20962716tq, InterfaceC20961816th {
    public final ConnectDataContext LIZ;
    public final InterfaceC20961616tf LIZIZ;
    public final InterfaceC1641580si9 LIZJ;
    public C17GG LIZLLL;
    public final CompositeDisposable LJ;
    public final HashMap<String, Disposable> LJFF;
    public final IRoom LJI;
    public final C20943016qf LJII;

    @Override // X.InterfaceC20962716tq
    public final void LIZ(InterfaceC1638720sdX interfaceC1638720sdX) {
        LJIIJ(interfaceC1638720sdX, true);
    }

    @Override // X.InterfaceC20961816th
    public final void LJI(ILinkerMessage linkerMessage) {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        LJIIJ((InterfaceC1638720sdX) linkerMessage.castToOrNull(ILinkerMessage.class), false);
    }

    public final void LJIIIZ(InterfaceC20945616r5 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        C20943016qf c20943016qf = this.LJII;
        c20943016qf.getClass();
        if (!c20943016qf.LIZIZ.contains(filter)) {
            c20943016qf.LIZIZ.add(filter);
        }
    }

    public final void LJIIJJI(C20942616qb filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        C20943016qf c20943016qf = this.LJII;
        c20943016qf.getClass();
        if (!c20943016qf.LIZIZ.contains(filter)) {
            c20943016qf.LIZIZ.remove(filter);
        }
    }

    @Override // X.InterfaceC20961816th
    public final void LJ(C20961916ti params) {
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20988416xz interfaceC20988416xzLIZ = C20962316tm.LIZ(InterfaceC20988416xz.LIZ);
        long j = params.LIZIZ;
        String str = params.LIZJ;
        String str2 = params.LIZLLL;
        C20987316xo c20987316xo = (C20987316xo) interfaceC20988416xzLIZ;
        Observable observableLJIIIIZZ = c20987316xo.LJIIIIZZ(params.LIZ, j, params.LJFF, str, str2, params.LJ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ.add(observableLJIIIIZZ.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 5), 24), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 6), 25)));
    }

    @Override // X.InterfaceC20961816th
    public final void LJIIIIZZ(C20986916xk params, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZLLL(params, null, null, map);
    }

    @Override // X.InterfaceC20961816th
    public final void LIZIZ(C20987616xr params, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<ExtraResponse<IAnchorApplyData, Extra>> observableLIZJ = ((C20987316xo) C20962316tm.LIZ(InterfaceC20988416xz.LIZ)).LIZJ(params.LIZIZ(), map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ.add(observableLIZJ.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 1), 18), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 2), 21)));
    }

    @Override // X.InterfaceC20961816th
    public final void LIZJ(final C20987116xm params, Map<String, String> map) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20961616tf interfaceC20961616tf = this.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.LLLLLZIL(params);
        }
        T value = this.LIZ.g.getValue();
        final boolean z = true;
        if (value != 0) {
            z = true ^ (value instanceof C20951016rx);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<ExtraResponse<ILinkReplyResultBridge, Extra>> observableLJIIJJI = ((C20987316xo) C20962316tm.LIZ(InterfaceC20988416xz.LIZ)).LJIIJJI(params.LIZ(), map);
        if (observableLJIIJJI != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableLJIIJJI.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16qr
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws JSONException {
                    ILinkReplyResultBridge iLinkReplyResultBridge;
                    ILinkReplyResult iLinkReplyResult;
                    String str;
                    C20961716tg c20961716tg = this.a;
                    C20987116xm params2 = params;
                    long j = jCurrentTimeMillis;
                    boolean z2 = z;
                    ExtraResponse extraResponse = (ExtraResponse) obj;
                    if (extraResponse != null && (iLinkReplyResultBridge = (ILinkReplyResultBridge) extraResponse.LIZJ) != null && (iLinkReplyResult = (ILinkReplyResult) iLinkReplyResultBridge.castTo(ILinkReplyResult.class)) != null) {
                        InterfaceC20961616tf interfaceC20961616tf2 = c20961716tg.LIZIZ;
                        if (interfaceC20961616tf2 != null) {
                            interfaceC20961616tf2.R(params2, iLinkReplyResult, j);
                        }
                        C20943016qf c20943016qf = c20961716tg.LJII;
                        int i = extraResponse.LIZ;
                        c20943016qf.getClass();
                        Intrinsics.checkNotNullParameter(params2, "params");
                        if (!C20936616pd.LJFF().LIZ("linkmic/reply/")) {
                            int iLIZ = C20952616sD.LIZ(params2.LIZ, params2.LIZIZ);
                            LiveTracingMonitorKt.EventModule eventModuleLIZ = LiveTracingMonitorKt.LIZ(iLIZ);
                            JSONObject jSONObject = new JSONObject();
                            c20943016qf.LJIIZILJ(jSONObject, iLIZ, eventModuleLIZ);
                            Iterator<InterfaceC20945616r5> it = c20943016qf.LIZIZ.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                InterfaceC20945616r5 next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.LIZ(params2, iLinkReplyResult, j, jSONObject);
                            }
                            BaseMonitor.LJIILIIL(jSONObject, "duration", System.currentTimeMillis() - j);
                            BaseMonitor.LJIILJJIL(jSONObject, "server_api_name", "linkmic/reply/");
                            BaseMonitor.LJIIL(jSONObject, "reply_type", params2.LJ);
                            BaseMonitor.LJIIL(jSONObject, "request_type", i);
                            if (z2) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            BaseMonitor.LJIILJJIL(jSONObject, "from_status", str);
                            BaseMonitor.LJIIL(jSONObject, "to_biz_type", iLinkReplyResult.getToBizType());
                            HashMap map2 = new HashMap();
                            map2.put("server_api_name", "linkmic/reply/");
                            map2.put("android_event_key", "linkmic/reply/");
                            C20936616pd.LJFF().LIZLLL("ttlive_interact_server_api_call", eventModuleLIZ, map2, jSONObject, params2.LIZJ);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 0), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 0), 14))) != null) {
                this.LJ.add(disposableSubscribe);
            }
        }
    }

    @Override // X.InterfaceC20961816th
    public final void LJFF(C20962016tj params, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20961616tf interfaceC20961616tf = this.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.LLLL(params, jCurrentTimeMillis);
        }
        Observable<ExtraResponse<Object, Extra>> observableLIZLLL = ((C20987316xo) C20962316tm.LIZ(InterfaceC20988416xz.LIZ)).LIZLLL(params.LIZIZ(), map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ.add(observableLIZLLL.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 7), 26), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 8), 1)));
    }

    @Override // X.InterfaceC20961816th
    public final void LJII(C20987816xt params, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<ExtraResponse<IAnchorPermitData, Extra>> observableLJIIIZ = ((C20987316xo) C20962316tm.LIZ(InterfaceC20988416xz.LIZ)).LJIIIZ(params.LIZ(), map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ.add(observableLJIIIZ.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 4), 20), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, params, jCurrentTimeMillis, 3), 23)));
    }

    public final void LJIIJ(InterfaceC1638720sdX interfaceC1638720sdX, boolean z) {
        String toUid;
        T value = this.LIZ.g.getValue();
        boolean z2 = true;
        if (value != 0) {
            z2 = true ^ (value instanceof C20951016rx);
        }
        if (interfaceC1638720sdX instanceof ILinkerMessageBridge) {
            ILinkerMessage iLinkerMessage = (ILinkerMessage) ((ILinkerMessageBridge) interfaceC1638720sdX).castTo(ILinkerMessage.class);
            int scene = (int) iLinkerMessage.getScene();
            int type = (int) iLinkerMessage.getType();
            if (type != 3) {
                if (type != 4) {
                    if (type != 5 && type != 8) {
                        if (type != 9 && type != 14) {
                            return;
                        }
                        InterfaceC20961616tf interfaceC20961616tf = this.LIZIZ;
                        if (interfaceC20961616tf != null) {
                            interfaceC20961616tf.b0(iLinkerMessage);
                        }
                        if (!z) {
                            return;
                        }
                        C20943016qf.LJJI(this.LJII, scene, iLinkerMessage, iLinkerMessage.getLinkerId(), type, System.currentTimeMillis(), z2, 192);
                        return;
                    }
                    ILinkerReplyContent reply = iLinkerMessage.getReply();
                    if (reply != null && (toUid = reply.getToUid()) != null) {
                        Disposable disposable = this.LJFF.get(toUid);
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        this.LJFF.remove(toUid);
                    }
                    InterfaceC20961616tf interfaceC20961616tf2 = this.LIZIZ;
                    if (interfaceC20961616tf2 != null) {
                        interfaceC20961616tf2.W(iLinkerMessage);
                    }
                    if (!z) {
                        return;
                    }
                    C20943016qf.LJJI(this.LJII, scene, iLinkerMessage, iLinkerMessage.getLinkerId(), type, System.currentTimeMillis(), z2, 192);
                    return;
                }
                InterfaceC20961616tf interfaceC20961616tf3 = this.LIZIZ;
                if (interfaceC20961616tf3 != null) {
                    interfaceC20961616tf3.U(iLinkerMessage);
                }
                if (!z) {
                    return;
                }
                C20943016qf.LJJI(this.LJII, scene, iLinkerMessage, iLinkerMessage.getLinkerId(), type, System.currentTimeMillis(), z2, 192);
                return;
            }
            InterfaceC20961616tf interfaceC20961616tf4 = this.LIZIZ;
            if (interfaceC20961616tf4 != null) {
                interfaceC20961616tf4.V(iLinkerMessage);
            }
            if (!z) {
                return;
            }
            C20943016qf.LJJI(this.LJII, scene, iLinkerMessage, iLinkerMessage.getLinkerId(), type, System.currentTimeMillis(), z2, 192);
        }
    }

    public C20961716tg(DataCenter dataCenter, ConnectDataContext connectDataContext, C20957216sx c20957216sx) {
        IRoom room;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(connectDataContext, "connectDataContext");
        this.LIZ = connectDataContext;
        this.LIZIZ = c20957216sx;
        InterfaceC15980067j.LJJLIL.getClass();
        this.LIZJ = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.LJ = new CompositeDisposable();
        this.LJFF = new HashMap<>();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.getRoom();
        } else {
            room = null;
        }
        this.LJI = room;
        this.LJII = new C20943016qf(room);
    }

    @Override // X.InterfaceC20961816th
    public final Disposable LIZLLL(C20986916xk params, Function1<? super C20986916xk, Unit> function1, Function1<? super C20986916xk, Unit> function12, Map<String, String> map) {
        long channelId;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20961616tf interfaceC20961616tf = this.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.LLILZLL(params);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20936616pd.LIZIZ();
        if (interfaceC20938316puLIZIZ != null) {
            channelId = interfaceC20938316puLIZIZ.getChannelId();
        } else {
            channelId = 0;
        }
        Disposable disposableEmpty = Disposables.empty();
        Intrinsics.checkNotNullExpressionValue(disposableEmpty, "empty(...)");
        Observable<ExtraResponse<ILinkInviteResultBridge, Extra>> observableLJI = ((C20987316xo) C20962316tm.LIZ(InterfaceC20988416xz.LIZ)).LJI(params.LIZIZ(channelId), map);
        if (observableLJI != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableLJI.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S0400100_43(disposableEmpty, function1, jCurrentTimeMillis, params, this, 0), 2), new AConsumerS130S0100000_43((Object) new AObjectS0S0400100_43(disposableEmpty, function12, jCurrentTimeMillis, params, this, 1), 5))) != null) {
                this.LJ.add(disposableSubscribe);
            }
        }
        return disposableEmpty;
    }
}
