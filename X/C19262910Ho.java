package X;

import android.os.Bundle;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;

/* renamed from: X.10Ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19262910Ho extends Fragment implements SceneInterface {
    public static AnchorBusinessType d = AnchorBusinessType.NO_TYPE;
    public C106W c;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/anchor/AnchorBaseFragment";
    }

    public String getSceneSimpleName() {
        return "AnchorBaseFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        C106W c106w;
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            KeyEventDispatcher.Component activity = getActivity();
            if (activity instanceof C106W) {
                c106w = (C106W) activity;
            } else {
                c106w = null;
            }
            this.c = c106w;
        }
    }
}
