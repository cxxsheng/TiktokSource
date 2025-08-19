package X;

import com.bytedance.android.live.api.exceptions.local.ResponseNoDataException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URL;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PNm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648110PNm {
    public static boolean LIZ;
    public static final boolean LIZIZ;

    static {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OpD
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZIZ = value.booleanValue();
    }

    public static boolean LIZJ() {
        if (C0Q6W.LJJJ().LJIIIIZZ() && C0Q6W.LJJJ().LJIIJJI() && !LIZ) {
            return true;
        }
        return false;
    }

    public static String LIZIZ() {
        try {
            String path = new URL((String) C0Q6W.D2.getValue(null, C0Q6W.LIZ[417])).getPath();
            Intrinsics.checkNotNull(path);
            return (String) CollectionsKt___CollectionsKt.lastOrNull(StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.uti.ham2", "hamavlipsymodfina", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZ(Throwable th) {
        C1430760nE7 response;
        String str;
        if (th instanceof CustomApiServerException) {
            String xTtLogId = ((CustomApiServerException) th).getXTtLogId();
            Intrinsics.checkNotNull(xTtLogId);
            return xTtLogId;
        }
        if ((th instanceof ResponseNoDataException) && (response = ((ResponseNoDataException) th).getResponse()) != null && (str = response.logId) != null) {
            return str;
        }
        return "";
    }
}
