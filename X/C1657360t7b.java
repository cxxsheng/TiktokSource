package X;

import X.C04T2;
import com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy;
import com.ss.android.ugc.aweme.horizon.playcontrol.PhotosPlayControlBiz;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657360t7b<STATE extends C04T2> {
    public final Class<STATE> LIZ;
    public final InterfaceC1657330t7Y<STATE> LIZIZ;
    public final PhotosPlayControlBiz LIZJ;

    public C1657360t7b(AbsFeedPhotosPlayStrategy strategy, PhotosPlayControlBiz biz, Class stateType) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(biz, "biz");
        this.LIZ = stateType;
        this.LIZIZ = strategy;
        this.LIZJ = biz;
    }
}
