package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService;
import com.ss.android.ugc.aweme.payment.service.AdsPaymentUIUtilsService;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692980u33 implements IAdsPaymentUIUtilsService {
    public static final C1692980u33 LIZIZ = new C1692980u33();
    public final /* synthetic */ IAdsPaymentUIUtilsService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
    public final void LIZ(Context context, Bitmap bitmap, int i, int i2, Function1<? super BitmapDrawable, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZ(context, bitmap, i, i2, callback);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
    public final void LIZIZ(Function1 result, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LIZIZ(result, bitmap);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
    public final void LIZJ(Aweme aweme, FragmentActivity activity, C1681230tk6 adChargeVM, String eventType, String previousPage, String str, InterfaceC1693040u39 interfaceC1693040u39, Map<String, String> mobParam, Object obj, CampaignAdExtra campaignAdExtra, Function1<? super Boolean, Unit> loadCallback) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adChargeVM, "adChargeVM");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
        this.LIZ.LIZJ(aweme, activity, adChargeVM, eventType, previousPage, str, interfaceC1693040u39, mobParam, obj, campaignAdExtra, loadCallback);
    }

    public C1692980u33() {
        IAdsPaymentUIUtilsService iAdsPaymentUIUtilsServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdsPaymentUIUtilsService.class, false);
        if (serviceFromMap != null) {
            iAdsPaymentUIUtilsServiceLIZLLL = (IAdsPaymentUIUtilsService) serviceFromMap;
        } else {
            iAdsPaymentUIUtilsServiceLIZLLL = AdsPaymentUIUtilsService.LIZLLL();
        }
        this.LIZ = iAdsPaymentUIUtilsServiceLIZLLL == null ? new IAdsPaymentUIUtilsService() { // from class: X.0u34
            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
            public final void LIZ(Context context, Bitmap bitmap, int i, int i2, Function1<? super BitmapDrawable, Unit> callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
            public final void LIZIZ(Function1 result, Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentUIUtilsService
            public final void LIZJ(Aweme aweme, FragmentActivity activity, C1681230tk6 adChargeVM, String eventType, String previousPage, String str, InterfaceC1693040u39 interfaceC1693040u39, Map<String, String> mobParam, Object obj, CampaignAdExtra campaignAdExtra, Function1<? super Boolean, Unit> loadCallback) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(adChargeVM, "adChargeVM");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(mobParam, "mobParam");
                Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
            }
        } : iAdsPaymentUIUtilsServiceLIZLLL;
    }
}
