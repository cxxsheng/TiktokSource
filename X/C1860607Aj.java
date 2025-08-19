package X;

import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1860607Aj {
    public static final /* synthetic */ int LIZ = 0;

    public static C1803906vC LIZ(ItemIdentity identity) {
        LoginGuideScene loginGuideScene;
        Intrinsics.checkNotNullParameter(identity, "identity");
        switch (C07ML.LIZ[identity.ordinal()]) {
            case 1:
                loginGuideScene = C1783906ry.LIZJ;
                break;
            case 2:
                loginGuideScene = new LoginGuideScene() { // from class: X.07Al
                };
                break;
            case 3:
                loginGuideScene = C1861507As.LIZJ;
                break;
            case 4:
                loginGuideScene = C1861307Aq.LIZJ;
                break;
            case 5:
                loginGuideScene = C1860707Ak.LIZJ;
                break;
            case 6:
                loginGuideScene = C1787406sX.LIZJ;
                break;
            case 7:
                loginGuideScene = C1787406sX.LIZJ;
                break;
            case 8:
                loginGuideScene = C1787406sX.LIZJ;
                break;
            case 9:
                loginGuideScene = new LoginGuideScene() { // from class: X.07Am
                };
                break;
            case 10:
                loginGuideScene = C1766106p6.LIZJ;
                break;
            case 11:
                loginGuideScene = C1766206p7.LIZJ;
                break;
            case 12:
                loginGuideScene = C1861007An.LIZJ;
                break;
            default:
                loginGuideScene = C1802706v0.LIZJ;
                break;
        }
        return new C1803906vC(loginGuideScene);
    }
}
