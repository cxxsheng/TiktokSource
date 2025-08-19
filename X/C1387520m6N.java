package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesStruct;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387520m6N {
    public static final boolean LIZ(LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        return Intrinsics.areEqual(launchConfig.getScene(), "activity");
    }

    public static final boolean LIZIZ(LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        return Intrinsics.areEqual("flashback", launchConfig.getScene());
    }

    public static final boolean LJ(LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        return Intrinsics.areEqual(launchConfig.getScene(), "last_month_recall");
    }

    public static final boolean LJFF(LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        return Intrinsics.areEqual(launchConfig.getScene(), "random_day_recall");
    }

    public static final boolean LIZJ(LaunchConfig launchConfig) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        Mob mob = launchConfig.getMob();
        if (mob != null && (enterFrom = mob.getEnterFrom()) != null) {
            return enterFrom.equals("album");
        }
        return false;
    }

    public static final boolean LIZLLL(LaunchConfig launchConfig) {
        Mob mob;
        String enterMethod;
        String enterMethod2;
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        Mob mob2 = launchConfig.getMob();
        if ((mob2 == null || (enterMethod2 = mob2.getEnterMethod()) == null || !enterMethod2.equals("click_flashback_outer_push")) && ((mob = launchConfig.getMob()) == null || (enterMethod = mob.getEnterMethod()) == null || !enterMethod.equals("click_flashback_inner_push"))) {
            return false;
        }
        return true;
    }

    public static final MemoriesAweme LJI(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        MemoriesAweme memoriesAweme = new MemoriesAweme();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            aweme.setStoryWrappedAwemeId(memoriesAweme.getAid());
            arrayList2.add(new StoryStruct(aweme, false));
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.toList(arrayList2));
        memoriesAweme.setStoryGroup(new MemoriesStruct(mutableList, 0, mutableList.size()));
        return memoriesAweme;
    }
}
