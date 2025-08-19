package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8P, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8P {
    public final LaunchConfig LIZ;
    public final LinkedHashSet<String> LIZIZ;
    public final LinkedHashSet<Integer> LIZJ;

    public C0L8P(LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        this.LIZ = launchConfig;
        this.LIZIZ = new LinkedHashSet<>();
        this.LIZJ = new LinkedHashSet<>();
    }

    public final String LIZ(ArrayList<Memento> mementos) {
        long createTime;
        String playerTitle;
        boolean z;
        Aweme playerAweme;
        Intrinsics.checkNotNullParameter(mementos, "mementos");
        LaunchConfig launchConfig = this.LIZ;
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        if (!CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.arrayListOf("flashback", "last_month_recall", "random_day_recall"), launchConfig.getScene()) && !C1387520m6N.LIZJ(this.LIZ)) {
            return null;
        }
        Iterator<Memento> it = mementos.iterator();
        while (true) {
            createTime = 0;
            if (!it.hasNext()) {
                break;
            }
            Aweme playerAweme2 = it.next().getPlayerAweme();
            if (playerAweme2 != null) {
                createTime = playerAweme2.getCreateTime();
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(createTime * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            this.LIZJ.add(Integer.valueOf(i));
            LinkedHashSet<String> linkedHashSet = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('/');
            sb.append(i2);
            sb.append(i3);
            linkedHashSet.add(StringBuilderCache.release(sb));
        }
        Memento memento = (Memento) CollectionsKt___CollectionsKt.firstOrNull((List) mementos);
        if (memento != null && (playerAweme = memento.getPlayerAweme()) != null) {
            createTime = playerAweme.getCreateTime();
        }
        long j = createTime * 1000;
        SortedSet sortedSet = CollectionsKt___CollectionsJvmKt.toSortedSet(this.LIZJ);
        UIConfig ui = this.LIZ.getUi();
        if (ui == null || (playerTitle = ui.getPlayerTitle()) == null) {
            playerTitle = "往年今日";
        }
        if ((mementos instanceof Collection) && mementos.isEmpty()) {
            z = false;
        } else {
            Iterator<Memento> it2 = mementos.iterator();
            while (it2.hasNext()) {
                Aweme playerAweme3 = it2.next().getPlayerAweme();
                if (playerAweme3 != null && playerAweme3.pastMemorySubType == 6) {
                    if (mementos.size() == 1) {
                        playerTitle = "往年回忆";
                    } else {
                        playerTitle = "往日回忆";
                    }
                    z = true;
                }
            }
            z = false;
        }
        if (sortedSet.size() > 1) {
            if (!z) {
                String str = String.format("%s-%s %s", Arrays.copyOf(new Object[]{sortedSet.first(), sortedSet.last(), playerTitle}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            String str2 = String.format("%s-%s年 %s", Arrays.copyOf(new Object[]{sortedSet.first(), sortedSet.last(), playerTitle}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (this.LIZIZ.size() > 1) {
            String str3 = String.format("yyyy年 %s", Arrays.copyOf(new Object[]{playerTitle}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            String str4 = new SimpleDateFormat(str3, Locale.CHINA).format(Long.valueOf(j));
            Intrinsics.checkNotNull(str4);
            return str4;
        }
        String str5 = String.format("yyyy.M.d %s", Arrays.copyOf(new Object[]{playerTitle}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        String str6 = new SimpleDateFormat(str5, Locale.CHINA).format(Long.valueOf(j));
        Intrinsics.checkNotNull(str6);
        return str6;
    }
}
