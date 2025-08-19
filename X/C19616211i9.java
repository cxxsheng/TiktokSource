package X;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.11i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19616211i9 {
    public Context LIZ;
    public FragmentManager LIZJ;
    public GamePromoteCommentViewModel LIZLLL;
    public int LJ;
    public String LIZIZ = "";
    public String LJFF = "";

    public final C19616111i8 LIZ() {
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        if (this.LIZIZ == null && this.LIZLLL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gameId build: ");
            sb.append(this.LIZIZ);
            sb.append(' ');
            sb.append(this.LIZLLL);
            GameCPLogger.LIZJ("RouteCommentEditorPageData", StringBuilderCache.release(sb));
        }
        if (this.LIZ == null && this.LIZJ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ctx build: ");
            sb2.append(this.LIZ);
            sb2.append(' ');
            sb2.append(this.LIZJ);
            GameCPLogger.LIZJ("RouteCommentEditorPageData", StringBuilderCache.release(sb2));
        }
        Context context = this.LIZ;
        String str = this.LIZIZ;
        if (str == null && ((gamePromoteCommentViewModel = this.LIZLLL) == null || (str = gamePromoteCommentViewModel.h) == null)) {
            str = "";
        }
        return new C19616111i8(context, str, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
    }
}
