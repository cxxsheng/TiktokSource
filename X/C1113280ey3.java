package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ey3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113280ey3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final int i2, final int i3, final int i4, final int i5, final int i6, final Context context, final RemoteViews remoteViews, final String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            WidgetProcessUtil.INSTANCE.LIZ(CollectionsKt__CollectionsJVMKt.listOf(url), new Function1<Map<String, ? extends Bitmap>, Unit>() { // from class: X.0ey4
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Map<String, ? extends Bitmap> map) {
                    Map<String, ? extends Bitmap> p1 = map;
                    Intrinsics.checkNotNullParameter(p1, "p1");
                    try {
                        if (i5 != 0) {
                            Bitmap bitmap = p1.get(url);
                            if (bitmap != null) {
                                RemoteViews remoteViews2 = remoteViews;
                                int i7 = i2;
                                Context context2 = context;
                                int i8 = i3;
                                int i9 = i4;
                                int i10 = i5;
                                WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
                                WidgetProcessUtil.ImageShape imageShape = WidgetProcessUtil.ImageShape.ROUNDRECTANGLE;
                                widgetProcessUtil.getClass();
                                remoteViews2.setImageViewBitmap(i7, WidgetProcessUtil.LIZJ(context2, bitmap, imageShape, i8, i9, i10));
                            }
                        } else {
                            remoteViews.setImageViewBitmap(i2, p1.get(url));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.xia1.ut.MallXiaoMiWidgetUtils$setRemoteImageView$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        int i11 = i6;
                        if (i11 > 0) {
                            remoteViews.setImageViewResource(i2, i11);
                        }
                    }
                    AppWidgetManager.getInstance(context).updateAppWidget(i, remoteViews);
                    return Unit.INSTANCE;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.xia1.ut.mal58", "serem1imv", "java/lang/Exception", ProfileManager.VERSION);
            remoteViews.setImageViewResource(i2, i6);
            AppWidgetManager.getInstance(context).updateAppWidget(i, remoteViews);
        }
    }
}
