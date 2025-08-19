package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.photos.service.ISlidesService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesClipsType;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tCd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660480tCd extends AbstractC1661480tEF implements InterfaceC1660450tCa {
    public final View j;
    public boolean k;
    public final InterfaceC1660390tCU l;

    @Override // X.InterfaceC1660450tCa
    public final void onFailed() {
        this.k = false;
    }

    @Override // X.InterfaceC1660450tCa
    public final void onResult(List<? extends InterfaceC20076613aD> playList) {
        Intrinsics.checkNotNullParameter(playList, "playList");
    }

    @Override // X.InterfaceC1660450tCa
    public final void onSucceed() {
        this.k = true;
    }

    @Override // X.AbstractC1661480tEF
    public final void LIZJ() {
        this.l.onClear();
    }

    @Override // X.AbstractC1661480tEF
    public final void LIZIZ(SlidesPhotosModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.l.bind(model.getAweme());
        this.k = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076 A[PHI: r1
      0x0076: PHI (r1v2 int) = (r1v1 int), (r1v5 int) binds: [B:39:0x0073, B:29:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1661560tEN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r4) {
        /*
            r3 = this;
            boolean r0 = r3.k
            if (r0 != 0) goto L6f
            if (r4 != 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r3.h
            com.ss.android.ugc.aweme.horizon.experiment.ImageBitrate r0 = com.ss.android.ugc.aweme.horizon.experiment.ImageBitrateSettings.LIZ()
            r1 = 0
            if (r0 == 0) goto L6f
            boolean r0 = X.C21629519e6.LJJJIL(r2)
            if (r0 == 0) goto L6f
            boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r2)
            if (r0 != 0) goto L6f
            if (r2 == 0) goto L6f
            java.util.List<com.ss.ugc.aweme.ImageGearedStruct> r0 = r2.imgBitrate
            if (r0 == 0) goto L6f
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.ss.ugc.aweme.ImageGearedStruct r0 = (com.ss.ugc.aweme.ImageGearedStruct) r0
            if (r0 == 0) goto L6f
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L6f
            int r0 = r0.size()
            if (r0 <= 0) goto L6f
            if (r2 == 0) goto L6f
            java.util.List<com.ss.ugc.aweme.ImageGearedStruct> r0 = r2.imgBitrate
            if (r0 == 0) goto L72
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.ss.ugc.aweme.ImageGearedStruct r0 = (com.ss.ugc.aweme.ImageGearedStruct) r0
            if (r0 == 0) goto L72
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L72
            int r1 = r0.size()
        L49:
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r2.images
            if (r0 == 0) goto L76
            int r0 = r0.size()
        L51:
            if (r1 >= r0) goto L6f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "presenter onPageSelected loadMore "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.h
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.getAid()
        L64:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0tCU r0 = r3.l
            r0.LIZ(r3)
        L6f:
            return
        L70:
            r0 = 0
            goto L64
        L72:
            r1 = 0
            if (r2 == 0) goto L76
            goto L49
        L76:
            r0 = 0
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1660480tCd.onPageSelected(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1660480tCd(View rootView, C1661240tDr params, ISlidesContext slidesContext) {
        Context context;
        super(params, slidesContext);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        this.j = rootView;
        ISlidesService iSlidesServiceLJJJ = PhotosService.LIZIZ.LJJJ();
        C1660370tCS c1660370tCS = new C1660370tCS(SlidesClipsType.MULTI_BITRATE_REPO);
        c1660370tCS.LIZIZ = params.LIZLLL;
        Fragment fragment = params.LIZIZ;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        c1660370tCS.LJ = context;
        params.LIZJ.getPageType();
        this.l = iSlidesServiceLJJJ.createSlidesClipRepository(c1660370tCS);
    }
}
