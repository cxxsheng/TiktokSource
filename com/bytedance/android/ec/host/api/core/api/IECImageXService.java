package com.bytedance.android.ec.host.api.core.api;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IECImageXService {

    public static final class DefaultImpls {
    }

    boolean bindByImageX(GenericDraweeView genericDraweeView, ControllerListener<? super ImageInfo> controllerListener, String str, String str2, String str3, HashMap<String, Object> map, String str4);

    boolean bindByImageX(GenericDraweeView genericDraweeView, ControllerListener<? super ImageInfo> controllerListener, String str, String str2, String str3, HashMap<String, Object> map, String str4, Function0<? extends Map<String, ? extends Object>> function0);

    void bindImageByRequest(GenericDraweeView genericDraweeView, List<? extends ImageRequest> list, ImageRequest imageRequest, Object obj);

    boolean bindImageXWithSize(GenericDraweeView genericDraweeView, ControllerListener<? super ImageInfo> controllerListener, String str, String str2, String str3, Integer num, Integer num2, HashMap<String, Object> map, String str4, Function0<? extends Map<String, ? extends Object>> function0);

    boolean downloadByImageX(String str, String str2, String str3, Integer num, Integer num2, Postprocessor postprocessor, Function1<? super Bitmap, Unit> function1);

    void initFirstScreenImageRecord();

    void preloadImage(String str, Priority priority, String str2, String str3, HashMap<String, Object> map, boolean z, String str4, BaseRequestListener baseRequestListener, Integer num, Integer num2);

    void preloadImages(JSONObject jSONObject, JSONObject jSONObject2, ImagePreloadConfig imagePreloadConfig);

    Pair<List<ImageRequest>, Object> prepareImageRequest(String str, String str2, String str3, Function0<? extends Map<String, ? extends Object>> function0);

    Object provideImageCallerContext(String str, String str2);

    ISlcImageLoaderHook provideSlcImageHook();

    void recordFirstScreenEnd(boolean z);

    void saveFirstScreenImageSet(Context context);

    void savePreloadConfig(ImagePreloadConfig imagePreloadConfig);

    String transformImageUrl(String str, String str2, String str3);

    void urlPreConnect(String str);
}
