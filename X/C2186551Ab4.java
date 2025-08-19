package X;

import android.os.Bundle;
import com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ab4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186551Ab4 {
    public static ProfileNaviEditorFragment LIZ(String enterMode, String str) {
        Intrinsics.checkNotNullParameter(enterMode, "enterMode");
        ProfileNaviEditorFragment profileNaviEditorFragment = new ProfileNaviEditorFragment();
        Bundle bundle = new Bundle();
        bundle.putString("enter_mode", enterMode);
        bundle.putString("enter_second_tab", str);
        profileNaviEditorFragment.setArguments(bundle);
        C2186701AbJ.LIZ.LIZ();
        C2186701AbJ.LIZIZ = System.currentTimeMillis();
        return profileNaviEditorFragment;
    }
}
