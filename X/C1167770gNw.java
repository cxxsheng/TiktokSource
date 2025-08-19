package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167770gNw {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(boolean z) {
        if (z) {
            if (TiktokSkinHelper.isNightMode()) {
                String aiIconSelectedLight = SearchInputBarAiConfig.LIZ().getAiIconSelectedLight();
                if (aiIconSelectedLight != null) {
                    return aiIconSelectedLight;
                }
            } else {
                String aiIconSelected = SearchInputBarAiConfig.LIZ().getAiIconSelected();
                if (aiIconSelected != null) {
                    return aiIconSelected;
                }
            }
            return "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/ic_ai_search_bar_btn_2_select.png";
        }
        if (TiktokSkinHelper.isNightMode()) {
            String aiIconLight = SearchInputBarAiConfig.LIZ().getAiIconLight();
            if (aiIconLight != null) {
                return aiIconLight;
            }
            return "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/ic_ai_search_bar_btn_2_light.png";
        }
        String aiIconDark = SearchInputBarAiConfig.LIZ().getAiIconDark();
        if (aiIconDark != null) {
            return aiIconDark;
        }
        return "https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/ai_search_bar/ic_ai_search_bar_btn_2.png";
    }

    public static void LIZIZ(boolean z, final ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        final Context context = imageView.getContext();
        String strLIZ = LIZ(z);
        if (C601602Gd.LIZJ(strLIZ)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ);
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f083057);
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.08Z6
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    EnsureManager.ensureNotReachHere(th, "ai search bar button image load error");
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Resources resources;
                    BitmapDrawable bitmapDrawable;
                    C1275970jCS.LIZ(bitmap);
                    Context context2 = context;
                    if (context2 != null && (resources = context2.getResources()) != null) {
                        ImageView imageView2 = imageView;
                        if (bitmap != null) {
                            bitmapDrawable = new BitmapDrawable(resources, bitmap);
                        } else {
                            bitmapDrawable = null;
                        }
                        imageView2.setImageDrawable(bitmapDrawable);
                    }
                }
            });
            return;
        }
        EnsureManager.ensureNotReachHere("ai search bar button image url is empty");
    }
}
