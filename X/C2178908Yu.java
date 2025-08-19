package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hotspot.searchlegacy.HotSearchTitleTextView;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2178908Yu {
    public static final Map<Integer, Integer> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, Integer.valueOf(R.drawable.__res_0x7f082522)), TuplesKt.to(2, Integer.valueOf(R.drawable.__res_0x7f082524)), TuplesKt.to(3, Integer.valueOf(R.drawable.__res_0x7f08251f)), TuplesKt.to(4, Integer.valueOf(R.drawable.__res_0x7f08251d)), TuplesKt.to(5, Integer.valueOf(R.drawable.__res_0x7f082526)), TuplesKt.to(7, Integer.valueOf(R.drawable.__res_0x7f082521)), TuplesKt.to(8, Integer.valueOf(R.drawable.__res_0x7f08251c)), TuplesKt.to(16, Integer.valueOf(R.drawable.__res_0x7f082525)), TuplesKt.to(17, Integer.valueOf(R.drawable.__res_0x7f08251b)), TuplesKt.to(9, Integer.valueOf(R.drawable.__res_0x7f08251a)), TuplesKt.to(10, Integer.valueOf(R.drawable.__res_0x7f082523)), TuplesKt.to(11, Integer.valueOf(R.drawable.__res_0x7f082527)), TuplesKt.to(12, Integer.valueOf(R.drawable.__res_0x7f082520)), TuplesKt.to(13, Integer.valueOf(R.drawable.__res_0x7f082529)), TuplesKt.to(15, Integer.valueOf(R.drawable.__res_0x7f08251e)), TuplesKt.to(20, Integer.valueOf(R.drawable.__res_0x7f082528)), TuplesKt.to(202, Integer.valueOf(R.drawable.__res_0x7f082546)), TuplesKt.to(203, Integer.valueOf(R.drawable.__res_0x7f082547)), TuplesKt.to(204, Integer.valueOf(R.drawable.__res_0x7f082548)), TuplesKt.to(205, Integer.valueOf(R.drawable.__res_0x7f082545)));

    public static float LIZ(int i) {
        if (ArraysKt___ArraysKt.contains(new Integer[]{5, 7, 8, 9, 11, 12, 13, 15, 16, 17, 202, 203, 204, 205}, Integer.valueOf(i))) {
            return 27.0f;
        }
        if (ArraysKt___ArraysKt.contains(new Integer[]{10}, Integer.valueOf(i))) {
            return 36.0f;
        }
        return 16.0f;
    }

    public static void LIZJ(int i, Context context, TextView textView) {
        Drawable drawable;
        float fLIZ;
        Map<Integer, Integer> map = LIZ;
        if (map.containsKey(Integer.valueOf(i))) {
            Resources resources = context.getResources();
            Integer num = map.get(Integer.valueOf(i));
            Intrinsics.checkNotNull(num);
            drawable = ResourcesCompat.getDrawable(resources, num.intValue(), null);
        } else {
            drawable = null;
        }
        if (LIZ(i) > 0.0f) {
            fLIZ = LIZ(i);
        } else {
            fLIZ = 16.0f;
        }
        if (drawable != null) {
            drawable.setBounds(0, 2, (int) UIUtils.dip2Px(context, fLIZ), ((int) UIUtils.dip2Px(context, 16.0f)) + 2);
        }
        if (textView != null) {
            textView.setCompoundDrawables(null, null, drawable, null);
        }
    }

    public static void LIZIZ(final Context context, final HotSearchTitleTextView hotSearchTitleTextView, final int i, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(str)) {
            if (hotSearchTitleTextView != null) {
                hotSearchTitleTextView.setTag(str);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            lightenImageRequestBuilderLoad.callerId("hotspot_detail_ranking");
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08Yv
                @Override // com.bytedance.lighten.core.listener.DummyImageLoadListener, com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.DummyImageLoadListener, com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    Map<Integer, Integer> map = C2178908Yu.LIZ;
                    C2178908Yu.LIZJ(i, context, hotSearchTitleTextView);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    Map<Integer, Integer> map = C2178908Yu.LIZ;
                    C2178908Yu.LIZJ(i, context, hotSearchTitleTextView);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    String string;
                    Object tag;
                    if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                        TextView textView = hotSearchTitleTextView;
                        if (textView != null && (tag = textView.getTag()) != null) {
                            string = tag.toString();
                        } else {
                            string = null;
                        }
                        if (Intrinsics.areEqual(string, str)) {
                            float fCeil = (float) Math.ceil(((bitmap.getWidth() * 1.0f) / bitmap.getHeight()) * 16.0f);
                            if (fCeil > 0.0f) {
                                BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                                Context context2 = context;
                                bitmapDrawable.setBounds(0, 2, (int) UIUtils.dip2Px(context2, fCeil), ((int) UIUtils.dip2Px(context2, 16.0f)) + 2);
                                TextView textView2 = hotSearchTitleTextView;
                                if (textView2 != null) {
                                    textView2.setCompoundDrawables(null, null, bitmapDrawable, null);
                                    return;
                                }
                                return;
                            }
                            Map<Integer, Integer> map = C2178908Yu.LIZ;
                            C2178908Yu.LIZJ(i, context, hotSearchTitleTextView);
                            return;
                        }
                        return;
                    }
                    Map<Integer, Integer> map2 = C2178908Yu.LIZ;
                    C2178908Yu.LIZJ(i, context, hotSearchTitleTextView);
                }
            });
            return;
        }
        LIZJ(i, context, hotSearchTitleTextView);
    }
}
