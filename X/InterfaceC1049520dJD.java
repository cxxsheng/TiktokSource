package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import java.util.List;

/* renamed from: X.0dJD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1049520dJD extends ICommentInputManager {
    Boolean Ad();

    void Bd(C1055300dSX c1055300dSX, InputContent inputContent);

    boolean C4();

    C1054510dRG Cd();

    void Dd(Boolean bool);

    void Ea(int i);

    void Ed(Boolean bool);

    void Fd(VideoCommentPageParam videoCommentPageParam);

    void Gb(boolean z);

    void Gd(CharSequence charSequence);

    void Hd();

    void Id(VideoCommentPageParam videoCommentPageParam);

    Fragment Jd();

    void Kd(InputContent inputContent);

    void Ld(String str);

    void Md(int i, List list, boolean z);

    InputContent Na();

    void O7(boolean z);

    void Oa(boolean z);

    boolean Y9();

    Context getContext();

    String getEnterFrom();

    CommentRoot<?> getGroup();

    InputFunctionConfig getInputConfig();

    Comment getReplyComment();

    boolean m3();

    C1049600dJL md();

    void nd(int i, int i2, String str, boolean z);

    void od(CommentConfigStruct commentConfigStruct);

    void p5(boolean z);

    void pc(FadeImageView fadeImageView);

    void pd(int i);

    void qd(InputContent inputContent);

    void rd();

    boolean sd();

    void td();

    void u4(InputContent inputContent);

    void ud(CharSequence charSequence, boolean z, CommentMobParameters commentMobParameters);

    void vd(String str);

    void wd();

    Boolean xd();

    C1055130dSG yd();

    void zd(InterfaceC1054240dQp interfaceC1054240dQp);
}
