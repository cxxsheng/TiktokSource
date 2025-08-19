package X;

import Y.ACallableS31S0201000_26;
import android.graphics.Bitmap;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0gy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190210gy8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(VisualSearchParams visualSearchParams) {
        String srcImage;
        if (visualSearchParams == null) {
            return true;
        }
        ScanHistory scanData = visualSearchParams.getScanData();
        if (scanData != null) {
            srcImage = scanData.getSrcImage();
        } else {
            srcImage = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(srcImage) || StringUtilsKt.isNonNullOrEmpty(visualSearchParams.getTosUri()) || StringUtilsKt.isNonNullOrEmpty(visualSearchParams.getMultiQueryOriginalUrl())) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(String key, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        int i2 = 0;
        try {
            String string = bundle.getString(key);
            if (string != null) {
                i = Integer.parseInt(string);
            } else {
                i = 0;
            }
            i2 = bundle.getInt(key, i);
            return i2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis1.ut.vis4", "gint3saf1", "java/lang/Throwable", ProfileManager.VERSION);
            return i2;
        }
    }

    public static boolean LIZ(int i, VisualSearchParams visualSearchParams, Bitmap bitmap, String str) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 3;
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                return true;
            }
            intRef.element = 1;
        }
        if (LIZJ(visualSearchParams) || StringUtilsKt.isNonNullOrEmpty(str)) {
            return true;
        }
        Task.callInBackground(new ACallableS31S0201000_26(i, intRef, visualSearchParams, 4));
        return false;
    }
}
