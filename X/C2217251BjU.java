package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217251BjU implements IHotsoonDraftService {
    public static final C2217251BjU LIZIZ = new C2217251BjU();
    public final /* synthetic */ IHotsoonDraftService LIZ = (IHotsoonDraftService) ServiceManager.get().getService(IHotsoonDraftService.class);

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final void LIZJ(int i) {
        this.LIZ.LIZJ(i);
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final void LIZLLL(String str) {
        this.LIZ.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final void LJ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJ(context, bundle);
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final InterfaceC2252291Cyu getDataWatcher() {
        return this.LIZ.getDataWatcher();
    }
}
