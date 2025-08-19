package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042810d8O extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public final boolean a;
    public final boolean b;
    public final RemoteImageView c;
    public final RemoteImageView d;
    public final RemoteImageView e;
    public final TextView f;

    public final void i2(String text) {
        CommentColorMode commentColorModeYk1;
        FragmentActivity fragmentActivity;
        CommentColorViewModel commentColorViewModelLIZIZ;
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.b) {
            Context context = this.itemView.getContext();
            if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity)) == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
        } else {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT_OR_DARK;
        }
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        int iLIZ = CommentColorUtil.LIZ(context2, R.color.__res_0x7f060040, commentColorModeYk1);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(0);
        this.f.setText(text);
        this.f.setPadding((int) C085A.LIZIZ(12), 0, 0, 0);
        TextView textView = this.f;
        Context context3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView.setTextColor(CommentColorUtil.LIZ(context3, R.color.TextReverse2, commentColorModeYk1));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(itemView);
        c1317904z0LIZ.LIZJ.setCornerRadius(Constants.LJIIJ);
        c1317904z0LIZ.LIZJ.setColor(iLIZ);
        c1317904z0LIZ.LIZJ();
    }

    public final void h2(BaseEmoji emoji) {
        CommentColorMode commentColorModeYk1;
        FragmentActivity fragmentActivity;
        CommentColorViewModel commentColorViewModelLIZIZ;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (this.b) {
            Context context = this.itemView.getContext();
            if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity)) == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
        } else {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT_OR_DARK;
        }
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        int iLIZ = CommentColorUtil.LIZ(context2, R.color.__res_0x7f060040, commentColorModeYk1);
        if (!this.a) {
            this.c.setVisibility(0);
            this.d.setVisibility(0);
            this.e.setVisibility(0);
            this.f.setVisibility(8);
            RemoteImageView remoteImageView = this.c;
            int i = Constants.LJIIL;
            C1044620dBJ.LJJJLZIJ(i, i, remoteImageView);
            C1044620dBJ.LJJJLZIJ(i, i, this.d);
            C1044620dBJ.LJJJLZIJ(i, i, this.e);
            EmojiViewHelper.LIZ(this.c, emoji);
            EmojiViewHelper.LIZ(this.d, emoji);
            EmojiViewHelper.LIZ(this.e, emoji);
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(itemView);
            c1317904z0LIZ.LIZJ.setCornerRadius(i);
            c1317904z0LIZ.LIZJ.setColor(iLIZ);
            c1317904z0LIZ.LIZJ();
            return;
        }
        this.c.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(0);
        RemoteImageView remoteImageView2 = this.c;
        int i2 = Constants.LJIIL;
        C1044620dBJ.LJJJLZIJ(i2, i2, remoteImageView2);
        EmojiViewHelper.LIZ(this.c, emoji);
        TextView textView = this.f;
        String text = emoji.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Resources resources = this.itemView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        textView.setText(C08RG.LIZ(resources, text));
        TextView textView2 = this.f;
        Context context3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView2.setTextColor(CommentColorUtil.LIZ(context3, R.color.TextSecondary, commentColorModeYk1));
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(itemView2);
        c1317904z0LIZ2.LIZJ.setCornerRadius(Constants.LJIIJ);
        c1317904z0LIZ2.LIZJ.setColor(iLIZ);
        c1317904z0LIZ2.LIZJ();
        RemoteImageView remoteImageView3 = this.c;
        int i3 = Constants.LIZJ;
        C1214150hak.LJI(remoteImageView3, i3 * 11);
        C1214150hak.LJII(this.c, i3 * 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1042810d8O(View itemView, boolean z, boolean z2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = z;
        this.b = z2;
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u_w_res_0x7f0a8bc7);
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u_x_res_0x7f0a8bc8);
        this.e = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u_y_res_0x7f0a8bc9);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vaz);
    }
}
