package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentLabel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040250d4G {
    public static CommentRoot<?> LIZ;

    public static boolean LIZJ() {
        CommentRoot<?> commentRoot = LIZ;
        if (commentRoot != null && commentRoot.LJ()) {
            return true;
        }
        return false;
    }

    public static List LIZ(C1040310d4M params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Comment comment = params.LIZ;
        int i = params.LIZLLL;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(i));
        if (i != 1) {
            if (i == 3 && comment.isUserDigged()) {
                listMutableListOf.add(2);
            }
        } else if (comment.getUserBuried()) {
            listMutableListOf.add(4);
            return listMutableListOf;
        }
        return listMutableListOf;
    }

    public static void LIZLLL(Comment comment, boolean z) {
        List<CommentLabel> labelList;
        Intrinsics.checkNotNullParameter(comment, "comment");
        if (z) {
            String strLIZIZ = C1037100czB.LIZIZ(comment);
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                if (comment.getLabelList() == null) {
                    comment.setLabelList(new ArrayList());
                }
                List<CommentLabel> labelList2 = comment.getLabelList();
                if (labelList2 != null) {
                    CommentLabel commentLabel = new CommentLabel();
                    commentLabel.setText("作者赞过");
                    commentLabel.setType(20);
                    labelList2.add(0, commentLabel);
                    return;
                }
                return;
            }
            return;
        }
        CommentLabel commentLabelLIZ = C1037100czB.LIZ(comment);
        if (commentLabelLIZ == null || commentLabelLIZ.getType() != 20 || (labelList = comment.getLabelList()) == null) {
            return;
        }
        labelList.remove(0);
    }

    public static void LJ(Comment comment, Integer num) {
        if (comment == null) {
            return;
        }
        boolean z = false;
        if (num == null) {
            if (comment.getUserDigged() == 1) {
                comment.setUserDigged(0);
                comment.setDiggCount(comment.getDiggCount() - 1);
                if (LIZJ() && !C1044620dBJ.LJJII(comment)) {
                    LIZLLL(comment, false);
                }
            } else {
                comment.setUserDigged(1);
                comment.setDiggCount(comment.getDiggCount() + 1);
                if (LIZJ() && !C1044620dBJ.LJJII(comment)) {
                    LIZLLL(comment, true);
                }
            }
        } else {
            num.intValue();
            if (comment.getUserDigged() == 1 && num.intValue() == 0) {
                comment.setDiggCount(comment.getDiggCount() - 1);
                comment.setUserDigged(num.intValue());
                if (LIZJ() && !C1044620dBJ.LJJII(comment)) {
                    LIZLLL(comment, false);
                }
            } else if (comment.getUserDigged() == 0 && num.intValue() == 1) {
                comment.setDiggCount(comment.getDiggCount() + 1);
                comment.setUserDigged(num.intValue());
                if (LIZJ() && !C1044620dBJ.LJJII(comment)) {
                    LIZLLL(comment, true);
                }
            }
        }
        if (LIZJ() && comment.getLabelType() != 1) {
            if (comment.getUserDigged() == 1) {
                z = true;
            }
            comment.setAuthorDigged(z);
        }
    }

    public static void LIZIZ(C1040310d4M diggParams, List list, boolean z) {
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        Comment comment = diggParams.LIZ;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                boolean zLIZ = true;
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3 || iIntValue == 4) {
                            if (!z) {
                                zLIZ = C1037560czv.LIZ(iIntValue);
                            } else if (C1037560czv.LIZ(iIntValue)) {
                                zLIZ = false;
                            }
                            comment.setUserBuried(zLIZ);
                        }
                    } else {
                        LJ(comment, Integer.valueOf(z ? 1 : 0));
                    }
                } else {
                    LJ(comment, Integer.valueOf(!z ? 1 : 0));
                }
            }
        }
    }
}
