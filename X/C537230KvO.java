package X;

import android.app.Activity;
import android.view.View;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.utils.ZoomAnimationUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537230KvO extends AbstractC535470KsY {
    @Override // X.AbstractC535470KsY
    public final void LIZ(View view, String imageUri) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "aweme://user/header/preview");
        smartRouteBuildRoute.withParam("extra_zoom_info", ZoomAnimationUtils.LIZ(view));
        smartRouteBuildRoute.withParam("uri", new String[]{imageUri});
        smartRouteBuildRoute.withParam("wh_ratio", (UIUtils.getScreenWidth(view.getContext()) * 1.0f) / UIUtils.getScreenHeight(view.getContext()));
        smartRouteBuildRoute.withParam("enable_download_img", false);
        smartRouteBuildRoute.withParam("handle_with_video_avatar", false);
        smartRouteBuildRoute.open();
    }

    public final void LIZIZ(final Activity activity, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        final int i3 = BuildConfig.VERSION_CODE;
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.depend.rifle.ChooseMediaDependImpl$takePhotoOrPickImagesFromHost$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                final Activity activity2 = activity;
                final int i4 = i3;
                final int i5 = i;
                final int i6 = i2;
                execute.asyncService("take_photo_or_pick_images", new IExternalService.ServiceLoadCallback() { // from class: X.0KvA
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onDismiss() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onFailed() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onOK() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        int i7;
                        Intrinsics.checkNotNullParameter(service, "service");
                        IRecordService iRecordServiceRecordService = service.uiService().recordService();
                        Activity activity3 = activity2;
                        int i8 = i4;
                        int i9 = i5;
                        if (i6 == 0) {
                            i7 = 0;
                        } else {
                            i7 = 3;
                        }
                        iRecordServiceRecordService.startRecordAndChooseMediaFromGallery(activity3, i8, i9, 0, 0, i7, null, false);
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
