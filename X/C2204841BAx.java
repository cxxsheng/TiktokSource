package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.PresenterAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204841BAx {
    public final ArrayList<C1B9M> LIZ;
    public final List<C1B9M> LIZIZ;

    public C2204841BAx() {
        ArrayList<C1B9M> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        this.LIZIZ = arrayList;
    }

    public final void LIZ(String[] enableType, Function0<? extends AbstractC2204171B8i> presenter) {
        Intrinsics.checkNotNullParameter(enableType, "enableType");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Iterator<C1B9M> it = this.LIZ.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next().LIZ == PresenterAction.REPLACE) {
                if (i != -1) {
                    this.LIZ.remove(i);
                }
            } else {
                i++;
            }
        }
        this.LIZ.add(new C1B9M(PresenterAction.REPLACE, presenter, ArraysKt___ArraysKt.toSet(enableType)));
    }
}
