package X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.main.service.ICommerceService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570310qrC implements ICommerceService {
    public static final C1570310qrC LIZIZ = new C1570310qrC();
    public final /* synthetic */ ICommerceService LIZ = CommerceService.LJIILLIIL();

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LIZ(String trackLabel, UrlModel urlModel, Long l, String str) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        this.LIZ.LIZ(trackLabel, urlModel, l, str);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LIZIZ(Context context, String str) {
        return this.LIZ.LIZIZ(context, str);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LIZJ(String trackLabel, List<String> list) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        this.LIZ.LIZJ(trackLabel, list);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LIZLLL(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZ.LIZLLL(uri);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJ(Context context, String str, C1550150qKg c1550150qKg) {
        return this.LIZ.LJ(context, str, c1550150qKg);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJFF(Aweme aweme) {
        return this.LIZ.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final AbsAdRouterHandler LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LJII(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.LIZ.LJII(application);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJIIIIZZ(Context context, C1550150qKg c1550150qKg) {
        return this.LIZ.LJIIIIZZ(context, c1550150qKg);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LJIIIZ(AwemeRawAd awemeRawAd, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        this.LIZ.LJIIIZ(awemeRawAd, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final C1549610qJo LJIIJ(Context context, C1550150qKg c1550150qKg) {
        return this.LIZ.LJIIJ(context, c1550150qKg);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJIIJJI(Uri uri, boolean z) {
        return this.LIZ.LJIIJJI(uri, z);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJIIL(Uri uri) {
        return this.LIZ.LJIIL(uri);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LJIILIIL(String str, String str2, String str3, String str4, Long l, Object obj, Context context) {
        this.LIZ.LJIILIIL(str, str2, str3, str4, l, obj, context);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final InterfaceC1514710pPW LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJIILL(String str) {
        return this.LIZ.LJIILL(str);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final Map<String, String> getCommerceEventParams(Aweme aweme) {
        return this.LIZ.getCommerceEventParams(aweme);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public void onAdEvent(String tag, String label, String creativeId, String str, String str2, String str3, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        this.LIZ.onAdEvent(tag, label, creativeId, str, str2, str3, map, map2);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public void onClickProfileAdBottomCloseEvent(String tag, String label, AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ.onClickProfileAdBottomCloseEvent(tag, label, awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void track(String trackLabel, List<String> list, Long l, String str) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        this.LIZ.track(trackLabel, list, l, str);
    }
}
