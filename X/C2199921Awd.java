package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService;
import com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService;
import com.ss.android.ugc.aweme.watchlater.service.WatchLaterServiceImpl;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Awd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199921Awd implements IWatchLaterService {
    public static final C2199921Awd LIZIZ = new C2199921Awd();
    public final /* synthetic */ IWatchLaterService LIZ;

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final Object LIZ(Context context, Aweme aweme, boolean z, boolean z2, Map<String, ? extends Object> map, Continuation<? super Boolean> continuation) {
        return this.LIZ.LIZ(context, aweme, z, z2, map, continuation);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LIZIZ(Context context, List<? extends Aweme> list, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ.LIZIZ(context, list, bundle);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LIZJ(Aweme aweme) {
        return this.LIZ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final IWatchLaterNetApiService LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LJ(long j, Aweme aweme) {
        return this.LIZ.LJ(j, aweme);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LJFF() {
        this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LJII(Context context, Bundle params, List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJII(context, params, list, z);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LJIIIIZZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LJIIIIZZ(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LJIIIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJIIIZ(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LJIIJ() {
        this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean enable() {
        return this.LIZ.enable();
    }

    public C2199921Awd() {
        IWatchLaterService iWatchLaterServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWatchLaterService.class, false);
        if (serviceFromMap != null) {
            iWatchLaterServiceLJIIL = (IWatchLaterService) serviceFromMap;
        } else {
            iWatchLaterServiceLJIIL = WatchLaterServiceImpl.LJIIL();
        }
        this.LIZ = iWatchLaterServiceLJIIL;
    }
}
