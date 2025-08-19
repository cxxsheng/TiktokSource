package com.bytedance.android.live.room.apm;

import X.AbstractC904960ZVj;
import android.view.View;
import androidx.lifecycle.MutableLiveData;

/* loaded from: classes23.dex */
public interface IBlackScreenMonitor {
    void bindPlayer(Object obj);

    void checkViewTree();

    Object getEventHub();

    void markViewTreeAdded();

    void observeViewTree();

    void reset();

    void startObserve();

    void tryCheckOnLeave(Object obj, Object obj2, View view, View view2);

    void tryCheckPlayerSurface(Object obj, View view, View view2);

    void tryFixBlackScreen(AbstractC904960ZVj abstractC904960ZVj, Object obj);

    void updateVisibility(boolean z);

    public static final class BlackEventHub {
        public final MutableLiveData<Boolean> viewTreeData = new MutableLiveData<>();
        public final MutableLiveData<String> detected = new MutableLiveData<>();

        public final MutableLiveData<String> getDetected() {
            return this.detected;
        }

        public final MutableLiveData<Boolean> getViewTreeData() {
            return this.viewTreeData;
        }
    }
}
