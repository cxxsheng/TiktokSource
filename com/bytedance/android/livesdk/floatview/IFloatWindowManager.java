package com.bytedance.android.livesdk.floatview;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;

/* loaded from: classes16.dex */
public interface IFloatWindowManager extends IService {
    void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    Room getCurRoom();

    void hideFloatWindow(boolean z);

    void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    void reset();

    void setRoom(Room room);

    void showFloatWindow();

    public static final class DefaultImpls {
        public static /* synthetic */ void hideFloatWindow$default(IFloatWindowManager iFloatWindowManager, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = true;
                }
                iFloatWindowManager.hideFloatWindow(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideFloatWindow");
        }
    }
}
