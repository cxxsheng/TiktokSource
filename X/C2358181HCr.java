package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HCr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2358181HCr extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/fragment/BaseQRCodeScanFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseQRCodeScanFragment";
    }

    public void switchToFragment(String srcFragmentTag, String targetFragmentTag) {
        Intrinsics.checkNotNullParameter(srcFragmentTag, "srcFragmentTag");
        Intrinsics.checkNotNullParameter(targetFragmentTag, "targetFragmentTag");
    }

    public final boolean getBoolean(String name, boolean z) {
        Bundle arguments;
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        if (getArguments() != null && (arguments = getArguments()) != null && (obj = arguments.get(name)) != null) {
            if (obj instanceof String) {
                try {
                    z = Boolean.parseBoolean((String) obj);
                    return z;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.fra.bas28", "gboo", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return z;
                }
            }
            try {
                z = ((Boolean) obj).booleanValue();
                return z;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.qr.fra.bas28", "gboo", "java/lang/ClassCastException", ProfileManager.VERSION);
            }
        }
        return z;
    }

    public final int getInt(String name, int i) {
        Bundle arguments;
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        if (getArguments() != null && (arguments = getArguments()) != null && (obj = arguments.get(name)) != null) {
            if (obj instanceof String) {
                try {
                    i = Integer.parseInt((String) obj);
                    return i;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.fra.bas28", "gint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return i;
                }
            }
            try {
                i = ((Integer) obj).intValue();
                return i;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.qr.fra.bas28", "gint3", "java/lang/ClassCastException", ProfileManager.VERSION);
            }
        }
        return i;
    }
}
