package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0uag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1713830uag extends AbstractC1713780uab {
    public abstract int LJIIZILJ();

    public abstract boolean LJIJ(Message message);

    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713850uai> LJIIJ() {
        boolean z;
        Message message = LJII().LIZ.get(0);
        CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayListLJIIIIZZ = LJIIIIZZ();
        ArrayList arrayList = new ArrayList();
        Iterator<C1713660uaP> it = copyOnWriteArrayListLJIIIIZZ.iterator();
        while (it.hasNext()) {
            C1713660uaP next = it.next();
            if (next instanceof C1713850uai) {
                arrayList.add(next);
            }
        }
        if (CollectionsKt___CollectionsKt.lastOrNull((List) arrayList) != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z && LJIJ(message)) {
            IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BaseUpdateMsgRefreshStep refreshType = ");
            sb.append(LJIIZILJ());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return new C1713620uaL<>(new C1713850uai(LJIIZILJ()), false, 2);
        }
        IMLog2.LJIIJ(IMModuleTag.REFRESH, "BaseUpdateMsgRefreshStep refreshType = null", null);
        return new C1713620uaL<>(null, false, 3);
    }
}
