package X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.ss.android.ugc.aweme.discover.model.PoiPopupCouponConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle;
import com.ss.android.ugc.aweme.search.location.SearchLifeLocationRequest;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16GU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16GU extends ViewModel {
    public static final Map<String, WeakReference<BulletCardView>> c = new LinkedHashMap();
    public String a = "other_type";
    public boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public static void Yk1() {
        BulletCardView bulletCardView;
        for (Map.Entry entry : ((LinkedHashMap) c).entrySet()) {
            Reference reference = (Reference) entry.getValue();
            if (reference != null && (bulletCardView = (BulletCardView) reference.get()) != null) {
                bulletCardView.release();
            }
            c.put(entry.getKey(), null);
        }
    }

    public final void Zk1(String str) {
        BulletCardView bulletCardView;
        if (str == null) {
            str = "default_type";
        }
        this.a = "other_type";
        Map<String, WeakReference<BulletCardView>> map = c;
        Reference reference = (Reference) ((LinkedHashMap) map).get(str);
        if (reference != null && (bulletCardView = (BulletCardView) reference.get()) != null) {
            bulletCardView.release();
            map.put(str, null);
        }
    }

    public final void al1(Context context, String str, GlobalDoodleConfig globalDoodleConfig, String str2, boolean z, boolean z2) {
        PoiPopupCouponConfig poiPopupCouponConfig;
        String schema;
        Map<String, Object> couponData;
        BulletCardView bulletCardView;
        String str3 = str;
        if (context != null && globalDoodleConfig != null && (poiPopupCouponConfig = globalDoodleConfig.poiPopupCouponConfig) != null && (schema = poiPopupCouponConfig.getSchema()) != null) {
            Uri uri = Uri.parse(schema);
            PoiPopupCouponConfig poiPopupCouponConfig2 = globalDoodleConfig.poiPopupCouponConfig;
            if (poiPopupCouponConfig2 != null && (couponData = poiPopupCouponConfig2.getCouponData()) != null) {
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("couponData", couponData), TuplesKt.to("logParams", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_id", str2), TuplesKt.to("entry_type", "2001"))));
                boolean z3 = SearchLifeLocationRequest.LIZ;
                if (!z) {
                    if (z2) {
                        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                        if (!companion.isLocationServiceEnabled() || !companion.isLocationPermissionsGranted()) {
                            return;
                        }
                    }
                } else {
                    SimpleLocationHelper.Companion companion2 = SimpleLocationHelper.Companion;
                    if (!companion2.isLocationServiceEnabled() && PoiServiceImpl.LLJJJJLIIL().LJJLL()) {
                        return;
                    }
                    if ((!companion2.isLocationPermissionsGranted() && PoiServiceImpl.LLJJJJLIIL().LL(InAppDialogStyle.MIDDLE)) || SearchLifeLocationRequest.LIZ) {
                        return;
                    }
                }
                if (str3 == null) {
                    str3 = "default_type";
                }
                if (this.b || !Intrinsics.areEqual(this.a, str3)) {
                    return;
                }
                Map<String, WeakReference<BulletCardView>> map = c;
                Reference reference = (Reference) ((LinkedHashMap) map).get(str3);
                if (reference == null || (bulletCardView = (BulletCardView) reference.get()) == null) {
                    bulletCardView = new BulletCardView(context, null, 0);
                    map.put(str3, new WeakReference<>(bulletCardView));
                }
                BulletContextManager companion3 = BulletContextManager.Companion.getInstance();
                String bid = bulletCardView.getBid();
                Intrinsics.checkNotNull(uri);
                BulletContext orCreateContext = companion3.getOrCreateContext(bid, uri, null, false, null);
                orCreateContext.getContainerContext().setGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("couponModalNewUser", mapMutableMapOf)));
                bulletCardView.loadUri(uri, null, orCreateContext, null, null);
            }
        }
    }
}
