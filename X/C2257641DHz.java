package X;

import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.HistoryMessageFetchRequest;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import com.ss.ugc.live.sdk.msg.network.HttpException;
import com.ss.ugc.live.sdk.msg.task.HistoryHttpException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1DHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257641DHz implements InterfaceC2257401DHb {
    public String a;
    public String b;
    public volatile boolean c;
    public final InterfaceC19868012hf d;
    public final C1DGR e;
    public final C1DHS f;
    public final HandlerC2257631DHy g;
    public final C1DHQ h;
    public final C1DI3 i;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2257401DHb
    public final void LIZJ(C1DIW whatResult) {
        HistoryHttpException historyHttpException;
        OnHistoryMessageListener listener;
        Intrinsics.checkNotNullParameter(whatResult, "whatResult");
        if (whatResult.LIZ instanceof C1DIS) {
            this.c = false;
            this.h.e = false;
            AbstractC2257781DIn abstractC2257781DIn = whatResult.LIZ;
            AbstractC1607270roo<?, Throwable> result = whatResult.LIZIZ;
            abstractC2257781DIn.getClass();
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof C1607250rom) {
                C1DIC c1dic = (C1DIC) ((C1607250rom) result).LIZIZ;
                String strLIZ = c1dic.LIZ();
                String str = "";
                if (strLIZ == null) {
                    strLIZ = "";
                }
                this.a = strLIZ;
                String strLIZIZ = c1dic.LIZIZ();
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                this.b = str;
                C1DHQ c1dhq = this.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("process common response, history cursor: ");
                sb.append(this.a);
                C1618190s6Q.LIZ(c1dhq, StringBuilderCache.release(sb));
                c1dic.LJI.onFetchHistoryMessageSuccess(c1dic.LJ, !c1dic.LIZLLL.history_no_more.booleanValue());
                return;
            }
            if (result instanceof C1607260ron) {
                Throwable th = ((C1607260ron) result).LIZIZ;
                if (!(th instanceof HistoryHttpException)) {
                    historyHttpException = null;
                } else {
                    historyHttpException = th;
                }
                HistoryHttpException historyHttpException2 = historyHttpException;
                if (historyHttpException2 == null || (listener = historyHttpException2.getListener()) == null) {
                    return;
                }
                listener.onFetchHistoryMessageFailed(th);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public C2257641DHz(C1DHQ messageContext, C1DI3 config) {
        Intrinsics.checkNotNullParameter(messageContext, "messageContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.h = messageContext;
        this.i = config;
        this.a = "0";
        this.b = "";
        this.d = config.LIZ();
        this.e = config.LJFF();
        this.f = new C1DHS(this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.1DHy
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C2257641DHz c2257641DHz = this.r;
                c2257641DHz.getClass();
                if (msg.what == 10001) {
                    Object obj = msg.obj;
                    if (obj != null) {
                        HistoryMessageFetchRequest historyMessageFetchRequest = (HistoryMessageFetchRequest) obj;
                        if ((c2257641DHz.h.isRunning() || c2257641DHz.h.j.LIZIZ()) && !c2257641DHz.c) {
                            HashMap map = new HashMap();
                            map.putAll(c2257641DHz.i.LIZIZ());
                            HashMap map2 = new HashMap();
                            map2.put("fetch_rule", "0");
                            C1DHQ c1dhq = c2257641DHz.h;
                            if (c1dhq.e) {
                                c2257641DHz.a = c1dhq.c;
                            }
                            HashMap map3 = new HashMap();
                            map3.put("support_cache", ProfileManager.VERSION);
                            map3.put("cursor", c2257641DHz.a);
                            if (c2257641DHz.b.length() > 0 && !TextUtils.equals(c2257641DHz.a, c2257641DHz.h.a) && (!StringsKt__StringsKt.isBlank(c2257641DHz.a))) {
                                map3.put("internal_ext", c2257641DHz.b);
                            }
                            map3.put("resp_content_type", "protobuf");
                            map2.putAll(map3);
                            if (historyMessageFetchRequest.getHistoryMessageFetchParams().getFetchMessageCount() > 0 && c2257641DHz.h.j.LIZIZ()) {
                                map2.put("need_persist_msg_count", String.valueOf(historyMessageFetchRequest.getHistoryMessageFetchParams().getFetchMessageCount()));
                            }
                            C12Z7 c12z7 = new C12Z7();
                            String string = Uri.parse(c2257641DHz.i.getBaseUrl()).buildUpon().appendEncodedPath("history/").build().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "Uri.parse(config.getBase…)\n            .toString()");
                            C12Z6 c12z6 = c12z7.LIZ;
                            c12z6.LIZIZ = string;
                            c12z6.LIZLLL = map;
                            c12z6.LJII = map2;
                            c12z6.LJI = "application/x-www-form-urlencoded; charset=UTF-8";
                            C12Z6 httpRequest = c12z7.LIZ();
                            c2257641DHz.c = true;
                            final C2257591DHu c2257591DHu = new C2257591DHu(C1DIS.LIZ, c2257641DHz.d, c2257641DHz.e, historyMessageFetchRequest.getHistoryMessageListener());
                            Intrinsics.checkNotNullExpressionValue(httpRequest, "httpRequest");
                            final C1DHS resultHandler = c2257641DHz.f;
                            Intrinsics.checkNotNullParameter(resultHandler, "resultHandler");
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            httpRequest.LJIIJ = new InterfaceC19867312hY() { // from class: X.1DHw
                                @Override // X.InterfaceC19867312hY
                                public final void LIZ(C19867812hd httpResponse) {
                                    long jCurrentTimeMillis2;
                                    Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
                                    if (httpResponse.LIZ()) {
                                        SdkResponse sdkResponseDecode = SdkResponse.ADAPTER.decode(httpResponse.LIZLLL);
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        ArrayList arrayList = new ArrayList();
                                        List<SdkMessage> list = sdkResponseDecode.messages;
                                        if (list != null && !list.isEmpty()) {
                                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                                            for (SdkMessage sdkMessage : sdkResponseDecode.messages) {
                                                Long l = sdkResponseDecode.now;
                                                if (l != null) {
                                                    jCurrentTimeMillis2 = l.longValue();
                                                } else {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis();
                                                }
                                                Long lLJII = C2257601DHv.LJII(httpResponse.LIZJ);
                                                if (lLJII != null) {
                                                    jCurrentTimeMillis2 = lLJII.longValue();
                                                }
                                                sdkMessage.timestamp = jCurrentTimeMillis2;
                                                sdkMessage.fromHttp = true;
                                                IMessage iMessageDecode = c2257591DHu.LIZLLL.decode(sdkMessage);
                                                if (iMessageDecode != null) {
                                                    iMessageDecode.setMessageMethod(sdkMessage.method);
                                                    iMessageDecode.setHttpSendTime(jCurrentTimeMillis);
                                                    iMessageDecode.setReceiveTime(jCurrentTimeMillis3);
                                                    arrayList.add(iMessageDecode);
                                                }
                                            }
                                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                IMessage iMessage = (IMessage) it.next();
                                                iMessage.setDecodeStartTime(jCurrentTimeMillis4);
                                                iMessage.setDecodeEndTime(jCurrentTimeMillis5);
                                            }
                                        }
                                        httpResponse.LJ = new C1DIC(sdkResponseDecode, arrayList, c2257591DHu.LJ);
                                    }
                                }
                            };
                            c2257591DHu.LIZJ.LIZJ(httpRequest, new InterfaceC1626610sK0() { // from class: X.1DHx
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // X.InterfaceC1626610sK0
                                public final void LIZ(AbstractC1607270roo<C19867812hd, ? extends Exception> result) {
                                    AbstractC1607270roo abstractC1607270rooLIZ;
                                    AbstractC1607270roo c1607260ron;
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    try {
                                        if (result instanceof C1607250rom) {
                                            C19867812hd c19867812hd = (C19867812hd) ((C1607250rom) result).LIZIZ;
                                            Object obj2 = c19867812hd.LJ;
                                            if (!(obj2 instanceof C1DIC)) {
                                                obj2 = null;
                                            }
                                            C1DIC c1dic = (C1DIC) obj2;
                                            if (c19867812hd.LIZ() && c1dic != null) {
                                                abstractC1607270rooLIZ = new C1607250rom(c1dic);
                                            } else {
                                                abstractC1607270rooLIZ = C19865812hJ.LIZ(new HttpException(c19867812hd.LIZ, C2257601DHv.LJFF(c19867812hd)));
                                            }
                                        } else if (result instanceof C1607260ron) {
                                            abstractC1607270rooLIZ = new C1607260ron(((C1607260ron) result).LIZIZ);
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.u.l.sd.ms.ta.HistoryMessageFetchTask$fetchAsync$2", "onHttpResult", "java/lang/Throwable", ProfileManager.VERSION);
                                        if (th instanceof Exception) {
                                            abstractC1607270rooLIZ = C19865812hJ.LIZ(th);
                                        } else {
                                            throw th;
                                        }
                                    }
                                    if (abstractC1607270rooLIZ instanceof C1607250rom) {
                                        c1607260ron = new C1607250rom(((C1607250rom) abstractC1607270rooLIZ).LIZIZ);
                                    } else if (abstractC1607270rooLIZ instanceof C1607260ron) {
                                        c1607260ron = new C1607260ron(new HistoryHttpException(c2257591DHu.LJ, ((C1607260ron) abstractC1607270rooLIZ).LIZIZ));
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    resultHandler.LIZJ(new C1DIW(c2257591DHu.LIZIZ, c1607260ron));
                                }
                            });
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.HistoryMessageFetchRequest");
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HistoryMessageProvider_<init>");
        this.g = (HandlerC2257631DHy) transmitHandler;
    }
}
