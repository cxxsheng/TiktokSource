package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225390hss {
    public static String LIZ = "";
    public static int LIZIZ;
    public static long LIZJ;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('-');
        sb.append("teen_count");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('-');
        sb.append("teen_interval");
        return StringBuilderCache.release(sb);
    }

    public static String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('-');
        sb.append("teen_time");
        return StringBuilderCache.release(sb);
    }

    public static int LIZJ() {
        if (LIZJ == 0) {
            long jLIZIZ = C2201991Azy.LIZ().LIZIZ(LIZIZ(), 0L);
            if (jLIZIZ == 0) {
                return 0;
            }
            C2201991Azy.LIZ().LJII(LIZIZ(), jLIZIZ);
            LIZJ = jLIZIZ;
        }
        return (int) ((System.currentTimeMillis() / 1000) - LIZJ);
    }

    public static int LIZLLL() {
        if (LIZ.length() == 0) {
            String strLIZJ = C2201991Azy.LIZ().LIZJ(LJI(), "");
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "get(...)");
            LIZ = strLIZJ;
        }
        if (!TextUtils.equals(LIZ, LJFF())) {
            return 0;
        }
        if (LIZIZ == 0) {
            LIZIZ = C2201991Azy.LIZ().LIZ(LIZ(), 0);
        }
        return LIZIZ;
    }

    public static String LJFF() {
        Calendar calendar = Calendar.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(calendar.get(1));
        sb.append('-');
        sb.append(calendar.get(2) + 1);
        sb.append('-');
        sb.append(calendar.get(5));
        return StringBuilderCache.release(sb);
    }

    public static InteractStickerStruct LJ(Aweme aweme) {
        List<InteractStickerStruct> interactStickerStructs;
        Object obj = null;
        if (aweme == null || (interactStickerStructs = aweme.getInteractStickerStructs()) == null) {
            return null;
        }
        Iterator<T> it = interactStickerStructs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((InteractStickerStruct) next).getType() == 7) {
                obj = next;
                break;
            }
        }
        return (InteractStickerStruct) obj;
    }

    public static void LJII(Aweme aweme, String action) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getAid()));
        eventMapBuilderNewBuilder.appendParam("action_type", action);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("parent_vote_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teens.TeensUtils", "com.ss.android.ugc.aweme.teens.TeensUtils", "mobClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}
