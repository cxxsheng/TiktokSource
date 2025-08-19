package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.ies.ugc.aweme.photos.model.PhotoPreloadAction;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.experiment.C2FeedPhotosPreloadOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BJX, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BJX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity context, Aweme aweme) {
        Object objFirstOrNull;
        PhotoPreloadAction photoPreloadAction;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (((Boolean) C2FeedPhotosPreloadOpt.LIZIZ.getValue()).booleanValue()) {
            int iIntValue = ((Number) C2FeedPhotosPreloadOpt.LIZ.getValue()).intValue();
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        photoPreloadAction = PhotoPreloadAction.FORCE_LOAD;
                    } else {
                        photoPreloadAction = PhotoPreloadAction.PREFETCH_CACHE;
                    }
                } else {
                    photoPreloadAction = PhotoPreloadAction.MAIN_MEMORY;
                }
            } else {
                photoPreloadAction = PhotoPreloadAction.ONLY_DISK;
            }
            PhotosService.LIZIZ.LJJJJJ(context, aweme, photoPreloadAction);
            return;
        }
        List<ImageUrlStruct> list = aweme.images;
        if (list == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(objFirstOrNull);
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.loadBitmap();
    }

    public static void LIZIZ(Activity activity, String str) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1BJY c1bjy = C1BJZ.LIZ;
        if (c1bjy.LIZJ() == 1 && str != null && (listLIZ = c1bjy.LIZ()) != null && listLIZ.contains(str)) {
            if (c1bjy.LIZLLL() == 1) {
                DetailFeedManager.LIZJ(activity);
            }
            long jLIZIZ = c1bjy.LIZIZ();
            if (jLIZIZ > 0) {
                JatoXL.tryCpuBoost(jLIZIZ);
            }
            long jLJI = c1bjy.LJI();
            if (jLJI > 0) {
                JatoXL.tryGpuBoost(jLJI);
            }
            long jLJFF = c1bjy.LJFF();
            if (jLJFF > 0) {
                JatoXL.requestBlockGc(jLJFF);
            }
            long jLJII = c1bjy.LJII();
            if (jLJII > 0) {
                JatoXL.lightJitBlockStart();
                ThreadUtils.LIZJ(jLJII, new Runnable() { // from class: X.1BJa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        JatoXL.lightJitBlockStop();
                    }
                });
            }
        }
    }
}
