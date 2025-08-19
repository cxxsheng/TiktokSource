package X;

import androidx.savedstate.SavedStateRegistry;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SaveSateScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761500TnF {
    public final SavedStateRegistry LIZ;

    public C761500TnF(SavedStateRegistry savedStateRegistry) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        this.LIZ = savedStateRegistry;
    }

    public final C761510TnG LIZ(SaveSateScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new C761510TnG(this, scene);
    }
}
