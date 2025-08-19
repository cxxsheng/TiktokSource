package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtAvaterWithVerify;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0del, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062880del extends RecyclerView.ViewHolder {
    public final TextView a;
    public final CommentAtAvaterWithVerify b;
    public final CommentAtAvaterWithVerify c;
    public final View d;
    public InterfaceC1062970deu e;
    public List<C1062920dep> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1062880del(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (CommentAtAvaterWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (CommentAtAvaterWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bfz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS41S0100000_3(this, 411));
    }

    public static void h2(CommentAtAvaterWithVerify commentAtAvaterWithVerify, C1062920dep c1062920dep) {
        String strLJ;
        Integer numLJIIZILJ;
        UrlModel urlModelLIZIZ;
        String strLJIJ;
        commentAtAvaterWithVerify.setPlaceHolder(R.color.BGInputReverse);
        C1918430zug c1918430zugLIZ = c1062920dep.LIZ();
        String strLJFF = null;
        if (c1918430zugLIZ != null) {
            strLJ = c1918430zugLIZ.LJ();
        } else {
            strLJ = null;
        }
        C1918430zug c1918430zugLIZ2 = c1062920dep.LIZ();
        if (c1918430zugLIZ2 != null) {
            numLJIIZILJ = c1918430zugLIZ2.LJIIZILJ();
        } else {
            numLJIIZILJ = null;
        }
        C1918430zug c1918430zugLIZ3 = c1062920dep.LIZ();
        if (c1918430zugLIZ3 != null) {
            urlModelLIZIZ = c1918430zugLIZ3.LIZIZ();
        } else {
            urlModelLIZIZ = null;
        }
        C1918430zug c1918430zugLIZ4 = c1062920dep.LIZ();
        if (c1918430zugLIZ4 != null) {
            strLJIJ = c1918430zugLIZ4.LJIJ();
        } else {
            strLJIJ = null;
        }
        C1918430zug c1918430zugLIZ5 = c1062920dep.LIZ();
        if (c1918430zugLIZ5 != null) {
            strLJFF = c1918430zugLIZ5.LJFF();
        }
        commentAtAvaterWithVerify.setUserData(new UserVerify(urlModelLIZIZ, strLJ, strLJFF, numLJIIZILJ, strLJIJ, null));
        commentAtAvaterWithVerify.LIZJ();
    }
}
