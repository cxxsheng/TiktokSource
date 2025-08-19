package X;

import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0npT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453920npT implements C07VH, InterfaceC1450700nkH {
    public final InterfaceC1453780npF a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1453920npT(InterfaceC1453780npF instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.a = instance;
    }

    @Override // X.InterfaceC1450700nkH
    public final void LIZ(boolean z) {
        C1453030no2 c1453030no2LJFF;
        View viewFindViewById;
        C1453030no2 c1453030no2LJFF2;
        View viewFindViewById2;
        if (z) {
            InterfaceC1453780npF interfaceC1453780npF = this.a;
            if (interfaceC1453780npF != null && (c1453030no2LJFF2 = interfaceC1453780npF.LJFF()) != null && (viewFindViewById2 = c1453030no2LJFF2.findViewById(R.id.y_o)) != null) {
                UtilityKotlinExtentionsKt.LJIL(viewFindViewById2);
                return;
            }
            return;
        }
        InterfaceC1453780npF interfaceC1453780npF2 = this.a;
        if (interfaceC1453780npF2 == null || (c1453030no2LJFF = interfaceC1453780npF2.LJFF()) == null || (viewFindViewById = c1453030no2LJFF.findViewById(R.id.y_o)) == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJJ(viewFindViewById);
    }
}
