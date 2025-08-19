package X;

import com.ss.ugc.android.editor.bottom.DefaultBottomPanel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724520SNj implements InterfaceC724650SNw {
    public final /* synthetic */ DefaultBottomPanel LIZ;

    public C724520SNj(DefaultBottomPanel defaultBottomPanel) {
        this.LIZ = defaultBottomPanel;
    }

    @Override // X.InterfaceC724650SNw
    public final void LIZ(ArrayList<C724500SNh> functionItemList) {
        Intrinsics.checkNotNullParameter(functionItemList, "functionItemList");
        C724530SNk c724530SNk = this.LIZ.f;
        c724530SNk.getClass();
        ArrayList<C724500SNh> arrayListLIZ = C724550SNm.LIZ(functionItemList);
        c724530SNk.f = arrayListLIZ;
        C724540SNl c724540SNl = c724530SNk.j;
        if (c724540SNl != null) {
            c724540SNl.setList(arrayListLIZ);
        }
    }
}
