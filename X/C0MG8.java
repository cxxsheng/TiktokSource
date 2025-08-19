package X;

import android.app.Activity;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIPublishModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MG8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MG8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, List photoList, ShootTogetherContent shootTogetherContent) {
        String styleId;
        StyleInfo styleInfo;
        NewShootTogetherContent newShootTogetherContent;
        String publishSchema;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(photoList, "photoList");
        if (shootTogetherContent != null && (shootTogetherContent instanceof NewShootTogetherContent) && (publishSchema = (newShootTogetherContent = (NewShootTogetherContent) shootTogetherContent).getPublishSchema()) != null && publishSchema.length() != 0) {
            SmartRouter.buildRoute(activity, newShootTogetherContent.getPublishSchema()).open();
            return;
        }
        if (shootTogetherContent != null && (styleInfo = shootTogetherContent.getStyleInfo()) != null) {
            styleId = styleInfo.getStyleId();
        } else {
            styleId = null;
        }
        Creation creation = CreationDslKt.creation(new ALambdaS94S1200000_12("", (String) photoList, (List<String>) C0MG7.LIZIZ(styleId), (AIPublishModel) 13));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(activity, creation, 35));
    }
}
