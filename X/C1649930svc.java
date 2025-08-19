package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649930svc extends AbstractC1650660swn {
    public static final int LIZJ = C1652420szd.LIZIZ(R.dimen.__res_0x7f070be9);
    public final InterfaceC1650000svj LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC1650740swv
    public final GiftPreloadResType resourceType() {
        return GiftPreloadResType.GIFT_ICON;
    }

    public C1649930svc(InterfaceC1650000svj preloadContext) {
        Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
        this.LIZ = preloadContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    @Override // X.InterfaceC1650740swv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.AbstractC1649950sve r6) {
        /*
            r5 = this;
            java.lang.String r0 = "trigger"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.LIZIZ
            r4 = 0
            if (r0 == 0) goto L14
            java.lang.String r3 = "ttlive_gift_preload_new"
            r2 = 0
            r1 = 4
            java.lang.String r0 = "image preloading is in progress, skip"
            X.C21223317um.LIZJ(r1, r3, r0, r2)
            return r4
        L14:
            boolean r0 = r6 instanceof X.C1643830slm
            if (r0 == 0) goto L22
            X.0svg r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt.LIZIZ()
            boolean r0 = r0.LIZLLL()
            if (r0 != 0) goto L52
        L22:
            boolean r0 = r6 instanceof X.C1643980sm1
            if (r0 != 0) goto L52
            boolean r0 = r6 instanceof X.C1647790ssA
            if (r0 != 0) goto L52
            boolean r0 = r6 instanceof X.C1649960svf
            if (r0 != 0) goto L52
            boolean r0 = r6 instanceof X.C1649990svi
            if (r0 == 0) goto L3e
            r1 = r6
            X.0svi r1 = (X.C1649990svi) r1
            boolean r0 = r1.LIZIZ
            if (r0 != 0) goto L3e
            int r1 = r1.LIZ
            r0 = 3
            if (r1 <= r0) goto L52
        L3e:
            boolean r0 = r6 instanceof X.C1649940svd
            if (r0 == 0) goto L53
            X.0svd r6 = (X.C1649940svd) r6
            boolean r0 = r6.LIZ
            if (r0 != 0) goto L53
            X.0svg r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt.LIZIZ()
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L53
        L52:
            r4 = 1
        L53:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1649930svc.LIZIZ(X.0sve):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027a  */
    @Override // X.InterfaceC1650740swv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.AbstractC1649950sve r15) {
        /*
            Method dump skipped, instructions count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1649930svc.LIZ(X.0sve):void");
    }

    public static boolean LIZLLL(IImageModel iImageModel, String str) {
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        ImageRequest imageRequestLIZ = C1643820sll.LIZ(LIZJ, iImageModel);
        if (imageRequestLIZ == null) {
            return true;
        }
        boolean zIsInBitmapMemoryCache = imagePipeline.isInBitmapMemoryCache(imageRequestLIZ);
        if (!zIsInBitmapMemoryCache && ((Intrinsics.areEqual(str, "gift_panel_icon_touch_down_prefetch") && GiftPreloadSettingsKt.LIZIZ().LIZLLL()) || ((Intrinsics.areEqual(str, "gift_panel_icon_click_prefetch") && GiftPreloadSettingsKt.LIZIZ().LIZIZ()) || ((Intrinsics.areEqual(str, "change_gift_tab_prefetch") && GiftPreloadSettingsKt.LIZIZ().LIZ()) || (Intrinsics.areEqual(str, "scroll_gift_list_prefetch") && GiftPreloadSettingsKt.LIZIZ().LIZJ()))))) {
            imagePipeline.prefetchToBitmapCache(imageRequestLIZ, str);
        }
        return zIsInBitmapMemoryCache;
    }
}
