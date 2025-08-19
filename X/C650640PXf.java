package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650640PXf extends ViewModel {
    public final InterfaceC650590PXa a;
    public final NextLiveData b;
    public final NextLiveData c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    public C650640PXf(C0PXA opusServie, C0PWQ songInfo) {
        Intrinsics.checkNotNullParameter(opusServie, "opusServie");
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        InterfaceC650590PXa interfaceC650590PXaLJII = opusServie.LJII(songInfo.LIZ, songInfo.LIZIZ);
        this.a = interfaceC650590PXaLJII;
        this.b = interfaceC650590PXaLJII.LIZ();
        this.c = interfaceC650590PXaLJII.LJIIJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Yk1(C650640PXf c650640PXf, boolean z, boolean z2, Function2 function2, int i) {
        ArrayList arrayList;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        if ((((List) c650640PXf.b.getValue()) != null && (!r0.isEmpty())) || ((arrayList = (ArrayList) c650640PXf.c.getValue()) != null && (!arrayList.isEmpty()))) {
            if (z) {
                c650640PXf.a.LJI(new ALambdaS540S0200000_15(c650640PXf, (C650640PXf) function2, (Function2<? super GetMVListResponse, ? super Boolean, Unit>) 7));
                return;
            }
        } else if (z) {
            c650640PXf.a.LJIIIZ(new ALambdaS889S0100000_5(function2, (Function2<? super GetMVListResponse, ? super Boolean, Unit>) 38), true);
            return;
        }
        if (!z2) {
            return;
        }
        c650640PXf.a.LJIIIZ(AFLambdaS357S0000000_5.get$arr$(11), false);
    }
}
