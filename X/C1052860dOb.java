package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052860dOb {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZJ(FragmentActivity fragmentActivity, C1047690dGG c1047690dGG) {
        boolean z;
        boolean z2;
        if (c1047690dGG != null && c1047690dGG.f) {
            z = true;
        } else {
            z = false;
        }
        C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(fragmentActivity);
        if ((c1045850dDILIZIZ != null && c1045850dDILIZIZ.f) || C1045080dC3.LIZ(fragmentActivity)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C1065530dj2.LIZ()) {
            return !z2;
        }
        if ((C1059240dYt.LIZ() || (!z && !C1059240dYt.LIZ() && !PadCommonServiceImpl.LIZJ().LIZIZ())) && !z2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final List<Comment> LIZ(Comment comment, List<? extends Comment> list) {
        boolean z;
        int i = AnonymousClass0186.LIZ;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = null;
        if (z) {
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    Comment comment2 = (Comment) obj;
                    if (C1044620dBJ.LJJJJJL(comment2) && (C1044620dBJ.LJJJJI(comment2) || C1044620dBJ.LJJIII(comment2) || C1044620dBJ.LJJIIJZLJL(comment2) || C1044620dBJ.LJJJJIZL(comment2))) {
                        arrayList.add(obj);
                    }
                }
            }
        } else if (i == 2) {
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Comment comment3 = (Comment) obj2;
                    if (C1044620dBJ.LJJJJJL(comment3)) {
                        if (!C1044620dBJ.LJJJJI(comment) && !C1044620dBJ.LJJIII(comment)) {
                            if (C1044620dBJ.LJJIIJZLJL(comment) || C1044620dBJ.LJJJJIZL(comment)) {
                                if (C1044620dBJ.LJJIIJZLJL(comment3) || C1044620dBJ.LJJJJIZL(comment3)) {
                                    arrayList.add(obj2);
                                }
                            }
                        } else if (C1044620dBJ.LJJJJ(comment3) || C1044620dBJ.LJJIII(comment3)) {
                            arrayList.add(obj2);
                        }
                    }
                }
            }
        } else if (list != null) {
            arrayList = new ArrayList();
            for (Object obj3 : list) {
                Comment comment4 = (Comment) obj3;
                if (C1044620dBJ.LJJJJJL(comment4) && (C1044620dBJ.LJJJJI(comment4) || C1044620dBJ.LJJIII(comment4))) {
                    arrayList.add(obj3);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x015d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0172  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.util.List<? extends com.ss.android.ugc.aweme.comment.model.Comment> r16) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1052860dOb.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List):java.util.List");
    }
}
