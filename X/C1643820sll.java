package X;

import androidx.collection.RenamedLongSparseArray;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643820sll {
    public static final void LIZJ() {
        if (!((Boolean) C1646440spz.LJJII.getValue(null, C1646440spz.LIZ[25])).booleanValue()) {
            return;
        }
        Iterator it = ((ArrayList) C1648290ssy.LIZIZ()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                T t2 = ((AbsPanel) it2.next()).LJII;
                if (t2 instanceof IGift) {
                    Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                    LIZLLL((IGift) t2);
                }
            }
        }
    }

    public static final void LIZLLL(IGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        LJ(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd5), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd6), gift.getLeftLogo());
        LJ(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070be9), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070be9), gift.getImage());
    }

    public static final ImageRequest LIZ(int i, IImageModel iImageModel) {
        GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
        ResizeOptions resizeOptions = new ResizeOptions(i, i);
        giftImageLoader.getClass();
        return (ImageRequest) CollectionsKt___CollectionsKt.firstOrNull(GiftImageLoader.LIZJ(iImageModel, resizeOptions, null));
    }

    public static final void LIZIZ(int i, List giftList) {
        boolean z;
        Object objLJFF;
        RenamedLongSparseArray<Integer> renamedLongSparseArray;
        Intrinsics.checkNotNullParameter(giftList, "giftList");
        int i2 = 0;
        if (i != 2 && i != 13) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            try {
                if (GiftPreloadSettingsKt.LIZIZ().LIZLLL()) {
                    return;
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.uti.gif5", "lofirpanicint7ca", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadFirstPanelIconIntoCache Err: ");
                sb.append(e.getMessage());
                C21223317um.LIZJ(2, StringBuilderCache.release(sb), null, e);
                return;
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.uti.gif5", "lofirpanicint7ca", "java/lang/NullPointerException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadFirstPanelIconIntoCache Err: ");
                sb2.append(e2.getMessage());
                C21223317um.LIZJ(2, StringBuilderCache.release(sb2), null, e2);
                return;
            }
        }
        ReadOnlyProperty readOnlyProperty = C1646420spx.LJIILLIIL;
        KProperty<?>[] kPropertyArr = C1646420spx.LIZ;
        int iIntValue = ((Number) readOnlyProperty.getValue(null, kPropertyArr[15])).intValue();
        if (i == 3) {
            iIntValue = ((Number) C1646420spx.LJIIZILJ.getValue(null, kPropertyArr[16])).intValue();
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1643550slK.class);
        } else {
            objLJFF = null;
        }
        C1643550slK c1643550slK = (C1643550slK) objLJFF;
        if (c1643550slK != null) {
            renamedLongSparseArray = c1643550slK.e;
        } else {
            renamedLongSparseArray = null;
        }
        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070be9);
        for (Object obj : giftList) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            IGift iGift = (IGift) obj;
            if (iIntValue < 0) {
                LIZLLL(iGift);
            } else if (i2 < iIntValue || iGift.getId() == 463 || (renamedLongSparseArray != null && renamedLongSparseArray.indexOfKey(iGift.getId()) >= 0)) {
                LJ(iLJIIIIZZ, iLJIIIIZZ, iGift.getImage());
            }
            i2++;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadFirstPanelIconIntoCache maxCnt=");
        sb3.append(iIntValue);
        sb3.append(" preloadCnt=");
        sb3.append(i2);
        sb3.append(" src=");
        sb3.append(i);
        StringBuilderCache.release(sb3);
    }

    public static final void LJ(int i, int i2, IImageModel iImageModel) {
        if (iImageModel == null) {
            return;
        }
        try {
            GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
            ResizeOptions resizeOptions = new ResizeOptions(i2, i);
            giftImageLoader.getClass();
            ImageRequest[] imageRequestArr = (ImageRequest[]) GiftImageLoader.LIZJ(iImageModel, resizeOptions, null).toArray(new ImageRequest[0]);
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            if (!imagePipeline.isInBitmapMemoryCache(imageRequestArr[0])) {
                imagePipeline.prefetchToBitmapCache(imageRequestArr[0], "live_gift_panel_icon_prefetch");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.uti.gif5", "loimint7ca", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadImageIntoCache failed: ");
            sb.append(e.getMessage());
            C21223317um.LIZ("loadGiftIconIntoCache", StringBuilderCache.release(sb));
        }
    }
}
