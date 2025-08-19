package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.visitor.api.VisitorModeApi;
import com.ss.ugc.aweme.visitor.impl.VisitorModeImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328330kYu implements VisitorModeApi {
    public static final C1328330kYu LIZIZ = new C1328330kYu();
    public final /* synthetic */ VisitorModeApi LIZ;

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final QIPresenter LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final boolean LIZIZ(Fragment fragment) {
        return this.LIZ.LIZIZ(fragment);
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final void LIZJ(LifecycleOwner lifecycleOwner, C780370Uca param, Function1<? super Throwable, Unit> result) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LIZJ(lifecycleOwner, param, result);
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final Fragment LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final void LJFF(Fragment fragment, C1032020cqz param, Function1 result) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LJFF(fragment, param, result);
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final void LJI(C1328290kYq visitorEvent, Function0<? extends List<? extends Aweme>> awemeListProvider) {
        Intrinsics.checkNotNullParameter(visitorEvent, "visitorEvent");
        Intrinsics.checkNotNullParameter(awemeListProvider, "awemeListProvider");
        this.LIZ.LJI(visitorEvent, awemeListProvider);
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final void LJII(C1328290kYq visitorEvent, Aweme aweme, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(visitorEvent, "visitorEvent");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.LJII(visitorEvent, aweme, block);
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final Class<?> LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final boolean isEnable() {
        return this.LIZ.isEnable();
    }

    public C1328330kYu() {
        VisitorModeApi visitorModeApiLJIIIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(VisitorModeApi.class, false);
        if (serviceFromMap != null) {
            visitorModeApiLJIIIZ = (VisitorModeApi) serviceFromMap;
        } else {
            visitorModeApiLJIIIZ = VisitorModeImpl.LJIIIZ();
        }
        this.LIZ = visitorModeApiLJIIIZ;
    }
}
