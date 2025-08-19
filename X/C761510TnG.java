package X;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SaveSateScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761510TnG {
    public final SaveSateScene LIZ;
    public final /* synthetic */ C761500TnF LIZIZ;

    public final Bundle LIZ() {
        return this.LIZIZ.LIZ.consumeRestoredStateForKey(this.LIZ.getUniqueKey());
    }

    public final void LIZJ() {
        SavedStateRegistry savedStateRegistry = this.LIZIZ.LIZ;
        String key = this.LIZ.getUniqueKey();
        savedStateRegistry.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        savedStateRegistry.LIZ.LIZLLL(key);
    }

    public final void LIZIZ(Function0<Bundle> provide) {
        Intrinsics.checkNotNullParameter(provide, "provide");
        try {
            this.LIZIZ.LIZ.LIZIZ(this.LIZ.getUniqueKey(), new C1029500cmv(provide));
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.ut.sav23", "regsasta1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            SavedStateRegistry savedStateRegistry = this.LIZIZ.LIZ;
            String key = this.LIZ.getUniqueKey();
            savedStateRegistry.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            savedStateRegistry.LIZ.LIZLLL(key);
            this.LIZIZ.LIZ.LIZIZ(this.LIZ.getUniqueKey(), new C1029500cmv(provide));
        }
    }

    public C761510TnG(C761500TnF c761500TnF, SaveSateScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZIZ = c761500TnF;
        this.LIZ = scene;
    }
}
