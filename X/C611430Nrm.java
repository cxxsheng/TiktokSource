package X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611430Nrm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Rect visibleArea, InterfaceC611420Nrl interfaceC611420Nrl, List result) {
        List<InterfaceC611420Nrl> listLJJJJIZL;
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        Intrinsics.checkNotNullParameter(result, "result");
        if (interfaceC611420Nrl == null) {
            return;
        }
        if (interfaceC611420Nrl instanceof C611380Nrh) {
            InterfaceC611420Nrl interfaceC611420Nrl2 = ((C611380Nrh) interfaceC611420Nrl).a;
            if (interfaceC611420Nrl2 != null && (listLJJJJIZL = interfaceC611420Nrl2.LJJJJIZL(visibleArea)) != null) {
                ((ArrayList) result).addAll(listLJJJJIZL);
                return;
            }
            return;
        }
        if (interfaceC611420Nrl instanceof C611370Nrg) {
            Iterator<T> it = ((C611370Nrg) interfaceC611420Nrl).a.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(result, ((InterfaceC611420Nrl) it.next()).LJJJJIZL(visibleArea));
            }
            return;
        }
        ((ArrayList) result).addAll(interfaceC611420Nrl.LJJJJIZL(visibleArea));
    }
}
