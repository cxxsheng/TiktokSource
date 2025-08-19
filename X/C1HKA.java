package X;

import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.pcdn.api.IPCDNDownloader;
import com.bytedance.android.live.pcdn.api.PCDNLogger;
import com.bytedance.android.live.pcdn.api.PCDNManager;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HKA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HKA {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    public static IPCDNDownloader LIZIZ() {
        PCDNLogger.INSTANCE.setOuterLogger(new C1HKE() { // from class: X.0shs
            @Override // X.C1HKE
            public final void v(String str, String str2) {
            }

            @Override // X.C1HKE
            public final void d(String str, String str2) {
                C21223317um.LIZ(str, str2);
            }

            @Override // X.C1HKE
            public final void i(String str, String str2) {
                C21223317um.LIZLLL(str, str2);
            }

            @Override // X.C1HKE
            public final void w(String str, String str2) {
                C21223317um.LJ(str, str2, null);
            }

            @Override // X.C1HKE
            public final void w(String str, Throwable th) {
                C21223317um.LJ(str, "", th);
            }

            @Override // X.C1HKE
            public final void e(String str, String str2, Throwable th) {
                C21223317um.LIZIZ(str, str2, th);
            }

            @Override // X.C1HKE
            public final void monitorEvent(String serviceName, JSONObject category, JSONObject metrics, JSONObject extras) throws JSONException {
                boolean z = C1641790siU.LIZ;
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(metrics, "metrics");
                Intrinsics.checkNotNullParameter(extras, "extras");
                C1640980shB c1640980shB = new C1640980shB();
                c1640980shB.LIZLLL.LIZ(EventModule.PCDN);
                C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
                Iterator<String> itKeys = category.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    Object obj = category.get(next);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    c406200FpX.LIZ(next, obj);
                }
                C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZIZ);
                Iterator<String> itKeys2 = metrics.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    Intrinsics.checkNotNull(next2);
                    Object obj2 = metrics.get(next2);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    c406200FpX2.LIZ(next2, obj2);
                }
                C406200FpX c406200FpX3 = new C406200FpX(c1640980shB.LIZJ);
                Iterator<String> itKeys3 = extras.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    Intrinsics.checkNotNull(next3);
                    Object obj3 = extras.get(next3);
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    c406200FpX3.LIZ(next3, obj3);
                }
                InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                C1641780siT c1641780siT = c1640980shB.LIZLLL;
                interfaceC1639920sfT.vi(serviceName, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
            }
        });
        return PCDNManager.INSTANCE.getDownloader();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C442650HHg.LIZ()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("pcdn_basepath");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C442650HHg.LIZ()).getAbsolutePath());
        sb2.append(str);
        sb2.append("pcdn_cachepath");
        LIZIZ = StringBuilderCache.release(sb2);
        LIZJ = C442650HHg.LIZ().getDir("assets", 0).getAbsolutePath();
    }

    public static boolean LIZ() {
        int i;
        ReadOnlyProperty readOnlyProperty = C1646440spz.LJIIIIZZ;
        KProperty<?>[] kPropertyArr = C1646440spz.LIZ;
        C1560630qba c1560630qba = (C1560630qba) readOnlyProperty.getValue(null, kPropertyArr[7]);
        if (C1641000shD.LIZ()) {
            i = 10001;
        } else if (C1641000shD.LIZIZ()) {
            i = BuildConfig.VERSION_CODE;
        } else {
            i = ((C1560630qba) readOnlyProperty.getValue(null, kPropertyArr[7])).LJ;
        }
        c1560630qba.LJ = i;
        c1560630qba.LIZ = LIZ;
        c1560630qba.LIZIZ = LIZIZ;
        c1560630qba.LJFF = LIZJ;
        c1560630qba.LJI = DeviceRegisterManager.getDeviceId();
        c1560630qba.LIZJ = 104857600L;
        c1560630qba.LIZLLL = 104857600L;
        int iInit = LIZIZ().init(GsonProtectorUtils.toJson(C0E5W.LIZJ, c1560630qba), new C1HKC() { // from class: X.1HKB
            @Override // X.C1HKC, com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener
            public final void notifyOdlLog(int i2, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyOdlLog, msgType = ");
                sb.append(i2);
                sb.append(", msgValue = ");
                sb.append(str);
                C21223317um.LIZ("PcdnDownloader", StringBuilderCache.release(sb));
            }

            @Override // X.C1HKC, com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener
            public final void notifyPointLog(int i2, String str) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                C1641790siU.LJIILJJIL(jSONObject, "msgType", Integer.valueOf(i2));
                C1641790siU.LJIILJJIL(jSONObject, "msgValue", str);
            }
        });
        if (iInit != 0) {
            LIZIZ().destroy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init fail, result code = ");
            sb.append(iInit);
            C21223317um.LIZ("PcdnDownloader", StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }
}
