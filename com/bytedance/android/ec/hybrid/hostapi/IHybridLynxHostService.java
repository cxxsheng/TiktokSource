package com.bytedance.android.ec.hybrid.hostapi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.DisplayMetrics;
import android.view.View;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.lynx.tasm.ui.image.helper.BigImageDrawingHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IHybridLynxHostService {
    void createPlayViewAndSave(Context context, String str);

    boolean drawBigImage(BigImageDrawingHelper bigImageDrawingHelper, Context context, Canvas canvas, ImageRequest imageRequest, BigImageDrawingHelper.ImageBaseData imageBaseData, DisplayMetrics displayMetrics);

    void enterDetailByMediaWrapper(HashMap<String, Object> map, View view, Context context, String str, String str2, String str3, String str4);

    List<Object> getBehaviorsFromXelemet();

    IHybridLiveBoxView getHybridLiveBoxView(Context context);

    IHybridVideoBoxView getHybridVideoBoxView(Context context, boolean z);

    List<Object> getImageBehaviors(String str, String str2, Map<String, ? extends Object> map, String str3, boolean z);

    void setGylActivityBitmap(Bitmap bitmap, String str);

    void setGylItemViewBitmap(Bitmap bitmap, String str);

    void videoEnterDetailByCover(HashMap<String, Object> map, View view, String str, boolean z);
}
