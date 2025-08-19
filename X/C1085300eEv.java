package X;

import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085300eEv {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List typeList, InterfaceC1082590eAY currentScene) {
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        if (!typeList.contains(currentScene) && !typeList.contains(SceneType.all)) {
            return false;
        }
        return true;
    }
}
