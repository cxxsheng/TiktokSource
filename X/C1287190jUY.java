package X;

import Y.AComparatorS80S0000000_27;
import android.app.Application;
import com.bytedance.apm.ApmContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.perf.monitor.EvilMethodTracer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.0jUY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287190jUY {
    public static int LIZIZ(long j) {
        return (int) ((j >> 43) & 1048575);
    }

    public static boolean LIZLLL(long j) {
        return ((j >> 63) & 1) == 1;
    }

    public static String LIZJ(List<C1287210jUa> list) {
        StringBuilder sb;
        Application application;
        StringBuilder sb2 = new StringBuilder();
        HashSet hashSet = new HashSet();
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList, new AComparatorS80S0000000_27(30));
        for (int i = 0; i < linkedList.size(); i++) {
            int i2 = ((C1287210jUa) linkedList.get(i)).LIZ;
            if (i2 != 1048574) {
                if (((C1287210jUa) linkedList.get(i)).LJFF < 16 || hashSet.size() >= 5) {
                    break;
                }
                hashSet.add(Integer.valueOf(i2));
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            sb2.append(num);
            sb2.append("\n");
            final C1287200jUZ c1287200jUZ = C1286350jTC.LIZ;
            int iIntValue = num.intValue();
            c1287200jUZ.getClass();
            if (EvilMethodTracer.isEvilMethodExtInfoEnable) {
                if (!((HashSet) c1287200jUZ.LIZIZ).contains(Integer.valueOf(iIntValue))) {
                    if (((HashSet) c1287200jUZ.LIZJ).size() <= c1287200jUZ.LIZLLL) {
                        ((HashSet) c1287200jUZ.LIZJ).add(Integer.valueOf(iIntValue));
                    } else {
                        c1287200jUZ.LIZIZ.addAll(c1287200jUZ.LIZJ);
                        Iterator it2 = ((HashSet) c1287200jUZ.LIZJ).iterator();
                        while (true) {
                            boolean zHasNext = it2.hasNext();
                            sb = C1287200jUZ.LJI;
                            if (!zHasNext) {
                                break;
                            }
                            sb.append(it2.next());
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        if (sb.length() > c1287200jUZ.LJ) {
                            String string = sb.toString();
                            if (string != null && (application = C1284350jPy.LIZIZ) != null) {
                                C1287240jUd.LIZ(application);
                                String string2 = C1287240jUd.LIZ.getString("evil_method_SPUtils_key", null);
                                if (string2 != null) {
                                    string = string2.concat(string);
                                }
                                Application application2 = C1284350jPy.LIZIZ;
                                if (application2 != null) {
                                    C1287240jUd.LIZ(application2);
                                    C1287240jUd.LIZ.edit().putString("evil_method_SPUtils_key", string).apply();
                                }
                            }
                            sb.setLength(0);
                        }
                        final HashSet hashSet2 = new HashSet(c1287200jUZ.LIZJ);
                        c1287200jUZ.LJFF.post(new Runnable() { // from class: X.0jUX
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1287200jUZ.LIZ.addAll(hashSet2);
                            }
                        });
                        ((HashSet) c1287200jUZ.LIZJ).clear();
                    }
                }
            }
        }
        return sb2.toString();
    }

    public static void LIZ(LinkedList linkedList, C1287210jUa c1287210jUa) {
        C1287210jUa c1287210jUa2;
        ApmContext.isDebugMode();
        if (!linkedList.isEmpty() && (c1287210jUa2 = (C1287210jUa) linkedList.peek()) != null && c1287210jUa2.LIZ == c1287210jUa.LIZ) {
            int i = c1287210jUa2.LIZLLL;
            int i2 = c1287210jUa.LIZLLL;
            if (i == i2 && i2 != 0) {
                int i3 = c1287210jUa.LIZIZ;
                if (i3 == 5000) {
                    i3 = c1287210jUa2.LIZIZ;
                }
                c1287210jUa.LIZIZ = i3;
                c1287210jUa2.LJ++;
                c1287210jUa2.LIZIZ = (int) (c1287210jUa2.LIZIZ + i3);
                return;
            }
        }
        linkedList.push(c1287210jUa);
    }

    public static long LJ(LinkedList<C1287210jUa> linkedList, StringBuilder sb) {
        Iterator<C1287210jUa> it = linkedList.iterator();
        long j = 0;
        while (it.hasNext()) {
            C1287210jUa next = it.next();
            sb.append(next.toString());
            sb.append('\n');
            long j2 = next.LIZIZ;
            if (j < j2) {
                j = j2;
            }
        }
        return j;
    }

    public static void LJI(List list, C1287120jUR c1287120jUR) {
        LinkedList linkedList = (LinkedList) list;
        int size = linkedList.size();
        int i = 1;
        while (size > 30) {
            ListIterator listIterator = linkedList.listIterator(linkedList.size());
            while (listIterator.hasPrevious()) {
                if (((C1287210jUa) listIterator.previous()).LIZIZ < i * 5) {
                    listIterator.remove();
                    size--;
                    if (size <= 30) {
                        return;
                    }
                }
            }
            size = linkedList.size();
            i++;
            if (60 < i) {
                break;
            }
        }
        int size2 = linkedList.size();
        if (size2 > 30) {
            if (ApmContext.isDebugMode()) {
                C1287230jUc.LIZJ("[fallback] size:%s targetSize:%s stack:%s", Integer.valueOf(size2), 30, list);
            }
            ListIterator listIterator2 = linkedList.listIterator(Math.min(size2, 30));
            while (listIterator2.hasNext()) {
                listIterator2.next();
                listIterator2.remove();
            }
        }
    }

    public static void LJFF(long[] jArr, LinkedList linkedList, long j) {
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        C1287210jUa c1287210jUa;
        int iLIZIZ;
        if (jArr != null && jArr.length != 0) {
            long j3 = 0;
            if (jArr[jArr.length - 1] != 0) {
                j2 = jArr[jArr.length - 1] & 8796093022207L;
            } else {
                j2 = Long.MAX_VALUE;
            }
            int i5 = 0;
            while (i5 < jArr.length && (jArr[i5] & 8796093022207L) >= j2) {
                i5++;
            }
            LinkedList linkedList2 = new LinkedList();
            int size = 0;
            boolean z = false;
            while (i5 < jArr.length) {
                long j4 = jArr[i5];
                if (j3 != j4) {
                    if (LIZLLL(j4) && 1048574 == LIZIZ(j4)) {
                        z = true;
                    } else if (!z) {
                        if (LIZIZ(j4) > 1048000) {
                            C1287230jUc.LIZIZ("s2 pass this method[%s], isIn [%b] ", Integer.valueOf(LIZIZ(j4)), Boolean.valueOf(LIZLLL(j4)));
                        }
                    }
                    if (LIZLLL(j4)) {
                        if (LIZIZ(j4) == 1048574) {
                            linkedList2.clear();
                            size = 0;
                        }
                        size++;
                        linkedList2.push(Long.valueOf(j4));
                    } else {
                        int iLIZIZ2 = LIZIZ(j4);
                        if (!linkedList2.isEmpty()) {
                            long jLongValue = ((Long) linkedList2.pop()).longValue();
                            size--;
                            LinkedList linkedList3 = new LinkedList();
                            linkedList3.push(Long.valueOf(jLongValue));
                            while (true) {
                                iLIZIZ = LIZIZ(jLongValue);
                                if (iLIZIZ == iLIZIZ2 || linkedList2.isEmpty()) {
                                    break;
                                }
                                if (ApmContext.isDebugMode()) {
                                    C1287230jUc.LIZJ("pop inMethodId[%s] to continue match ouMethodId[%s]", Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZIZ2));
                                }
                                jLongValue = ((Long) linkedList2.pop()).longValue();
                                size--;
                                linkedList3.push(Long.valueOf(jLongValue));
                            }
                            if (iLIZIZ != iLIZIZ2 && iLIZIZ == 1048574) {
                                ApmContext.isDebugMode();
                                linkedList2.addAll(linkedList3);
                                size += linkedList2.size();
                            } else {
                                long j5 = (j4 & 8796093022207L) + C1286040jSh.LJII;
                                while (linkedList3.size() != 0) {
                                    long jLongValue2 = (((Long) linkedList3.pop()).longValue() & 8796093022207L) + C1286040jSh.LJII;
                                    long j6 = j5 - jLongValue2;
                                    if (j6 < 0) {
                                        if (ApmContext.isDebugMode()) {
                                            C1287230jUc.LIZ("[structuredDataToStack] trace during invalid:%d", Long.valueOf(j6));
                                        }
                                        linkedList2.clear();
                                        linkedList.clear();
                                        return;
                                    }
                                    LIZ(linkedList, new C1287210jUa(iLIZIZ2, (int) j6, jLongValue2, size));
                                }
                            }
                        } else if (ApmContext.isDebugMode()) {
                            C1287230jUc.LIZJ("[structuredDataToStack] method[%s] not found in! ", Integer.valueOf(iLIZIZ2));
                        }
                    }
                }
                i5++;
                j3 = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("structuredDataToStack inner, result.size: ");
            sb.append(linkedList.size());
            sb.append(", ");
            sb.append(linkedList2.size());
            C1287230jUc.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
            while (!linkedList2.isEmpty()) {
                long jLongValue3 = ((Long) linkedList2.pop()).longValue();
                int iLIZIZ3 = LIZIZ(jLongValue3);
                boolean zLIZLLL = LIZLLL(jLongValue3);
                long j7 = (jLongValue3 & 8796093022207L) + C1286040jSh.LJII;
                if (ApmContext.isDebugMode()) {
                    C1287230jUc.LIZJ("[structuredDataToStack] has never out method[%s], isIn:%s, inTime:%s, endTime:%s,rawData size:%s", Integer.valueOf(iLIZIZ3), Boolean.valueOf(zLIZLLL), Long.valueOf(j7), Long.valueOf(j), Integer.valueOf(linkedList2.size()));
                }
                if (!zLIZLLL) {
                    if (ApmContext.isDebugMode()) {
                        C1287230jUc.LIZ("[structuredDataToStack] why has out Method[%s]? is wrong! ", Integer.valueOf(iLIZIZ3));
                    }
                } else {
                    LIZ(linkedList, new C1287210jUa(iLIZIZ3, (int) (j - j7), j7, linkedList2.size()));
                }
            }
            C1287220jUb c1287220jUb = null;
            C1287220jUb c1287220jUb2 = new C1287220jUb(null, null);
            ListIterator listIterator = linkedList.listIterator(0);
            int i6 = 0;
            while (true) {
                if (listIterator.hasNext()) {
                    C1287220jUb c1287220jUb3 = new C1287220jUb((C1287210jUa) listIterator.next(), c1287220jUb);
                    i6++;
                    if (c1287220jUb == null && (c1287210jUa = c1287220jUb3.LIZ) != null && c1287210jUa.LIZLLL != 0) {
                        if (ApmContext.isDebugMode()) {
                            C1287230jUc.LIZ("[stackToTree] SceneMethodsInfo begin error! why the first node'depth is not 0!", new Object[0]);
                        }
                    } else {
                        C1287210jUa c1287210jUa2 = c1287220jUb3.LIZ;
                        if (c1287210jUa2 == null) {
                            i2 = 0;
                        } else {
                            i2 = c1287210jUa2.LIZLLL;
                        }
                        if (c1287220jUb != null && i2 != 0) {
                            C1287210jUa c1287210jUa3 = c1287220jUb.LIZ;
                            if (c1287210jUa3 == null) {
                                i3 = 0;
                            } else {
                                i3 = c1287210jUa3.LIZLLL;
                            }
                            if (i3 < i2) {
                                c1287220jUb.LIZJ.addFirst(c1287220jUb3);
                            } else {
                                do {
                                    C1287210jUa c1287210jUa4 = c1287220jUb.LIZ;
                                    if (c1287210jUa4 == null) {
                                        i4 = 0;
                                    } else {
                                        i4 = c1287210jUa4.LIZLLL;
                                    }
                                    if (i4 > i2) {
                                        c1287220jUb = c1287220jUb.LIZIZ;
                                    } else {
                                        C1287220jUb c1287220jUb4 = c1287220jUb.LIZIZ;
                                        if (c1287220jUb4 != null) {
                                            c1287220jUb3.LIZIZ = c1287220jUb4;
                                            c1287220jUb.LIZIZ.LIZJ.addFirst(c1287220jUb3);
                                        }
                                    }
                                } while (c1287220jUb != null);
                            }
                            c1287220jUb = c1287220jUb3;
                        } else {
                            c1287220jUb2.LIZJ.addFirst(c1287220jUb3);
                            c1287220jUb = c1287220jUb3;
                        }
                    }
                } else {
                    C1287230jUc.LIZIZ("[stackToTree] count [%d] ", Integer.valueOf(i6));
                    break;
                }
            }
            linkedList.clear();
            LinkedList linkedList4 = new LinkedList();
            do {
                C1287210jUa c1287210jUa5 = c1287220jUb2.LIZ;
                if (c1287210jUa5 != null) {
                    if (c1287220jUb2.LIZJ.isEmpty()) {
                        i = c1287220jUb2.LIZ.LIZIZ;
                    } else {
                        int i7 = 0;
                        for (int i8 = 0; i8 < c1287220jUb2.LIZJ.size(); i8++) {
                            i7 += c1287220jUb2.LIZJ.get(i8).LIZ.LIZIZ;
                        }
                        i = c1287220jUb2.LIZ.LIZIZ - i7;
                    }
                    c1287210jUa5.LJFF = i;
                    linkedList.add(c1287220jUb2.LIZ);
                }
                LinkedList<C1287220jUb> linkedList5 = c1287220jUb2.LIZJ;
                if (!linkedList5.isEmpty()) {
                    int size2 = linkedList5.size();
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        } else {
                            linkedList4.add(linkedList5.get(size2));
                        }
                    }
                }
                c1287220jUb2 = (C1287220jUb) linkedList4.pollLast();
            } while (c1287220jUb2 != null);
        }
    }
}
