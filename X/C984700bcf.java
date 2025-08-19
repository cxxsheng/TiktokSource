package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.container.api.INearbyC2FeedService;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyFeedService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984700bcf implements INearbyC2FeedService {
    public static final C984700bcf LIZIZ = new C984700bcf();
    public final /* synthetic */ INearbyC2FeedService LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyC2FeedService
    public final InterfaceC980900bWX LIZ(InterfaceC973680bKt c2Context) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        return this.LIZ.LIZ(c2Context);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyC2FeedService
    public final InterfaceC980900bWX LIZIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LIZIZ(lifecycleOwner);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyC2FeedService
    public final NearbyC2Feed LIZJ(C981140bWv c2Context, InterfaceC981130bWu c2Container, InterfaceC988390bic interfaceC988390bic, C989130bjo c989130bjo, NearbyC2DialogHelper halfDialogHelper, C982080bYR fullPageClickRecognition) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2Container, "c2Container");
        Intrinsics.checkNotNullParameter(halfDialogHelper, "halfDialogHelper");
        Intrinsics.checkNotNullParameter(fullPageClickRecognition, "fullPageClickRecognition");
        return this.LIZ.LIZJ(c2Context, c2Container, interfaceC988390bic, c989130bjo, halfDialogHelper, fullPageClickRecognition);
    }

    public C984700bcf() {
        INearbyC2FeedService iNearbyC2FeedServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyC2FeedService.class, false);
        if (serviceFromMap != null) {
            iNearbyC2FeedServiceLIZLLL = (INearbyC2FeedService) serviceFromMap;
        } else {
            iNearbyC2FeedServiceLIZLLL = NearbyFeedService.LIZLLL();
        }
        this.LIZ = iNearbyC2FeedServiceLIZLLL;
    }
}
