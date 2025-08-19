package X;

import android.graphics.RectF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0O5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617960O5n {
    public static final /* synthetic */ int LIZ = 0;

    public static RectF LIZ(int i, int i2, String detection) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(detection, "detection");
        RectF rectF = new RectF();
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) detection, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            float f = Float.parseFloat((String) listSplit$default.get(0));
            float f2 = Float.parseFloat((String) listSplit$default.get(1));
            float f3 = Float.parseFloat((String) listSplit$default.get(2));
            float f4 = Float.parseFloat((String) listSplit$default.get(3));
            float f5 = i;
            float f6 = i2;
            rectF.left = f * f5;
            rectF.top = f2 * f6;
            rectF.right = f3 * f5;
            rectF.bottom = f4 * f6;
            return rectF;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.cro2.uti.cro18", "gdet6rec16", "java/lang/Exception", ProfileManager.VERSION);
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = 0.0f;
            rectF.bottom = 0.0f;
            return rectF;
        }
    }
}
