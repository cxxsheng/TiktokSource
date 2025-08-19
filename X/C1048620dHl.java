package X;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048620dHl implements InterfaceC1038700d1l, TextWatcher {
    public C1038720d1n a;
    public ViewGroup b;
    public CommentMentionEditText c;
    public TextView d;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // X.InterfaceC1038700d1l
    public final void unbind() {
    }

    @Override // X.InterfaceC1038700d1l
    public final View getView() {
        C1038720d1n c1038720d1n = this.a;
        if (c1038720d1n != null) {
            return c1038720d1n.LIZJ;
        }
        return null;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(editable);
        }
    }

    @Override // X.InterfaceC1038700d1l
    public final void LIZ(C1038720d1n param) throws Throwable {
        CommentMentionEditText commentMentionEditText;
        TextView textView;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        Intrinsics.checkNotNull(param);
        final ViewGroup viewGroup = param.LIZJ;
        if (this.b == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d04ae, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        viewGroup.addView(this.b);
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            commentMentionEditText = (CommentMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.d_t);
        } else {
            commentMentionEditText = null;
        }
        this.c = commentMentionEditText;
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.edt);
        } else {
            textView = null;
        }
        this.d = textView;
        C1038720d1n c1038720d1n = this.a;
        if (c1038720d1n != null) {
            aweme = c1038720d1n.LIZ;
        } else {
            aweme = null;
        }
        if (C1695730u7U.LIZJ(aweme)) {
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTextColor(ResourcesCompat.getColor(textView2.getContext().getResources(), R.color.__res_0x7f060198, null));
                textView2.setHintTextColor(ResourcesCompat.getColor(textView2.getContext().getResources(), R.color.__res_0x7f060198, null));
            }
            CommentMentionEditText commentMentionEditText2 = this.c;
            if (commentMentionEditText2 != null) {
                commentMentionEditText2.setFocusableInTouchMode(true);
            }
            CommentMentionEditText commentMentionEditText3 = this.c;
            if (commentMentionEditText3 != null) {
                commentMentionEditText3.setFocusable(true);
            }
            CommentMentionEditText commentMentionEditText4 = this.c;
            if (commentMentionEditText4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentMentionEditText4, null);
            }
            CommentMentionEditText commentMentionEditText5 = this.c;
            if (commentMentionEditText5 != null) {
                commentMentionEditText5.addTextChangedListener(this);
            }
            CommentInputManager commentInputManagerLJIILL = param.LIZLLL.LJIILL(new ICmtInputManagerParam() { // from class: X.0dHi
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam) {
                    String enterFrom;
                    VideoCommentPageParam videoCommentPageParam;
                    if (commentInputParam != null) {
                        C1054510dRG c1054510dRG = commentInputParam.LJFF;
                        if (c1054510dRG != null) {
                            C1038720d1n c1038720d1n2 = this.LIZ.a;
                            if (c1038720d1n2 != null && (videoCommentPageParam = c1038720d1n2.LIZIZ) != null) {
                                enterFrom = videoCommentPageParam.getEnterFrom();
                            } else {
                                enterFrom = null;
                            }
                            c1054510dRG.LIZ = enterFrom;
                        }
                        C1054510dRG c1054510dRG2 = commentInputParam.LJFF;
                        if (c1054510dRG2 != null) {
                            c1054510dRG2.LIZIZ = "";
                        }
                    }
                }
            });
            commentInputManagerLJIILL.LJIIJ(this.c, "commentInputManager_edit");
            commentInputManagerLJIILL.LJIIJJI("commentInputManager_edit");
            return;
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setTextColor(ResourcesCompat.getColor(textView3.getContext().getResources(), R.color.__res_0x7f060187, null));
            textView3.setHintTextColor(ResourcesCompat.getColor(textView3.getContext().getResources(), R.color.__res_0x7f060187, null));
        }
        CommentMentionEditText commentMentionEditText6 = this.c;
        if (commentMentionEditText6 != null) {
            commentMentionEditText6.setFocusableInTouchMode(false);
        }
        CommentMentionEditText commentMentionEditText7 = this.c;
        if (commentMentionEditText7 != null) {
            commentMentionEditText7.setFocusable(false);
        }
        CommentMentionEditText commentMentionEditText8 = this.c;
        if (commentMentionEditText8 != null) {
            commentMentionEditText8.setClickable(true);
        }
        CommentMentionEditText commentMentionEditText9 = this.c;
        if (commentMentionEditText9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentMentionEditText9, new DebounceOnClickListener() { // from class: X.0BNU
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    DuxToast.showText(viewGroup.getContext(), "本视频暂不支持评论");
                }
            });
        }
    }
}
