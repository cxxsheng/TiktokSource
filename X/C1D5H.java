package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.sdk.service.IMSkylightTopServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMSkylightTopService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D5H, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D5H implements IIMSkylightTopService {
    public static final C1D5H LIZIZ = new C1D5H();
    public final /* synthetic */ IIMSkylightTopService LIZ;

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final boolean LIZLLL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZLLL(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final Object LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJ(context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final int LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final boolean LJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJI(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final String LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final void LJIIIIZZ() {
        this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final void LJIIIZ(C1107190eoE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJIIIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final String getEnterFrom() {
        return this.LIZ.getEnterFrom();
    }

    public C1D5H() {
        IIMSkylightTopService iIMSkylightTopServiceLJIIJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMSkylightTopService.class, false);
        if (serviceFromMap != null) {
            iIMSkylightTopServiceLJIIJ = (IIMSkylightTopService) serviceFromMap;
        } else {
            iIMSkylightTopServiceLJIIJ = IMSkylightTopServiceImpl.LJIIJ();
        }
        this.LIZ = iIMSkylightTopServiceLJIIJ;
    }
}
