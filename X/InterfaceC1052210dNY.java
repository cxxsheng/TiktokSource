package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;

/* renamed from: X.0dNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1052210dNY {
    void bindContext(FragmentActivity fragmentActivity);

    CommentColorMode getColorMode();

    void hide(CommentMobParameters commentMobParameters);

    void hideKeyBoard();

    void resetParam();

    void setCommentHostAwemePlayerDelegate(InterfaceC1052840dOZ interfaceC1052840dOZ);

    void setCommentInputManager(InterfaceC1049520dJD interfaceC1049520dJD);

    void setEnterFrom(String str);

    void setGroup(CommentRoot<?> commentRoot);

    void setInputContent(InputContent inputContent);

    void setOnDialogFragmentDismissListener(InterfaceC1058700dY1 interfaceC1058700dY1);

    void setOnEmojiActionListener(InterfaceC1061150dby interfaceC1061150dby);

    void setOnKeyboardActionListener(InterfaceC1055700dTB interfaceC1055700dTB);

    void setPublishScene(CommentPublishScene commentPublishScene);

    void show(FragmentManager fragmentManager, String str);

    void updatePreviewImage(CameraCommentInputStruct cameraCommentInputStruct);

    void updateViewWhenPreload();
}
