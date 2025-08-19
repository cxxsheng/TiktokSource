package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997200bwp implements ImageDisplayListener {
    public final NearbyPageType LIZIZ;
    public final C980760bWJ LIZJ;
    public final NearbyC2CardData LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onRelease(Uri uri) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
        boolean zLJIIIIZZ;
        if (!this.LJI) {
            this.LJ = System.currentTimeMillis();
            InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
            if (interfaceC1214770hbkLIZ != null) {
                zLJIIIIZZ = interfaceC1214770hbkLIZ.LJIIIIZZ(uri);
            } else {
                zLJIIIIZZ = false;
            }
            this.LJII = zLJIIIIZZ;
        }
    }

    public C997200bwp(NearbyPageType pageType, C980760bWJ c980760bWJ, NearbyC2CardData nearbyC2CardData) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZIZ = pageType;
        this.LIZJ = c980760bWJ;
        this.LIZLLL = nearbyC2CardData;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        int positionInModule$default;
        Object obj;
        String message;
        Object obj2;
        boolean z;
        Aweme aweme;
        boolean z2;
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZIZ);
        String message2 = null;
        int positionInModule$default2 = 0;
        if (nearbyC2FmpManagerLIZIZ != null) {
            NearbyC2CardData nearbyC2CardData = this.LIZLLL;
            if (nearbyC2CardData != null) {
                NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null);
            }
            NearbyC2CardData nearbyC2CardData2 = this.LIZLLL;
            if (nearbyC2CardData2 != null && nearbyC2CardData2.isCache()) {
                z2 = true;
            } else {
                z2 = false;
            }
            nearbyC2FmpManagerLIZIZ.LJJII(null, z2, false);
        }
        if (!this.LJI) {
            this.LJI = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("succeed", "0");
            NearbyC2CardData nearbyC2CardData3 = this.LIZLLL;
            if (nearbyC2CardData3 != null) {
                positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData3, null, 1, null);
            } else {
                positionInModule$default = 0;
            }
            linkedHashMap.put("order", String.valueOf(positionInModule$default + 1));
            boolean z3 = this.LJII;
            String str = ProfileManager.VERSION;
            if (!z3) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("hasCache", obj);
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, message);
            linkedHashMap.put("type", "0");
            NearbyC2CardData nearbyC2CardData4 = this.LIZLLL;
            if (nearbyC2CardData4 == null || !nearbyC2CardData4.isFirstPull()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("first_pull", obj2);
            NearbyC2CardData nearbyC2CardData5 = this.LIZLLL;
            if (nearbyC2CardData5 != null && nearbyC2CardData5.isFirstPull()) {
                z = true;
            } else {
                z = false;
            }
            NearbyC2CardData nearbyC2CardData6 = this.LIZLLL;
            if (nearbyC2CardData6 != null && nearbyC2CardData6.isCache()) {
                str = "2";
            } else if (!z) {
                str = "0";
            }
            linkedHashMap.put("load_type", str);
            linkedHashMap.put("page_type", C979750bUg.LIZLLL(this.LIZIZ));
            C1002310c54.LIZJ("nearby_dual_cover_img_monitor", linkedHashMap);
            NearbyC2CardData nearbyC2CardData7 = this.LIZLLL;
            if (nearbyC2CardData7 != null && (aweme = nearbyC2CardData7.getAweme()) != null) {
                this.LJFF = System.currentTimeMillis() - this.LJ;
                Map mapLIZJ = NearbyC2CardMobUtils.LIZJ(aweme, this.LIZIZ, this.LIZJ);
                NearbyC2CardData nearbyC2CardData8 = this.LIZLLL;
                if (nearbyC2CardData8 != null) {
                    positionInModule$default2 = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData8, null, 1, null);
                }
                mapLIZJ.put("show_order", String.valueOf(positionInModule$default2 + 1));
                mapLIZJ.put("duration", String.valueOf(this.LJFF));
                mapLIZJ.put("is_success", "0");
                C1002310c54.LIZJ("fresh_image_showtime", mapLIZJ);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover load onFailed error_message: ");
        if (th != null) {
            message2 = th.getMessage();
        }
        sb.append(message2);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, final ImageInfo imageInfo, Animatable animatable) {
        boolean z;
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZIZ);
        if (nearbyC2FmpManagerLIZIZ != null) {
            NearbyC2CardData nearbyC2CardData = this.LIZLLL;
            if (nearbyC2CardData != null) {
                NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null);
            }
            NearbyC2CardData nearbyC2CardData2 = this.LIZLLL;
            if (nearbyC2CardData2 != null && nearbyC2CardData2.isCache()) {
                z = true;
            } else {
                z = false;
            }
            nearbyC2FmpManagerLIZIZ.LJJII(null, z, false);
        }
        if (!this.LJI) {
            this.LJI = true;
            this.LJFF = System.currentTimeMillis() - this.LJ;
            Runnable runnable = new Runnable() { // from class: X.0bwq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    int positionInModule$default;
                    Object obj;
                    Object obj2;
                    boolean z2;
                    Aweme aweme;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("load_time", String.valueOf(this.a.LJFF));
                    linkedHashMap.put("succeed", ProfileManager.VERSION);
                    ImageInfo imageInfo2 = imageInfo;
                    if (imageInfo2 != null) {
                        numValueOf = Integer.valueOf(imageInfo2.LIZJ);
                    } else {
                        numValueOf = null;
                    }
                    linkedHashMap.put("from", String.valueOf(numValueOf));
                    NearbyC2CardData nearbyC2CardData3 = this.a.LIZLLL;
                    int positionInModule$default2 = 0;
                    if (nearbyC2CardData3 != null) {
                        positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData3, null, 1, null);
                    } else {
                        positionInModule$default = 0;
                    }
                    linkedHashMap.put("order", String.valueOf(positionInModule$default + 1));
                    String str = "0";
                    if (!this.a.LJII) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("hasCache", obj);
                    linkedHashMap.put("type", "0");
                    NearbyC2CardData nearbyC2CardData4 = this.a.LIZLLL;
                    if (nearbyC2CardData4 == null || !nearbyC2CardData4.isFirstPull()) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("first_pull", obj2);
                    NearbyC2CardData nearbyC2CardData5 = this.a.LIZLLL;
                    if (nearbyC2CardData5 != null && nearbyC2CardData5.isFirstPull()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    NearbyC2CardData nearbyC2CardData6 = this.a.LIZLLL;
                    if (nearbyC2CardData6 != null && nearbyC2CardData6.isCache()) {
                        str = "2";
                    } else if (z2) {
                        str = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("load_type", str);
                    linkedHashMap.put("page_type", C979750bUg.LIZLLL(this.a.LIZIZ));
                    C1002310c54.LIZJ("nearby_dual_cover_img_monitor", linkedHashMap);
                    NearbyC2CardData nearbyC2CardData7 = this.a.LIZLLL;
                    if (nearbyC2CardData7 != null && (aweme = nearbyC2CardData7.getAweme()) != null) {
                        C997200bwp c997200bwp = this.a;
                        Map mapLIZJ = NearbyC2CardMobUtils.LIZJ(aweme, c997200bwp.LIZIZ, c997200bwp.LIZJ);
                        NearbyC2CardData nearbyC2CardData8 = c997200bwp.LIZLLL;
                        if (nearbyC2CardData8 != null) {
                            positionInModule$default2 = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData8, null, 1, null);
                        }
                        mapLIZJ.put("show_order", String.valueOf(positionInModule$default2 + 1));
                        mapLIZJ.put("duration", String.valueOf(c997200bwp.LJFF));
                        mapLIZJ.put("is_success", ProfileManager.VERSION);
                        C1002310c54.LIZJ("fresh_image_showtime", mapLIZJ);
                    }
                }
            };
            if (NearbyC2FeedSlowMethodExp.LIZ()) {
                ThreadPoolHelper.getIOExecutor().execute(runnable);
            } else {
                runnable.run();
            }
        }
    }
}
