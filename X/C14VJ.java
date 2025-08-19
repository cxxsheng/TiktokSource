package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14VJ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14VJ {
    public static final Gson LIZ = new Gson();
    public static CopyOnWriteArrayList<C20298914Oa> LIZIZ;

    public static void LIZ(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setWidgetBubble widgetName =");
            sb.append(str);
            LuckyDogALog.i("WidgetBubbleManager", StringBuilderCache.release(sb));
            return;
        }
        try {
            if (LIZIZ == null) {
                CopyOnWriteArrayList<C20298914Oa> copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ.fromJson(SharePrefHelper.getInstance().getPref("lucky_widget_bubble_sp", ""), new TypeToken<CopyOnWriteArrayList<C20298914Oa>>() { // from class: X.14VK
                }.getType());
                LIZIZ = copyOnWriteArrayList;
                if (copyOnWriteArrayList == null) {
                    LIZIZ = new CopyOnWriteArrayList<>();
                }
            }
            CopyOnWriteArrayList<C20298914Oa> copyOnWriteArrayList2 = LIZIZ;
            if (copyOnWriteArrayList2 != null) {
                Iterator<C20298914Oa> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    C20298914Oa next = it.next();
                    if (Intrinsics.areEqual(next.LIZ, str)) {
                        next.LIZIZ = str2;
                        next.LIZJ = z;
                        SharePrefHelper.getInstance().setPref("lucky_widget_bubble_sp", LIZ.toJson(LIZIZ));
                        return;
                    }
                }
            }
            C20298914Oa c20298914Oa = new C20298914Oa(str, str2, z);
            CopyOnWriteArrayList<C20298914Oa> copyOnWriteArrayList3 = LIZIZ;
            if (copyOnWriteArrayList3 != null) {
                copyOnWriteArrayList3.add(c20298914Oa);
            }
            SharePrefHelper.getInstance().setPref("lucky_widget_bubble_sp", LIZ.toJson(LIZIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.w.WidgetBubbleManager", "setWidgetBubble", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setWidgetBubble fail, e=");
            sb2.append(e.getMessage());
            LuckyDogALog.i("WidgetBubbleManager", StringBuilderCache.release(sb2));
        }
    }
}
