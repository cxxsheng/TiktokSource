package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickDiggResManagerKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14HW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HW {
    public static boolean LIZ(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        boolean z = false;
        if (TextUtils.isEmpty(channel)) {
            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", "isDoubleClickResExist >>> channel empty");
            return false;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("show_and_vanish.json");
        boolean zCheckIsExists = GeckoUtils.checkIsExists(channel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel(");
        sb.append(channel);
        sb.append(") exist: ");
        sb.append(zCheckIsExists);
        DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb));
        if (zCheckIsExists) {
            Iterator it = listListOf.iterator();
            z = true;
            while (it.hasNext()) {
                String strLIZIZ = LIZIZ(channel, (String) it.next());
                if (!FileUtils.LIZ(strLIZIZ)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZIZ);
                    sb2.append(" not exist");
                    ALog.e("DoubleClickDigg", StringBuilderCache.release(sb2));
                    z = false;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("channel(");
            sb3.append(channel);
            sb3.append(") all file exist:");
            sb3.append(z);
            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("isDoubleClickResExist >>> ");
        sb4.append(z);
        DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb4));
        return z;
    }

    public static String LIZIZ(String str, String str2) {
        String channelPath = GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), str);
        if (FileUtils.LIZ(channelPath)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(channelPath);
            sb.append('/');
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return null;
    }
}
