package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.api.abtest.NewSharePanelRefactorExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082360eAB {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:66:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r12, androidx.fragment.app.Fragment r13, com.ss.android.ugc.aweme.sharer.ui.SharePackage r14, com.ss.android.ugc.aweme.im.service.model.IMContact r15, int r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1082360eAB.LIZ(android.content.Context, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.im.service.model.IMContact, int, boolean):void");
    }

    public static void LIZJ(String scene, SharePackage sharePackage, String panelName, String btnName, int i, String btnPosition, boolean z, IMContact iMContact) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(btnPosition, "btnPosition");
        if (NewSharePanelRefactorExp.LIZIZ(scene)) {
            new C1848580y61(sharePackage, panelName, btnName, i, btnPosition, z, iMContact, 4).report();
        }
    }

    public static void LIZIZ(String scene, SharePackage sharePackage, String panelName, String btnName, int i, boolean z, boolean z2, String clickType, IMContact iMContact) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (NewSharePanelRefactorExp.LIZIZ(scene)) {
            new C1848570y60(sharePackage, panelName, btnName, i, "row1", z, z2, clickType, iMContact, 4).report();
        }
    }
}
