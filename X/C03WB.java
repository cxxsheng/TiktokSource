package X;

import Y.AConsumerS89S0100000_1;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.slides.api.SlidesPhotosMultiBitrateApi;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesPhotosMultiBitrateParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;

/* renamed from: X.03WB, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WB {
    public static final Map<Integer, C03W7> LIZ = new LinkedHashMap();
    public static final List<String> LIZIZ = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Context context, Aweme aweme, Function1 function1) {
        LifecycleOwner lifecycleOwner;
        if (aweme != null) {
            List<String> list = LIZIZ;
            synchronized (list) {
                if (CollectionsKt___CollectionsKt.contains(list, aweme.getAid())) {
                    return;
                }
                String aid = aweme.getAid();
                if (aid != null) {
                    ((ArrayList) list).add(aid);
                }
                SlidesPhotosMultiBitrateApi slidesPhotosMultiBitrateApi = SlidesPhotosMultiBitrateApi.LIZ;
                SlidesPhotosMultiBitrateParam slidesPhotosMultiBitrateParam = new SlidesPhotosMultiBitrateParam();
                slidesPhotosMultiBitrateParam.awemeId(aweme.getAid());
                slidesPhotosMultiBitrateParam.authToken(aweme.authenticationToken);
                slidesPhotosMultiBitrateParam.direction(0);
                slidesPhotosMultiBitrateParam.nextCursor(0);
                Disposable disposableSubscribe = slidesPhotosMultiBitrateApi.getPhotosMultiBitrateList(slidesPhotosMultiBitrateParam).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(new ALambdaS474S0200000_1(aweme, (Aweme) function1, (Function1<? super Boolean, Unit>) 7), 4), new AConsumerS89S0100000_1(new ALambdaS474S0200000_1(function1, (Function1<? super Boolean, Unit>) aweme, (Aweme) 8), 4));
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && !(context instanceof Application)) {
                    Map<Integer, C03W7> map = LIZ;
                    C03W7 c03w7 = (C03W7) ((LinkedHashMap) map).get(Integer.valueOf(lifecycleOwner.hashCode()));
                    if (c03w7 == null) {
                        c03w7 = new C03W7(lifecycleOwner, new CompositeDisposable(), map);
                    }
                    c03w7.b.add(disposableSubscribe);
                    map.put(Integer.valueOf(lifecycleOwner.hashCode()), c03w7);
                }
            }
        }
    }
}
