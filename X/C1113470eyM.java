package X;

import O.O;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.gson.BooleanTypeAdapter;
import com.bytedance.android.live.gson.FeedItemTypeAdapter;
import com.bytedance.android.live.gson.RoomTypeAdapter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.GsonBuilder;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.widget.LiveAppWidgetJumpHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113470eyM extends AbstractC1113270ey2 {
    public static final C1113470eyM f = new C1113470eyM();
    public static final String g = "LiveMiuiSmallWidgetAction";

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.LIVE_MIUI_SMALL_WPP_WIDGET;
    }

    public final RemoteViews LJJIJL(Context context, boolean z) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0097);
        if (z) {
            remoteViews.setOnClickPendingIntent(R.id.root_view, LiveAppWidgetJumpHelper.LIZLLL(hashCode(), context, true));
            return remoteViews;
        }
        remoteViews.setOnClickPendingIntent(R.id.root_view, LiveAppWidgetJumpHelper.LJII(hashCode(), context, true));
        return remoteViews;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i, Bundle bundle, Uri uri) {
        int i2;
        String string;
        Bundle bundle2 = new Bundle();
        String str = "";
        if (bundle != null && (string = bundle.getString("show_from", "")) != null) {
            str = string;
        }
        bundle2.putString("shor_from", str);
        if (bundle != null) {
            i2 = bundle.getInt("enter_from");
        } else {
            i2 = 0;
        }
        bundle2.putInt("enter_from", i2);
        return bundle2;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(final Context context, AppWidgetKey key, final int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (key != AppWidgetKey.LIVE_MIUI_SMALL_WPP_WIDGET) {
            WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
            String str = g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key = ");
            sb.append(key);
            sb.append(",is not miui, return");
            String strRelease = StringBuilderCache.release(sb);
            widgetProcessUtil.getClass();
            WidgetProcessUtil.LJIIIIZZ(str, strRelease);
            return null;
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        if (!InstallStatusUtil.LJIIIIZZ(key)) {
            WidgetProcessUtil widgetProcessUtil2 = WidgetProcessUtil.INSTANCE;
            String str2 = g;
            widgetProcessUtil2.getClass();
            WidgetProcessUtil.LJIIIIZZ(str2, "widget not installed, return");
            return null;
        }
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        if (WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.LOGIN_STATE) && !WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.TEEN_MODE) && !WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.GUEST_MODE)) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0f89
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean b = true;

                @Override // java.lang.Runnable
                public final void run() {
                    List<FeedItem> listLIZ;
                    final List<String> urls;
                    WidgetProcessUtil widgetProcessUtil3 = WidgetProcessUtil.INSTANCE;
                    Map<String, String> mapLJFF = WidgetProcessUtil.LJFF();
                    HashMap map = new HashMap();
                    map.putAll(WidgetProcessUtil.LIZLLL());
                    map.put("content_type", "6");
                    map.put("enter_source", "live_widget-live_cover");
                    try {
                        String str3 = NetworkClient.getDefault().get(ToolUtils.LIZJ("https://webcast.amemv.com/webcast/feed/", map), mapLJFF, new NetworkClient.ReqContext());
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
                        gsonBuilder.registerTypeAdapter(Room.class, new RoomTypeAdapter());
                        gsonBuilder.registerTypeAdapter(FeedItem.class, new FeedItemTypeAdapter());
                        Class cls = Boolean.TYPE;
                        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
                        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
                        C422510Gak c422510Gak = (C422510Gak) gsonBuilder.create().fromJson(str3, C422510Gak.class);
                        if (c422510Gak != null && (listLIZ = c422510Gak.LIZ()) != null && !listLIZ.isEmpty()) {
                            C1113470eyM c1113470eyM = C1113470eyM.f;
                            List<FeedItem> listLIZ2 = c422510Gak.LIZ();
                            Intrinsics.checkNotNull(listLIZ2);
                            final Context context2 = context;
                            final int i2 = i;
                            final RemoteViews remoteViews = new RemoteViews(context2.getPackageName(), R.layout.__res_0x7f0d2295);
                            FeedItem feedItem = listLIZ2.get(0);
                            ImageModel imageModelLIZ = C266440APn.LIZ(feedItem);
                            if (imageModelLIZ != null && (urls = imageModelLIZ.getUrls()) != null && (!urls.isEmpty())) {
                                try {
                                    WidgetProcessUtil.INSTANCE.LIZ(urls, new Function1<Map<String, ? extends Bitmap>, Unit>() { // from class: X.0ey5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Unit invoke(Map<String, ? extends Bitmap> map2) {
                                            Map<String, ? extends Bitmap> bitmaps = map2;
                                            Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
                                            try {
                                                Bitmap bitmap = bitmaps.get(CollectionsKt___CollectionsKt.first((List) urls));
                                                if (bitmap != null) {
                                                    RemoteViews remoteViews2 = remoteViews;
                                                    Context context3 = context2;
                                                    WidgetProcessUtil widgetProcessUtil4 = WidgetProcessUtil.INSTANCE;
                                                    WidgetProcessUtil.ImageShape imageShape = WidgetProcessUtil.ImageShape.ROUNDRECTANGLE;
                                                    widgetProcessUtil4.getClass();
                                                    remoteViews2.setImageViewBitmap(R.id.b3, WidgetProcessUtil.LIZJ(context3, bitmap, imageShape, 144, 144, 0));
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.w.LiveMiuiSmallWidgetAction$setRemoteImageView$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                remoteViews.setImageViewResource(R.id.b3, R.drawable.__res_0x7f084347);
                                            }
                                            C464620I3t.LJ(i2, remoteViews, null);
                                            return Unit.INSTANCE;
                                        }
                                    });
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.w.liv402", "serem1imv", "java/lang/Exception", ProfileManager.VERSION);
                                    remoteViews.setImageViewResource(R.id.b3, R.drawable.__res_0x7f084347);
                                    C464620I3t.LJ(i2, remoteViews, null);
                                }
                            }
                            if (C266440APn.LJ(feedItem)) {
                                remoteViews.setViewVisibility(R.id.i5, 0);
                                remoteViews.setViewVisibility(R.id.i1, 8);
                                remoteViews.setOnClickPendingIntent(R.id.root_view, LiveAppWidgetJumpHelper.LJ(context2, c1113470eyM.hashCode(), feedItem, true, false, ""));
                            } else {
                                remoteViews.setViewVisibility(R.id.i5, 8);
                                remoteViews.setViewVisibility(R.id.i1, 0);
                                remoteViews.setOnClickPendingIntent(R.id.root_view, LiveAppWidgetJumpHelper.LJIIIZ(context2, c1113470eyM.hashCode(), true, C266440APn.LIZJ(feedItem)));
                            }
                            remoteViews.setTextViewText(R.id.tv_title, C266440APn.LIZLLL(feedItem));
                            remoteViews.setTextViewText(R.id.w0m, C266440APn.LIZIZ(feedItem));
                            return;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.w.LiveMiuiSmallWidgetAction$getNewRefreshView$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        WidgetProcessUtil widgetProcessUtil4 = WidgetProcessUtil.INSTANCE;
                        WidgetProcessUtil.LJIIIIZZ(C1113470eyM.g, O.C("request error, msg=", e2.getMessage()));
                    }
                    WidgetProcessUtil widgetProcessUtil5 = WidgetProcessUtil.INSTANCE;
                    WidgetProcessUtil.LJIIIIZZ(C1113470eyM.g, "data is null, return empty view");
                    C464620I3t.LJ(i, C1113470eyM.f.LJJIJL(context, this.b), null);
                }
            }));
            return null;
        }
        WidgetProcessUtil widgetProcessUtil3 = WidgetProcessUtil.INSTANCE;
        String str3 = g;
        widgetProcessUtil3.getClass();
        WidgetProcessUtil.LJIIIIZZ(str3, "widget not int condition, return empty view");
        return LJJIJL(context, true);
    }
}
