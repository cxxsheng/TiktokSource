package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.category.flavor.CategoryCommentAnchor;
import com.ss.android.ugc.aweme.poi.anchor.category.flavor.CategoryFeedAnchor;
import com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository;
import com.ss.android.ugc.aweme.poi.anchor.goods.flavor.GoodsCommentAnchor;
import com.ss.android.ugc.aweme.poi.anchor.goods.flavor.GoodsFeedsAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiCommentAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiFeedAnchor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16B2, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16B2 {
    public static final AnchorRepository LIZ = new AnchorRepository();
    public static final C20774416Ax LIZIZ = new C16B5() { // from class: X.16Ax
        @Override // X.C16B5
        public final C16CL LIZ(InterfaceC21598119Xs interfaceC21598119Xs, AnchorType anchorType, ViewGroup parent, String eventType, Activity activity, JSONObject jSONObject) {
            Object obj;
            ViewGroup viewGroup;
            PoiBaseAnchor poiFeedAnchor;
            Intrinsics.checkNotNullParameter(anchorType, "anchorType");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t5__res_0x7f0a8427);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t_m_res_0x7f0a8525);
            try {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t7x);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.poi134", "cpoianc", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InflatePopupViewError,requestId:");
                if (jSONObject == null) {
                    obj = "null";
                } else {
                    obj = jSONObject;
                }
                sb.append(obj);
                EnsureManager.ensureNotReachHere(e, StringBuilderCache.release(sb));
                ALog.e("AnchorManager", "inflate poi popup error", e);
                viewGroup = null;
            }
            if (viewGroup2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                boolean zLIZ = C16B0.LIZ(jSONObject);
                C16B0.LIZJ(activity, eventType, jSONObject);
                if (zLIZ) {
                    if (interfaceC21598119Xs instanceof PoiCommentAnchor) {
                        poiFeedAnchor = (PoiBaseAnchor) interfaceC21598119Xs;
                    } else {
                        poiFeedAnchor = new PoiCommentAnchor(viewGroup2, activity, eventType);
                    }
                } else if (interfaceC21598119Xs instanceof PoiFeedAnchor) {
                    poiFeedAnchor = (PoiBaseAnchor) interfaceC21598119Xs;
                } else {
                    poiFeedAnchor = new PoiFeedAnchor(viewGroup2, viewGroup, activity, eventType);
                }
                C20774216Av.LIZJ(eventType, AnchorType.Poi, poiFeedAnchor, zLIZ, Intrinsics.areEqual(poiFeedAnchor, interfaceC21598119Xs));
                return poiFeedAnchor;
            }
            EnsureManager.ensureNotReachHere("TagLayout2 pass wrong layout , PoiAnchor " + jSONObject);
            ALog.e("AnchorManager", "TagLayout2 pass wrong layout");
            return null;
        }
    };
    public static final C20774516Ay LIZJ = new C16B5() { // from class: X.16Ay
        @Override // X.C16B5
        public final C16CL LIZ(InterfaceC21598119Xs interfaceC21598119Xs, AnchorType anchorType, ViewGroup parent, String eventType, Activity activity, JSONObject jSONObject) {
            PoiBaseAnchor categoryFeedAnchor;
            Intrinsics.checkNotNullParameter(anchorType, "anchorType");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t5__res_0x7f0a8427);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t59);
            if (viewGroup != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                boolean zLIZ = C16B0.LIZ(jSONObject);
                C16B0.LIZJ(activity, eventType, jSONObject);
                if (zLIZ) {
                    if (interfaceC21598119Xs instanceof CategoryCommentAnchor) {
                        categoryFeedAnchor = (PoiBaseAnchor) interfaceC21598119Xs;
                    } else {
                        categoryFeedAnchor = new CategoryCommentAnchor(viewGroup, activity, eventType);
                    }
                } else if (interfaceC21598119Xs instanceof CategoryFeedAnchor) {
                    categoryFeedAnchor = (PoiBaseAnchor) interfaceC21598119Xs;
                } else {
                    categoryFeedAnchor = new CategoryFeedAnchor(viewGroup, activity, eventType);
                }
                C20774216Av.LIZJ(eventType, AnchorType.Category, categoryFeedAnchor, zLIZ, Intrinsics.areEqual(categoryFeedAnchor, interfaceC21598119Xs));
                return categoryFeedAnchor;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TagLayout2 pass wrong layout , CategoryAnchor ");
            sb.append(jSONObject);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            ALog.e("AnchorManager", "TagLayout2 pass wrong layout");
            return null;
        }
    };
    public static final C20774616Az LIZLLL = new C16B5() { // from class: X.16Az
        @Override // X.C16B5
        public final C16CL LIZ(InterfaceC21598119Xs interfaceC21598119Xs, AnchorType anchorType, ViewGroup parent, String eventType, Activity activity, JSONObject jSONObject) {
            PoiBaseAnchor goodsFeedsAnchor;
            Intrinsics.checkNotNullParameter(anchorType, "anchorType");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t5__res_0x7f0a8427);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t59);
            if (viewGroup != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                boolean zLIZ = C16B0.LIZ(jSONObject);
                C16B0.LIZJ(activity, eventType, jSONObject);
                if (zLIZ) {
                    if (interfaceC21598119Xs instanceof GoodsCommentAnchor) {
                        goodsFeedsAnchor = (PoiBaseAnchor) interfaceC21598119Xs;
                    } else {
                        goodsFeedsAnchor = new GoodsCommentAnchor(viewGroup, activity, eventType);
                    }
                } else if (interfaceC21598119Xs instanceof GoodsFeedsAnchor) {
                    goodsFeedsAnchor = (PoiBaseAnchor) interfaceC21598119Xs;
                } else {
                    goodsFeedsAnchor = new GoodsFeedsAnchor(viewGroup, activity, eventType);
                }
                C20774216Av.LIZJ(eventType, AnchorType.Goods, goodsFeedsAnchor, zLIZ, Intrinsics.areEqual(goodsFeedsAnchor, interfaceC21598119Xs));
                return goodsFeedsAnchor;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TagLayout2 pass wrong layout , GoodsAnchor ");
            sb.append(jSONObject);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            ALog.e("AnchorManager", "TagLayout2 pass wrong layout");
            return null;
        }
    };
    public static final int LJ = R.layout.__res_0x7f0d29aa;
    public static final int LJFF = R.layout.__res_0x7f0d28eb;
    public static final int LJI = R.layout.__res_0x7f0d28ee;
    public static final int LJII = R.layout.__res_0x7f0d2880;
}
