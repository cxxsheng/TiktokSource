package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS5S1300100_25;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import m.l.lynx.svs.api.ILynxService;
import org.json.JSONObject;

/* renamed from: X.0flw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1144210flw {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ(Context context, String lynxSchema, JSONObject jSONObject, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        long jAbs = Math.abs(System.currentTimeMillis() - LIZ);
        LIZ = System.currentTimeMillis();
        if (jAbs < 2000) {
            return;
        }
        String strLIZLLL = UGAllLinksManager.INSTANCE.LIZLLL(lynxSchema);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(lynxSchema);
        sb.append(UGAllLinksManager.LIZIZ(strLIZLLL));
        String strRelease = StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(ILynxService.class));
        asyncService.withDialog(context);
        AsyncResult asyncResultExecute = asyncService.execute(new ALambdaS5S1300100_25(strRelease, (String) jCurrentTimeMillis, (long) context, (Context) jSONObject, (JSONObject) function1, (Function1<? super Boolean, Unit>) 0));
        asyncResultExecute.onSuccess(new ALambdaS76S1000000_25(strRelease, 9));
        asyncResultExecute.onFailure(new ALambdaS107S1200000_25(strRelease, (String) context, (Context) function1, (Function1<? super Boolean, Unit>) 11));
    }
}
