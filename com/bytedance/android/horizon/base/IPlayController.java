package com.bytedance.android.horizon.base;

import X.InterfaceC20181013r3;
import kotlin.Deprecated;

/* loaded from: classes28.dex */
public interface IPlayController {
    void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3);

    boolean enableAutoPlay();

    void initialLoop();

    void onDragByUser();

    void pauseLoop();

    void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3);

    void reset(int i, long j);

    @Deprecated(message = "废弃")
    void restartLoop();

    void resumeLoop();

    void seek(float f, boolean z);

    void setEnableAutoPlay(boolean z);

    void setSingleLoop(boolean z);

    void startLoop(boolean z);

    void startSingleLoop();

    void stopLoop();

    void updateSpeed(float f);

    public static final class DefaultImpls {
        public static /* synthetic */ void startLoop$default(IPlayController iPlayController, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                iPlayController.startLoop(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLoop");
        }

        public static /* synthetic */ void reset$default(IPlayController iPlayController, int i, long j, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    j = 0;
                }
                iPlayController.reset(i, j);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reset");
        }
    }
}
