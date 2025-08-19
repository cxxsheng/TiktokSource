package X;

import Y.ACListenerS19S0200000_6;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YCF, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YCF extends C0Y2V<C0YCE> implements InterfaceC1062040ddP {
    public TextView c;
    public TextView d;
    public ImageView e;
    public C0YCE f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        WeakHashMap<Fragment, Observer<AwemeCommentCount>> weakHashMap = CommentJumpUtils.LIZ;
        ArrayList<InterfaceC1062040ddP> arrayList = CommentJumpUtils.LIZJ;
        if (arrayList.contains(this)) {
            arrayList.remove(this);
        }
    }

    @Override // X.C0Y2V
    public final void U() {
        this.c = (TextView) getQuery().find(R.id._1y6_res_0x7f0ab5b5).viewNullable();
        this.e = (ImageView) getQuery().find(R.id.msf).viewNullable();
        this.d = (TextView) getQuery().find(R.id._1z1_res_0x7f0ab5d8).viewNullable();
    }

    @Override // X.InterfaceC1062040ddP
    public final void LLLL(Comment comment) throws Resources.NotFoundException {
        String cid;
        C0YQ7 c0yq7;
        Comment commentLIZ;
        Intrinsics.checkNotNullParameter(comment, "comment");
        C0YCE c0yce = this.f;
        if (c0yce != null && (c0yq7 = c0yce.a) != null && (commentLIZ = c0yq7.LIZ()) != null) {
            cid = commentLIZ.getCid();
        } else {
            cid = null;
        }
        if (Intrinsics.areEqual(cid, comment.getCid())) {
            V(this.f);
        }
    }

    @Override // X.C0Y2V
    public final void T(QModel qModel) throws Resources.NotFoundException {
        C0YCE c0yce = (C0YCE) qModel;
        WeakHashMap<Fragment, Observer<AwemeCommentCount>> weakHashMap = CommentJumpUtils.LIZ;
        Intrinsics.checkNotNullParameter(this, "commentCountCallback");
        ArrayList<InterfaceC1062040ddP> arrayList = CommentJumpUtils.LIZJ;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.f = c0yce;
        V(c0yce);
        TextView textView = this.d;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS19S0200000_6(c0yce, this, 154));
        }
    }

    public final void V(C0YCE c0yce) throws Resources.NotFoundException {
        ImageView imageView;
        C0YQ7 c0yq7;
        Comment commentLIZ;
        TextView textView = this.c;
        if (textView == null || (imageView = this.e) == null) {
            return;
        }
        if (c0yce != null && (c0yq7 = c0yce.a) != null && (commentLIZ = c0yq7.LIZ()) != null) {
            long replyCommentTotal = commentLIZ.getReplyCommentTotal();
            if (replyCommentTotal > 0) {
                textView.setVisibility(0);
                imageView.setVisibility(0);
                String string = getView().getResources().getString(R.string.__res_0x7f11785a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{CommentDisplayHelper.getDisplayCount(Long.valueOf(replyCommentTotal))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS19S0200000_6(c0yce, this, 153));
                return;
            }
        }
        textView.setVisibility(8);
        imageView.setVisibility(8);
    }
}
