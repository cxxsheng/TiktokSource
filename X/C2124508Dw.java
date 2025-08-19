package X;

import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.08Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2124508Dw {
    public static Aweme LIZIZ(Object obj) {
        if (obj instanceof Aweme) {
            return (Aweme) obj;
        }
        if (obj instanceof FollowFeed) {
            return ((BaseFlowFeed) obj).getAweme();
        }
        return null;
    }

    public static synchronized C083V LIZ(DeleteParams deleteParams, List<?> list, List<InterfaceC410620Fwf> list2) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            CrashlyticsWrapper.log(6, "FeedDataHelper", "delete not main looper");
        }
        C083V c083v = new C083V();
        c083v.LIZIZ = deleteParams;
        if (deleteParams == null) {
            c083v.LIZ(1);
            return c083v;
        }
        if (deleteParams.LIZJ < 0) {
            c083v.LIZ(2);
            return c083v;
        }
        if (deleteParams.LIZ == 0) {
            c083v.LIZ(3);
            return c083v;
        }
        if (deleteParams.LIZIZ == 0) {
            c083v.LIZ(4);
            return c083v;
        }
        if (TextUtils.isEmpty(deleteParams.LIZLLL)) {
            c083v.LIZ(5);
            return c083v;
        }
        if (list != null && list.size() > 0) {
            int size = list.size();
            int i = deleteParams.LIZJ;
            if (size > i) {
                Aweme awemeLIZIZ = LIZIZ(list.get(i));
                if (C21629519e6.LJJLIIIJLJLI(awemeLIZIZ)) {
                    if (!((ArrayList) C21621719cq.LJI(awemeLIZIZ)).contains(deleteParams.LIZLLL)) {
                        c083v.LIZ(-7);
                    }
                } else {
                    Aweme awemeLIZIZ2 = LIZIZ(list.get(deleteParams.LIZJ));
                    if (awemeLIZIZ2 != null) {
                        if (!TextUtils.equals(deleteParams.LIZLLL, awemeLIZIZ2.getAid())) {
                        }
                    }
                    c083v.LIZ(7);
                    return c083v;
                }
                int i2 = deleteParams.LIZ;
                if (i2 == 3) {
                    HashSet<String> hashSet = deleteParams.LJFF;
                    if (hashSet != null && hashSet.size() > 0) {
                        if (deleteParams.LIZIZ == 2) {
                            HashSet<String> hashSet2 = deleteParams.LJFF;
                            HashMap map = new HashMap();
                            ArrayList<C1967707gW> arrayList = new ArrayList<>();
                            Iterator<?> it = list.iterator();
                            int i3 = 0;
                            while (it.hasNext()) {
                                Aweme awemeLIZIZ3 = LIZIZ(it.next());
                                if (awemeLIZIZ3 != null && i3 > deleteParams.LIZJ && hashSet2.contains(awemeLIZIZ3.getAid())) {
                                    if (map.containsKey(awemeLIZIZ3.getAid())) {
                                        Integer num = (Integer) map.get(awemeLIZIZ3.getAid());
                                        if (num != null) {
                                            if (num.intValue() == 1) {
                                                map.put(awemeLIZIZ3.getAid(), 2);
                                            } else if (num.intValue() == 2) {
                                                it.remove();
                                                C1967707gW c1967707gW = new C1967707gW();
                                                c1967707gW.LIZ = i3;
                                                awemeLIZIZ3.getAid();
                                                arrayList.add(c1967707gW);
                                            }
                                        }
                                    } else {
                                        it.remove();
                                        map.put(awemeLIZIZ3.getAid(), 1);
                                        C1967707gW c1967707gW2 = new C1967707gW();
                                        c1967707gW2.LIZ = i3;
                                        awemeLIZIZ3.getAid();
                                        arrayList.add(c1967707gW2);
                                    }
                                }
                                i3++;
                            }
                            c083v.LIZLLL = arrayList;
                            c083v.LIZ(0);
                        }
                    } else {
                        c083v.LIZ(8);
                        return c083v;
                    }
                } else if (i2 == 1) {
                    HashSet<String> hashSet3 = deleteParams.LJFF;
                    if (hashSet3 != null && hashSet3.size() > 0) {
                        HashSet<String> hashSet4 = deleteParams.LJFF;
                        int i4 = deleteParams.LIZIZ;
                        if (i4 != 2 && i4 != 1 && i4 == 4) {
                            ArrayList<C1967707gW> arrayList2 = new ArrayList<>();
                            Iterator<?> it2 = list.iterator();
                            int i5 = 0;
                            while (it2.hasNext()) {
                                Aweme awemeLIZIZ4 = LIZIZ(it2.next());
                                if (awemeLIZIZ4 != null && hashSet4.contains(awemeLIZIZ4.getAid())) {
                                    it2.remove();
                                    C1967707gW c1967707gW3 = new C1967707gW();
                                    c1967707gW3.LIZ = i5;
                                    awemeLIZIZ4.getAid();
                                    arrayList2.add(c1967707gW3);
                                }
                                i5++;
                            }
                            c083v.LIZLLL = arrayList2;
                            c083v.LIZ(0);
                        }
                    } else {
                        c083v.LIZ(9);
                        return c083v;
                    }
                } else if (i2 == 2) {
                    HashSet<String> hashSet5 = deleteParams.LJI;
                    if (hashSet5 != null && hashSet5.size() > 0) {
                        int i6 = deleteParams.LIZIZ;
                        if (i6 != 2 && i6 != 1 && i6 == 4) {
                            HashSet<String> hashSet6 = deleteParams.LJI;
                            ArrayList<C1967707gW> arrayList3 = new ArrayList<>();
                            Iterator<?> it3 = list.iterator();
                            int i7 = 0;
                            while (it3.hasNext()) {
                                Aweme awemeLIZIZ5 = LIZIZ(it3.next());
                                if (awemeLIZIZ5 != null && hashSet6.contains(awemeLIZIZ5.getAuthorUid())) {
                                    it3.remove();
                                    C1967707gW c1967707gW4 = new C1967707gW();
                                    c1967707gW4.LIZ = i7;
                                    awemeLIZIZ5.getAid();
                                    arrayList3.add(c1967707gW4);
                                }
                                i7++;
                            }
                            c083v.LIZLLL = arrayList3;
                            c083v.LIZ(0);
                        }
                    } else {
                        c083v.LIZ(10);
                        return c083v;
                    }
                }
                if (c083v.LIZJ == 0 && !CollectionUtils.isEmpty(list2)) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf : list2) {
                        if (interfaceC410620Fwf instanceof InterfaceC1023640cdT) {
                            ((InterfaceC1023640cdT) interfaceC410620Fwf).onDelete(c083v);
                        }
                    }
                }
                return c083v;
            }
        }
        c083v.LIZ(6);
        return c083v;
    }
}
