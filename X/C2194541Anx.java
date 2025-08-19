package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1Anx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194541Anx {
    public static C2194521Anv LIZIZ(MDMediaStruct mDMediaStruct, C2189241AfP type) {
        CopyrightStatus copyrightStatus;
        Intrinsics.checkNotNullParameter(type, "type");
        C2194521Anv c2194521AnvLIZ = LIZ(mDMediaStruct, type);
        if (c2194521AnvLIZ != null && (copyrightStatus = c2194521AnvLIZ.LJIJ) != null && copyrightStatus.canPlay()) {
            return c2194521AnvLIZ;
        }
        return null;
    }

    public static ArrayList LIZJ(ArrayList arrayList, C2189241AfP type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2194521Anv c2194521AnvLIZ = LIZ((MDMediaStruct) it.next(), type);
                if (c2194521AnvLIZ != null) {
                    arrayList2.add(c2194521AnvLIZ);
                }
            }
        }
        return arrayList2;
    }

    public static void LIZLLL(C2194521Anv c2194521Anv, String str) {
        Float floatOrNull;
        if (str == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        Float floatOrNull2 = null;
        if (jSONObject.has("loudness")) {
            try {
                String strOptString = jSONObject.optString("loudness");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla12.dat3.mdd", "pamet1j", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        } else {
            floatOrNull = null;
        }
        if (jSONObject.has("peak")) {
            try {
                String strOptString2 = jSONObject.optString("peak");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla12.dat3.mdd", "pamet1j", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
        c2194521Anv.setLoudness(floatOrNull);
        c2194521Anv.setPeak(floatOrNull2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2194521Anv LIZ(com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r7, X.C2189241AfP r8) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194541Anx.LIZ(com.ss.android.ugc.aweme.musicdsp.MDMediaStruct, X.1AfP):X.1Anv");
    }
}
