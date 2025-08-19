package X;

import com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy;
import com.ss.android.ugc.aweme.horizon.playcontrol.PhotosPlayControlBiz;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657370t7c {
    public final PhotosPlayControlBiz LIZ;
    public final C1657290t7U LIZIZ;

    public C1657370t7c(PhotosPlayControlBiz biz, C1657290t7U builder) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = biz;
        this.LIZIZ = builder;
    }

    public final void LIZ(Class clazz, AbsFeedPhotosPlayStrategy strategy) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        C1657290t7U c1657290t7U = this.LIZIZ;
        PhotosPlayControlBiz biz = this.LIZ;
        c1657290t7U.getClass();
        Intrinsics.checkNotNullParameter(biz, "biz");
        C1657360t7b<?> c1657360t7b = new C1657360t7b<>(strategy, biz, clazz);
        LinkedHashMap<Class<? extends C04T2>, List<C1657360t7b<?>>> linkedHashMap = c1657290t7U.LIZ;
        List<C1657360t7b<?>> arrayList = linkedHashMap.get(clazz);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            linkedHashMap.put(clazz, arrayList);
        }
        arrayList.add(c1657360t7b);
    }
}
