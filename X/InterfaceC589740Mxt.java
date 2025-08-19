package X;

import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Mxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC589740Mxt {
    public static final C589730Mxs LIZ = C589730Mxs.LIZ;

    boolean LIZ(String str, String str2, String str3, Function1 function1);

    Map<String, BufferedDiskCache> LIZIZ();

    void LIZJ(SimpleDraweeView simpleDraweeView, List list, Object obj);

    boolean LIZLLL(SimpleDraweeView simpleDraweeView, ControllerListener<? super ImageInfo> controllerListener, String str, String str2, String str3, HashMap<String, Object> map, String str4, Function0<? extends Map<String, ? extends Object>> function0);

    void LJ(List list, Priority priority, String str, String str2, HashMap map, String str3);

    void LJFF(String str, Priority priority, String str2, String str3, HashMap<String, Object> map, boolean z, String str4, Integer num, Integer num2);

    Pair<List<ImageRequest>, Object> prepareImageRequest(String str, String str2, String str3, Function0<? extends Map<String, ? extends Object>> function0);
}
