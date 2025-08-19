package com.bytedance.android.livesdk.gift.util;

import X.C0Q60;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1641900sif;
import X.C1642750sk2;
import X.C21201217rD;
import X.C21223317um;
import X.C971380bHB;
import X.InterfaceC20867216eR;
import android.graphics.drawable.Animatable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes27.dex */
public abstract class GiftPanelIconLoadListener implements ImageLoadListener {
    public static final C971380bHB LJ = new C971380bHB();
    public static final ReadOnlyProperty<Object, Integer> LJFF;
    public static final Lazy<Integer> LJI;
    public final GiftContext LIZ;
    public long LIZIZ;
    public IImageModel LIZJ;
    public String LIZLLL;

    public abstract Map<String, String> LIZIZ();

    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public final void onImageInfo(ImageInfo imageInfo, boolean z) {
    }

    static {
        C0Q60 c0q60 = new C0Q60("gift_icon_load_monitor_threshold", 800, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, C971380bHB.LIZ[0]);
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(17));
    }

    public GiftPanelIconLoadListener(GiftContext giftContext) {
        this.LIZ = giftContext;
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public final void onStarted(IImageModel iImageModel) {
        this.LIZIZ = System.currentTimeMillis();
        this.LIZJ = iImageModel;
    }

    public final void LIZ(Map<String, String> map) {
        GiftContext giftContext = this.LIZ;
        if (giftContext != null) {
            map.put("panel_open_times", String.valueOf(giftContext.L1));
            map.put("stay_room_duration", String.valueOf((System.currentTimeMillis() - giftContext.T1) / 1000));
            map.put("panel_open_duration", String.valueOf(System.currentTimeMillis() - giftContext.ol1().getValue().longValue()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public void onFailed(IImageModel iImageModel, Exception exc) {
        List<String> urls;
        int size;
        List<String> urls2;
        GiftDataStorageService giftDataStorageServiceLIZIZ;
        boolean z;
        String uri;
        String uri2;
        List<String> urls3;
        Map<String, String> mapLIZIZ = LIZIZ();
        mapLIZIZ.put("duration", String.valueOf(System.currentTimeMillis() - this.LIZIZ));
        mapLIZIZ.put("error_msg", String.valueOf(exc.getMessage()));
        LIZ(mapLIZIZ);
        if (C21201217rD.LJ().getGiftImageOpt()) {
            mapLIZIZ.put("domain_opt", ProfileManager.VERSION);
        } else {
            mapLIZIZ.put("domain_opt", "0");
        }
        if (C1642750sk2.LIZ()) {
            mapLIZIZ.put("domain_check", ProfileManager.VERSION);
        } else {
            mapLIZIZ.put("domain_check", "0");
        }
        if (iImageModel != null) {
            urls = iImageModel.getUrls();
        } else {
            urls = null;
        }
        if (urls == null) {
            mapLIZIZ.put("image_url", GeckoXAdapter.INVALID_BUCKET_ID);
        } else {
            if (iImageModel != null && (urls2 = iImageModel.getUrls()) != null) {
                size = urls2.size();
            } else {
                size = -2;
            }
            mapLIZIZ.put("image_url", String.valueOf(size));
        }
        if (iImageModel != null && (urls3 = iImageModel.getUrls()) != null) {
            Iterator<T> it = urls3.iterator();
            int i = 0;
            while (it.hasNext()) {
                mapLIZIZ.put("url" + i, it.next());
                i++;
            }
        }
        mapLIZIZ.put("status", ProfileManager.VERSION);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_icon_load", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            int giftImageCallbackCount = C21201217rD.LJ().getGiftImageCallbackCount();
            if (giftImageCallbackCount > 0 && C21201217rD.LJ().getGiftImageOpt() && (giftDataStorageServiceLIZIZ = C1641900sif.LIZIZ()) != null) {
                if (giftDataStorageServiceLIZIZ.k.size() > giftImageCallbackCount) {
                    GiftListRepo giftListRepo = GiftListRepo.LIZ;
                    int size2 = giftDataStorageServiceLIZIZ.k.size();
                    giftListRepo.getClass();
                    GiftListRepo.LJ(size2, "image");
                }
                if (iImageModel != null && (uri2 = iImageModel.getUri()) != null && uri2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String str = "";
                if (!z) {
                    LinkedHashSet<String> linkedHashSet = giftDataStorageServiceLIZIZ.k;
                    if (iImageModel != null && (uri = iImageModel.getUri()) != null) {
                        str = uri;
                    }
                    linkedHashSet.add(str);
                } else {
                    String str2 = (String) mapLIZIZ.get("gift_id");
                    if (str2 != null && str2.length() != 0) {
                        LinkedHashSet<String> linkedHashSet2 = giftDataStorageServiceLIZIZ.k;
                        Object obj = mapLIZIZ.get("gift_id");
                        if (obj != 0) {
                            str = obj;
                        }
                        linkedHashSet2.add(str);
                    } else {
                        giftDataStorageServiceLIZIZ.k.add(String.valueOf(System.currentTimeMillis()));
                    }
                }
            }
            C21223317um.LIZJ(4, "ttlive_gift_icon", "load gift icon failed, " + mapLIZIZ, null);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        CloseableImage closeableImage;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        LJ.getClass();
        if (jCurrentTimeMillis <= LJI.getValue().intValue()) {
            return;
        }
        Map<String, String> mapLIZIZ = LIZIZ();
        mapLIZIZ.put("duration", String.valueOf(jCurrentTimeMillis));
        String str2 = "0";
        mapLIZIZ.put("status", "0");
        String str3 = this.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        mapLIZIZ.put("image_size", str3);
        if ((imageInfo instanceof CloseableBitmap) && (closeableImage = (CloseableImage) imageInfo) != null) {
            if (closeableImage.isHitMemoryCache()) {
                str2 = ProfileManager.VERSION;
            } else if (closeableImage.isHitDiskCache()) {
                str2 = "2";
            } else if (closeableImage.isRequestInternet()) {
                str2 = "3";
            }
            mapLIZIZ.put("image_source", str2);
        }
        LIZ(mapLIZIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_icon_load", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load gift icon success,  ");
            sb.append(mapLIZIZ);
            C21223317um.LIZJ(4, "ttlive_gift_icon", StringBuilderCache.release(sb), null);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
    public void onSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(i2);
        this.LIZLLL = StringBuilderCache.release(sb);
    }
}
