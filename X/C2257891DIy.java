package X;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWConnectionInfo;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWDownlinkPacket;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWEventData;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWEventType;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWFetchResponse;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWUplinkPacket;
import com.ss.ugc.live.sdk.msg.unify.network.UnifyWSState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257891DIy implements InterfaceC2257401DHb, InterfaceC1234300i7F {
    public final InterfaceC19867912he a;
    public final HandlerC1234290i7E b;
    public final HandlerC1234290i7E c;
    public long d;
    public long e;
    public String f;
    public volatile boolean g;
    public int h;
    public long i;
    public final C1DHS j;
    public final C1DJ6 k;
    public final C1DJ4 l;

    /* renamed from: m, reason: collision with root package name */
    public final C1DKW f4694m;
    public final C1DHT n;
    public final UnifyMessageConfig o;
    public final UnifyWSState p;

    public final void LIZIZ() {
        if (QmiHandler.hasMessages2(this.b, 108)) {
            QmiHandler.removeMessages2(this.b, 108);
        }
    }

    public final long LIZ() {
        long j = this.d;
        if (j <= 0) {
            j = 1000;
        }
        if (this.i <= 0) {
            return 0L;
        }
        return Math.min(j, Math.max(0L, System.currentTimeMillis() - this.i));
    }

    public final Map<String, String> LJFF() {
        HashMap map = new HashMap();
        map.put("resp_content_type", "protobuf");
        if (this.f.length() > 0) {
            map.put("umgw_global_ext", this.f);
        }
        return map;
    }

    public final void LJIIJ() {
        if (QmiHandler.hasMessages2(this.b, 110)) {
            QmiHandler.removeMessages2(this.b, 110);
        }
        this.b.sendEmptyMessage(110);
    }

    public final void LJII() {
        C1618190s6Q.LIZJ(this.n, "trigger heartbeat timer");
        if (QmiHandler.hasMessages2(this.b, 107)) {
            QmiHandler.removeMessages2(this.b, 107);
        }
        this.b.sendMessageDelayed(this.b.obtainMessage(107), this.e * 1000);
    }

    public final void LJIIIIZZ(long j) {
        C1618190s6Q.LIZJ(this.n, "trigger ws fallback timer");
        LIZIZ();
        this.b.sendMessageDelayed(this.b.obtainMessage(108), Math.max(1000L, PageSessionHandleDelay.DEFAULT));
    }

    public final void LIZLLL(String reason) {
        C1DHT c1dht = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disconnect ws due to ");
        sb.append(reason);
        C1618190s6Q.LIZJ(c1dht, StringBuilderCache.release(sb));
        UnifyWSState unifyWSState = this.p;
        unifyWSState.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        unifyWSState.LIZJ = null;
        C1DJS c1djs = unifyWSState.LIZIZ;
        if (c1djs != null) {
            c1djs.disconnect();
        }
        unifyWSState.LIZIZ = null;
        unifyWSState.LIZLLL.LIZLLL(new C1DJK(reason));
    }

    public final void LJI(long j) {
        if ((this.p.LIZJ() && !this.l.LIZLLL()) || QmiHandler.hasMessages2(this.b, 103)) {
            return;
        }
        LIZIZ();
        C1DHT c1dht = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("redetermineFetchStrategy, delay: ");
        sb.append(j);
        C1618190s6Q.LIZJ(c1dht, StringBuilderCache.release(sb));
        this.b.sendMessageDelayed(this.b.obtainMessage(103, ProfileManager.VERSION), j);
    }

    public final void LJIIIZ(String str) {
        if ((this.p.LIZJ() && !this.l.LIZLLL()) || QmiHandler.hasMessages2(this.b, 103)) {
            return;
        }
        C1DHT c1dht = this.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start next fetch with rule ");
        sb.append("2");
        C1618190s6Q.LIZJ(c1dht, StringBuilderCache.release(sb));
        long j = this.d;
        if (j <= 0) {
            j = 1000;
        }
        this.b.sendMessageDelayed(this.b.obtainMessage(103, "2"), j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2257401DHb
    public final void LIZJ(C1DIW whatResult) throws JSONException {
        UMGWUplinkPacket uMGWUplinkPacket;
        Integer num;
        Integer num2;
        Runnable runnable;
        List<C1603020rhx> headers;
        Object next;
        String str;
        long j;
        long jLongValue;
        long jLongValue2;
        Integer num3;
        Long l;
        Long l2;
        Intrinsics.checkNotNullParameter(whatResult, "whatResult");
        AbstractC2257781DIn abstractC2257781DIn = whatResult.LIZ;
        if (abstractC2257781DIn instanceof C2257841DIt) {
            LJIIJ();
            AbstractC2257781DIn abstractC2257781DIn2 = whatResult.LIZ;
            AbstractC1607270roo<?, Throwable> result = whatResult.LIZIZ;
            abstractC2257781DIn2.getClass();
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof C1607250rom) {
                C2257831DIs c2257831DIs = (C2257831DIs) ((C1607250rom) result).LIZIZ;
                this.g = false;
                this.h = 0;
                UMGWFetchResponse uMGWFetchResponse = c2257831DIs.LIZIZ;
                UMGWConnectionInfo uMGWConnectionInfo = uMGWFetchResponse.connection_info;
                long j2 = 1000;
                if (uMGWConnectionInfo != null && (l2 = uMGWConnectionInfo.fetch_interval) != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 1000;
                }
                this.d = jLongValue;
                UMGWConnectionInfo uMGWConnectionInfo2 = uMGWFetchResponse.connection_info;
                if (uMGWConnectionInfo2 != null && (l = uMGWConnectionInfo2.heartbeat_duration) != null) {
                    jLongValue2 = l.longValue();
                } else {
                    jLongValue2 = 0;
                }
                this.e = Math.max(jLongValue2 / 1000, 10L);
                String str2 = uMGWFetchResponse.umgw_global_ext;
                if (str2 != null) {
                    this.f = str2;
                }
                if (Intrinsics.areEqual(this.p.LIZLLL.LIZIZ(), C2258051DJo.LIZ)) {
                    C1DHT c1dht = this.n;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUnifyHttpFetchSuccess, ws is connecting, umgw_global_ext: ");
                    sb.append(this.f);
                    sb.append(", logId: ");
                    sb.append(C2257601DHv.LJFF(c2257831DIs.LIZ));
                    C1618190s6Q.LIZJ(c1dht, StringBuilderCache.release(sb));
                    LJ(c2257831DIs.LIZJ, false);
                    LJIIIZ("2");
                    return;
                }
                if (uMGWConnectionInfo != null && (num3 = uMGWConnectionInfo.fetch_type) != null && num3.intValue() == 1 && !TextUtils.isEmpty(uMGWConnectionInfo.wss_url) && !this.p.LIZJ()) {
                    C1DHT c1dht2 = this.n;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUnifyHttpFetchSuccess, use ws, umgw_global_ext: ");
                    sb2.append(this.f);
                    sb2.append(", logId: ");
                    sb2.append(C2257601DHv.LJFF(c2257831DIs.LIZ));
                    C1618190s6Q.LIZJ(c1dht2, StringBuilderCache.release(sb2));
                    LJ(c2257831DIs.LIZJ, false);
                    this.b.obtainMessage(104, uMGWFetchResponse).sendToTarget();
                    return;
                }
                C1DHT c1dht3 = this.n;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onUnifyHttpFetchSuccess, use http, redetermine, umgw_global_ext: ");
                sb3.append(this.f);
                sb3.append(", logId: ");
                sb3.append(C2257601DHv.LJFF(c2257831DIs.LIZ));
                C1618190s6Q.LIZJ(c1dht3, StringBuilderCache.release(sb3));
                LJ(c2257831DIs.LIZJ, false);
                long j3 = this.d;
                if (j3 > 0) {
                    j2 = j3;
                }
                LJI(j2);
                return;
            }
            if (result instanceof C1607260ron) {
                E e = ((C1607260ron) result).LIZIZ;
                C1DHT c1dht4 = this.n;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onUnifyHttpFetchError: ");
                sb4.append(e.getMessage());
                C1618190s6Q.LIZJ(c1dht4, StringBuilderCache.release(sb4));
                this.g = false;
                int i = this.h + 1;
                this.h = i;
                if (i > 3) {
                    j = 5000;
                } else {
                    j = i * 1000;
                }
                LJI(j);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!(abstractC2257781DIn instanceof C2257851DIu)) {
            return;
        }
        AbstractC1607270roo<?, Throwable> result2 = whatResult.LIZIZ;
        abstractC2257781DIn.getClass();
        Intrinsics.checkNotNullParameter(result2, "result");
        if (result2 instanceof C1607250rom) {
            C2257821DIr c2257821DIr = (C2257821DIr) ((C1607250rom) result2).LIZIZ;
            PayloadItem payloadItem = c2257821DIr.LIZ;
            Long l3 = null;
            if (payloadItem != null && (headers = payloadItem.getHeaders()) != null) {
                Iterator<T> it = headers.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (StringsKt__StringsJVMKt.equals("umgw_global_ext", ((C1603020rhx) next).LIZ, true)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1603020rhx c1603020rhx = (C1603020rhx) next;
                if (c1603020rhx != null && (str = c1603020rhx.LIZIZ) != null) {
                    this.f = str;
                }
            }
            C1DHT c1dht5 = this.n;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("on unify ws message decode: [event_type: ");
            sb5.append(c2257821DIr.LIZJ.event_type);
            sb5.append(", umgw_global_ext: ");
            sb5.append(this.f);
            sb5.append(']');
            C1618190s6Q.LIZJ(c1dht5, StringBuilderCache.release(sb5));
            UMGWEventType uMGWEventType = c2257821DIr.LIZJ.event_type;
            if (uMGWEventType == null) {
                return;
            }
            int i2 = C1DJP.LIZ[uMGWEventType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                }
                LJ(CollectionsKt__CollectionsJVMKt.listOf(c2257821DIr), true);
                return;
            }
            C1DJ6 c1dj6 = this.k;
            Long l4 = c2257821DIr.LIZJ.unique_id;
            Intrinsics.checkNotNullExpressionValue(l4, "decodePacket.downlinkPacket.unique_id");
            C1DJH c1djh = c1dj6.LIZ.get(Long.valueOf(l4.longValue()));
            if (c1djh == null || (uMGWUplinkPacket = c1djh.LIZIZ) == null) {
                return;
            }
            C1DJ6 c1dj62 = this.k;
            Long l5 = uMGWUplinkPacket.unique_id;
            Intrinsics.checkNotNullExpressionValue(l5, "uplinkPacket.unique_id");
            C1DJH c1djh2 = c1dj62.LIZ.get(Long.valueOf(l5.longValue()));
            if (c1djh2 != null && (runnable = c1djh2.LIZJ) != null) {
                QmiHandler.removeCallbacks2(this.b, runnable);
            }
            C1DJ6 c1dj63 = this.k;
            c1dj63.getClass();
            c1dj63.LIZ.remove(uMGWUplinkPacket.unique_id);
            UMGWEventType uMGWEventType2 = uMGWUplinkPacket.event_type;
            if (uMGWEventType2 == UMGWEventType.UPLINK_REGISTER) {
                UMGWDownlinkPacket uMGWDownlinkPacket = c2257821DIr.LIZJ;
                UMGWEventData uMGWEventData = uMGWDownlinkPacket.event_data;
                if (uMGWEventData == null) {
                    C1618190s6Q.LIZJ(this.n, "on register business packet error due to event data is null");
                    return;
                }
                Long token = uMGWEventData.token;
                C1DJ4 c1dj4 = this.l;
                Intrinsics.checkNotNullExpressionValue(token, "token");
                C1DJ0 c1dj0LIZJ = c1dj4.LIZJ(token.longValue());
                if (c1dj0LIZJ == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service", c1dj0LIZJ.LJIIJ());
                jSONObject.put("method", c1dj0LIZJ.LJIIIIZZ());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("use_time", String.valueOf(System.currentTimeMillis() - c1djh.LIZ));
                JSONObject jSONObject3 = new JSONObject();
                Iterator it2 = ((ArrayList) c1dj0LIZJ.LJIIIZ()).iterator();
                while (it2.hasNext()) {
                    UMGWCustomData uMGWCustomData = (UMGWCustomData) it2.next();
                    jSONObject3.put(uMGWCustomData.key, uMGWCustomData.value);
                }
                Long l6 = uMGWDownlinkPacket.status_code;
                if (l6 != null && l6.longValue() == 0) {
                    C1DHT c1dht6 = this.n;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("register business success: ");
                    sb6.append(c1dj0LIZJ.LJ());
                    C1618190s6Q.LIZJ(c1dht6, StringBuilderCache.release(sb6));
                    jSONObject.put("is_success", true);
                    jSONObject.put("status_message", "success");
                    this.n.monitor("ttlive_im_unified_channel_biz_register", jSONObject, jSONObject2, jSONObject3);
                    Long l7 = uMGWDownlinkPacket.unique_id;
                    Intrinsics.checkNotNullExpressionValue(l7, "packet.unique_id");
                    c1dj0LIZJ.c.LIZLLL(new C2257961DJf(l7.longValue()));
                    return;
                }
                C1DHT c1dht7 = this.n;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("register business failed due to ");
                sb7.append(uMGWDownlinkPacket.status_code);
                sb7.append(" -- ");
                sb7.append(uMGWDownlinkPacket.status_message);
                sb7.append(" : ");
                sb7.append(c1dj0LIZJ.LJ());
                C1618190s6Q.LIZJ(c1dht7, StringBuilderCache.release(sb7));
                jSONObject.put("is_success", false);
                jSONObject.put("status_message", uMGWDownlinkPacket.status_message);
                this.n.monitor("ttlive_im_unified_channel_biz_register", jSONObject, jSONObject2, jSONObject3);
                Long l8 = uMGWDownlinkPacket.unique_id;
                Intrinsics.checkNotNullExpressionValue(l8, "packet.unique_id");
                c1dj0LIZJ.c.LIZLLL(new C2257951DJe(l8.longValue()));
                return;
            }
            if (uMGWEventType2 != UMGWEventType.UPLINK_UNREGISTER) {
                return;
            }
            UMGWDownlinkPacket uMGWDownlinkPacket2 = c2257821DIr.LIZJ;
            C1DHT c1dht8 = this.n;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("unregister business success: [service: ");
            UMGWEventData uMGWEventData2 = uMGWDownlinkPacket2.event_data;
            if (uMGWEventData2 != null) {
                num = uMGWEventData2.service;
            } else {
                num = null;
            }
            sb8.append(num);
            sb8.append(", method: ");
            UMGWEventData uMGWEventData3 = uMGWDownlinkPacket2.event_data;
            if (uMGWEventData3 != null) {
                num2 = uMGWEventData3.method;
            } else {
                num2 = null;
            }
            sb8.append(num2);
            sb8.append(", token: ");
            UMGWEventData uMGWEventData4 = uMGWDownlinkPacket2.event_data;
            if (uMGWEventData4 != null) {
                l3 = uMGWEventData4.token;
            }
            sb8.append(l3);
            sb8.append(']');
            C1618190s6Q.LIZJ(c1dht8, StringBuilderCache.release(sb8));
            return;
        }
        if (result2 instanceof C1607260ron) {
            E e2 = ((C1607260ron) result2).LIZIZ;
            C1DHT c1dht9 = this.n;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("ws unify message decode failed due to ");
            sb9.append(e2.getMessage());
            C1618190s6Q.LIZJ(c1dht9, StringBuilderCache.release(sb9));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02cc A[PHI: r7
      0x02cc: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:68:0x030d, B:63:0x02ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v9, types: [X.1DJA, java.lang.Runnable] */
    @Override // X.InterfaceC1234300i7F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r23) {
        /*
            Method dump skipped, instructions count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2257891DIy.handleMsg(android.os.Message):void");
    }

    public final void LJ(List<C2257821DIr> list, boolean z) {
        boolean zAreEqual;
        UMGWEventData uMGWEventData;
        List<UMGWCustomData> listEmptyList;
        ByteString byteStringOf;
        long logId;
        UMGWEventData uMGWEventData2;
        List<UMGWCustomData> list2;
        Object next;
        String str;
        if (list != null && !list.isEmpty()) {
            for (C2257821DIr c2257821DIr : list) {
                UMGWEventData uMGWEventData3 = c2257821DIr.LIZJ.event_data;
                if (uMGWEventData3 != null) {
                    C1DHT c1dht = this.n;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on packet dispatch: [service: ");
                    sb.append(uMGWEventData3.service);
                    sb.append(", method: ");
                    sb.append(uMGWEventData3.method);
                    sb.append(", token: ");
                    sb.append(uMGWEventData3.token);
                    sb.append(']');
                    C1618190s6Q.LIZJ(c1dht, StringBuilderCache.release(sb));
                    C1DJ4 c1dj4 = this.l;
                    Long l = uMGWEventData3.token;
                    Intrinsics.checkNotNullExpressionValue(l, "eventData.token");
                    C1DJ0 c1dj0LIZJ = c1dj4.LIZJ(l.longValue());
                    if (c1dj0LIZJ != null) {
                        if (z) {
                            zAreEqual = Intrinsics.areEqual(c1dj0LIZJ.LJIIJJI(), C1DKL.LIZ);
                        } else {
                            zAreEqual = true;
                        }
                        if (zAreEqual) {
                            c1dj0LIZJ.f.LIZ().LIZIZ(c2257821DIr.LIZIZ);
                            Iterator<InterfaceC2257441DHf> it = c1dj0LIZJ.a.iterator();
                            while (it.hasNext()) {
                                it.next().LIZIZ(c2257821DIr);
                            }
                            if (z && this.p.LIZJ() && (uMGWEventData = c2257821DIr.LIZJ.event_data) != null) {
                                long jLongValue = Long.valueOf(C2258011DJk.LIZ.incrementAndGet()).longValue();
                                C1DJ4 c1dj42 = this.l;
                                Long l2 = uMGWEventData.token;
                                Intrinsics.checkNotNullExpressionValue(l2, "downlinkEventData.token");
                                C1DJ0 c1dj0LIZJ2 = c1dj42.LIZJ(l2.longValue());
                                if (c1dj0LIZJ2 != null) {
                                    listEmptyList = c1dj0LIZJ2.LJI();
                                } else {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                ArrayList arrayList = new ArrayList();
                                arrayList.addAll(listEmptyList);
                                UMGWDownlinkPacket uMGWDownlinkPacket = c2257821DIr.LIZJ;
                                if (uMGWDownlinkPacket != null && (uMGWEventData2 = uMGWDownlinkPacket.event_data) != null && (list2 = uMGWEventData2.params) != null) {
                                    Iterator<T> it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            if (StringsKt__StringsJVMKt.equals("biz_seq_id", ((UMGWCustomData) next).key, true)) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    UMGWCustomData uMGWCustomData = (UMGWCustomData) next;
                                    if (uMGWCustomData != null && (str = uMGWCustomData.value) != null) {
                                        arrayList.add(new UMGWCustomData("biz_seq_id", str));
                                    }
                                }
                                String strLIZ = c2257821DIr.LIZ();
                                if (strLIZ != null) {
                                    arrayList.add(new UMGWCustomData("biz_log_id", strLIZ));
                                }
                                C1DJ4 c1dj43 = this.l;
                                Long l3 = uMGWEventData.token;
                                Intrinsics.checkNotNullExpressionValue(l3, "downlinkEventData.token");
                                C1DJ0 c1dj0LIZJ3 = c1dj43.LIZJ(l3.longValue());
                                if (c1dj0LIZJ3 != null) {
                                    byte[] bArrLIZIZ = c1dj0LIZJ3.f.LIZIZ();
                                    byteStringOf = ByteString.of(Arrays.copyOf(bArrLIZIZ, bArrLIZIZ.length));
                                    Intrinsics.checkNotNullExpressionValue(byteStringOf, "ByteString.of(*byteArray)");
                                } else {
                                    byteStringOf = ByteString.EMPTY;
                                }
                                UMGWEventData.Builder builder = new UMGWEventData.Builder();
                                builder.token(uMGWEventData.token);
                                builder.service(uMGWEventData.service);
                                builder.method(uMGWEventData.method);
                                builder.params(arrayList);
                                builder.payload(byteStringOf);
                                UMGWEventData uMGWEventDataBuild = builder.build();
                                UMGWUplinkPacket.Builder builder2 = new UMGWUplinkPacket.Builder();
                                builder2.unique_id(Long.valueOf(jLongValue));
                                builder2.event_type(UMGWEventType.UPLINK_ACK);
                                builder2.event_data(uMGWEventDataBuild);
                                UMGWUplinkPacket uMGWUplinkPacketBuild = builder2.build();
                                Integer num = uMGWEventData.service;
                                Intrinsics.checkNotNullExpressionValue(num, "downlinkEventData.service");
                                int iIntValue = num.intValue();
                                Integer num2 = uMGWEventData.method;
                                Intrinsics.checkNotNullExpressionValue(num2, "downlinkEventData.method");
                                int iIntValue2 = num2.intValue();
                                String type = PayloadItemType.PAYLOAD_TYPE_UMGW.getType();
                                byte[] bArrEncode = UMGWUplinkPacket.ADAPTER.encode(uMGWUplinkPacketBuild);
                                List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                PayloadItem payloadItem = c2257821DIr.LIZ;
                                if (payloadItem != null) {
                                    logId = payloadItem.getLogId();
                                } else {
                                    logId = jLongValue;
                                }
                                PayloadItem payloadItem2 = c2257821DIr.LIZ;
                                if (payloadItem2 != null) {
                                    jLongValue = payloadItem2.getSeqId();
                                }
                                this.p.LIZLLL(new PayloadItem(iIntValue, iIntValue2, type, "pb", bArrEncode, listEmptyList2, logId, jLongValue));
                                C1DHT c1dht2 = this.n;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("send ws ack: [service: ");
                                sb2.append(uMGWEventDataBuild.service);
                                sb2.append(", method: ");
                                sb2.append(uMGWEventDataBuild.method);
                                sb2.append(", token: ");
                                sb2.append(uMGWEventDataBuild.token);
                                sb2.append("], log_id: ");
                                sb2.append(c2257821DIr.LIZ());
                                sb2.append(", internal_ext: ");
                                sb2.append(C2257601DHv.LIZLLL(arrayList));
                                C1618190s6Q.LIZJ(c1dht2, StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
            }
        }
    }

    public C2257891DIy(Looper coreQueueLooper, C1DJ4 unifyLinkManager, C1DKW taskScheduler, C1DHT unifyTracer, UnifyMessageConfig unifyMessageConfig, UnifyWSState wsState) {
        Intrinsics.checkNotNullParameter(coreQueueLooper, "coreQueueLooper");
        Intrinsics.checkNotNullParameter(unifyLinkManager, "unifyLinkManager");
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        Intrinsics.checkNotNullParameter(unifyTracer, "unifyTracer");
        Intrinsics.checkNotNullParameter(unifyMessageConfig, "unifyMessageConfig");
        Intrinsics.checkNotNullParameter(wsState, "wsState");
        this.l = unifyLinkManager;
        this.f4694m = taskScheduler;
        this.n = unifyTracer;
        this.o = unifyMessageConfig;
        this.p = wsState;
        this.a = unifyMessageConfig.LJ();
        HandlerC1234290i7E handlerC1234290i7E = new HandlerC1234290i7E(coreQueueLooper, this);
        QmiHandler.setName2(handlerC1234290i7E, "UnifyMessageProvider_<init>_coreHandler");
        this.b = handlerC1234290i7E;
        HandlerC1234290i7E handlerC1234290i7E2 = new HandlerC1234290i7E(coreQueueLooper, this);
        QmiHandler.setName2(handlerC1234290i7E2, "UnifyMessageProvider_<init>_stateHandler");
        this.c = handlerC1234290i7E2;
        this.d = 1000L;
        this.e = 10L;
        this.f = "";
        this.j = new C1DHS(this);
        this.k = new C1DJ6();
    }
}
