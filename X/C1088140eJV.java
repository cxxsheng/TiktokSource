package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.SharePlatformServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088140eJV implements ISharePlatformService {
    public static final C1088140eJV LIZIZ = new C1088140eJV();
    public final /* synthetic */ ISharePlatformService LIZ = SharePlatformServiceImpl.LJIIJJI();

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final Bundle LIZ(C0CZB desc, C1088300eJl operationModel) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(operationModel, "operationModel");
        return this.LIZ.LIZ(desc, operationModel);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final AbstractC1066610dkm LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final Bundle LIZJ(int i, Integer num) {
        return this.LIZ.LIZJ(i, num);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final Bundle LIZLLL(int i, int i2, Integer num) {
        return this.LIZ.LIZLLL(i, i2, num);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final Bundle LJ(int i, int i2, ArrayList channelList, boolean z) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        return this.LIZ.LJ(i, i2, channelList, z);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final InterfaceC1088000eJH LJFF(Activity activity, View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJFF(activity, view, i);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final int LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final boolean LJII(View view, C1088220eJd uiModel, C0CZB desc, InterfaceC1428105bg callBack, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        return this.LIZ.LJII(view, uiModel, desc, callBack, z);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final InterfaceC1088000eJH LJIIIIZZ(View view, C1088220eJd uiModel, Activity activity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIIIZZ(view, uiModel, activity);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final void LJIIIZ(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.LJIIIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService
    public final int LJIIJ() {
        return this.LIZ.LJIIJ();
    }
}
