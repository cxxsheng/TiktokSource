package X;

import android.content.res.Resources;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055150dSI extends AbstractC1055280dSV<AbstractC1048610dHk> implements InterfaceC1055630dT4 {
    public Pair<String, Boolean> f;
    public Pair<String, Boolean> g;
    public final HintConfig h;

    @Override // X.AbstractC1055280dSV
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1055630dT4
    public final CharSequence CS() throws Resources.NotFoundException {
        String string;
        Comment commentLJIIJ = this.c.LJIIJ();
        if (commentLJIIJ != null && commentLJIIJ.getUser() != null) {
            Resources resourcesLJIIL = this.c.LJIIL();
            User user = commentLJIIJ.getUser();
            Intrinsics.checkNotNull(user);
            string = resourcesLJIIL.getString(R.string.__res_0x7f110a4b, UserNameUtils.LIZIZ(user, ""));
            Intrinsics.checkNotNull(string);
        } else {
            string = Kc0(false).toString();
        }
        if (TextUtils.isEmpty(string)) {
            return fy0(true);
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1055150dSI.LJIIIZ():void");
    }

    @Override // X.AbstractC1055280dSV
    public final void LJI(boolean z) throws Resources.NotFoundException {
        String strLJ = this.c.LJ();
        Boolean bool = Boolean.FALSE;
        this.f = new Pair<>(strLJ, bool);
        this.g = new Pair<>(this.c.LJ(), bool);
        LJIIIZ();
    }

    @Override // X.InterfaceC1055630dT4
    public final CharSequence fy0(boolean z) throws Resources.NotFoundException {
        if (!this.f.getSecond().booleanValue() || !z) {
            LJIIIZ();
        }
        return this.f.getFirst();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159  */
    @Override // X.InterfaceC1055630dT4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence Kc0(boolean r6) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1055150dSI.Kc0(boolean):java.lang.CharSequence");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055150dSI(C1055130dSG managerContext, String tag) {
        HintConfig hintConfig;
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strLJ = managerContext.LJ();
        Boolean bool = Boolean.FALSE;
        this.f = new Pair<>(strLJ, bool);
        this.g = new Pair<>(managerContext.LJ(), bool);
        CommentInputParam commentInputParam = managerContext.h;
        if (commentInputParam != null) {
            hintConfig = commentInputParam.LJI;
        } else {
            hintConfig = null;
        }
        this.h = hintConfig;
        LJIIIIZZ(InterfaceC1055630dT4.class, this);
        managerContext.A = this;
    }
}
