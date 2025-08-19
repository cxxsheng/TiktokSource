package X;

import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService;
import com.bytedance.android.livesdk.interactivity.imagerecognition.util.ImageRecognitionUtil;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624490sGa extends AbstractC1410990miE<C1624500sGb, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strLIZJ;
        C1624500sGb params = (C1624500sGb) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        Integer numLIZJ = params.LIZJ();
        if (strLIZIZ != null && numLIZJ != null) {
            ImageRecognitionEntry imageRecognitionEntryFrom = ImageRecognitionEntry.Companion.from(strLIZIZ);
            if (numLIZJ.intValue() > 0 && imageRecognitionEntryFrom != null) {
                String strLIZ = params.LIZ();
                if (strLIZ != null) {
                    try {
                        ImageRecognitionUtil imageRecognitionUtil = ImageRecognitionUtil.LIZ;
                        View hybridView = context.getHybridView();
                        imageRecognitionUtil.getClass();
                        strLIZJ = ImageRecognitionUtil.LIZJ(hybridView, strLIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[ImageRecognitionMethod] createBtmToken ");
                        sb.append(strLIZJ);
                        sb.append(" with ");
                        sb.append(strLIZ);
                        C0B0F.LIZIZ(StringBuilderCache.release(sb));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.ima18.js.ima99", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("ImageRecognition", "[ImageRecognitionMethod] createBtmToken failed", e);
                    }
                } else {
                    strLIZJ = null;
                }
                IImageRecognitionService iImageRecognitionService = (IImageRecognitionService) ServiceManager.getService(IImageRecognitionService.class);
                if (iImageRecognitionService != null) {
                    iImageRecognitionService.recognize(numLIZJ.intValue(), imageRecognitionEntryFrom, strLIZJ);
                }
                finishWithSuccess();
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid params. entry=");
        sb2.append(strLIZIZ);
        sb2.append(" scene=");
        sb2.append(numLIZJ);
        C1484260ocP.LIZLLL("ImageRecognitionMethod", StringBuilderCache.release(sb2), false);
        finishWithFailure();
    }
}
