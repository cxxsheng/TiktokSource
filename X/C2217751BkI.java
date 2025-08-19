package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;

/* renamed from: X.1BkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217751BkI {
    public static final ConcurrentHashMap<String, C2217811BkO> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(C2217771BkK c2217771BkK) {
        FragmentActivity fragmentActivity;
        String str;
        C2218121Bkt.LJFF = false;
        Lazy lazy = TranscodeLog.LIZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预转码链路");
        if (c2217771BkK != null && c2217771BkK.LIZIZ) {
            str = "成功";
        } else {
            str = "失败";
        }
        sb.append(str);
        TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb), new C19840112dA());
    }
}
