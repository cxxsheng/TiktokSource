package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.window.WindowTopActivityListener;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.ArrayList;

/* renamed from: X.1534, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1534 {
    public static Activity LIZJ() {
        Activity[] activityStack = LifecycleSDK.getActivityStack();
        int length = activityStack.length - 1;
        int appId = LuckyDogApiConfigManager.INSTANCE.getAppId();
        int i = 0;
        if (appId == 35 || appId == 2329 || appId == 8663 || appId == 1128) {
            while (i <= length) {
                Activity activity = activityStack[length - i];
                if (activity != null && !activity.isFinishing() && activity.getComponentName() != null && WindowTopActivityListener.INSTANCE.getResumeActivity().contains(activity.getComponentName().getClassName())) {
                    return activity;
                }
                i++;
            }
        } else {
            while (i <= length) {
                Activity activity2 = activityStack[length - i];
                if (activity2 != null && !activity2.isFinishing()) {
                    return activity2;
                }
                i++;
            }
        }
        return LifecycleSDK.getTopActivity();
    }

    public static boolean LIZIZ(AnonymousClass1538 anonymousClass1538) {
        String str;
        boolean zLIZIZ = false;
        int i = anonymousClass1538.LIZ.getInt("position", 0);
        Activity activityLIZJ = LIZJ();
        if (activityLIZJ == null) {
            LuckyDogLogger.i("WindowPollUtils", "eligiblePollLetter: top activity is null");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eligiblePollLetter: position: ");
        sb.append(i);
        sb.append(", activity = ");
        sb.append(activityLIZJ);
        sb.append(", data = ");
        sb.append(anonymousClass1538.LIZ());
        LuckyDogLogger.i("WindowPollUtils", StringBuilderCache.release(sb));
        if (i == 3) {
            ArrayList<String> stringArrayList = anonymousClass1538.LIZ.getStringArrayList("allow_list");
            if (stringArrayList != null && stringArrayList.size() != 0) {
                boolean zContains = stringArrayList.contains(activityLIZJ.getComponentName().getClassName());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("eligiblePollLetter: allowList'size = ");
                sb2.append(stringArrayList.size());
                sb2.append(", allowList = ");
                sb2.append(stringArrayList);
                sb2.append(", result = ");
                sb2.append(zContains);
                LuckyDogLogger.i("WindowPollUtils", StringBuilderCache.release(sb2));
                if (!zContains) {
                    anonymousClass1538.LIZLLL = "not_allowed";
                }
                return zContains;
            }
            LuckyDogLogger.i("WindowPollUtils", "eligiblePollLetter: allowList is null or size == 0");
            anonymousClass1538.LIZLLL = "allow_list_null";
            return false;
        }
        if (i == 4) {
            ArrayList<String> stringArrayList2 = anonymousClass1538.LIZ.getStringArrayList("block_list");
            if (stringArrayList2 != null && stringArrayList2.size() != 0) {
                boolean z = !stringArrayList2.contains(activityLIZJ.getComponentName().getClassName());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("eligiblePollLetter: blockList'size = ");
                sb3.append(stringArrayList2.size());
                sb3.append(", blockList = ");
                sb3.append(stringArrayList2);
                sb3.append(", result = ");
                sb3.append(z);
                LuckyDogLogger.i("WindowPollUtils", StringBuilderCache.release(sb3));
                if (!z) {
                    anonymousClass1538.LIZLLL = "in_block";
                }
                return z;
            }
            LuckyDogLogger.i("WindowPollUtils", "eligiblePollLetter: blockList is null or size == 0");
            return true;
        }
        if (i != 5) {
            return true;
        }
        boolean zIsFeedTabSelected = LuckyDogApiConfigManager.INSTANCE.isFeedTabSelected();
        boolean z2 = LuckyDogSDKApiManager.getInstance().LJIL;
        if (z2) {
            ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
            if (iLuckyDogAppConfig != null) {
                zLIZIZ = iLuckyDogAppConfig.LIZIZ();
            }
            zIsFeedTabSelected = zLIZIZ;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("eligiblePollLetter, feedTabSelected = ");
        sb4.append(zIsFeedTabSelected);
        sb4.append(" , notificationFeedShow = ");
        sb4.append(z2);
        LuckyDogLogger.i("WindowPollUtils", StringBuilderCache.release(sb4));
        if (!zIsFeedTabSelected) {
            if (z2) {
                str = "feed_not_show";
            } else {
                str = "not_in_feed";
            }
            anonymousClass1538.LIZLLL = str;
        }
        return zIsFeedTabSelected;
    }

    public static boolean LIZ(C204988152x c204988152x) {
        String str;
        boolean zLIZIZ = false;
        if (c204988152x == null) {
            C151E.LJFF(-11L, "", "eligiblePollDialog fail dialogRequest is null", "eligiblePollDialog: dialogRequest is null", false);
            return false;
        }
        int i = c204988152x.LIZJ.getInt("position", 0);
        Activity activityLIZJ = LIZJ();
        if (activityLIZJ == null) {
            C151E.LJFF(c204988152x.LIZIZ(), "", "eligiblePollDialog fail top activity is null", "eligiblePollDialog: top activity is null", false);
            return false;
        }
        long jLIZIZ = c204988152x.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eligiblePollDialog: position: ");
        sb.append(i);
        sb.append(", data = ");
        sb.append(c204988152x.LIZJ);
        sb.append(", activity = ");
        sb.append(activityLIZJ);
        C151E.LJFF(jLIZIZ, "", "eligiblePollDialog success", StringBuilderCache.release(sb), true);
        if (i == 3) {
            ArrayList<String> stringArrayList = c204988152x.LIZJ.getStringArrayList("allow_list");
            if (stringArrayList != null && stringArrayList.size() != 0) {
                boolean zContains = stringArrayList.contains(activityLIZJ.getComponentName().getClassName());
                long jLIZIZ2 = c204988152x.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("eligiblePollDialog: allowList'size = ");
                sb2.append(stringArrayList.size());
                sb2.append(", allowList = ");
                sb2.append(stringArrayList);
                sb2.append(", result = ");
                sb2.append(zContains);
                C151E.LJFF(jLIZIZ2, "", "eligiblePollDialog: success allow", StringBuilderCache.release(sb2), true);
                if (!zContains) {
                    c204988152x.LJFF >>= 9;
                    c204988152x.LJIIIZ(9);
                    c204988152x.LJIIIIZZ("not_allowed");
                    long jLIZIZ3 = c204988152x.LIZIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("current_activity = ");
                    sb3.append(activityLIZJ.getComponentName().getClassName());
                    C151E.LJFF(jLIZIZ3, "", "not_allowed", StringBuilderCache.release(sb3), false);
                }
                return zContains;
            }
            c204988152x.LJFF >>= 8;
            c204988152x.LJIIIZ(8);
            c204988152x.LJIIIIZZ("allowed_list_null");
            C151E.LJFF(c204988152x.LIZIZ(), "", "allowed_list_null", "allowed_list_null", false);
            return false;
        }
        if (i == 4) {
            ArrayList<String> stringArrayList2 = c204988152x.LIZJ.getStringArrayList("block_list");
            if (stringArrayList2 != null && stringArrayList2.size() != 0) {
                boolean z = !stringArrayList2.contains(activityLIZJ.getComponentName().getClassName());
                long jLIZIZ4 = c204988152x.LIZIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("eligiblePollDialog: blockList'size = ");
                sb4.append(stringArrayList2.size());
                sb4.append(", blockList = ");
                sb4.append(stringArrayList2);
                sb4.append(", result = ");
                sb4.append(z);
                C151E.LJFF(jLIZIZ4, "", "eligiblePollDialog success block", StringBuilderCache.release(sb4), true);
                if (!z) {
                    c204988152x.LJFF >>= 10;
                    c204988152x.LJIIIZ(10);
                    c204988152x.LJIIIIZZ("in_block");
                    long jLIZIZ5 = c204988152x.LIZIZ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("current_activity = ");
                    sb5.append(activityLIZJ.getComponentName().getClassName());
                    C151E.LJFF(jLIZIZ5, "", "in_block", StringBuilderCache.release(sb5), false);
                }
                return z;
            }
            C151E.LJFF(c204988152x.LIZIZ(), "", "eligiblePollDialog success，block null", "eligiblePollDialog: blockList is null or size == 0", true);
            return true;
        }
        if (i != 5) {
            return true;
        }
        boolean zIsFeedTabSelected = LuckyDogApiConfigManager.INSTANCE.isFeedTabSelected();
        if (LuckyDogSDKApiManager.getInstance().LJIJJLI) {
            ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
            if (iLuckyDogAppConfig != null) {
                zLIZIZ = iLuckyDogAppConfig.LIZIZ();
            }
            zIsFeedTabSelected = zLIZIZ;
        }
        long jLIZIZ6 = c204988152x.LIZIZ();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("eligiblePollDialog, feedTabSelected = ");
        sb6.append(zIsFeedTabSelected);
        C151E.LJFF(jLIZIZ6, "", "eligiblePollDialog success feed", StringBuilderCache.release(sb6), true);
        if (!zIsFeedTabSelected) {
            if (LuckyDogSDKApiManager.getInstance().LJIJJLI) {
                str = "feed_not_show";
            } else {
                str = "not_in_feed";
            }
            c204988152x.LJFF >>= 11;
            c204988152x.LJIIIZ(11);
            c204988152x.LJIIIIZZ(str);
            long jLIZIZ7 = c204988152x.LIZIZ();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("current_activity = ");
            sb7.append(activityLIZJ.getComponentName().getClassName());
            C151E.LJFF(jLIZIZ7, "", str, StringBuilderCache.release(sb7), false);
        }
        return zIsFeedTabSelected;
    }
}
