package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.FamiliarVideoPublishUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Th1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757640Th1 extends ViewModel implements InterfaceC749070TJu {
    public static final /* synthetic */ int c = 0;
    public final FragmentActivity a;
    public final Map<Object, List<AbstractC757650Th2<Object>>> b;

    public C757640Th1(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = new LinkedHashMap();
    }

    @Override // X.InterfaceC749070TJu
    public final boolean xF(C749060TJt publishPageEvent) {
        Intrinsics.checkNotNullParameter(publishPageEvent, "publishPageEvent");
        List list = (List) ((LinkedHashMap) this.b).get(C749060TJt.class);
        List list2 = list;
        if (list == null) {
            FragmentActivity activity = this.a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C757660Th3(activity));
            this.b.put(C749060TJt.class, arrayList);
            list2 = arrayList;
        }
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC757650Th2 abstractC757650Th2 = (AbstractC757650Th2) it.next();
        abstractC757650Th2.getClass();
        FamiliarVideoPublishUtil familiarVideoPublishUtil = FamiliarVideoPublishUtil.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abstractC757650Th2.getClass());
        sb.append("_consume_event");
        familiarVideoPublishUtil.beginSection(StringBuilderCache.release(sb));
        abstractC757650Th2.LIZ(publishPageEvent);
        familiarVideoPublishUtil.endSection();
        return true;
    }
}
