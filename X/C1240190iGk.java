package X;

import com.ss.android.ugc.aweme.feed.cache.loader.store.FeedCacheDataMaintainer$updateCache$1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240190iGk implements InterfaceC1240220iGn {
    public final InterfaceC1240220iGn LIZ;
    public final int LIZIZ;

    public C1240190iGk(FeedCacheDataMaintainer$updateCache$1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = 1;
    }

    @Override // X.InterfaceC1240220iGn
    public final void LIZ(final InterfaceC1240230iGo trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ.LIZ(new InterfaceC1240230iGo() { // from class: X.0iGl
            @Override // X.InterfaceC1240230iGo
            public final void LIZ(InterfaceC1240220iGn action) {
                Intrinsics.checkNotNullParameter(action, "action");
                trigger.LIZ(this);
            }
        });
    }
}
