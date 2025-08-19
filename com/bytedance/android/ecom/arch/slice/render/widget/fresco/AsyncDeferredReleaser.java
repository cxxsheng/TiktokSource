package com.bytedance.android.ecom.arch.slice.render.widget.fresco;

import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.facebook.drawee.components.DeferredReleaser;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes32.dex */
public final class AsyncDeferredReleaser extends DeferredReleaser {
    public static final AsyncDeferredReleaser LIZJ = new AsyncDeferredReleaser();
    public static final Set<DeferredReleaser.Releasable> LIZ = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final Function0<Unit> LIZIZ = AFLambdaS335S0000000_37.get$arr$(59);

    @Override // com.facebook.drawee.components.DeferredReleaser
    public final void cancelDeferredRelease(DeferredReleaser.Releasable releasable) {
        Set<DeferredReleaser.Releasable> set = LIZ;
        if (set != null) {
            TypeIntrinsics.asMutableCollection(set).remove(releasable);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
    }

    @Override // com.facebook.drawee.components.DeferredReleaser
    public final void scheduleDeferredRelease(DeferredReleaser.Releasable releasable) {
        Set<DeferredReleaser.Releasable> set = LIZ;
        if (set.add(releasable) && set.size() == 1) {
            SlcOsUtils.postOnUIThread(AFLambdaS335S0000000_37.get$arr$(60));
        }
    }
}
