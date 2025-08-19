package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AGT<Item> {
    public final C2180391AEw<Item, ?, ?> LIZ;
    public final Function1<Item, Aweme> LIZIZ;
    public volatile boolean LIZJ;
    public boolean LIZLLL;
    public InterfaceC2264641Ddj LJ;

    public final List<Aweme> LIZ() {
        List<Item> list = this.LIZ.get();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Object objInvoke = this.LIZIZ.invoke(it.next());
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1AGT(C2180391AEw<Item, ?, ?> fluentManager, Function1<? super Item, ? extends Aweme> itemTransfer) {
        Intrinsics.checkNotNullParameter(fluentManager, "fluentManager");
        Intrinsics.checkNotNullParameter(itemTransfer, "itemTransfer");
        this.LIZ = fluentManager;
        this.LIZIZ = itemTransfer;
        this.LIZJ = true;
    }
}
