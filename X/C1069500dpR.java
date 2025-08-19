package X;

import Y.ACListenerS16S0400000_24;
import Y.ACListenerS6S0500000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069500dpR implements InterfaceC1066580dkj {
    @Override // X.InterfaceC1066580dkj
    public final void onUnBind() {
    }

    static {
        UnitUtils.dp2px(96.0d);
        UnitUtils.dp2px(56.0d);
        UnitUtils.dp2px(20.0d);
    }

    public static void LIZLLL(TextView textView, boolean z) {
        if (z) {
            textView.setText(C0FEA.LIZ(R.string.__res_0x7f113d44));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            textView.setBackgroundResource(R.drawable.im_comment_share_btn_select_bg);
        } else {
            textView.setText(C0FEA.LIZ(R.string.__res_0x7f113d45));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            textView.setBackgroundResource(R.drawable.im_comment_share_btn_bg);
        }
    }

    @Override // X.InterfaceC1066580dkj
    public final CommentSharePackage LIZIZ(CommentLongPressImModel commentLongPressImModel, View view, Map map) {
        return C1069510dpS.LIZLLL(commentLongPressImModel, view, map);
    }

    @Override // X.InterfaceC1066580dkj
    public final void LIZJ(CommentLongPressImModel qModelComment, View view, C1069070dok model) throws Throwable {
        DialogFragment dialogFragment;
        Intrinsics.checkNotNullParameter(qModelComment, "qModelComment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        if (qModelComment.f10671m instanceof FakeMoreIMContact) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1a5f, (ViewGroup) view, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.md__res_0x7f0a53d8);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
            if (textView != null) {
                textView.setText(R.string.__res_0x7f1144ad);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0400000_24(model, this, qModelComment, view, 14));
                return;
            }
            return;
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(view.getContext());
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d1b88, (ViewGroup) view, true);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si5);
        CircleImageView circleImageView = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar_iv);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ntz);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1q);
        if (imageView != null) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.LONG_PRESS_PULL;
            AbstractC1069060doj abstractC1069060doj = model.l;
            if (abstractC1069060doj != null) {
                dialogFragment = abstractC1069060doj.LIZLLL;
            } else {
                dialogFragment = null;
            }
            ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ = imUserActiveServiceImplLIZ.LIZIZ(imageView, userActiveFetchScene, dialogFragment);
            if (activeStatusViewHolderHolderLIZIZ != null) {
                activeStatusViewHolderHolderLIZIZ.LIZ(qModelComment.f10671m, null);
            }
        }
        C1069510dpS.LIZ(circleImageView, qModelComment);
        C1069510dpS.LIZIZ(textView2, qModelComment);
        Intrinsics.checkNotNull(textView3);
        LIZLLL(textView3, false);
        C1744080vNT.LIZJ(view, C1748520vUd.LIZLLL(qModelComment.f10671m));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS6S0500000_24(textView3, this, qModelComment, view, model, 3));
    }

    @Override // X.InterfaceC1066580dkj
    public final void LIZ(Comment comment, CommentRoot commentRoot, IMContact iMContact, String str, String str2, Map map) {
        C1069510dpS.LJ(commentRoot, iMContact, comment, str, map, str2);
    }
}
