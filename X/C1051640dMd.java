package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051640dMd {
    public List<AbstractC1051800dMt> LIZ;
    public List<C1051720dMl> LIZIZ;
    public String LIZLLL;
    public String LJFF;
    public boolean LJI;
    public final HashSet<String> LIZJ = new HashSet<>();
    public boolean LJ = true;

    public static void LJ(CommentItemList commentItemList) {
        List<? extends Comment> list;
        if (commentItemList != null && (list = commentItemList.items) != null) {
            Iterator<? extends Comment> it = list.iterator();
            while (it.hasNext()) {
                it.next().setCommentType(307);
            }
        }
    }

    public final int LIZIZ(String str) {
        List<AbstractC1051800dMt> list = this.LIZ;
        if (list == null || list.size() == 0) {
            return -1;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC1051800dMt abstractC1051800dMt = list.get(i);
            if (abstractC1051800dMt.LIZJ() == 2 && StringUtils.equal(abstractC1051800dMt.LIZ(), str)) {
                return i;
            }
        }
        return -1;
    }

    public final List<AbstractC1051800dMt> LIZJ(String index) {
        Intrinsics.checkNotNullParameter(index, "index");
        List<AbstractC1051800dMt> list = null;
        try {
            if (!CollectionUtils.isEmpty(this.LIZIZ)) {
                List<C1051720dMl> list2 = this.LIZIZ;
                Intrinsics.checkNotNull(list2);
                list = ((C1051720dMl) ((ArrayList) list2).get(Integer.parseInt(index))).LIZIZ;
                return list;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.com33.man.pro112", "grep2com58", "java/lang/Exception", ProfileManager.VERSION);
        }
        return list;
    }

    public final C1051720dMl LIZLLL(String str) {
        Long id;
        List<C1051720dMl> list = this.LIZIZ;
        if (list == null) {
            return null;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1051720dMl c1051720dMl = (C1051720dMl) it.next();
            PromotionProductCommentDTO promotionProductCommentDTO = c1051720dMl.LIZ;
            if (promotionProductCommentDTO != null) {
                id = promotionProductCommentDTO.getId();
            } else {
                id = null;
            }
            if (Intrinsics.areEqual(String.valueOf(id), str)) {
                return c1051720dMl;
            }
        }
        return null;
    }

    public static void LJFF(List list, List toDuplicateList) {
        Intrinsics.checkNotNullParameter(toDuplicateList, "toDuplicateList");
        if (list != null) {
            Iterator it = toDuplicateList.iterator();
            while (it.hasNext()) {
                if (list.contains(it.next())) {
                    it.remove();
                }
            }
        }
    }

    public final void LIZ(List<PromotionProductCommentDTO> list, CommentItemList commentItemList, Long l) {
        List<? extends Comment> list2;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            PromotionProductCommentDTO promotionProductCommentDTO = (PromotionProductCommentDTO) it.next();
            if (!this.LIZJ.contains(String.valueOf(promotionProductCommentDTO.getId()))) {
                C1051720dMl c1051720dMl = new C1051720dMl();
                c1051720dMl.LIZ = promotionProductCommentDTO;
                this.LIZJ.add(String.valueOf(promotionProductCommentDTO.getId()));
                List<C1051720dMl> list3 = this.LIZIZ;
                if (list3 != null) {
                    ((ArrayList) list3).add(c1051720dMl);
                }
                List<AbstractC1051800dMt> list4 = this.LIZ;
                if (list4 != null) {
                    list4.add(new C1051770dMq(promotionProductCommentDTO));
                }
                if (promotionProductCommentDTO.getReplyCount() > 0) {
                    C1051770dMq c1051770dMq = new C1051770dMq(promotionProductCommentDTO);
                    List<C1051720dMl> list5 = this.LIZIZ;
                    Intrinsics.checkNotNull(list5);
                    int i = 1;
                    C1051680dMh c1051680dMh = new C1051680dMh(c1051770dMq, ((ArrayList) list5).size() - 1);
                    c1051680dMh.LIZJ = 0;
                    ArrayList arrayList = new ArrayList();
                    Object obj = null;
                    if (commentItemList != null) {
                        list2 = commentItemList.items;
                    } else {
                        list2 = null;
                    }
                    if (l != null && Intrinsics.areEqual(l, promotionProductCommentDTO.getId()) && list2 != null && (!list2.isEmpty())) {
                        if (this.LJ) {
                            this.LJ = C8354038b.LIZ.getBoolean("cmtGuide", true);
                        }
                        if (this.LJ) {
                            C1051870dN0 c1051870dN0 = new C1051870dN0();
                            c1051870dN0.LIZJ = c1051680dMh.getParentCommentId();
                            String str = c1051680dMh.LIZIZ;
                            c1051870dN0.LIZIZ = str;
                            this.LJFF = str;
                            arrayList.add(c1051870dN0);
                            c1051680dMh.LJFF = 1;
                            this.LJI = true;
                        }
                        this.LIZLLL = commentItemList.LJLJL();
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (Intrinsics.areEqual(((Comment) next).getCid(), this.LIZLLL)) {
                                obj = next;
                                break;
                            }
                        }
                        Comment comment = (Comment) obj;
                        if (comment != null) {
                            comment.setNeedHint(true);
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it3 = list2.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(new C1050850dLM((Comment) it3.next()));
                        }
                        arrayList.addAll(arrayList2);
                        ((ArrayList) c1051720dMl.LIZIZ).addAll(arrayList);
                        List<AbstractC1051800dMt> list6 = this.LIZ;
                        if (list6 != null) {
                            list6.addAll(arrayList);
                        }
                        boolean z = commentItemList.hasMore;
                        if (!z) {
                            i = 2;
                        }
                        c1051680dMh.LIZJ = i;
                        c1051680dMh.LIZLLL = commentItemList.cursor;
                        c1051680dMh.LJ = z;
                        c1051680dMh.LJIIIZ(c1051680dMh.LJI + list2.size());
                    }
                    c1051720dMl.LIZJ = c1051680dMh;
                    C1051780dMr c1051780dMr = new C1051780dMr(c1051680dMh);
                    c1051780dMr.LIZLLL = String.valueOf(promotionProductCommentDTO.getId());
                    List<AbstractC1051800dMt> list7 = this.LIZ;
                    if (list7 != null) {
                        list7.add(c1051780dMr);
                    }
                }
            }
        }
    }
}
