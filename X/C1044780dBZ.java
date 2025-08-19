package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044780dBZ {
    public static final boolean LJIIJJI(List<? extends ICommentItem> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() == 1) {
            if (LJIILLIIL(list) || LJIIZILJ(list)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIILLIIL(List<? extends ICommentItem> list) {
        if (list != null && !list.isEmpty() && list.get(0).getViewType() == 220) {
            return true;
        }
        return false;
    }

    public static final boolean LJFF(List<? extends ICommentItem> list) {
        String replyToReplyId;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            for (ICommentItem iCommentItem : list) {
                if (iCommentItem instanceof InterfaceC1040120d43) {
                    Comment comment = ((InterfaceC1040120d43) iCommentItem).getComment();
                    if (comment != null) {
                        replyToReplyId = comment.getReplyToReplyId();
                    } else {
                        replyToReplyId = null;
                    }
                    if (Intrinsics.areEqual(replyToReplyId, "0")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LJI(List<? extends ICommentItem> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 10) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJII(List<? extends ICommentItem> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 227) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIIIZZ(List<? extends ICommentItem> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 228) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIIZ(List<? extends ICommentItem> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 308) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIJ(List<? extends ICommentItem> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 302) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIL(List<? extends ICommentItem> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() == 2) {
            if ((LJIIZILJ(list) && (LJIILLIIL(list) || LJIILIIL(list))) || LJIIIZ(list)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIILIIL(List<? extends ICommentItem> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 223) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIILJJIL(List<? extends ICommentItem> list) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 505) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIILL(List<? extends ICommentItem> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 506) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIZILJ(List<? extends ICommentItem> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            for (ICommentItem iCommentItem : list) {
                if (iCommentItem.getViewType() == 221 || iCommentItem.getViewType() == 222) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final List<CommentItemViewState> LJIJ(List<? extends Comment> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new CommentItemViewState((Comment) it.next()));
            }
        }
        return arrayList;
    }

    public static final int LJ(List<? extends ICommentItem> list) {
        int i = 0;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            i = 0;
            for (ICommentItem iCommentItem : list) {
                if (iCommentItem.getViewType() == 2 || iCommentItem.getViewType() == 1 || iCommentItem.getViewType() == 0 || iCommentItem.getViewType() == 224 || iCommentItem.getViewType() == 225 || iCommentItem.getViewType() == 229) {
                    i++;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    public static final ICommentItem LIZ(String str, List list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (TextUtils.equals(str, C1043910dAA.LIZ((ICommentItem) next))) {
                obj = next;
                break;
            }
        }
        return (ICommentItem) obj;
    }

    public static final ICommentItem LIZJ(String str, List list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(C1043910dAA.LIZIZ((ICommentItem) next), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (ICommentItem) next;
    }

    public static final int LIZLLL(String str, List list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(C1043910dAA.LIZ((ICommentItem) next), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) list, next);
    }

    public static final Comment LIZIZ(String str, List list) {
        ICommentItem iCommentItem;
        InterfaceC1040120d43 interfaceC1040120d43;
        Object next;
        String uid;
        User user;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    ICommentItem iCommentItem2 = (ICommentItem) next;
                    if (iCommentItem2 instanceof InterfaceC1040120d43) {
                        Comment comment = ((InterfaceC1040120d43) iCommentItem2).getComment();
                        if (comment != null && (user = comment.getUser()) != null) {
                            uid = user.getUid();
                        } else {
                            uid = null;
                        }
                        if (TextUtils.equals(str, uid)) {
                            break;
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            iCommentItem = (ICommentItem) next;
        } else {
            iCommentItem = null;
        }
        if (!(iCommentItem instanceof InterfaceC1040120d43) || (interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem) == null) {
            return null;
        }
        return interfaceC1040120d43.getComment();
    }
}
