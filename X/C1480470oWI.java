package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS94S0100000_6;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.api.DecorationApi;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.utils.LiveStickerTtfUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.DecorationDetail;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* renamed from: X.0oWI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480470oWI extends AbstractC1480480oWJ implements WeakHandler.IHandler, OnMessageListener {
    public final WeakHandler e;
    public final long f;
    public String g;
    public String h;
    public boolean i;
    public final C1448540ngn j;
    public C1480460oWH k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f3388m;
    public Disposable n;
    public Disposable o;
    public boolean p;
    public final DecorationDetail q;

    @Override // X.AbstractC1480480oWJ, X.C06GX
    /* renamed from: LJJJLZIJ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1480500oWL getViewInterface() {
        return (InterfaceC1480500oWL) super.getViewInterface();
    }

    @Override // X.AbstractC1480480oWJ, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        Disposable disposable = this.f3388m;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.o;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.n;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    public final void LJJJLL() {
        C1448540ngn c1448540ngn = this.j;
        c1448540ngn.getClass();
        c1448540ngn.LIZ = SystemClock.uptimeMillis();
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<C941030aUE<C1480460oWH>> roomDecorationListV2 = ((DecorationApi) LiveClient.get().getService(DecorationApi.class)).getRoomDecorationListV2(this.f);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.n = roomDecorationListV2.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30(this, 467), new AConsumerS117S0100000_30(this, 468));
    }

    @Override // X.AbstractC1480480oWJ, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final /* bridge */ /* synthetic */ void attachView(InterfaceC1530705sE interfaceC1530705sE) {
        attachView((InterfaceC1480510oWM) interfaceC1530705sE);
    }

    public static int LJJJLIIL(RoomDecoration roomDecoration) {
        if (roomDecoration != null && roomDecoration.getMaxLength() > 0) {
            return roomDecoration.getMaxLength();
        }
        return 8;
    }

    @Override // X.AbstractC1480480oWJ, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    public final /* bridge */ /* synthetic */ void attachView(IWidget iWidget) {
        attachView((InterfaceC1480510oWM) iWidget);
    }

    @Override // X.AbstractC1480480oWJ
    /* renamed from: LJJJJL */
    public final void attachView(InterfaceC1480510oWM interfaceC1480510oWM) {
        super.attachView(interfaceC1480510oWM);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.REMIND.getIntType(), this);
        }
        LJJJLL();
    }

    public final String LJJJJZI(RoomDecoration roomDecoration) {
        if (!TextUtils.isEmpty(this.g)) {
            return this.g;
        }
        if (roomDecoration != null) {
            return roomDecoration.getContent();
        }
        return "";
    }

    public final void LJJL(DecorationTextAuditResult decorationTextAuditResult) {
        if (getViewInterface() != null) {
            String auditNotPassWarnText = decorationTextAuditResult.getAuditNotPassWarnText();
            if (TextUtils.isEmpty(auditNotPassWarnText)) {
                int auditStatus = decorationTextAuditResult.getAuditStatus();
                if (auditStatus != 31) {
                    if (auditStatus == 34) {
                        auditNotPassWarnText = LJJJJLI(R.string.__res_0x7f119509);
                    }
                } else {
                    auditNotPassWarnText = LJJJJLI(R.string.__res_0x7f119507);
                }
            }
            if (!TextUtils.isEmpty(auditNotPassWarnText)) {
                getViewInterface().showToast(auditNotPassWarnText);
            }
        }
    }

    public final void LJJJZ(C1480460oWH c1480460oWH) {
        List<C262390A9y> listLJFF;
        if (getViewInterface() == null) {
            return;
        }
        this.k = c1480460oWH;
        getViewInterface().hI0(c1480460oWH);
        C1480460oWH c1480460oWH2 = this.k;
        if ((c1480460oWH2 == null || c1480460oWH2.LJIIIZ()) && c1480460oWH != null) {
            this.g = c1480460oWH.LIZJ();
        } else {
            this.g = "";
            this.p = false;
        }
        DecorationDetail decorationDetail = this.q;
        if (decorationDetail != null && ((decorationDetail.getTextDecoration() != null || this.q.getImageDecoration() != null) && TextUtils.equals(this.l, "activity_auto_create"))) {
            getViewInterface().p51(this.q);
        } else {
            DecorationDetail decorationDetail2 = new DecorationDetail();
            if (c1480460oWH != null) {
                RoomDecoration roomDecorationLJ = c1480460oWH.LJ();
                RoomDecoration roomDecorationLIZLLL = c1480460oWH.LIZLLL();
                if (roomDecorationLJ != null) {
                    decorationDetail2.setTextDecoration(new RoomDecoration(roomDecorationLJ));
                }
                if (roomDecorationLIZLLL != null) {
                    decorationDetail2.setImageDecoration(new RoomDecoration(roomDecorationLIZLLL));
                }
            }
            getViewInterface().p51(decorationDetail2);
        }
        C1480460oWH c1480460oWH3 = this.k;
        if (c1480460oWH3 != null && (listLJFF = c1480460oWH3.LJFF()) != null) {
            int size = listLJFF.size();
            for (int i = 0; i < size; i++) {
                if ((listLJFF.get(i) == null || listLJFF.get(i).d == 1) && listLJFF.get(i) != null && !LiveStickerTtfUtil.LIZ(Long.valueOf(listLJFF.get(i).b))) {
                    LiveStickerTtfUtil.LIZIZ(listLJFF.get(i));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r9) throws org.json.JSONException {
        /*
            r8 = this;
            X.0oWL r0 = r8.getViewInterface()
            if (r0 != 0) goto L7
            return
        L7:
            r0 = r9
            com.bytedance.android.livesdk.message.model.BaseLiveMessage r0 = (com.bytedance.android.livesdk.message.model.BaseLiveMessage) r0
            com.bytedance.android.live.api.IMessageType r1 = r0.getMessageType()
            com.bytedance.android.livesdkapi.depend.message.MessageType r0 = com.bytedance.android.livesdkapi.depend.message.MessageType.REMIND
            if (r1 != r0) goto L8d
            X.0oXq r9 = (X.C1481430oXq) r9
            java.lang.String r0 = r9.f3394t
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La4
            java.lang.String r1 = r9.f3394t
            java.lang.String r0 = r8.g
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La4
            r3 = 0
            r8.p = r3
            int r0 = r9.b
            java.lang.String r5 = ""
            r2 = 100
            r7 = 1
            if (r0 == r7) goto L9a
            if (r0 != r2) goto L46
            java.lang.String r0 = r9.f3394t
            r8.g = r0
            X.0oWL r1 = r8.getViewInterface()
            java.lang.String r0 = r8.g
            r1.WG0(r0)
            java.lang.String r0 = r8.g
            r8.LJJJJZ(r0)
        L46:
            X.0oWL r0 = r8.getViewInterface()
            r0.rF0()
            int r0 = r9.b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.String r4 = r8.g
            if (r6 == 0) goto L97
            int r0 = r6.intValue()
            if (r0 != r7) goto L8e
            java.lang.String r1 = "ILLEGAL_DECORATION_TEXT"
        L5f:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r2.put(r0, r1)
            if (r4 == 0) goto L6e
            r5 = r4
        L6e:
            java.lang.String r0 = "auditedText"
            r2.put(r0, r5)
            java.lang.String r1 = "ttlive_audit_sticker_text_content_human"
            r0 = 0
            X.0aa5 r1 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r1, r0, r0, r0)
            r1.LJIILIIL(r3)
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r1.LIZJ(r0)
            r1.LJ = r2
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r1.LIZ()
            r0.LIZ()
        L8d:
            return
        L8e:
            int r0 = r6.intValue()
            if (r0 != r2) goto L97
            java.lang.String r1 = "LEGAL_AUDITED_DECORATION_TEXT"
            goto L5f
        L97:
            java.lang.String r1 = "error audit code"
            goto L5f
        L9a:
            r8.g = r5
            X.0oWL r0 = r8.getViewInterface()
            r0.lc1()
            goto L46
        La4:
            X.0oWL r0 = r8.getViewInterface()
            r0.yZ0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1480470oWI.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1480470oWI.handleMsg(android.os.Message):void");
    }

    public final void LJJLI(long j, String str) {
        if (!TextUtils.isEmpty(str) && !this.i && ServiceManager.getService(IRoomModuleService.class) != null) {
            this.h = str;
            this.i = true;
            long jUptimeMillis = SystemClock.uptimeMillis();
            Disposable disposable = this.o;
            if (disposable != null) {
                disposable.dispose();
            }
            InterfaceC940100aSj interfaceC940100aSjRoomInteractService = ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).roomInteractService();
            WeakHandler weakHandler = this.e;
            long j2 = this.f;
            interfaceC940100aSjRoomInteractService.getClass();
            Observable<C12M5<DecorationTextAuditResult>> observableSendDecorationTextV2 = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).sendDecorationTextV2(j2, str, j, jUptimeMillis);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.o = observableSendDecorationTextV2.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6(weakHandler, 403), new AConsumerS94S0100000_6(weakHandler, 404));
            GenerateApiMap generateApiMap = new GenerateApiMap();
            generateApiMap.putIfNotNull("room_id", String.valueOf(this.f));
            generateApiMap.putIfNotNull("user_id", String.valueOf(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr()));
            generateApiMap.putIfNotNull("deco_id", String.valueOf(j));
            generateApiMap.putIfNotNull("deco_text", String.valueOf(str));
            generateApiMap.putIfNotNull("audit_version", String.valueOf(jUptimeMillis));
            String string = generateApiMap.getMap().toString();
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_AUDIT_STICKER_TEXT_CONTENT, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            if (string == null) {
                string = "";
            }
            c944660aa5LIZJ.LJIIIIZZ(string, "auditContent");
            c944660aa5LIZJ.LIZ().LIZ();
        }
    }

    public C1480470oWI(long j, DecorationDetail decorationDetail, String str) {
        new CompositeDisposable();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AnchorStickerPresenter_<init>_mHandler");
        this.e = weakHandler;
        this.f = j;
        this.q = decorationDetail;
        this.l = str;
        this.j = new C1448540ngn();
    }
}
