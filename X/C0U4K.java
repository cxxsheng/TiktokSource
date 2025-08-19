package X;

import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0U4K, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U4K {
    @JvmStatic
    public static final List<C0U4F> LIZ(AVRecommendHashTagResponse aVRecommendHashTagResponse) {
        List<C0U4L> listLIZ;
        boolean z;
        LinkedList linkedList = new LinkedList();
        List<AVChallenge> listSubList = null;
        if (aVRecommendHashTagResponse != null) {
            boolean zLIZLLL = aVRecommendHashTagResponse.LIZLLL();
            boolean zLJ = aVRecommendHashTagResponse.LJ();
            int iLJFF = aVRecommendHashTagResponse.LJFF();
            listLIZ = aVRecommendHashTagResponse.LIZ();
            new ArrayList();
            if (zLIZLLL) {
                listSubList = Lists.newArrayList(Lists.LIZIZ(((C0U4O) C2268221DjV.LIZ().getLocalHashTagService()).LIZ.LIZ(null), new C1346830l2k()));
            } else if (zLJ && iLJFF > 0) {
                ArrayList arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(((C0U4O) C2268221DjV.LIZ().getLocalHashTagService()).LIZ.LIZ(Boolean.TRUE), new C1346830l2k()));
                if (iLJFF > arrayListNewArrayList.size()) {
                    iLJFF = arrayListNewArrayList.size();
                }
                listSubList = arrayListNewArrayList.subList(0, iLJFF);
            }
        } else {
            listLIZ = null;
        }
        if (listSubList != null && !listSubList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && listSubList != null) {
            for (AVChallenge aVChallenge : listSubList) {
                C0U4F c0u4f = new C0U4F();
                c0u4f.LIZIZ = 2;
                c0u4f.LJII = "history";
                c0u4f.LIZ = aVChallenge;
                c0u4f.LJFF = true;
                linkedList.add(c0u4f);
            }
        }
        if (listLIZ != null && !listLIZ.isEmpty()) {
            HashSet hashSet = new HashSet();
            if (listSubList != null) {
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    hashSet.add(((AVChallenge) it.next()).challengeName);
                }
            }
            for (C0U4L c0u4l : listLIZ) {
                if (!hashSet.contains(c0u4l.LIZJ.challengeName)) {
                    C0U4F c0u4f2 = new C0U4F();
                    c0u4f2.LIZIZ = 2;
                    int i = c0u4l.LIZ;
                    if (i == 4) {
                        c0u4f2.LJII = "history";
                    } else if (i == 0) {
                        c0u4f2.LJII = "recommendation";
                    } else {
                        c0u4f2.LJII = "commercial";
                    }
                    c0u4f2.LIZ = c0u4l.LIZJ;
                    c0u4f2.LJI = c0u4l.LJ;
                    if (c0u4l.LIZIZ > linkedList.size()) {
                        linkedList.add(c0u4f2);
                    } else {
                        int i2 = c0u4l.LIZIZ;
                        if (i2 < 0) {
                            linkedList.add(0, c0u4f2);
                        } else {
                            linkedList.add(i2, c0u4f2);
                        }
                    }
                }
            }
        }
        return linkedList;
    }
}
