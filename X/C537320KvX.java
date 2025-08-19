package X;

import Y.AOSubscribeS24S2100000_12;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.apm.ApmAgent;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537320KvX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(int i, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!C162600d3.LIZ) {
            return;
        }
        JSONObject jSONObject = new JSONObject(extra);
        jSONObject.put("error_code", i);
        ApmAgent.monitorEvent("profile_image_setting_error", jSONObject, null, null);
    }

    public static Observable LIZIZ(FragmentActivity activity, String filePath, String cert) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS24S2100000_12(filePath, activity, cert, 2)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0175 A[Catch: Exception -> 0x0179, TRY_LEAVE, TryCatch #4 {Exception -> 0x0179, blocks: (B:47:0x0170, B:49:0x0175), top: B:70:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a6 A[Catch: Exception -> 0x01aa, TRY_LEAVE, TryCatch #3 {Exception -> 0x01aa, blocks: (B:59:0x01a1, B:61:0x01a6), top: B:68:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r22v0, types: [android.graphics.Bitmap, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r20, java.lang.String r21, android.graphics.Bitmap r22) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C537320KvX.LIZ(java.lang.String, java.lang.String, android.graphics.Bitmap):boolean");
    }
}
