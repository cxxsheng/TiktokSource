package X;

import android.view.MotionEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373560ljr {
    public final Function2<InterfaceC1373650lk0, Integer, Unit> LIZ;
    public final Function1<InterfaceC1373650lk0, Boolean> LIZIZ;
    public final Function2<InterfaceC1373650lk0, Integer, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<MotionEvent, Boolean> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function2<InterfaceC1373650lk0, Integer, Unit> LJIIIIZZ;
    public final Function1<Boolean, Unit> LJIIIZ;
    public final Function1<Integer, Unit> LJIIJ;
    public final Function0<Unit> LJIIJJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373560ljr) {
            return CheckNpe.checkEqual(((C1373560ljr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1373560ljr(Function2<? super InterfaceC1373650lk0, ? super Integer, Unit> onSelectTemplate, Function1<? super InterfaceC1373650lk0, Boolean> onLongPressTemplate, Function2<? super InterfaceC1373650lk0, ? super Integer, Unit> onClickToEditPanel, Function0<Unit> onClickSave, Function0<Unit> onClickCancel, Function1<? super MotionEvent, Boolean> onHandleGesture, Function0<Unit> retryFetchData, Function0<Unit> clickPrivacy, Function2<? super InterfaceC1373650lk0, ? super Integer, Unit> onItemShowed, Function1<? super Boolean, Unit> onUserTouchProgress, Function1<? super Integer, Unit> onProgressChanged, Function0<Unit> onShowAnimComplete) {
        Intrinsics.checkNotNullParameter(onSelectTemplate, "onSelectTemplate");
        Intrinsics.checkNotNullParameter(onLongPressTemplate, "onLongPressTemplate");
        Intrinsics.checkNotNullParameter(onClickToEditPanel, "onClickToEditPanel");
        Intrinsics.checkNotNullParameter(onClickSave, "onClickSave");
        Intrinsics.checkNotNullParameter(onClickCancel, "onClickCancel");
        Intrinsics.checkNotNullParameter(onHandleGesture, "onHandleGesture");
        Intrinsics.checkNotNullParameter(retryFetchData, "retryFetchData");
        Intrinsics.checkNotNullParameter(clickPrivacy, "clickPrivacy");
        Intrinsics.checkNotNullParameter(onItemShowed, "onItemShowed");
        Intrinsics.checkNotNullParameter(onUserTouchProgress, "onUserTouchProgress");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        Intrinsics.checkNotNullParameter(onShowAnimComplete, "onShowAnimComplete");
        this.LIZ = onSelectTemplate;
        this.LIZIZ = onLongPressTemplate;
        this.LIZJ = onClickToEditPanel;
        this.LIZLLL = onClickSave;
        this.LJ = onClickCancel;
        this.LJFF = onHandleGesture;
        this.LJI = retryFetchData;
        this.LJII = clickPrivacy;
        this.LJIIIIZZ = onItemShowed;
        this.LJIIIZ = onUserTouchProgress;
        this.LJIIJ = onProgressChanged;
        this.LJIIJJI = onShowAnimComplete;
    }
}
