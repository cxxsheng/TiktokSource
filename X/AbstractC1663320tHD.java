package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.search.api.spv.model.ScaleType;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1663320tHD extends AbstractC1662280tFX {
    public final Context k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC831900WdV f3595m;

    @Override // X.AbstractC1662280tFX, X.InterfaceC1661750tEg
    public final void onViewHolderSelected(int i) {
    }

    public static HorizonScaleType LJIIIIZZ(ScaleType scaleType) {
        if (scaleType == ScaleType.FIT_CENTER) {
            return HorizonScaleType.FIT_CENTER;
        }
        if (scaleType == ScaleType.CENTER_CROP) {
            return HorizonScaleType.CENTER_CROP;
        }
        return HorizonScaleType.AUTO_MODE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1663320tHD(View view, C1661240tDr params, ISlidesContext slidesContext) {
        super(view, params, slidesContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.k = context;
    }

    public final boolean LJII(int i, int i2, View view) {
        int width;
        int height;
        float f;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z = false;
        if (this.e.LIZJ.getWidth() > 0 && this.e.LIZJ.getHeight() > 0) {
            width = this.e.LIZJ.getWidth();
            height = this.e.LIZJ.getHeight();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Slides resize error config.width");
            sb.append(this.e.LIZJ.getWidth());
            sb.append(" config.height");
            sb.append(this.e.LIZJ.getHeight());
            CrashlyticsWrapper.logExcludePoorDevice(4, null, StringBuilderCache.release(sb));
            width = 0;
            height = 0;
        }
        Pair pair = new Pair(Integer.valueOf(width), Integer.valueOf(height));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (!PadCommonServiceImpl.LIZJ().isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            if (iIntValue > iIntValue2 && ((this.e.LIZJ.getWidth() == 0 || this.e.LIZJ.getHeight() == 0) && (this.e.LIZJ.getEnterFrom() == 0 || this.e.LIZJ.getEnterFrom() == 1))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Slides resize targetWidth");
                sb2.append(iIntValue);
                sb2.append(" targetHeight");
                sb2.append(iIntValue2);
                sb2.append('}');
                CrashlyticsWrapper.logExcludePoorDevice(4, null, StringBuilderCache.release(sb2));
                PhotosService photosService = PhotosService.LIZIZ;
                return photosService.LJJLJLI(photosService.LJJJJLL(), iIntValue, iIntValue2, i, i2, this.e.LIZJ.getEnterFrom(), view, LJIIIIZZ(this.e.LIZJ.getScaleType()));
            }
            PhotosService photosService2 = PhotosService.LIZIZ;
            return photosService2.LJJLJLI(photosService2.LJJJJLL(), iIntValue2, iIntValue, i, i2, this.e.LIZJ.getEnterFrom(), view, LJIIIIZZ(this.e.LIZJ.getScaleType()));
        }
        PhotosService photosService3 = PhotosService.LIZIZ;
        Aweme aweme = this.e.LIZLLL;
        if (iIntValue2 > iIntValue) {
            z = true;
        }
        if (C21629519e6.LJJJLIIL(aweme)) {
            f = 0.5507394f;
        } else if (z) {
            f = 0.5625f;
        } else {
            f = 1.3333334f;
        }
        return photosService3.LJIL(f, iIntValue2, iIntValue, i, i2, this.k.getResources().getConfiguration().orientation, view, LJIIIIZZ(this.e.LIZJ.getScaleType()));
    }
}
