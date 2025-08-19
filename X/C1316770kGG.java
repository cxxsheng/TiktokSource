package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mask.AntiAddictionMaskServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316770kGG implements IAntiAddictionMaskService {
    public static final C1316770kGG LIZIZ = new C1316770kGG();
    public final /* synthetic */ IAntiAddictionMaskService LIZ;

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService
    public final InterfaceC1321880kOV LIZ(UserMaskScene scene, Context context, LifecycleOwner lifecycleOwner, C2160908Rw actionListener, Object obj) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        return this.LIZ.LIZ(scene, context, lifecycleOwner, actionListener, obj);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService
    public final boolean isUserMaskV2Style(int i) {
        return this.LIZ.isUserMaskV2Style(i);
    }

    public C1316770kGG() {
        IAntiAddictionMaskService iAntiAddictionMaskServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAntiAddictionMaskService.class, false);
        if (serviceFromMap != null) {
            iAntiAddictionMaskServiceLIZIZ = (IAntiAddictionMaskService) serviceFromMap;
        } else {
            iAntiAddictionMaskServiceLIZIZ = AntiAddictionMaskServiceImpl.LIZIZ();
        }
        this.LIZ = iAntiAddictionMaskServiceLIZIZ;
    }
}
