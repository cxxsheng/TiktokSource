package X;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0aAB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC928600aAB {
    String getCurrentAwemeId();

    View getPauseButton();

    View getPlayButton();

    void handleDoubleClick(MotionEvent motionEvent);

    void handlePause(boolean z);

    void handlePlay(Aweme aweme, boolean z, boolean z2);
}
