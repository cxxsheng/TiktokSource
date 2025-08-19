package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.FeedLiveShareConstants$FeedShareRequestActionType;
import com.ss.android.ugc.aweme.feedliveshare.api.model.Channel;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareInsertRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareReplaceRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.147A, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147A extends BizMsgSynchronizer {
    public PthreadHandlerThreadV2 LJFF;
    public C147K LJI;
    public volatile Long LJII;

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final boolean LIZ(Msg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LJIIJJI() {
        super.LJIIJJI();
        EventBusWrapper.unregister(this);
        this.LJI = null;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJFF;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LIZIZ() {
        final Looper looper;
        super.LIZIZ();
        if (LJI()) {
            C147P.LIZLLL("mark no operate because init");
        }
        C147P.LIZLLL("audienceSyncState()");
        EventBusWrapper.register(this);
        EventBusWrapper.post(new C777350UUo(null, Integer.valueOf(FeedLiveShareConstants$FeedShareRequestActionType.SYNC.getValue()), null, null, 14));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_share_guest_");
        sb.append(SystemClock.elapsedRealtime());
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
        this.LJFF = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LJFF;
        if (pthreadHandlerThreadV22 != null && (looper = pthreadHandlerThreadV22.getLooper()) != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.147K
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJI(android.os.Message r11) {
                    /*
                        r10 = this;
                        java.lang.String r0 = "msg"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        int r0 = r11.what
                        r3 = 10001(0x2711, float:1.4014E-41)
                        if (r0 != r3) goto L7b
                        X.147A r0 = r2
                        X.147f r0 = r0.LIZ
                        if (r0 == 0) goto L7b
                        java.lang.Integer r0 = r0.LIZJ()
                        if (r0 == 0) goto L7b
                        int r2 = r0.intValue()
                        X.147A r0 = r2
                        X.147f r1 = r0.LIZ
                        if (r1 == 0) goto L7c
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                        com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.LIZ(r0)
                    L29:
                        X.147A r0 = r2
                        java.lang.Long r0 = r0.LJII
                        if (r0 == 0) goto L59
                        if (r1 == 0) goto L70
                        int r0 = r1.getAwemeType()
                        if (r0 != 0) goto L70
                        long r4 = java.lang.System.currentTimeMillis()
                        X.147A r0 = r2
                        java.lang.Long r0 = r0.LJII
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                        long r0 = r0.longValue()
                        long r4 = r4 - r0
                        r0 = 1000(0x3e8, float:1.401E-42)
                        long r0 = (long) r0
                        long r4 = r4 / r0
                        r1 = 5
                        int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L70
                        X.147A r0 = r2
                        X.147B r0 = r0.LIZIZ
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier
                        if (r0 != 0) goto L70
                    L59:
                        X.0UUo r4 = new X.0UUo
                        com.ss.android.ugc.aweme.feedliveshare.api.FeedLiveShareConstants$FeedShareRequestActionType r0 = com.ss.android.ugc.aweme.feedliveshare.api.FeedLiveShareConstants$FeedShareRequestActionType.SYNC
                        int r0 = r0.getValue()
                        java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
                        r5 = 0
                        r9 = 14
                        r7 = r5
                        r8 = r5
                        r4.<init>(r5, r6, r7, r8, r9)
                        com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r4)
                    L70:
                        X.147A r0 = r2
                        X.147K r2 = r0.LJI
                        if (r2 == 0) goto L7b
                        r0 = 5000(0x1388, double:2.4703E-320)
                        r2.sendEmptyMessageDelayed(r3, r0)
                    L7b:
                        return
                    L7c:
                        r1 = 0
                        goto L29
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C147K.LJI(android.os.Message):void");
                }
            };
            QmiHandler.setName2(transmitHandler, "GuestMsgSynchronizer_init");
            this.LJI = (C147K) transmitHandler;
        }
        C147K c147k = this.LJI;
        if (c147k != null) {
            c147k.sendEmptyMessageDelayed(10001, 5000L);
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final boolean LIZJ(C202558147l c202558147l) {
        return C147Q.LIZ(c202558147l.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C147A(InterfaceC202552147f provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LJIIIIZZ(Msg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.LJIIIZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LJIIIZ(Msg msg) {
        Integer cmd;
        super.LJIIIZ(msg);
        if (msg == null) {
            return;
        }
        Integer cmd2 = msg.getCmd();
        if ((cmd2 != null && cmd2.intValue() == 1) || ((cmd = msg.getCmd()) != null && cmd.intValue() == 2)) {
            this.LJII = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Subscribe
    public final void onEvent(C777350UUo event) {
        C147S c147s;
        Msg msg;
        Integer num;
        Msg msg2;
        Integer numLJ;
        String aid;
        Aweme currentAweme;
        Integer numLIZJ;
        String aid2;
        Aweme currentAweme2;
        FeedShareInsertRequestParams feedShareInsertRequestParams;
        String string;
        Integer numLJ2;
        String aid3;
        Aweme currentAweme3;
        Integer numLIZJ2;
        String aid4;
        Aweme currentAweme4;
        Integer numLJ3;
        String aid5;
        Aweme currentAweme5;
        Integer numLIZJ3;
        String aid6;
        Aweme currentAweme6;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZJ, Boolean.TRUE) && (c147s = AnonymousClass1477.e) != null && (msg = (Msg) c147s.LIZ(Msg.class)) != null) {
            Integer num2 = event.LIZ;
            if ((num2 != null && num2.intValue() == 1) || ((num = event.LIZ) != null && num.intValue() == 2)) {
                msg.setCmd(4);
                if (this.LIZIZ != null) {
                    InterfaceC202552147f interfaceC202552147f = this.LIZ;
                    if (interfaceC202552147f != null) {
                        numLIZJ3 = interfaceC202552147f.LIZJ();
                    } else {
                        numLIZJ3 = null;
                    }
                    InterfaceC202552147f interfaceC202552147f2 = this.LIZ;
                    if (interfaceC202552147f2 != null && (currentAweme6 = interfaceC202552147f2.getCurrentAweme()) != null) {
                        aid6 = currentAweme6.getAid();
                    } else {
                        aid6 = null;
                    }
                    numLJ3 = C147B.LJ(numLIZJ3, aid6);
                } else {
                    numLJ3 = null;
                }
                String[] strArr = new String[1];
                InterfaceC202552147f interfaceC202552147f3 = this.LIZ;
                if (interfaceC202552147f3 != null && (currentAweme5 = interfaceC202552147f3.getCurrentAweme()) != null) {
                    aid5 = currentAweme5.getAid();
                } else {
                    aid5 = null;
                }
                strArr[0] = aid5;
                msg.appendAweId(numLJ3, null, strArr);
            } else {
                Integer num3 = event.LIZ;
                if (num3 != null && num3.intValue() == 4) {
                    msg.setCmd(5);
                    if (this.LIZIZ != null) {
                        InterfaceC202552147f interfaceC202552147f4 = this.LIZ;
                        if (interfaceC202552147f4 != null) {
                            numLIZJ2 = interfaceC202552147f4.LIZJ();
                        } else {
                            numLIZJ2 = null;
                        }
                        InterfaceC202552147f interfaceC202552147f5 = this.LIZ;
                        if (interfaceC202552147f5 != null && (currentAweme4 = interfaceC202552147f5.getCurrentAweme()) != null) {
                            aid4 = currentAweme4.getAid();
                        } else {
                            aid4 = null;
                        }
                        numLJ2 = C147B.LJ(numLIZJ2, aid4);
                    } else {
                        numLJ2 = null;
                    }
                    String[] strArr2 = new String[1];
                    InterfaceC202552147f interfaceC202552147f6 = this.LIZ;
                    if (interfaceC202552147f6 != null && (currentAweme3 = interfaceC202552147f6.getCurrentAweme()) != null) {
                        aid3 = currentAweme3.getAid();
                    } else {
                        aid3 = null;
                    }
                    strArr2[0] = aid3;
                    msg.appendAweId(numLJ2, null, strArr2);
                } else {
                    Integer num4 = event.LIZ;
                    int value = FeedLiveShareConstants$FeedShareRequestActionType.INSERT.getValue();
                    if (num4 != null && num4.intValue() == value) {
                        msg.setCmd(6);
                        try {
                            feedShareInsertRequestParams = (FeedShareInsertRequestParams) GsonUtil.fromJson(event.LIZIZ, FeedShareInsertRequestParams.class);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fee4.sy.syn8.gue6", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (feedShareInsertRequestParams != null && feedShareInsertRequestParams.isValide()) {
                            msg.appendAweId(Integer.valueOf(feedShareInsertRequestParams.getIndex()), null, feedShareInsertRequestParams.getCurrentAid());
                            Integer numValueOf = Integer.valueOf(feedShareInsertRequestParams.getInsertExtra().getAweme_type());
                            String[] strArr3 = new String[1];
                            Long aweme_id = feedShareInsertRequestParams.getInsertExtra().getAweme_id();
                            if (aweme_id != null) {
                                string = aweme_id.toString();
                            } else {
                                string = null;
                            }
                            strArr3[0] = string;
                            msg.appendAweId(null, numValueOf, strArr3);
                        } else {
                            if (this.LIZIZ != null) {
                                InterfaceC202552147f interfaceC202552147f7 = this.LIZ;
                                if (interfaceC202552147f7 != null) {
                                    numLIZJ = interfaceC202552147f7.LIZJ();
                                } else {
                                    numLIZJ = null;
                                }
                                InterfaceC202552147f interfaceC202552147f8 = this.LIZ;
                                if (interfaceC202552147f8 != null && (currentAweme2 = interfaceC202552147f8.getCurrentAweme()) != null) {
                                    aid2 = currentAweme2.getAid();
                                } else {
                                    aid2 = null;
                                }
                                numLJ = C147B.LJ(numLIZJ, aid2);
                            } else {
                                numLJ = null;
                            }
                            String[] strArr4 = new String[1];
                            InterfaceC202552147f interfaceC202552147f9 = this.LIZ;
                            if (interfaceC202552147f9 != null && (currentAweme = interfaceC202552147f9.getCurrentAweme()) != null) {
                                aid = currentAweme.getAid();
                            } else {
                                aid = null;
                            }
                            strArr4[0] = aid;
                            msg.appendAweId(numLJ, null, strArr4);
                        }
                    } else {
                        Integer num5 = event.LIZ;
                        int value2 = FeedLiveShareConstants$FeedShareRequestActionType.REPLACE.getValue();
                        if (num5 != null && num5.intValue() == value2) {
                            msg.setCmd(8);
                            try {
                                FeedShareReplaceRequestParams feedShareReplaceRequestParams = (FeedShareReplaceRequestParams) GsonUtil.fromJson(event.LIZIZ, FeedShareReplaceRequestParams.class);
                                if (feedShareReplaceRequestParams == null) {
                                    return;
                                }
                                msg.appendAweId(Integer.valueOf(feedShareReplaceRequestParams.getFromIndex()), null, feedShareReplaceRequestParams.getFromAwemeId());
                                msg.appendAweId(null, Integer.valueOf(feedShareReplaceRequestParams.getToAwemeType()), feedShareReplaceRequestParams.getToAwemeId());
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fee4.sy.syn8.gue6", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                                return;
                            }
                        } else {
                            Integer num6 = event.LIZ;
                            int value3 = FeedLiveShareConstants$FeedShareRequestActionType.SYNC.getValue();
                            if (num6 != null && num6.intValue() == value3) {
                                C147B c147b = this.LIZIZ;
                                if (c147b == null || ABManager.getInstance().getIntValue(true, "voip_feed_share_sync_req", 31744, 0) != 1) {
                                    return;
                                }
                                C147P.LIZLLL("startSendReqSyncMsg");
                                int i = 1;
                                do {
                                    C147S c147s2 = AnonymousClass1477.e;
                                    if (c147s2 != null && (msg2 = (Msg) c147s2.LIZ(Msg.class)) != null) {
                                        msg2.setCmd(7);
                                        msg2.setType(1);
                                        msg2.setChannel(Channel.SEI);
                                        C147C c147c = c147b.LIZJ;
                                        if (c147c != null) {
                                            c147c.LIZLLL(msg2);
                                        }
                                    }
                                    i++;
                                } while (i < 3);
                                return;
                            }
                        }
                    }
                }
            }
            C147C c147c2 = AnonymousClass1477.f;
            if (c147c2 != null) {
                c147c2.LIZLLL(msg);
            }
        }
    }
}
