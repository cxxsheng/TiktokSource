package X;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;

/* renamed from: X.0Mc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC576170Mc0 {
    void bindExtraMentionTips(String str, float f);

    boolean doubleTap(MotionEvent motionEvent);

    View getContentAndSireContainer();

    View getContentView();

    Message getCurrentMsg();

    boolean getHighLight();

    LifecycleOwner getLifecycleOwnerInSire();

    SessionInfo getSessionInfo();

    boolean handleContentLongClick(View view);

    boolean isMsgSender();

    boolean isWallpaperFinalSet();

    void onDeliverEvent(MotionEvent motionEvent);

    View provideAllContentWallpaperMaskView();

    View provideTextContentContainer();

    Drawable provideTextDyDrawableBgIfNeed();

    View provideTextWallpaperMaskView();

    C581270MkE styleConfigOverlay();
}
