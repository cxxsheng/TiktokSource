package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.common.BaseTrackPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09HI, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09HI extends BaseTrackPageVM implements C10CB {
    public static final /* synthetic */ int l = 0;
    public String h;
    public String i;
    public int j;
    public String g = "lvideo";
    public final Set<String> k = new LinkedHashSet();

    @Override // com.ss.android.ugc.aweme.lvideo.common.BaseTrackPageVM
    public final void Yk1(Bundle args, Map<String, String> commonMap) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(commonMap, "commonMap");
    }

    public final void cl1() {
        this.k.clear();
    }

    @Override // X.C10CB
    public final void fn(String subTabTp) {
        Intrinsics.checkNotNullParameter(subTabTp, "subTabTp");
        this.i = subTabTp;
    }

    @Override // X.C10CB
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.g = enterFrom;
    }

    @Override // X.C10CB
    public final void uK0(String prePage) {
        Intrinsics.checkNotNullParameter(prePage, "prePage");
        this.h = prePage;
    }

    public final boolean al1(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return !this.k.contains(id);
    }

    public final void bl1(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.k.add(id);
    }

    public final void el1(TrackUtils.Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        if (Intrinsics.areEqual(this.g, "lvideo_page")) {
            String value = module.getValue();
            Intrinsics.checkNotNullParameter(value, "value");
            this.f.put("module", value);
        }
    }

    public final boolean dl1(String id, String event) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(event, "event");
        Set<String> set = this.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(id);
        sb.append(event);
        return set.contains(StringBuilderCache.release(sb));
    }

    public final void onItemEvent(String id, String event) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(event, "event");
        Set<String> set = this.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(id);
        sb.append(event);
        set.add(StringBuilderCache.release(sb));
    }
}
