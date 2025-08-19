package X;

import android.graphics.BitmapFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import kotlin.Pair;

/* renamed from: X.0Kau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524530Kau {
    public static final Pair<Integer, Integer> LIZ(String str) {
        if (str != null && str.length() != 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                FileAdapterUtils.LIZLLL(str, options);
                return new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ima94", "gbitorisi", "java/lang/Exception", ProfileManager.VERSION);
                return new Pair<>(0, 0);
            }
        }
        return new Pair<>(0, 0);
    }
}
