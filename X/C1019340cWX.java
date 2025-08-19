package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019340cWX {
    public static final LightenImageRequestBuilder LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, List<String> list, Boolean bool, Boolean bool2) {
        Object obj;
        Boolean bool3;
        String str;
        Object obj2;
        List<String> list2;
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        try {
            bool3 = Boolean.TRUE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.f.ima64", "gro1sr", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Intrinsics.areEqual(bool, bool3) && !Intrinsics.areEqual(bool2, bool3)) {
            BaseImageUrlModel baseImageUrlModel = lightenImageRequestBuilder.LJJJI;
            if (((baseImageUrlModel == null || (list2 = baseImageUrlModel.LIZ) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) == null) && (list == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null)) || !Intrinsics.areEqual(Uri.parse(str).getQueryParameter("groupon_use_image_sr"), "true")) {
                obj2 = lightenImageRequestBuilder;
            } else {
                lightenImageRequestBuilder.bitmapConfig(Bitmap.Config.ARGB_8888);
                LightenImageRequestBuilder lightenImageRequestBuilder2 = lightenImageRequestBuilder;
                lightenImageRequestBuilder2.LJJIII = new C1664810tJc(32768);
                obj2 = lightenImageRequestBuilder2;
            }
            Result.m1866constructorimpl(obj2);
            obj = obj2;
            if (Result.m1869exceptionOrNullimpl(obj) == null) {
                Intrinsics.checkNotNullExpressionValue(obj, "getOrElse(...)");
                return (LightenImageRequestBuilder) obj;
            }
            return lightenImageRequestBuilder;
        }
        return lightenImageRequestBuilder;
    }
}
