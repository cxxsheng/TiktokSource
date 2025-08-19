package X;

import com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser;
import com.bytedance.android.ecom.bcm.track.impl.monitor.RequestBstMonitor;
import com.bytedance.android.ecom.bcm.track.impl.monitor.RequestChecker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.JsonElement;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.1Ey8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302771Ey8 {
    public static boolean LIZ(String str, String str2, String str3, TypedOutput typedOutput, List list) throws UnsupportedEncodingException {
        String strDropLast;
        JsonElement jsonElementLIZJ;
        if (typedOutput != null) {
            if (str.length() > 0 && StringsKt___StringsKt.last(str) == '/') {
                strDropLast = StringsKt___StringsKt.dropLast(str, 1);
            } else {
                strDropLast = str;
            }
            List<C963270b46> checkPoint = RequestBstMonitor.INSTANCE.getCheckPoint(strDropLast);
            if (checkPoint != null && !(!Intrinsics.areEqual(str3, "POST")) && !checkPoint.isEmpty() && !checkPoint.isEmpty()) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                typedOutput.writeTo(byteArrayOutputStream);
                String string = byteArrayOutputStream.toString("UTF-8");
                Intrinsics.checkExpressionValueIsNotNull(string, "output.toString(RequestBstMonitor.DEFAULT_CHARSET)");
                C2302131Ex6 c2302131Ex6 = new C2302131Ex6(str, str2, str3, checkPoint, list, string);
                if (!StringsKt__StringsKt.contains$default((CharSequence) c2302131Ex6.LIZLLL, (CharSequence) "bcm_chain", false, 2, (Object) null)) {
                    return true;
                }
                List<C963270b46> list2 = c2302131Ex6.LJ;
                try {
                    jsonElementLIZJ = C155N.LIZIZ.LIZIZ(c2302131Ex6.LIZLLL);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.BcmChainValidChecker", "request2JsonV2", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (jsonElementLIZJ == null) {
                    jsonElementLIZJ = ContentParser.Form.LIZJ(c2302131Ex6.LIZLLL);
                }
                String str4 = c2302131Ex6.LIZ;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C967430bAo.LIZ;
                Object requestChecker = concurrentHashMap.get(str4);
                if (requestChecker == null) {
                    requestChecker = new RequestChecker(list2);
                    concurrentHashMap.put(str4, requestChecker);
                }
                ArrayList arrayList = (ArrayList) ((RequestChecker) requestChecker).LIZ(jsonElementLIZJ);
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((C967440bAp) it.next()).LIZ) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
