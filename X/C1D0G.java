package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D0G, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D0G {
    public final List<C1D0J> LIZ = new ArrayList();

    public final void LIZLLL(List<? extends C1D0J> list) {
        Intrinsics.checkNotNullParameter(list, "new");
        ((ArrayList) this.LIZ).clear();
        ((ArrayList) this.LIZ).addAll(list);
    }

    public final boolean LIZ(Function1<? super C1D0C, Boolean> selector) {
        List arrayList;
        C1D0F c1d0f;
        C1D0F c1d0f2;
        Intrinsics.checkNotNullParameter(selector, "selector");
        List<? extends C1D0J> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZ);
        int size = mutableList.size();
        int i = 0;
        while (true) {
            C1D0F c1d0f3 = null;
            if (i < size) {
                C1D0J c1d0j = (C1D0J) CollectionsKt___CollectionsKt.getOrNull(mutableList, i);
                if (!(c1d0j instanceof C1D0F) || (c1d0f2 = (C1D0F) c1d0j) == null || (arrayList = c1d0f2.LIZ) == null) {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (selector.invoke(it.next()).booleanValue()) {
                        if (i2 >= 0) {
                            arrayList.remove(i2);
                            if (!arrayList.isEmpty()) {
                                i = -1;
                            }
                            if (i >= 0) {
                                Object orNull = CollectionsKt___CollectionsKt.getOrNull(mutableList, i + 1);
                                if (orNull instanceof C1D0F) {
                                    c1d0f = (C1D0F) orNull;
                                } else {
                                    c1d0f = null;
                                }
                                int i3 = i - 1;
                                C1D0J c1d0j2 = (C1D0J) CollectionsKt___CollectionsKt.getOrNull(mutableList, i3);
                                C1D0J c1d0jRemove = mutableList.remove(i);
                                if (c1d0jRemove instanceof C1D0F) {
                                    c1d0f3 = (C1D0F) c1d0jRemove;
                                }
                                if ((c1d0f == null || c1d0f3 == null || c1d0f.LIZLLL != c1d0f3.LIZLLL || c1d0f.LJ != c1d0f3.LJ) && (c1d0j2 instanceof C1D0K) && c1d0f3 != null && ((C1D0K) c1d0j2).LIZ == c1d0f3.LIZLLL) {
                                    mutableList.remove(i3);
                                }
                                LIZLLL(mutableList);
                            }
                            return true;
                        }
                    } else {
                        i2++;
                    }
                }
                i++;
            } else {
                return false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final void LIZJ(List<? extends C1D0J> from) {
        C1D0F c1d0f;
        Object next;
        C1D0F c1d0f2;
        C1D0F c1d0fPrevious;
        boolean z;
        Intrinsics.checkNotNullParameter(from, "from");
        List<C1D0J> to = this.LIZ;
        Intrinsics.checkNotNullParameter(to, "to");
        if (!from.isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(from, null, null, null, 0, null, AFLambdaS407S0000000_48.get$arr$(161), 31, null);
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(to, null, null, null, 0, null, AFLambdaS407S0000000_48.get$arr$(162), 31, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("before merge section, before: from=[");
            sb.append(strJoinToString$default);
            sb.append("],to=[");
            sb.append(strJoinToString$default2);
            sb.append("], \n");
            StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
            Iterator it = from.iterator();
            while (true) {
                c1d0f = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C1D0F) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if ((next instanceof C1D0F) && (c1d0f2 = (C1D0F) next) != null) {
                ArrayList arrayList = (ArrayList) to;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        c1d0fPrevious = listIterator.previous();
                        if (c1d0fPrevious instanceof C1D0F) {
                            break;
                        }
                    } else {
                        c1d0fPrevious = 0;
                        break;
                    }
                }
                if (c1d0fPrevious instanceof C1D0F) {
                    c1d0f = c1d0fPrevious;
                }
                if (c1d0f != null && c1d0f.LIZLLL == c1d0f2.LIZLLL && c1d0f.LJ == c1d0f2.LJ) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    List<C1D0C> list = c1d0f.LIZ;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C1D0C) it2.next()).LIZIZ());
                    }
                    Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (C1D0C c1d0c : c1d0f2.LIZ) {
                        if (set.contains(c1d0c.LIZIZ())) {
                            linkedHashSet.add(c1d0c.LIZIZ());
                        } else {
                            arrayList3.add(c1d0c);
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("merge section, duplicate ids:[");
                    sb3.append(CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(267), 31, null));
                    sb3.append(']');
                    C2253271D1e.LIZLLL(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(c1d0f.LIZLLL);
                    sb4.append('-');
                    sb4.append(c1d0f.LJ);
                    String strRelease = StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("mergeSameSection, ");
                    sb5.append(strRelease);
                    sb5.append(',');
                    sb2.append(StringBuilderCache.release(sb5));
                    if (!linkedHashSet.isEmpty()) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("duplicate ids:[");
                        sb6.append(CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(268), 31, null));
                        sb6.append("], \n");
                        sb2.append(StringBuilderCache.release(sb6));
                    }
                    c1d0f.LIZ.addAll(arrayList3);
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) from);
                    mutableList.remove(c1d0f2);
                    arrayList.addAll(mutableList);
                } else {
                    if (c1d0f == null || c1d0f.LIZLLL != c1d0f2.LIZLLL) {
                        arrayList.add(new C1D0K(c1d0f2.LIZLLL));
                    }
                    arrayList.addAll(from);
                    sb2.append("no sameSection, \n");
                }
                sb2.append("after merge section, [" + CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS407S0000000_48.get$arr$(BalanceExecutionNormalLow.ID), 31, null) + ']');
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C2253271D1e.LJ("post_data", string);
            }
        }
    }

    public static void LIZIZ(C1D0F c1d0f, List list) {
        C1D0K c1d0k;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                C1D0J c1d0j = (C1D0J) it.next();
                if ((c1d0j instanceof C1D0K) && (c1d0k = (C1D0K) c1d0j) != null && c1d0k.LIZ == c1d0f.LIZLLL) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insert new section, index:");
            int i2 = i + 1;
            sb.append(i2);
            C2253271D1e.LJ("StoryTabPostDataManager", StringBuilderCache.release(sb));
            arrayList.add(i2, c1d0f);
            return;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1d0f);
        C2253271D1e.LJ("StoryTabPostDataManager", "insert new section, index:0");
        arrayList.addAll(0, listListOf);
    }
}
