package X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.live.LiveSmallWidgetCarouselExp;
import com.bytedance.android.ug.expore.widget.live.LiveSmallWidgetProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.ALambdaS117S0101000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113860eyz {
    public static String LIZ = "0";

    public static void LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ = ProfileManager.VERSION;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d2279);
            iLiveOuterServiceLLLLLLIL.LJJIJIL(new ALambdaS117S0101000_13(context, i, 1));
            Intent intent = new Intent(context, iLiveOuterServiceLLLLLLIL.LJLJJL());
            intent.putExtra("appWidgetId", i);
            intent.putExtra("carousel_count", ((C403480Fl9) LiveSmallWidgetCarouselExp.LIZIZ.getValue()).LIZ());
            intent.setData(Uri.parse(intent.toUri(1)));
            remoteViews.setRemoteAdapter(R.id.syt, intent);
            remoteViews.setEmptyView(R.id.syt, R.id.f83);
            Intent intent2 = new Intent(context, (Class<?>) LiveSmallWidgetProvider.class);
            intent2.setAction("com.bytedance.android.ug.expore.widget.live.ITEM_CLICK");
            remoteViews.setPendingIntentTemplate(R.id.syt, PendingIntent.getBroadcast(context, 0, intent2, 167772160));
            C464620I3t.LJ(i, remoteViews, null);
        }
    }
}
