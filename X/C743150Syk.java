package X;

import com.ss.android.ugc.aweme.setting.TagCreationTabOrder;
import com.ss.android.ugc.aweme.tag.diff.DefaultTagViewFactory;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Syk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743150Syk {
    public final C1G4I LIZ;
    public final boolean LIZIZ;
    public final ArrayList<Integer> LIZJ;

    public C743150Syk(DefaultTagViewFactory factory) {
        ArrayList<Integer> tabOrderList = TagCreationTabOrder.getTabOrderList();
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(tabOrderList, "tabOrderList");
        this.LIZ = factory;
        this.LIZIZ = false;
        this.LIZJ = tabOrderList;
    }
}
