package X;

import com.ss.android.ugc.aweme.feed.precisefuse.FeedPreciseFuseComponent;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272520j6t {
    public static void LIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = FeedPreciseFuseComponent.f10005m;
        copyOnWriteArrayList.add(string);
        if (copyOnWriteArrayList.size() > 100) {
            CollectionsKt__MutableCollectionsKt.removeFirst(copyOnWriteArrayList);
        }
    }
}
