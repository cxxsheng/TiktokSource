package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PhotoModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tKG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665210tKG extends AbstractC1664150tIY<C1665230tKI> {
    public final List<PhotoModel> b = new ArrayList();

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 10000;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        return -2;
    }

    @Override // X.AbstractC1663970tIG
    public final void onDestroy() {
    }

    @Override // X.AbstractC1663970tIG
    public final int LJJI() {
        return ((ArrayList) this.b).size();
    }

    @Override // X.AbstractC1663970tIG
    public final void LJJIIJ(AbstractC1664180tIb abstractC1664180tIb) {
        C1665230tKI holder = (C1665230tKI) abstractC1664180tIb;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = false;
        holder.g = false;
        holder.f.setVisibility(8);
        Bitmap bitmap = holder.i;
        if (bitmap != null && !bitmap.isRecycled()) {
            z = true;
        }
        if (z) {
            Bitmap bitmap2 = holder.i;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            holder.i = null;
        }
        holder.e.setImageBitmap(null);
    }

    @Override // X.AbstractC1663970tIG
    public final AbstractC1664180tIb LJJIII(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateViewHolder viewType = ");
        sb.append(0);
        C147P.LIZ("FeedSlidesPhotosPageAdapter", StringBuilderCache.release(sb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11ba, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1665230tKI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.AbstractC1663970tIG
    public final void LJJII(AbstractC1664180tIb abstractC1664180tIb, int i) {
        ImageUrlStruct urlStruct;
        final C1665230tKI holder = (C1665230tKI) abstractC1664180tIb;
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder position = ");
        sb.append(i);
        C147P.LIZ("FeedSlidesPhotosPageAdapter", StringBuilderCache.release(sb));
        List<PhotoModel> list = this.b;
        if (LJJI() > 0) {
            i %= LJJI();
        }
        PhotoModel photoModel = (PhotoModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (LJJI() > 0) {
            LJJI();
        }
        holder.g = true;
        if (photoModel != null) {
            urlStruct = photoModel.getUrlStruct();
        } else {
            urlStruct = null;
        }
        holder.h = urlStruct;
        Context context = holder.d.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageUrlStruct imageUrlStruct = holder.h;
        DummyImageLoadListener dummyImageLoadListener = new DummyImageLoadListener() { // from class: X.0tKH
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                C1665230tKI c1665230tKI = holder;
                if (!c1665230tKI.g) {
                    return;
                }
                c1665230tKI.f.setVisibility(0);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1665230tKI c1665230tKI = holder;
                if (!c1665230tKI.g) {
                    return;
                }
                c1665230tKI.i = bitmap;
                Drawable drawableLIZ = C2293861Ejl.LIZ(bitmap);
                if (drawableLIZ == null) {
                    return;
                }
                holder.e.setImageDrawable(drawableLIZ);
                C1665230tKI c1665230tKI2 = holder;
                ImageUrlStruct imageUrlStruct2 = c1665230tKI2.h;
                if (imageUrlStruct2 != null && (imageUrlStruct2.width == 0 || imageUrlStruct2.height == 0)) {
                    SmartImageView smartImageView = c1665230tKI2.e;
                    Intrinsics.checkNotNullExpressionValue(smartImageView, "access$getMImageIv$p(...)");
                    int intrinsicHeight = drawableLIZ.getIntrinsicHeight();
                    int intrinsicWidth = drawableLIZ.getIntrinsicWidth();
                    int screenWidth = ScreenUtils.getScreenWidth(smartImageView.getContext());
                    int screenHeight = ScreenUtils.getScreenHeight(smartImageView.getContext());
                    if (intrinsicHeight > 0 && intrinsicWidth > 0 && screenWidth > 0) {
                        float f = (intrinsicWidth * 1.0f) / (intrinsicHeight * 1.0f);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                        if (f > 0.5507394f) {
                            screenHeight = (int) (screenWidth / f);
                            scaleType = ImageView.ScaleType.FIT_CENTER;
                        } else {
                            int i2 = (int) (screenHeight * f);
                            if (i2 > screenWidth) {
                                screenWidth = i2;
                            }
                        }
                        smartImageView.setScaleType(scaleType);
                        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                        layoutParams.height = screenHeight;
                        layoutParams.width = screenWidth;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                        layoutParams2.height = -1;
                        layoutParams2.width = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
                        smartImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    }
                }
                holder.f.setVisibility(8);
            }
        };
        if (imageUrlStruct != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(imageUrlStruct.uri, imageUrlStruct.urlList));
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.callerId("slides");
            lightenImageRequestBuilderLoad.loadBitmap(dummyImageLoadListener);
        }
    }
}
