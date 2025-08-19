package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382280lxv {
    public static final void LIZJ(AbstractC2274651Dts abstractC2274651Dts, AbstractC693060R0j scene) {
        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZLLL(abstractC2274651Dts, scene, 0);
    }

    public static final void LIZIZ(AbstractC2274651Dts abstractC2274651Dts, String tag) {
        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Scene sceneFindSceneByTag = abstractC2274651Dts.findSceneByTag(tag);
        if (sceneFindSceneByTag != null) {
            abstractC2274651Dts.hide(sceneFindSceneByTag);
        }
    }

    public static final void LJ(AbstractC2274651Dts abstractC2274651Dts, String tag) {
        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Scene sceneFindSceneByTag = abstractC2274651Dts.findSceneByTag(tag);
        if (sceneFindSceneByTag != null) {
            abstractC2274651Dts.show(sceneFindSceneByTag);
        }
    }

    public static final void LIZLLL(AbstractC2274651Dts abstractC2274651Dts, AbstractC693060R0j scene, int i) {
        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Scene sceneFindSceneByTag = abstractC2274651Dts.findSceneByTag("DraftTransContentScene");
        if (Intrinsics.areEqual(sceneFindSceneByTag, scene)) {
            return;
        }
        if (abstractC2274651Dts.isAdded(scene)) {
            abstractC2274651Dts.remove(scene);
        }
        if (sceneFindSceneByTag == null) {
            abstractC2274651Dts.add(R.id.iye, scene, "DraftTransContentScene", i);
        } else if (abstractC2274651Dts.isShow(sceneFindSceneByTag)) {
            abstractC2274651Dts.remove(sceneFindSceneByTag);
            abstractC2274651Dts.add(R.id.iye, scene, "DraftTransContentScene", i);
        } else {
            abstractC2274651Dts.remove(sceneFindSceneByTag);
            LIZ(abstractC2274651Dts, R.id.iye, scene, "DraftTransContentScene");
        }
    }

    public static final void LIZ(AbstractC2274651Dts abstractC2274651Dts, int i, Scene scene, String tag) {
        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tag, "tag");
        abstractC2274651Dts.beginTransaction();
        abstractC2274651Dts.add(i, scene, tag);
        abstractC2274651Dts.hide(scene);
        abstractC2274651Dts.commitTransaction();
    }
}
