package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.interaction.quick.utils.CommentLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2266908ng {
    public static final /* synthetic */ int LIZ = 0;

    public static CommentLevel LIZLLL(Comment comment) {
        if (Intrinsics.areEqual(comment.getReplyId(), "0")) {
            return CommentLevel.LEVEL1;
        }
        if (Intrinsics.areEqual(comment.getReplyToReplyId(), "0")) {
            return CommentLevel.LEVEL2;
        }
        return CommentLevel.LEVEL3;
    }

    public static void LIZ(Comment comment, List list) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        int i = C2267108ni.LIZ[LIZLLL(comment).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (list != null && list.indexOf(comment) >= 0 && list != null) {
                        list.remove(comment);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            LIZIZ(comment, list);
            return;
        }
        String cid = comment.getCid();
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((Comment) obj).getReplyId(), cid)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LIZIZ((Comment) it.next(), list);
        }
        if (list.indexOf(comment) < 0 || list == null) {
            return;
        }
        list.remove(comment);
    }

    public static void LIZIZ(Comment comment, List list) {
        String cid = comment.getCid();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((Comment) obj).getReplyToReplyId(), cid)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (list.indexOf(next) >= 0) {
                    list.remove(next);
                }
            }
            if (list.indexOf(comment) >= 0 && list != null) {
                list.remove(comment);
            }
        }
    }

    public static void LIZJ(Comment comment, List list) {
        int i;
        if (!Intrinsics.areEqual(comment.getReplyId(), "0")) {
            return;
        }
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Comment) next).getCid(), GeckoXAdapter.INVALID_BUCKET_ID)) {
                    obj = next;
                    break;
                }
            }
        }
        int i2 = 0;
        if (obj != null) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = C2267108ni.LIZ[LIZLLL(comment).ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    String replyToReplyId = comment.getReplyToReplyId();
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(((Comment) it2.next()).getCid(), replyToReplyId)) {
                                if (i2 != -1) {
                                    if (list != null) {
                                        list.add(i2 + 1, comment);
                                        return;
                                    }
                                    return;
                                } else if (list == null) {
                                    return;
                                }
                            } else {
                                i2++;
                            }
                        }
                        list.add(comment);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            String replyId = comment.getReplyId();
            if (list == null) {
                return;
            }
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((Comment) it3.next()).getCid(), replyId)) {
                    if (i2 != -1) {
                        if (list == null) {
                            return;
                        }
                        list.add(i2 + 1, comment);
                        return;
                    } else if (list == null) {
                        return;
                    }
                } else {
                    i2++;
                }
            }
            list.add(comment);
            return;
        }
        if (list == null) {
            return;
        }
        list.add(i, comment);
    }
}
