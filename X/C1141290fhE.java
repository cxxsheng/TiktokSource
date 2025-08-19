package X;

import android.graphics.drawable.Animatable;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141290fhE {
    public static void LIZ(final String tag, SimpleDraweeView simpleDraweeView, String str, final Function1 function1) {
        final String str2 = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (simpleDraweeView != null && str2 != null && str2.length() != 0) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            FrescoHelper.bindImage(simpleDraweeView, str2, -1, -1, null, new BaseControllerListener<ImageInfo>() { // from class: X.0fhF
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str3, Throwable th) {
                    String stackTraceString = Log.getStackTraceString(th);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bindImage failed, tag=");
                    sb.append(tag);
                    sb.append(", url=");
                    sb.append(str2);
                    sb.append(", t=");
                    sb.append(stackTraceString);
                    ALog.w("ug_image_manager", StringBuilderCache.release(sb));
                    C1141310fhG.LIZ(tag, str2, stackTraceString, false);
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bindImage success, tag=");
                    sb.append(tag);
                    sb.append(", url=");
                    sb.append(str2);
                    ALog.w("ug_image_manager", StringBuilderCache.release(sb));
                    String tag2 = tag;
                    String url = str2;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    Intrinsics.checkNotNullParameter(tag2, "tag");
                    Intrinsics.checkNotNullParameter(url, "url");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("tag", tag2);
                    eventMapBuilderNewBuilder.appendParam("image_url", url);
                    eventMapBuilderNewBuilder.appendParam("status", 1);
                    eventMapBuilderNewBuilder.appendParam("err_msg", "success");
                    Boolean bool = Boolean.FALSE;
                    eventMapBuilderNewBuilder.appendParam("is_pre_download", bool);
                    eventMapBuilderNewBuilder.appendParam("is_cache_hit", bool);
                    eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_image_file_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lottie.ImageFileMobHelper", "com.ss.android.ugc.aweme.lottie.ImageFileMobHelper", "mobLoadSuccess", "(Ljava/lang/String;Ljava/lang/String;ZJ)V", "0");
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindImage failed, tag=");
        sb.append(tag);
        sb.append(", draweeView=");
        sb.append(simpleDraweeView);
        sb.append(", url=");
        sb.append(str2);
        ALog.w("ug_image_manager", StringBuilderCache.release(sb));
        if (str2 == null) {
            str2 = "";
        }
        C1141310fhG.LIZ(tag, str2, "url is empty", false);
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }
}
