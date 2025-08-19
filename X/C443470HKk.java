package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;

/* renamed from: X.0HKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443470HKk {
    public static boolean LIZ(Intent intent) {
        HashSet hashSet = new HashSet();
        hashSet.add("android.intent.action.CHOOSER");
        hashSet.add("android.intent.action.SEND");
        hashSet.add("android.intent.action.SEND_MULTIPLE");
        hashSet.add("android.media.action.IMAGE_CAPTURE");
        hashSet.add("android.media.action.IMAGE_CAPTURE_SECURE");
        hashSet.add("android.media.action.VIDEO_CAPTURE");
        if (hashSet.contains(intent.getAction())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isSafeIntent]return false because intent action is ");
            sb.append(intent.getAction());
            C0HZA.LJIIIZ("IntentSecurityUtils", StringBuilderCache.release(sb));
            return false;
        }
        if ((intent.getFlags() & 195) != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[isSafeIntent]return false because intent flag is ");
            sb2.append(intent.getFlags());
            C0HZA.LJIIIZ("IntentSecurityUtils", StringBuilderCache.release(sb2));
            return false;
        }
        C0HZA.LJI("IntentSecurityUtils", "[isSafeIntent]return true");
        return true;
    }
}
