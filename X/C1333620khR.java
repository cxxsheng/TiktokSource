package X;

import com.ss.android.ugc.aweme.choosemusic.bullet.mob.SearchLynxCardLoadEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0khR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333620khR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        SearchLynxCardLoadEvent searchLynxCardLoadEvent = new SearchLynxCardLoadEvent();
        searchLynxCardLoadEvent.LJIJJLI = status;
        searchLynxCardLoadEvent.LJIL = str;
        searchLynxCardLoadEvent.LJJ = i;
        searchLynxCardLoadEvent.post();
    }
}
