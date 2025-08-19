package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055220dSP {
    public boolean LIZ;
    public int LIZIZ;
    public CharSequence LIZJ;
    public User LIZLLL;
    public boolean LJ;
    public boolean LJI;
    public boolean LJII;
    public CommentMobParameters LJIIIIZZ;
    public InputFunctionConfig LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIILJJIL;
    public Long LJIILL;
    public boolean LJIILLIIL;
    public int LJFF = -1;
    public String LJIIL = "";
    public CommentColorMode LJIILIIL = CommentColorMode.MODE_LIGHT;

    public final C1055300dSX LIZ() {
        CharSequence string;
        C1055300dSX c1055300dSX = new C1055300dSX();
        if (this.LIZLLL != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            User user = this.LIZLLL;
            Intrinsics.checkNotNull(user);
            string = applicationContext.getString(R.string.__res_0x7f110a4b, UserNameUtils.LIZIZ(user, ""));
        } else {
            string = this.LIZJ;
        }
        c1055300dSX.LIZJ = string;
        c1055300dSX.LIZIZ = this.LIZ;
        c1055300dSX.LIZLLL = this.LIZIZ;
        c1055300dSX.LJI = this.LJFF;
        String str = this.LJIIL;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1055300dSX.LIZ = str;
        c1055300dSX.LJ = this.LJ;
        c1055300dSX.LJFF = this.LJII;
        c1055300dSX.LJII = this.LJI;
        c1055300dSX.LJIIIIZZ = this.LJIIIIZZ;
        c1055300dSX.LJIIIZ = this.LJIIIZ;
        c1055300dSX.LJIIJ = false;
        c1055300dSX.LJIIJJI = this.LJIIJ;
        c1055300dSX.LJIIL = this.LJIIJJI;
        c1055300dSX.LJIILL = false;
        CommentColorMode commentColorMode = this.LJIILIIL;
        Intrinsics.checkNotNullParameter(commentColorMode, "<set-?>");
        c1055300dSX.LJIILLIIL = commentColorMode;
        c1055300dSX.LJIIZILJ = this.LJIILJJIL;
        c1055300dSX.LJIJ = this.LJIILL;
        c1055300dSX.LJIJI = this.LJIILLIIL;
        return c1055300dSX;
    }

    public final void LIZIZ(CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.LJIILIIL = colorMode;
    }
}
