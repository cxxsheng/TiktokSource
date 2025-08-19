package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PitayaPushGuideServiceImpl;
import com.ss.android.ugc.aweme.im.service.IPitayaPushGuideService;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20523615Cl implements IPitayaPushGuideService {
    public static final C20523615Cl LIZIZ = new C20523615Cl();
    public final /* synthetic */ IPitayaPushGuideService LIZ;

    @Override // com.ss.android.ugc.aweme.im.service.IPitayaPushGuideService
    public final void LIZ(String scene, String str, Function1<? super PushGuideMessage, PushGuideMessage> function1) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LIZ(scene, str, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IPitayaPushGuideService
    public final void LIZIZ(String scene, Fragment fragment, List<PushGuideHeaderContentModel> extras, Map<String, String> map, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.LIZIZ(scene, fragment, extras, map, function1, function0);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IPitayaPushGuideService
    public final DialogFragment LIZJ() {
        return this.LIZ.LIZJ();
    }

    public C20523615Cl() {
        IPitayaPushGuideService iPitayaPushGuideServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPitayaPushGuideService.class, false);
        if (serviceFromMap != null) {
            iPitayaPushGuideServiceLIZLLL = (IPitayaPushGuideService) serviceFromMap;
        } else {
            iPitayaPushGuideServiceLIZLLL = PitayaPushGuideServiceImpl.LIZLLL();
        }
        this.LIZ = iPitayaPushGuideServiceLIZLLL;
    }
}
