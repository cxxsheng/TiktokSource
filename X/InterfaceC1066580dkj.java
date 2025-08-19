package X;

import android.view.View;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Map;

/* renamed from: X.0dkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1066580dkj {
    void LIZ(Comment comment, CommentRoot commentRoot, IMContact iMContact, String str, String str2, Map map);

    CommentSharePackage LIZIZ(CommentLongPressImModel commentLongPressImModel, View view, Map map);

    void LIZJ(CommentLongPressImModel commentLongPressImModel, View view, C1069070dok c1069070dok);

    void onUnBind();
}
