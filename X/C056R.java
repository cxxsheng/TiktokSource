package X;

import android.view.View;
import android.widget.CompoundButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.056R, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C056R {
    public final String LIZ;
    public final View.OnClickListener LIZIZ;
    public final CompoundButton.OnCheckedChangeListener LIZJ;
    public final boolean LIZLLL;

    public C056R(boolean z) {
        C056S checkedBtnListener = new CompoundButton.OnCheckedChangeListener() { // from class: X.056S
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOl1;
                Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
                C1462970o44.P.getClass();
                C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
                if (c1462970o44LIZ != null && (interfaceC1162204ZtOl1 = c1462970o44LIZ.ol1()) != null) {
                    interfaceC1162204ZtOl1.setValue(Boolean.valueOf(z2));
                }
            }
        };
        Intrinsics.checkNotNullParameter(checkedBtnListener, "checkedBtnListener");
        this.LIZ = "";
        this.LIZ = "性能面板展示开关";
        this.LIZLLL = z;
        this.LIZJ = checkedBtnListener;
    }

    public C056R(String title, View.OnClickListener onItemClickListener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.LIZ = "";
        this.LIZ = title;
        this.LIZIZ = onItemClickListener;
    }
}
