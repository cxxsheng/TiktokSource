package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.msg.data.SdkUplinkPacket;
import com.ss.ugc.live.sdk.msg.uplink.UplinkException;
import com.ss.ugc.live.sdk.msg.utils.WSUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: X.1DIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257901DIz {
    public final boolean LIZ;
    public AbstractC1607270roo<C19867812hd, ? extends Exception> LIZIZ;
    public AbstractC1607270roo<C19867812hd, ? extends Exception> LIZJ;
    public SdkUplinkPacket LIZLLL;
    public boolean LJ;
    public C19867812hd LJFF;
    public Exception LJI;
    public final C1DJF LJII;
    public Runnable LJIIIIZZ;
    public boolean LJIIIZ;
    public final long LJIIJ;
    public final long LJIIJJI;
    public final long LJIIL;
    public final C12Z6 LJIILIIL;
    public final InterfaceC1626610sK0 LJIILJJIL;

    public final boolean LJFF() {
        String path;
        try {
            Uri uri = Uri.parse(this.LJIILIIL.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(originHttpRequest.url)");
            path = uri.getPath();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.l.sd.ms.upl3.UplinkRequestItem", "supportOriginHttp", "java/lang/Exception", ProfileManager.VERSION);
            path = null;
        }
        if (!TextUtils.isEmpty(path) && !TextUtils.equals("/", path)) {
            return true;
        }
        return false;
    }

    public final SdkUplinkPacket LIZIZ() throws IOException {
        String path;
        Map<String, String> map = this.LJIILIIL.LIZJ;
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, String> map2 = this.LJIILIIL.LIZLLL;
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        byte[] bArrLIZ = this.LJIILIIL.LIZ();
        Intrinsics.checkNotNullExpressionValue(bArrLIZ, "originHttpRequest.postBody");
        try {
            Uri uri = Uri.parse(this.LJIILIIL.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(originHttpRequest.url)");
            path = uri.getPath();
            if (path == null) {
                path = this.LJIILIIL.LIZIZ;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.l.sd.ms.upl3.UplinkRequestItem", "generateRequestUplinkPacket", "java/lang/Exception", ProfileManager.VERSION);
            path = this.LJIILIIL.LIZIZ;
        }
        SdkUplinkPacket.Builder builder = new SdkUplinkPacket.Builder();
        builder.uniqueID(Long.valueOf(this.LJIIJ));
        builder.serviceID(Long.valueOf(this.LJIIJJI));
        builder.uri(path);
        builder.queryParams(map2);
        builder.headers(map);
        builder.payload(ByteString.of(Arrays.copyOf(bArrLIZ, bArrLIZ.length)));
        SdkUplinkPacket sdkUplinkPacketBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(sdkUplinkPacketBuild, "SdkUplinkPacket.Builder(…ad))\n            .build()");
        return sdkUplinkPacketBuild;
    }

    public final AbstractC1607270roo<C19867812hd, Exception> LIZ() {
        InterfaceC1430330nDQ interfaceC1430330nDQ;
        byte[] byteArray;
        int i;
        InterfaceC1430330nDQ interfaceC1430330nDQ2;
        SdkUplinkPacket sdkUplinkPacket = this.LIZLLL;
        C19867812hd c19867812hd = this.LJFF;
        Exception exc = this.LJI;
        if (sdkUplinkPacket != null) {
            ByteString byteString = sdkUplinkPacket.payload;
            if (byteString == null || (byteArray = byteString.toByteArray()) == null) {
                byteArray = new byte[0];
            }
            ArrayList arrayList = new ArrayList();
            Map<String, String> map = sdkUplinkPacket.headers;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    arrayList.add(new C1603020rhx(entry.getKey(), entry.getValue()));
                }
            }
            C19867712hc c19867712hc = new C19867712hc();
            Integer num = sdkUplinkPacket.statusCode;
            Intrinsics.checkNotNullExpressionValue(num, "packet.statusCode");
            int iIntValue = num.intValue();
            C19867812hd c19867812hd2 = c19867712hc.LIZ;
            c19867812hd2.LIZ = iIntValue;
            c19867812hd2.LIZIZ = sdkUplinkPacket.statusMessage;
            c19867812hd2.LIZLLL = byteArray;
            c19867812hd2.LIZJ = arrayList;
            C12Z6 c12z6 = this.LJIILIIL;
            c19867812hd2.LJFF = c12z6;
            if (this.LJ) {
                i = 1;
            } else {
                i = 2;
            }
            c19867812hd2.LJI = i;
            if (byteArray.length != 0 && (interfaceC1430330nDQ2 = c12z6.LJIIIZ) != null) {
                c19867712hc.LIZ.LJ = interfaceC1430330nDQ2.decode(byteArray);
            }
            return new C1607250rom(c19867712hc.LIZ);
        }
        if (c19867812hd != null) {
            byte[] bArr = c19867812hd.LIZLLL;
            if (bArr == null) {
                bArr = new byte[0];
            }
            C19867712hc c19867712hc2 = new C19867712hc();
            int i2 = c19867812hd.LIZ;
            C19867812hd c19867812hd3 = c19867712hc2.LIZ;
            c19867812hd3.LIZ = i2;
            c19867812hd3.LIZIZ = c19867812hd.LIZIZ;
            c19867812hd3.LIZLLL = bArr;
            c19867812hd3.LIZJ = c19867812hd.LIZJ;
            C12Z6 c12z62 = this.LJIILIIL;
            c19867812hd3.LJFF = c12z62;
            c19867812hd3.LJI = 0;
            if (bArr.length != 0 && (interfaceC1430330nDQ = c12z62.LJIIIZ) != null) {
                c19867712hc2.LIZ.LJ = interfaceC1430330nDQ.decode(bArr);
            }
            return new C1607250rom(c19867712hc2.LIZ);
        }
        if (exc != null) {
            return C19865812hJ.LIZ(exc);
        }
        if (this.LJIIIZ && this.LIZ) {
            C19867712hc c19867712hc3 = new C19867712hc();
            C19867812hd c19867812hd4 = c19867712hc3.LIZ;
            c19867812hd4.LIZ = 0;
            c19867812hd4.LIZIZ = "disable_response";
            c19867812hd4.LIZLLL = new byte[0];
            ArrayList arrayList2 = new ArrayList();
            C19867812hd c19867812hd5 = c19867712hc3.LIZ;
            c19867812hd5.LIZJ = arrayList2;
            c19867812hd5.LJFF = this.LJIILIIL;
            c19867812hd5.LJI = 1;
            return new C1607250rom(c19867812hd5);
        }
        return C19865812hJ.LIZ(new UplinkException(-3, "request not finish", null, null));
    }

    public final void LIZLLL(C19867812hd httpResponse, boolean z) {
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        this.LJFF = httpResponse;
        C1DJF c1djf = this.LJII;
        c1djf.getClass();
        c1djf.LJFF = System.currentTimeMillis();
        c1djf.LIZIZ = "origin_http";
        c1djf.LIZLLL = z;
        c1djf.LJI = true;
        c1djf.LJII = httpResponse.LIZ;
        String str = httpResponse.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "httpResponse.msg");
        c1djf.LJIIIIZZ = str;
        c1djf.LJIIIZ = C2257601DHv.LJFF(httpResponse);
    }

    public final void LIZJ(String useUplinkStrategy, boolean z, Exception exception) {
        int statusCode;
        String logId;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(useUplinkStrategy, "useUplinkStrategy");
        this.LJI = exception;
        C1DJF c1djf = this.LJII;
        c1djf.getClass();
        c1djf.LJFF = System.currentTimeMillis();
        c1djf.LIZIZ = useUplinkStrategy;
        c1djf.LIZLLL = z;
        c1djf.LJI = false;
        if (exception instanceof UplinkException) {
            statusCode = ((UplinkException) exception).getStatusCode();
        } else {
            statusCode = -1;
        }
        c1djf.LJII = statusCode;
        String message = exception.getMessage();
        if (message == null) {
            message = "Unknown Exception";
        }
        c1djf.LJIIIIZZ = message;
        if (exception instanceof UplinkException) {
            logId = ((UplinkException) exception).getLogId();
        } else {
            logId = null;
        }
        c1djf.LJIIIZ = logId;
    }

    public final void LJ(SdkUplinkPacket uplinkPacket, String useUplinkStrategy, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uplinkPacket, "uplinkPacket");
        Intrinsics.checkNotNullParameter(useUplinkStrategy, "useUplinkStrategy");
        this.LJ = z2;
        this.LIZLLL = uplinkPacket;
        C1DJF c1djf = this.LJII;
        c1djf.getClass();
        c1djf.LJFF = System.currentTimeMillis();
        c1djf.LIZIZ = useUplinkStrategy;
        c1djf.LIZLLL = z;
        c1djf.LJI = true;
        Integer num = uplinkPacket.statusCode;
        Intrinsics.checkNotNullExpressionValue(num, "uplinkPacket.statusCode");
        c1djf.LJII = num.intValue();
        String str = uplinkPacket.statusMessage;
        Intrinsics.checkNotNullExpressionValue(str, "uplinkPacket.statusMessage");
        c1djf.LJIIIIZZ = str;
        c1djf.LJIIIZ = WSUtils.LIZ(uplinkPacket);
    }

    public C2257901DIz(long j, long j2, long j3, C12Z6 originHttpRequest, InterfaceC1626610sK0 httpCallback) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(originHttpRequest, "originHttpRequest");
        Intrinsics.checkNotNullParameter(httpCallback, "httpCallback");
        this.LJIIJ = j;
        this.LJIIJJI = j2;
        this.LJIIL = j3;
        this.LJIILIIL = originHttpRequest;
        this.LJIILJJIL = httpCallback;
        Map<String, String> map = originHttpRequest.LIZJ;
        if (map != null && (str = map.get("BYTELINK-DISABLE-RESPONSE")) != null) {
            z = Boolean.parseBoolean(str);
        } else {
            z = false;
        }
        this.LIZ = z;
        this.LJII = new C1DJF(j, j2);
    }
}
