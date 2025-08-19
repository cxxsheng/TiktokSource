package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035480cwZ {
    public static final boolean LIZ(C1035520cwd c1035520cwd) {
        String str;
        C1035830cx8 c1035830cx8;
        List<? extends Comment> list;
        Intrinsics.checkNotNullParameter(c1035520cwd, "<this>");
        C1035830cx8 c1035830cx82 = c1035520cwd.c;
        if (c1035830cx82 != null) {
            str = c1035830cx82.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "preview_image_comment") || (c1035830cx8 = c1035520cwd.c) == null || (list = c1035830cx8.LIZLLL) == null || list.size() <= 1 || !C0QME.LIZ()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(C1036850cym c1036850cym) {
        String str;
        C1035830cx8 c1035830cx8;
        List<? extends Comment> list;
        Intrinsics.checkNotNullParameter(c1036850cym, "<this>");
        C1035830cx8 c1035830cx82 = c1036850cym.c;
        if (c1035830cx82 != null) {
            str = c1035830cx82.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "preview_image_comment") || (c1035830cx8 = c1036850cym.c) == null || (list = c1035830cx8.LIZLLL) == null || list.size() <= 1 || !C0QME.LIZ()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(C1036850cym c1036850cym) {
        String str;
        Intrinsics.checkNotNullParameter(c1036850cym, "<this>");
        C1035830cx8 c1035830cx8 = c1036850cym.c;
        String str2 = null;
        if (c1035830cx8 != null) {
            str = c1035830cx8.LJII;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "IMAGE")) {
            C1035830cx8 c1035830cx82 = c1036850cym.c;
            if (c1035830cx82 != null) {
                str2 = c1035830cx82.LJII;
            }
            if (!Intrinsics.areEqual(str2, "LIVE_PHOTO")) {
                return false;
            }
            return true;
        }
        return true;
    }
}
