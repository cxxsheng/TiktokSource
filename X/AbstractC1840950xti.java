package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1840950xti<T> extends AbstractC1836530xma {
    public int LIZJ = -1;
    public final Map<String, AbstractC559790Lqg> LIZLLL = new LinkedHashMap();

    public abstract IMContact LJI(T t2);

    public final void LJIIIIZZ(List list) {
        List<String> list2;
        Intrinsics.checkNotNullParameter(list, "list");
        C1841200xu7 c1841200xu7 = this.LIZIZ;
        if (c1841200xu7 != null && (list2 = c1841200xu7.LIZLLL) != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                C0H1X c0h1xLIZ = C1841450xuW.LIZ((String) it.next());
                if ((c0h1xLIZ instanceof C0H1X) && c0h1xLIZ != null) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(list, c0h1xLIZ);
                }
            }
        }
    }

    public final boolean LJII(IMContact contact) {
        List<C1840940xth> list;
        Intrinsics.checkNotNullParameter(contact, "contact");
        C1841200xu7 c1841200xu7 = this.LIZIZ;
        if (c1841200xu7 != null && (list = c1841200xu7.LJ) != null) {
            for (C1840940xth c1840940xth : list) {
                String str = c1840940xth.LIZ;
                AbstractC559790Lqg abstractC559790LqgLIZ = (AbstractC559790Lqg) ((LinkedHashMap) this.LIZLLL).get(str);
                if (abstractC559790LqgLIZ == null) {
                    abstractC559790LqgLIZ = C1841140xu1.LIZ(str, this.LIZIZ);
                    if (abstractC559790LqgLIZ != null) {
                        this.LIZLLL.put(str, abstractC559790LqgLIZ);
                    } else {
                        continue;
                    }
                }
                abstractC559790LqgLIZ.LIZ = c1840940xth.LIZIZ;
                if (!abstractC559790LqgLIZ.LJ(contact)) {
                    if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"filter_group", "filter_in_recommand", "filter_WhiteUid"}).contains(c1840940xth.LIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ShareSegmentConfigParser filter ");
                        sb.append(c1840940xth.LIZ);
                        sb.append(' ');
                        sb.append(contact.getDisplayName());
                        sb.append(" # ");
                        sb.append(C1839710xri.LJI(contact, ""));
                        IMLog.i(StringBuilderCache.release(sb));
                        return false;
                    }
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair LJIIIZ(int i, int i2, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i2 < size) {
                IMContact iMContactLJI = LJI(list.get(i2));
                if (iMContactLJI != null) {
                    if (iMContactLJI.getUserSource() == IMContact.UserSource.Flow) {
                        Iterator<T> it = this.LIZ.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            T next = it.next();
                            IMContact iMContact = (IMContact) next;
                            if (iMContact.getUserSource() == IMContact.UserSource.Flow && Intrinsics.areEqual(iMContact.getSecUid(), iMContactLJI.getSecUid())) {
                                if (next != null) {
                                    continue;
                                }
                            }
                        }
                    } else if (this.LIZ.contains(iMContactLJI)) {
                        continue;
                    } else if (!arrayList.contains(iMContactLJI) && LJII(iMContactLJI)) {
                        arrayList.add(iMContactLJI);
                        if (arrayList.size() >= i) {
                            break;
                        }
                    }
                }
                i3 = i2;
                i2++;
            } else {
                i2 = i3;
                break;
            }
        }
        return new Pair(Integer.valueOf(i2), arrayList);
    }
}
