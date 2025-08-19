package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.ui.ECMediaType;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.IShoppingAnchorAnimationService;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.lynx.tasm.ui.image.helper.BigImageDrawingHelper;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.ECLiveBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynxV2;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.HybridVideoBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForNative;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedWithCoverAnimExtension;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedWithCoverAnimExtensionV2;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* renamed from: X.0O2E, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O2E implements IHybridLynxHostService {
    public static final C0O2E LIZ = new C0O2E();
    public static SoftReference<IPlayerManager> LIZIZ;
    public static final boolean LIZJ;

    static {
        C595520NHf.LIZ.getClass();
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_mall_video_card_impl", 31744, 0) != 1) {
            z = false;
        }
        LIZJ = z;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final List<Object> getBehaviorsFromXelemet() {
        Object orNull;
        List<?> eCGyroScopeImageBehavior;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (eCGyroScopeImageBehavior = iEShoppingService.getECGyroScopeImageBehavior()) != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(eCGyroScopeImageBehavior, 0);
        } else {
            orNull = null;
        }
        ArrayList arrayList = new ArrayList();
        if (orNull != null) {
            arrayList.add(orNull);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final IHybridLiveBoxView getHybridLiveBoxView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABManager.getInstance().getBooleanValue(true, "ec_mall_use_ec_live_player", 31744, false)) {
            return new HybridLiveBoxForLynxV2(context, null, 0);
        }
        return new HybridLiveBoxForLynx(context, null, 0);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final void createPlayViewAndSave(Context context, String roomID) {
        IECPlayerView iECPlayerViewLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Lazy<Boolean> lazy = HybridLiveBoxForLynxV2.l;
        WeakHashMap<String, IECPlayerView> weakHashMap = HybridLiveBoxForLynxV2.n;
        if (!weakHashMap.containsKey(roomID) && (iECPlayerViewLIZ = C613670NvO.LIZ(context, roomID)) != null) {
            weakHashMap.put(roomID, iECPlayerViewLIZ);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final IHybridVideoBoxView getHybridVideoBoxView(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZJ) {
            return new SimVideoBoxForNative(context);
        }
        return new HybridVideoBoxForLynx(context);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final void setGylActivityBitmap(Bitmap bitmap, String type) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, ECMediaType.PRODUCT.getType())) {
            IShoppingAnchorAnimationService iShoppingAnchorAnimationService = (IShoppingAnchorAnimationService) ECSdk.INSTANCE.getService(IShoppingAnchorAnimationService.class);
            if (iShoppingAnchorAnimationService != null) {
                iShoppingAnchorAnimationService.setGylActivityBitmap(bitmap);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(type, ECMediaType.VIDEO.getType())) {
            C0O2J.LIZ.getClass();
            C0O2J.LJIIJJI = bitmap;
        } else if (Intrinsics.areEqual(type, ECMediaType.LIVE.getType())) {
            C0N33.LIZJ = bitmap;
        } else {
            if (!Intrinsics.areEqual(type, ECMediaType.DEEP_FEED.getType())) {
                return;
            }
            C303620BoT.LIZIZ = bitmap;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final void setGylItemViewBitmap(Bitmap bitmap, String type) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, ECMediaType.PRODUCT.getType())) {
            IShoppingAnchorAnimationService iShoppingAnchorAnimationService = (IShoppingAnchorAnimationService) ECSdk.INSTANCE.getService(IShoppingAnchorAnimationService.class);
            if (iShoppingAnchorAnimationService != null) {
                iShoppingAnchorAnimationService.setGylItemViewBitmap(bitmap);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(type, ECMediaType.VIDEO.getType())) {
            C0O2J.LIZ.getClass();
            C0O2J.LJIIJ = bitmap;
        } else if (Intrinsics.areEqual(type, ECMediaType.LIVE.getType())) {
            C0N33.LIZIZ = bitmap;
        } else {
            if (!Intrinsics.areEqual(type, ECMediaType.DEEP_FEED.getType())) {
                return;
            }
            C303620BoT.LIZ = bitmap;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final void videoEnterDetailByCover(HashMap<String, Object> params, View view, String videoData, boolean z) {
        String str;
        Context context;
        Class<? extends DetailFeedAnimExtension<? extends FeedParam>> cls;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        Object obj = params.get("schema");
        if (!(obj instanceof String) || (str = (String) obj) == null || (context = view.getContext()) == null) {
            return;
        }
        C13T1.LIZ.getClass();
        Aweme awemeLIZJ = C13T1.LIZJ(videoData);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        if (awemeLIZJ != null && awemeLIZJ.getVideo() != null) {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            if (z && globalVisibleRect) {
                LIZ(rect.left, rect.top, rect.width(), rect.height(), awemeLIZJ, 343L, Float.valueOf(2.0f));
            } else {
                LIZ(iArr[0], iArr[1], view.getWidth(), view.getHeight(), awemeLIZJ, null, null);
                if (!z) {
                    cls = MallHomePageDetailFeedWithCoverAnimExtension.class;
                }
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.animExtension(cls);
                detailFeedRouterBuildRoute.withUrl(str);
                detailFeedRouterBuildRoute.open();
                return;
            }
            cls = MallHomePageDetailFeedWithCoverAnimExtensionV2.class;
            DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.Companion.buildRoute(context);
            detailFeedRouterBuildRoute2.animExtension(cls);
            detailFeedRouterBuildRoute2.withUrl(str);
            detailFeedRouterBuildRoute2.open();
            return;
        }
        DetailFeedRouter detailFeedRouterBuildRoute3 = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute3.withUrl(str);
        detailFeedRouterBuildRoute3.open();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final List<Object> getImageBehaviors(String bizTag, String sceneTag, Map<String, ? extends Object> monitor, String url, boolean z) {
        List<?> imageBehaviors;
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(url, "url");
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (imageBehaviors = iEShoppingService.getImageBehaviors(bizTag, sceneTag, monitor, url, z)) != null && TypeIntrinsics.isMutableList(imageBehaviors)) {
            return imageBehaviors;
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final boolean drawBigImage(BigImageDrawingHelper bigImageDrawHelper, Context context, Canvas canvas, ImageRequest imageRequest, BigImageDrawingHelper.ImageBaseData imageBaseData, DisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(bigImageDrawHelper, "bigImageDrawHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        return bigImageDrawHelper.drawBigImage(context, canvas, imageRequest, imageBaseData, displayMetrics);
    }

    public static void LIZ(int i, int i2, int i3, int i4, Aweme aweme, Long l, Float f) {
        C0O2J c0o2j = C0O2J.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        c0o2j.getClass();
        C0O2J.LIZJ = numValueOf;
        C0O2J.LIZLLL = Integer.valueOf(i2);
        C0O2J.LJ = Integer.valueOf(i3);
        C0O2J.LJFF = Integer.valueOf(i4);
        C0O2J.LIZIZ = aweme;
        if (l != null) {
            C0O2J.LJI = l.longValue();
        }
        if (f != null) {
            C0O2J.LJIIIIZZ = f.floatValue();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public final void enterDetailByMediaWrapper(HashMap<String, Object> params, View view, Context context, String mediaType, String liveData, String videoData, String aweme) throws JSONException {
        String strLIZ;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Object obj = params.get("schema");
        String strLIZIZ = null;
        IPlayerManager iPlayerManager = null;
        if ((obj instanceof String) && (strLIZ = (String) obj) != null) {
            if (Intrinsics.areEqual(mediaType, UGCMonitor.TYPE_VIDEO)) {
                C592460N5l.LIZ.getClass();
                if (C592460N5l.LIZ().LJII()) {
                    C13T1.LIZ.getClass();
                    strLIZ = C13T1.LIZ(strLIZ);
                }
                C13T1.LIZ.getClass();
                Aweme awemeLIZJ = C13T1.LIZJ(videoData);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                if (awemeLIZJ != null && awemeLIZJ.getVideo() != null) {
                    C0O2J c0o2j = C0O2J.LIZ;
                    Integer numValueOf = Integer.valueOf(iArr[0]);
                    c0o2j.getClass();
                    C0O2J.LIZJ = numValueOf;
                    C0O2J.LIZLLL = Integer.valueOf(iArr[1]);
                    C0O2J.LJ = Integer.valueOf(view.getWidth());
                    C0O2J.LJFF = Integer.valueOf(view.getHeight());
                    C0O2J.LIZIZ = awemeLIZJ;
                    SoftReference<IPlayerManager> softReference = LIZIZ;
                    if (softReference == null || softReference.get() == null) {
                        int i = C0YVD.LIZJ;
                        LIZIZ = new SoftReference<>(C0LOC.LIZ.LIZ());
                    }
                    SoftReference<IPlayerManager> softReference2 = LIZIZ;
                    if (softReference2 != null) {
                        iPlayerManager = softReference2.get();
                    }
                    C0Y1L.LIZIZ().LIZLLL(iPlayerManager);
                    C0Y1L.LIZIZ().LIZJ = -1L;
                    if (iPlayerManager != null) {
                        iPlayerManager.LLII(awemeLIZJ.getVideo(), false);
                    }
                    DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                    detailFeedRouterBuildRoute.animExtension(MallHomePageDetailFeedAnimExtension.class);
                    detailFeedRouterBuildRoute.withUrl(strLIZ);
                    detailFeedRouterBuildRoute.open();
                    return;
                }
                DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute2.withUrl(strLIZ);
                detailFeedRouterBuildRoute2.open();
                return;
            }
            if (!Intrinsics.areEqual(mediaType, "live")) {
                return;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "sslocal://webcast_room", false, 2, null)) {
                C13T1.LIZ.getClass();
                C613690NvQ c613690NvQLJ = C13T1.LJ(liveData);
                if (c613690NvQLJ != null) {
                    strLIZIZ = c613690NvQLJ.LIZIZ();
                }
                Long lLIZIZ = C550160Lb9.LIZIZ(strLIZIZ);
                if (lLIZIZ != null) {
                    long jLongValue = lLIZIZ.longValue();
                    if (c613690NvQLJ == null || (strLIZJ = c613690NvQLJ.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    ECLiveBoxForLynx.p.getClass();
                    C0O2K.LIZ(params, jLongValue, strLIZJ, context, view);
                    return;
                }
                return;
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(strLIZ, "aweme://aweme/detaillist", false, 2, null)) {
                return;
            }
            DetailFeedRouter detailFeedRouterBuildRoute3 = DetailFeedRouter.Companion.buildRoute(context);
            detailFeedRouterBuildRoute3.withUrl(strLIZ);
            detailFeedRouterBuildRoute3.open();
        }
    }
}
