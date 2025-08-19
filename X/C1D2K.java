package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.service.INoteBubbleService;
import com.ss.android.ugc.aweme.familiar.service.NoteBubbleServiceImp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2K, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2K implements INoteBubbleService {
    public static final C1D2K LIZIZ = new C1D2K();
    public final /* synthetic */ INoteBubbleService LIZ;

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2J LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2H LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2L LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2N LIZLLL(C1D2H bubbleConfig, C1D2J textConfig, C1D2L inputConfig, Context context) {
        Intrinsics.checkNotNullParameter(bubbleConfig, "bubbleConfig");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(inputConfig, "inputConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZLLL(bubbleConfig, textConfig, inputConfig, context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2D LJ(C1D2H bubbleConfig, C1D2J textConfig, Context context) {
        Intrinsics.checkNotNullParameter(bubbleConfig, "bubbleConfig");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJ(bubbleConfig, textConfig, context);
    }

    public C1D2K() {
        INoteBubbleService iNoteBubbleServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoteBubbleService.class, false);
        if (serviceFromMap != null) {
            iNoteBubbleServiceLJFF = (INoteBubbleService) serviceFromMap;
        } else {
            iNoteBubbleServiceLJFF = NoteBubbleServiceImp.LJFF();
        }
        this.LIZ = iNoteBubbleServiceLJFF;
    }
}
