package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.nativebuffer.SuperBuffer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.GsonUtil;
import com.google.gson.internal.bind.ProxyJsonReader;
import com.google.gson.stream.JsonReader;
import java.io.StringReader;

/* renamed from: X.0jaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290880jaV {
    public static byte[] LIZIZ(Object obj, C1290830jaQ c1290830jaQ) {
        try {
            SuperBuffer superBuffer = new SuperBuffer();
            try {
                superBuffer.create();
                superBuffer.writeInt(1112756046);
                superBuffer.writeByte((byte) 1);
                C1290860jaT.LJIIIIZZ((byte) 1, obj, superBuffer, c1290830jaQ);
                return superBuffer.getBits();
            } finally {
                superBuffer.destroy();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bin3.bin4", "tbin4", "java/lang/Throwable", ProfileManager.VERSION);
            Log.getStackTraceString(th);
            EnsureManager.ensureNotReachHere(th, "toBin", null);
            return null;
        }
    }

    public static void LIZ(Class cls, String str, String str2) {
        if (C1290860jaT.LJI == null) {
            synchronized (C1290860jaT.class) {
                if (C1290860jaT.LJI == null) {
                    C1290860jaT.LJI = new Gson();
                }
            }
        }
        Gson gson = C1290860jaT.LJI;
        C1290830jaQ c1290830jaQ = new C1290830jaQ();
        ProxyJsonReader proxyJsonReader = new ProxyJsonReader(new JsonReader(new StringReader(str2)), c1290830jaQ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(proxyJsonReader, GsonUtil.readLenient(gson));
        Object objFromJson = GsonProtectorUtils.fromJson(gson, proxyJsonReader, cls);
        if (objFromJson != null) {
            byte[] bArrLIZIZ = LIZIZ(objFromJson, c1290830jaQ);
            Keva kevaLJI = C1290860jaT.LJI();
            String strLJFF = C1290860jaT.LJFF(str);
            String strLJ = C1290860jaT.LJ(str);
            if (bArrLIZIZ != null) {
                kevaLJI.storeBytes(strLJFF, bArrLIZIZ);
                kevaLJI.storeLong(strLJ, C1290860jaT.LIZLLL());
                return;
            }
            if (kevaLJI.contains(strLJ)) {
                kevaLJI.erase(strLJ);
            }
            if (!kevaLJI.contains(strLJFF)) {
                return;
            }
            kevaLJI.erase(strLJFF);
        }
    }
}
