package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.social.camera.service.DefaultSocialCameraFlavorService;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFlavorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LD2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LD2 {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Object obj, Class childClass, Function0 childInstance) {
        ISocialCameraFlavorService iSocialCameraFlavorServiceLIZLLL;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(childClass, "childClass");
        Intrinsics.checkNotNullParameter(childInstance, "childInstance");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialCameraFlavorService.class, false);
        if (serviceFromMap != null) {
            iSocialCameraFlavorServiceLIZLLL = (ISocialCameraFlavorService) serviceFromMap;
        } else {
            iSocialCameraFlavorServiceLIZLLL = DefaultSocialCameraFlavorService.LIZLLL();
        }
        iSocialCameraFlavorServiceLIZLLL.LIZIZ();
        return obj;
    }
}
