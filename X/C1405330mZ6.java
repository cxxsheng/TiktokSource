package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405330mZ6 implements InterfaceC1406000maB<C1402430mUQ> {
    public final boolean LIZ = true;
    public final ConcurrentHashSet<String> LIZIZ = new ConcurrentHashSet<>();
    public final ConcurrentHashSet<String> LIZJ = new ConcurrentHashSet<>();

    @Override // X.InterfaceC1406000maB
    public final boolean LIZIZ(C1402430mUQ c1402430mUQ) {
        C1402430mUQ data = c1402430mUQ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (StringExtKt.isNotNullOrEmpty(data.LJIILL())) {
            ConcurrentHashSet<String> concurrentHashSet = this.LIZIZ;
            String strLJIILL = data.LJIILL();
            String str = "";
            if (strLJIILL == null) {
                strLJIILL = "";
            }
            if (!concurrentHashSet.contains(strLJIILL)) {
                Aweme aweme = data.LIZ;
                if (aweme != null) {
                    ConcurrentHashSet<String> concurrentHashSet2 = this.LIZJ;
                    String authorUid = aweme.getAuthorUid();
                    if (authorUid != null) {
                        str = authorUid;
                    }
                    if (!concurrentHashSet2.contains(str)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(C1402430mUQ c1402430mUQ, C1402430mUQ c1402430mUQ2) {
        String aid;
        String publishId;
        String publishId2;
        String publishId3;
        IMomentPublishModel iMomentPublishModel;
        String publishId4;
        String aid2;
        String aid3;
        Aweme aweme = c1402430mUQ.LIZ;
        String aid4 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (StringExtKt.isNotNullOrEmpty(aid)) {
            Aweme aweme2 = c1402430mUQ2.LIZ;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            Aweme aweme3 = c1402430mUQ.LIZ;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            } else {
                aid3 = null;
            }
            if (C1020003s3.LIZ(aid2, aid3)) {
                return true;
            }
        } else {
            IMomentPublishModel iMomentPublishModel2 = c1402430mUQ.LIZJ;
            if (iMomentPublishModel2 != null) {
                publishId = iMomentPublishModel2.getPublishId();
            } else {
                publishId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(publishId)) {
                IMomentPublishModel iMomentPublishModel3 = c1402430mUQ2.LIZJ;
                if (iMomentPublishModel3 != null) {
                    publishId2 = iMomentPublishModel3.getPublishId();
                } else {
                    publishId2 = null;
                }
                IMomentPublishModel iMomentPublishModel4 = c1402430mUQ.LIZJ;
                if (iMomentPublishModel4 != null) {
                    publishId3 = iMomentPublishModel4.getPublishId();
                } else {
                    publishId3 = null;
                }
                if (C1020003s3.LIZ(publishId2, publishId3)) {
                    return true;
                }
            }
        }
        Aweme aweme4 = c1402430mUQ.LIZ;
        if (aweme4 != null) {
            aid4 = aweme4.getAid();
        }
        if ((aid4 == null || aid4.length() == 0) && ((iMomentPublishModel = c1402430mUQ.LIZJ) == null || (publishId4 = iMomentPublishModel.getPublishId()) == null || publishId4.length() == 0)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1406000maB
    public final boolean LIZ(Object obj, List curNodeData) {
        String authorUid;
        String authorUid2;
        C1402430mUQ data = (C1402430mUQ) obj;
        Intrinsics.checkNotNullParameter(curNodeData, "curNodeData");
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LIZ) {
            if (!(curNodeData instanceof Collection) || !curNodeData.isEmpty()) {
                Iterator it = curNodeData.iterator();
                while (it.hasNext()) {
                    C1402430mUQ c1402430mUQ = (C1402430mUQ) it.next();
                    if (LIZJ(data, c1402430mUQ)) {
                        return true;
                    }
                    Aweme aweme = data.LIZ;
                    Aweme aweme2 = c1402430mUQ.LIZ;
                    if (C1404260mXN.LIZLLL(aweme) && C1404260mXN.LIZLLL(aweme2)) {
                        String authorUid3 = null;
                        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null && authorUid.length() != 0) {
                            if (aweme != null) {
                                authorUid2 = aweme.getAuthorUid();
                            } else {
                                authorUid2 = null;
                            }
                            if (aweme2 != null) {
                                authorUid3 = aweme2.getAuthorUid();
                            }
                            if (Intrinsics.areEqual(authorUid2, authorUid3)) {
                                return true;
                            }
                        }
                    }
                }
            }
        } else if (!(curNodeData instanceof Collection) || !curNodeData.isEmpty()) {
            Iterator it2 = curNodeData.iterator();
            while (it2.hasNext()) {
                if (LIZJ(data, (C1402430mUQ) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
