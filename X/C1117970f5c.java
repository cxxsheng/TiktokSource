package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117970f5c extends AbstractC1113270ey2 {
    public static final C1117970f5c f = new C1117970f5c();
    public static final C1117960f5b g = new C398180Fcb() { // from class: X.0f5b
        {
            C1117970f5c c1117970f5c = C1117970f5c.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i, bundle);
            WidgetProcessUtil.INSTANCE.getClass();
            WidgetProcessUtil.LJIIIIZZ("FeedWidgetAction", "onDelete");
            C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
            c441100HBhLIZ.LIZIZ.put(WidgetProcessSPHelper.State.FEED_WIDGET_FIRST_UPDATE.getValue(), "");
            c441100HBhLIZ.LIZ();
        }
    };

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return g;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.FEED_MIUI_WIDGET;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final void LJJI(Context context, Uri uri) {
        HashMap map;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.LJJI(context, uri);
        try {
            C464450I3c.LIZ.getClass();
            String queryParameter = uri.getQueryParameter("widget_click_area");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("brand_ffcs");
            String queryParameter3 = uri.getQueryParameter("template_type");
            String queryParameter4 = uri.getQueryParameter("card_name");
            String queryParameter5 = uri.getQueryParameter(MiPushMessage.KEY_EXTRA);
            if (queryParameter5 != null) {
                try {
                    map = (HashMap) new Gson().fromJson(queryParameter5, new TypeToken<HashMap<String, String>>() { // from class: X.089U
                    }.getType());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.mat.w.FeedWidgetMobHelper", "str2tma", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                map = null;
            }
            C1117990f5e.LIZIZ(queryParameter2, queryParameter3, queryParameter4, queryParameter, map);
            if (Intrinsics.areEqual(queryParameter, "chat")) {
                String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
                C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
                c441100HBhLIZ.LIZIZ.put(WidgetProcessSPHelper.State.FEED_WIDGET_FIRST_CLICK_CHAT.getValue(), str);
                c441100HBhLIZ.LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.w.FeedWidgetAction", "oclwid", "java/lang/Exception", ProfileManager.VERSION);
            WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onClickWidget: ");
            sb.append(e.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            widgetProcessUtil.getClass();
            WidgetProcessUtil.LJIIIIZZ("FeedWidgetAction", strRelease);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014f  */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.RemoteViews LJIJJ(android.content.Context r22, com.example.ug.explore.api.widget.AppWidgetKey r23, int r24, android.os.Bundle r25) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1117970f5c.LJIJJ(android.content.Context, com.example.ug.explore.api.widget.AppWidgetKey, int, android.os.Bundle):android.widget.RemoteViews");
    }
}
