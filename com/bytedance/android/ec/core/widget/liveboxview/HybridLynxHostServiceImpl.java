package com.bytedance.android.ec.core.widget.liveboxview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.DisplayMetrics;
import android.view.View;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.lynx.tasm.ui.image.helper.BigImageDrawingHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HybridLynxHostServiceImpl implements IHybridLynxHostService {
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public void createPlayViewAndSave(Context context, String roomID) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomID, "roomID");
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public void enterDetailByMediaWrapper(HashMap<String, Object> params, View view, Context context, String mediaType, String liveData, String videoData, String aweme) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public List<Object> getBehaviorsFromXelemet() {
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public IHybridVideoBoxView getHybridVideoBoxView(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public List<Object> getImageBehaviors(String bizTag, String sceneTag, Map<String, ? extends Object> monitorParams, String url, boolean z) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(monitorParams, "monitorParams");
        Intrinsics.checkNotNullParameter(url, "url");
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public void videoEnterDetailByCover(HashMap<String, Object> params, View view, String videoData, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(videoData, "videoData");
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public IHybridLiveBoxView getHybridLiveBoxView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new HybridLiveBoxView(context);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public void setGylActivityBitmap(Bitmap bitmap, String type) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public void setGylItemViewBitmap(Bitmap bitmap, String type) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService
    public boolean drawBigImage(BigImageDrawingHelper bigImageDrawHelper, Context context, Canvas canvas, ImageRequest imageRequest, BigImageDrawingHelper.ImageBaseData imageBaseData, DisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(bigImageDrawHelper, "bigImageDrawHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        return bigImageDrawHelper.drawBigImage(context, canvas, imageRequest, imageBaseData);
    }
}
