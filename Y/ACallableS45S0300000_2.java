package Y;

import X.C1433305cW;
import X.C1725910uuA;
import X.C580650MjE;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACallableS45S0300000_2 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS45S0300000_2 aCallableS45S0300000_2) {
        int size = ((ArrayList) ((C580650MjE) aCallableS45S0300000_2.l0).LIZ).size();
        for (int i = 0; i < size; i++) {
            C1433305cW c1433305cW = (C1433305cW) ((ArrayList) ((C580650MjE) aCallableS45S0300000_2.l0).LIZ).get(i);
            if (c1433305cW.LJFF) {
                if (!c1433305cW.LJII.isEmpty()) {
                    ((List) aCallableS45S0300000_2.l1).add(c1433305cW);
                } else {
                    ((List) aCallableS45S0300000_2.l2).add(c1433305cW);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS45S0300000_2 aCallableS45S0300000_2) {
        Iterator it = ((ArrayList) ((C580650MjE) aCallableS45S0300000_2.l0).LIZ).iterator();
        while (it.hasNext()) {
            C1725910uuA c1725910uuA = (C1725910uuA) it.next();
            if (((HashSet) aCallableS45S0300000_2.l1).contains(c1725910uuA.LIZ)) {
                it.remove();
            } else {
                c1725910uuA.LJFF = false;
            }
        }
        List<C1433305cW> list = ((C580650MjE) aCallableS45S0300000_2.l0).LIZ;
        AttachmentType attachmentType = (AttachmentType) aCallableS45S0300000_2.l2;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS789S0100000_2(attachmentType, 1));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS45S0300000_2 aCallableS45S0300000_2) {
        List<C1433305cW> list = (List) aCallableS45S0300000_2.l0;
        C580650MjE c580650MjE = (C580650MjE) aCallableS45S0300000_2.l1;
        AttachmentType type = (AttachmentType) aCallableS45S0300000_2.l2;
        for (C1433305cW c1433305cW : list) {
            String str = c1433305cW.LIZ;
            AFLambdaS354S0000000_2 aFLambdaS354S0000000_2 = AFLambdaS354S0000000_2.get$arr$(137);
            c580650MjE.getClass();
            C580650MjE.LIZJ(str, type, aFLambdaS354S0000000_2);
            Intrinsics.checkNotNullParameter(type, "type");
            if (type.ordinal() == AttachmentType.ALL.ordinal()) {
                ((LinkedHashMap) c1433305cW.LJII).clear();
            } else {
                c1433305cW.LJII.remove(Integer.valueOf(type.ordinal()));
            }
        }
        ArrayList arrayList = new ArrayList();
        List<C1433305cW> list2 = ((C580650MjE) aCallableS45S0300000_2.l1).LIZ;
        AttachmentType attachmentType = (AttachmentType) aCallableS45S0300000_2.l2;
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            C1433305cW c1433305cW2 = (C1433305cW) it.next();
            c1433305cW2.LJFF = false;
            if (c1433305cW2.LIZIZ(attachmentType)) {
                arrayList.add(c1433305cW2);
            }
        }
        AttachmentType attachmentType2 = (AttachmentType) aCallableS45S0300000_2.l2;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS789S0100000_2(attachmentType2, 2));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS45S0300000_2(Object obj, C580650MjE c580650MjE, HashSet<String> hashSet, AttachmentType attachmentType) {
        this.$t = attachmentType;
        this.l0 = obj;
        this.l1 = c580650MjE;
        this.l2 = hashSet;
    }
}
