package X;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.utils.GsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.command.bean.impl.request.PlayRequest;
import com.ss.cast.command.bean.impl.response.PlayResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.1BaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211651BaS extends AbstractC2211781Baf {
    public static final String LJJIIZ = C2211651BaS.class.getSimpleName();
    public C2211741Bab LJJIII;
    public final CastLogger LJJIIJ;
    public C2211671BaU LJJIIJZLJL;

    public C2211651BaS(ContextManager.CastContext castContext) {
        super(castContext);
        this.LJJIIJ = ContextManager.getLogger(castContext);
    }

    @Override // X.AbstractC2211781Baf
    public final String LJIILLIIL(Object obj) {
        if (GsonUtils.shouldCreateExclusionStrategyGson()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("ping");
            arrayList.add("supportGetDeviceInfo");
            arrayList.add("bdlinkCmdVersion");
            arrayList.add("isSupportSubscriber");
            arrayList.add("userId");
            arrayList.add("deviceId");
            arrayList.add("vid");
            GsonUtils.createExclusionStrategyGson(arrayList);
        }
        return GsonUtils.toJsonExclusionIgnoreException(obj);
    }

    public final void LJIIZILJ(InterfaceC2211691BaW interfaceC2211691BaW) {
        if (this.LJIIIIZZ == null) {
            interfaceC2211691BaW.onError(30000000, "device is null");
            return;
        }
        String str = this.LJIIIIZZ.ip;
        int i = this.LJIIIIZZ.port;
        C2211741Bab c2211741Bab = this.LJJIII;
        if (c2211741Bab != null && TextUtils.equals(str, c2211741Bab.LIZIZ) && i == c2211741Bab.LIZJ && this.LJJIII.LIZJ()) {
            interfaceC2211691BaW.onConnected();
            return;
        }
        C2211741Bab c2211741Bab2 = this.LJJIII;
        if (c2211741Bab2 != null) {
            c2211741Bab2.LIZ();
        }
        C2211741Bab c2211741Bab3 = new C2211741Bab(this.LJIIIZ, str, i, interfaceC2211691BaW);
        this.LJJIII = c2211741Bab3;
        C2211681BaV c2211681BaV = new C2211681BaV(this);
        C2211731Baa c2211731Baa = c2211741Bab3.LJII;
        if (c2211731Baa != null) {
            c2211731Baa.LJFF = c2211681BaV;
        }
        InterfaceC460190HuQ interfaceC460190HuQ = new InterfaceC460190HuQ() { // from class: X.1BaN
            @Override // X.InterfaceC460190HuQ
            public final void onSuccess(String str2) {
                C2211501BaD c2211501BaD = this.LIZ.LJJII;
                if (c2211501BaD != null) {
                    c2211501BaD.LIZ(str2);
                }
            }

            @Override // X.InterfaceC460190HuQ
            public final void onError(int i2, String str2) {
                CastLogger castLogger = this.LIZ.LJJIIJ;
                String str3 = C2211651BaS.LJJIIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" receive msg errCode ");
                sb.append(i2);
                sb.append(" errDesc ");
                sb.append(str2);
                castLogger.d(str3, StringBuilderCache.release(sb));
                this.LIZ.LJIJI(i2, str2, "");
            }
        };
        C2211751Bac c2211751Bac = c2211741Bab3.LJI;
        c2211751Bac.LJFF = interfaceC460190HuQ;
        RunnableC460200HuR runnableC460200HuR = c2211751Bac.LIZIZ;
        if (runnableC460200HuR != null) {
            runnableC460200HuR.b = interfaceC460190HuQ;
        }
        c2211741Bab3.LIZIZ();
    }

    @Override // X.AbstractC2211781Baf
    public final void LJIIIZ(String str, boolean z) {
        LJIIZILJ(new C2211661BaT(this, str, z));
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.1BaM] */
    @Override // X.AbstractC2211781Baf
    public final void LJIIJJI(ServiceInfo serviceInfo, final String str) {
        C2211741Bab c2211741Bab = this.LJJIII;
        if (c2211741Bab != null) {
            String str2 = serviceInfo.ip;
            int i = serviceInfo.port;
            if (TextUtils.equals(str2, c2211741Bab.LIZIZ) && i == c2211741Bab.LIZJ && this.LJJIII.LIZJ()) {
                LJIIIZ(str, false);
                return;
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str3 = LJJIIZ;
        if (zIsEmpty) {
            this.LJJIIJ.d(str3, " sendCmdInShortConnection msg is null");
            return;
        }
        final String str4 = serviceInfo.ip;
        final int i2 = serviceInfo.port;
        final ContextManager.CastContext castContext = this.LJIIIZ;
        final ?? r7 = new InterfaceC460190HuQ() { // from class: X.1BaM
            @Override // X.InterfaceC460190HuQ
            public final void onSuccess(String str5) {
                C2211501BaD c2211501BaD = this.LIZ.LJJII;
                if (c2211501BaD != null) {
                    c2211501BaD.LIZ(str5);
                }
            }

            @Override // X.InterfaceC460190HuQ
            public final void onError(int i3, String str5) {
                CastLogger castLogger = this.LIZ.LJJIIJ;
                String str6 = C2211651BaS.LJJIIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" sendCmdInShortConnection errCode ");
                sb.append(i3);
                sb.append(" errDesc ");
                sb.append(str5);
                castLogger.d(str6, StringBuilderCache.release(sb));
            }
        };
        Dispatcher.getInstance().enqueue(new Runnable(castContext, str, str4, i2, r7) { // from class: X.0HuP
            public static final String f = RunnableC460180HuP.class.getSimpleName();
            public CallbackRunnable _d_p;
            public final String a;
            public final CastLogger b;
            public final String c;
            public final int d;
            public final InterfaceC460190HuQ e;

            /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01b6 A[Catch: Exception -> 0x01bf, TryCatch #6 {Exception -> 0x01bf, blocks: (B:70:0x01b1, B:72:0x01b6, B:74:0x01bb), top: B:87:0x01b1 }] */
            /* JADX WARN: Removed duplicated region for block: B:87:0x01b1 A[EXC_TOP_SPLITTER, PHI: r1 r3 r4 r9
              0x01b1: PHI (r1v1 'th' java.lang.Throwable) = (r1v5 'th' java.lang.Throwable), (r1v18 'th' java.lang.Throwable) binds: [B:69:0x01af, B:43:0x015b] A[DONT_GENERATE, DONT_INLINE]
              0x01b1: PHI (r3v1 java.io.BufferedInputStream) = (r3v3 java.io.BufferedInputStream), (r3v9 java.io.BufferedInputStream) binds: [B:69:0x01af, B:43:0x015b] A[DONT_GENERATE, DONT_INLINE]
              0x01b1: PHI (r4v1 java.io.OutputStream) = (r4v2 java.io.OutputStream), (r4v5 java.io.OutputStream) binds: [B:69:0x01af, B:43:0x015b] A[DONT_GENERATE, DONT_INLINE]
              0x01b1: PHI (r9v1 java.net.Socket) = (r9v4 java.net.Socket), (r9v6 java.net.Socket) binds: [B:69:0x01af, B:43:0x015b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 457
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC460180HuP.run():void");
            }

            {
                this.a = str;
                this.c = str4;
                this.d = i2;
                this.e = r7;
                this.b = ContextManager.getLogger(castContext);
            }
        });
    }

    public final void LJIJ(PlayRequest playRequest, PlayResponse playResponse) {
        Map<String, String> map;
        String connectId;
        String connectId2;
        String connectId3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request : ");
        sb.append(playRequest);
        sb.append(" response : ");
        sb.append(playResponse);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LJIIIIZZ != null) {
            map = this.LJIIIIZZ.deviceParams;
        } else {
            map = null;
        }
        if (playResponse != null && playResponse.getCode() != 0) {
            HashMap map2 = new HashMap();
            map2.put("error_code", String.valueOf(playResponse.getCode()));
            map2.put(PushMessageHelper.ERROR_MESSAGE, playResponse.getMsg());
            if (map != null) {
                map2.putAll(map);
            }
            CastMonitor castMonitor = this.LJIIJJI;
            if (playRequest != null) {
                connectId2 = playRequest.getConnectId();
            } else {
                connectId2 = this.LJIILIIL;
            }
            castMonitor.sendSourceEvent("bddlna_cmd_uri_failure_info", map2, connectId2);
            HashMap map3 = new HashMap();
            map3.put("state", "failure");
            map3.put("err_code", String.valueOf(playResponse.getCode()));
            map3.put("err_msg", playResponse.getMsg());
            if (playRequest != null) {
                connectId3 = playRequest.getConnectId();
            } else {
                connectId3 = this.LJIILIIL;
            }
            map3.put("connect_id", connectId3);
            map3.put("cast_protocol", "BDLE".toLowerCase(Locale.ROOT));
            if (map != null) {
                map3.putAll(map);
            }
            this.LJIILJJIL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDDLNA_PLAY, map3);
            return;
        }
        this.LJIIJJI.sendSourceEvent("BDDLNA_Play_Cmd_Success", strRelease, this.LJIILIIL);
        if (this.LJIILJJIL == null) {
            return;
        }
        HashMap map4 = new HashMap();
        map4.put("state", "success");
        if (playRequest != null) {
            connectId = playRequest.getConnectId();
        } else {
            connectId = this.LJIILIIL;
        }
        map4.put("connect_id", connectId);
        map4.put("cast_protocol", "BDLE".toLowerCase(Locale.ROOT));
        if (map != null) {
            map4.putAll(map);
        }
        this.LJIILJJIL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDDLNA_PLAY, map4);
    }

    public final void LJIJI(int i, String str, String str2) {
        Map<String, String> map;
        HashMap map2 = new HashMap();
        map2.put("cast_protocol", "BDLE".toLowerCase(Locale.ROOT));
        map2.put("err_code", String.valueOf(i));
        map2.put("err_msg", str);
        map2.put(MiPushMessage.KEY_CONTENT, C21758119yq.LIZ(this.LJIIIZ, C21758119yq.LIZJ(this.LJIIIIZZ), str2, str2));
        if (this.LJIIIIZZ != null && (map = this.LJIIIIZZ.deviceParams) != null) {
            map2.putAll(map);
        }
        this.LJIILJJIL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDLE_ERROR, map2);
        this.LJIIJJI.sendSourceEvent("bdle_protocol_error", map2, null, this.LJIILIIL);
    }
}
