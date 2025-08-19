package com.bytedance.android.livesdk.interactivity.api.input;

import androidx.fragment.app.DialogFragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;

/* loaded from: classes27.dex */
public abstract class AbsLiveInputSecondaryFragment extends DialogFragment implements SceneInterface {
    public final boolean needControlHeight;

    public abstract int getPageHeight();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/api/input/AbsLiveInputSecondaryFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsLiveInputSecondaryFragment";
    }

    public abstract String getTAG();

    public boolean getNeedControlHeight() {
        return this.needControlHeight;
    }
}
