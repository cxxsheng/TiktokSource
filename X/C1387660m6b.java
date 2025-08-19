package X;

import android.content.Context;
import com.ss.android.ugc.aweme.album.settings.ILAReverseExp;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387660m6b {
    public static final /* synthetic */ C1387660m6b LIZ = new C1387660m6b();

    public static C0LCR LIZ() {
        if (ILAReverseExp.LIZ()) {
            return new C0LCR() { // from class: X.0LCg
                @Override // X.C0LCR
                public final void LIZ(Context context, C676990QaE aggregationInfo) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
                }

                @Override // X.C0LCR
                public final void LIZIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.C0LCR
                public final boolean LIZJ(String albumKey) {
                    Intrinsics.checkNotNullParameter(albumKey, "albumKey");
                    return false;
                }

                @Override // X.C0LCR
                public final boolean LJII(String albumKey) {
                    Intrinsics.checkNotNullParameter(albumKey, "albumKey");
                    return false;
                }

                @Override // X.C0LCR
                public final void LJIIIIZZ(C676990QaE c676990QaE) {
                }

                @Override // X.C0LCR
                public final long LJIIIZ(String albumKey) {
                    Intrinsics.checkNotNullParameter(albumKey, "albumKey");
                    return 0L;
                }

                @Override // X.C0LCR
                public final Long LJ(String albumKey) {
                    Intrinsics.checkNotNullParameter(albumKey, "albumKey");
                    return 0L;
                }

                @Override // X.C0LCR
                public final Object LIZLLL(C676990QaE c676990QaE, Function2<? super Float, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
                    return Unit.INSTANCE;
                }

                @Override // X.C0LCR
                public final Pair<Boolean, LocalData> LJI(Context context, C676990QaE aggregationInfo, Function1<? super LocalData, Unit> onKnown) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
                    Intrinsics.checkNotNullParameter(onKnown, "onKnown");
                    return TuplesKt.to(Boolean.TRUE, null);
                }

                @Override // X.C0LCR
                public final Object LJFF(Context context, C676990QaE c676990QaE, long j, long j2, Continuation<? super C0LLO> continuation) {
                    return new C0LLO(CollectionsKt__CollectionsKt.emptyList(), 0L, 0L, false);
                }
            };
        }
        return ILAAlbumAggregateApiImpl.LIZIZ;
    }
}
