package X;

import X.C1117980f5d;
import X.C464620I3t;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117980f5d {
    public static final AppWidgetKey LIZ = AppWidgetKey.FEED_MIUI_WIDGET;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static RemoteViews LJIIIZ(Context context, RemoteViews remoteViews, C1118000f5f data, int i) {
        String strLIZ;
        C968330bCG c968330bCGLIZIZ;
        String strLJ;
        String strLIZIZ;
        String strLIZLLL;
        String strLIZIZ2;
        String strLIZ2;
        C964730b6S c964730b6SLIZLLL;
        String strLIZIZ3;
        C964730b6S c964730b6SLIZLLL2;
        String strLIZ3;
        C964730b6S c964730b6SLIZLLL3;
        String strLIZIZ4;
        String strLJ2;
        String strLJ3;
        C964730b6S c964730b6SLIZLLL4;
        String strLIZ4;
        C964730b6S c964730b6SLIZLLL5;
        String strLIZ5;
        String strLIZJ;
        C409420Fuj c409420FujLIZJ;
        String strLIZJ2;
        C409420Fuj c409420FujLIZJ2;
        String strLIZJ3;
        String strLIZIZ5;
        String strLIZIZ6;
        String strLIZIZ7;
        C968090bBs c968090bBsLIZ;
        String strLIZ6;
        String strLIZ7;
        String strLIZIZ8;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        Intrinsics.checkNotNullParameter(data, "data");
        WidgetProcessUtil.INSTANCE.getClass();
        WidgetProcessUtil.LJIIIIZZ("FeedWidgetUIHelper", "updateRemoteViewsFromData start");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        remoteViews.setImageViewResource(R.id.jdt, Intrinsics.areEqual(data.LJI(), "immersion") ? R.drawable.__res_0x7f081f20 : Intrinsics.areEqual(data.LJI(), "follow_oppo") ? R.drawable.__res_0x7f081f1f : R.drawable.__res_0x7f081f21);
        C1117970f5c c1117970f5c = C1117970f5c.f;
        AppWidgetKey appWidgetKey = LIZ;
        String strLIZIZ9 = data.LIZIZ();
        String str = "snssdk1128:/feed";
        if (strLIZIZ9 == null) {
            strLIZIZ9 = "snssdk1128:/feed";
        }
        int i2 = i;
        remoteViews.setOnClickPendingIntent(R.id.jdt, c1117970f5c.LJIILLIIL(i2, context, appWidgetKey, strLIZIZ9, "feed", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
        List<C1118010f5g> listLJFF = data.LJFF();
        int i3 = 0;
        if (listLJFF != null && !listLJFF.isEmpty()) {
            if (0 == 0) {
                LJIIIIZZ(remoteViews);
                if (Intrinsics.areEqual(data.LJI(), "native")) {
                    remoteViews.setInt(R.id.mo, "setBackgroundResource", R.drawable.__res_0x7f08590e);
                    remoteViews.setInt(R.id.mp, "setBackgroundResource", R.drawable.__res_0x7f08590e);
                    remoteViews.setInt(R.id.mq, "setBackgroundResource", R.drawable.__res_0x7f08590e);
                    remoteViews.setInt(R.id.mr, "setBackgroundResource", R.drawable.__res_0x7f08590e);
                } else {
                    remoteViews.setInt(R.id.mo, "setBackgroundResource", R.drawable.__res_0x7f0801f5);
                    remoteViews.setInt(R.id.mp, "setBackgroundResource", R.drawable.__res_0x7f0801f5);
                    remoteViews.setInt(R.id.mq, "setBackgroundResource", R.drawable.__res_0x7f0801f5);
                    remoteViews.setInt(R.id.mr, "setBackgroundResource", R.drawable.__res_0x7f0801f5);
                }
                int i4 = 0;
                for (Object obj : data.LJFF()) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1118010f5g c1118010f5g = (C1118010f5g) obj;
                    if (StringExtKt.isNotNullOrEmpty(c1118010f5g.LIZ())) {
                        Integer numLJFF = LJFF(i4);
                        if (numLJFF != null) {
                            int iIntValue = numLJFF.intValue();
                            remoteViews.setViewVisibility(iIntValue, i3);
                            remoteViews.setTextViewText(iIntValue, c1118010f5g.LIZ());
                        }
                    } else {
                        Integer numLJFF2 = LJFF(i4);
                        if (numLJFF2 != null) {
                            remoteViews.setViewVisibility(numLJFF2.intValue(), 8);
                        }
                    }
                    String strLIZJ4 = c1118010f5g.LIZJ();
                    if (strLIZJ4 != null) {
                        switch (strLIZJ4.hashCode()) {
                            case -906336856:
                                if (strLIZJ4.equals("search")) {
                                    Integer numLIZJ = LIZJ(i4);
                                    if (numLIZJ != null) {
                                        remoteViews.setImageViewResource(numLIZJ.intValue(), R.drawable.__res_0x7f081f2d);
                                    }
                                    Integer numLJ = LJ(i4);
                                    if (numLJ != null) {
                                        int iIntValue2 = numLJ.intValue();
                                        remoteViews.setTextViewText(iIntValue2, "搜索");
                                        remoteViews.setContentDescription(iIntValue2, "搜索");
                                    }
                                    Integer numLIZLLL = LIZLLL(i4);
                                    if (numLIZLLL != null) {
                                        int iIntValue3 = numLIZLLL.intValue();
                                        String strLIZIZ10 = c1118010f5g.LIZIZ();
                                        if (strLIZIZ10 == null) {
                                            strLIZIZ10 = "snssdk1128://search?enter_from=shortcut_fyp&launch_mode=os_1screen";
                                        }
                                        remoteViews.setOnClickPendingIntent(iIntValue3, C1117970f5c.f.LJIILLIIL(i2, context, LIZ, strLIZIZ10, "search", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            case 3052376:
                                if (strLIZJ4.equals("chat")) {
                                    Integer numLIZJ2 = LIZJ(i4);
                                    if (numLIZJ2 != null) {
                                        remoteViews.setImageViewResource(numLIZJ2.intValue(), R.drawable.__res_0x7f081f22);
                                    }
                                    Integer numLJ2 = LJ(i4);
                                    if (numLJ2 != null) {
                                        int iIntValue4 = numLJ2.intValue();
                                        remoteViews.setTextViewText(iIntValue4, "消息");
                                        remoteViews.setContentDescription(iIntValue4, "消息");
                                    }
                                    Integer numLIZLLL2 = LIZLLL(i4);
                                    if (numLIZLLL2 != null) {
                                        int iIntValue5 = numLIZLLL2.intValue();
                                        String strLIZIZ11 = c1118010f5g.LIZIZ();
                                        if (strLIZIZ11 == null) {
                                            strLIZIZ11 = "snssdk1128://notification?enter_from=shortcut_fyp&launch_mode=os_1screen";
                                        }
                                        remoteViews.setOnClickPendingIntent(iIntValue5, C1117970f5c.f.LJIILLIIL(i2, context, LIZ, strLIZIZ11, "chat", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            case 3343892:
                                if (strLIZJ4.equals("mall")) {
                                    Integer numLIZJ3 = LIZJ(i4);
                                    if (numLIZJ3 != null) {
                                        remoteViews.setImageViewResource(numLIZJ3.intValue(), R.drawable.__res_0x7f081f29);
                                    }
                                    Integer numLJ3 = LJ(i4);
                                    if (numLJ3 != null) {
                                        int iIntValue6 = numLJ3.intValue();
                                        remoteViews.setTextViewText(iIntValue6, "商城");
                                        remoteViews.setContentDescription(iIntValue6, "商城");
                                    }
                                    Integer numLIZLLL3 = LIZLLL(i4);
                                    if (numLIZLLL3 != null) {
                                        int iIntValue7 = numLIZLLL3.intValue();
                                        String strLIZIZ12 = c1118010f5g.LIZIZ();
                                        if (strLIZIZ12 == null) {
                                            strLIZIZ12 = "snssdk1128://mall/xtab?enter_from=shortcut_fyp&launch_mode=os_1screen";
                                        }
                                        remoteViews.setOnClickPendingIntent(iIntValue7, C1117970f5c.f.LJIILLIIL(i2, context, LIZ, strLIZIZ12, "mall", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            case 3446944:
                                if (strLIZJ4.equals("post")) {
                                    Integer numLIZJ4 = LIZJ(i4);
                                    if (numLIZJ4 != null) {
                                        remoteViews.setImageViewResource(numLIZJ4.intValue(), R.drawable.__res_0x7f081f2c);
                                    }
                                    Integer numLJ4 = LJ(i4);
                                    if (numLJ4 != null) {
                                        int iIntValue8 = numLJ4.intValue();
                                        remoteViews.setTextViewText(iIntValue8, "拍摄");
                                        remoteViews.setContentDescription(iIntValue8, "拍摄");
                                    }
                                    Integer numLIZLLL4 = LIZLLL(i4);
                                    if (numLIZLLL4 != null) {
                                        int iIntValue9 = numLIZLLL4.intValue();
                                        String strLIZIZ13 = c1118010f5g.LIZIZ();
                                        if (strLIZIZ13 == null) {
                                            strLIZIZ13 = "snssdk1128://shortcut?toward=record_page&enter_from=shortcut_fyp&launch_mode=os_1screen";
                                        }
                                        remoteViews.setOnClickPendingIntent(iIntValue9, C1117970f5c.f.LJIILLIIL(i2, context, LIZ, strLIZIZ13, "post", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            case 106006350:
                                if (strLIZJ4.equals("order")) {
                                    Integer numLIZJ5 = LIZJ(i4);
                                    if (numLIZJ5 != null) {
                                        remoteViews.setImageViewResource(numLIZJ5.intValue(), R.drawable.__res_0x7f081f2b);
                                    }
                                    Integer numLJ5 = LJ(i4);
                                    if (numLJ5 != null) {
                                        int iIntValue10 = numLJ5.intValue();
                                        remoteViews.setTextViewText(iIntValue10, "我的订单");
                                        remoteViews.setContentDescription(iIntValue10, "我的订单");
                                    }
                                    Integer numLIZLLL5 = LIZLLL(i4);
                                    if (numLIZLLL5 != null) {
                                        int iIntValue11 = numLIZLLL5.intValue();
                                        String strLIZIZ14 = c1118010f5g.LIZIZ();
                                        if (strLIZIZ14 == null) {
                                            strLIZIZ14 = "snssdk1128://mall/xtab?enter_from=shortcut_fyp&force_refresh=1&delivery_type=webcast_lynxview&delivery_value=https%253A%252F%252Flf-webcast-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Fwebcast%252Ffalcon%252Fdouyin%252Fecommerce_orders_douyin%252Fapp_new%252Ftemplate.js%253Fenter_from%253Dshortcut_order%2526tab_id%253D0&order_guide_highlight=1&launch_mode=os_1screen";
                                        }
                                        remoteViews.setOnClickPendingIntent(iIntValue11, C1117970f5c.f.LJIILLIIL(i2, context, LIZ, strLIZIZ14, "order", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                        }
                    }
                    i3 = 0;
                    i4 = i5;
                }
                List<C968350bCI> listLIZ = data.LIZ();
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    Integer numLJ6 = data.LIZ().get(0).LJ();
                    if (numLJ6 != null) {
                        int iIntValue12 = numLJ6.intValue();
                        if (iIntValue12 == 1) {
                            boolean z = true;
                            C968330bCG c968330bCGLIZIZ2 = data.LIZ().get(0).LIZIZ();
                            if (c968330bCGLIZIZ2 == null || (strLIZ = c968330bCGLIZIZ2.LIZ()) == null || strLIZ.length() == 0 || (c968330bCGLIZIZ = data.LIZ().get(0).LIZIZ()) == null || (strLJ = c968330bCGLIZIZ.LJ()) == null || strLJ.length() == 0) {
                                return null;
                            }
                            LJI(R.id.mg, remoteViews);
                            C968330bCG c968330bCGLIZIZ3 = data.LIZ().get(0).LIZIZ();
                            if (c968330bCGLIZIZ3 != null && (strLIZIZ2 = c968330bCGLIZIZ3.LIZIZ()) != null && strLIZIZ2.length() != 0) {
                                z = false;
                            }
                            if (z) {
                                remoteViews.setViewVisibility(R.id.l7, 8);
                            } else {
                                C968330bCG c968330bCGLIZIZ4 = data.LIZ().get(0).LIZIZ();
                                if (c968330bCGLIZIZ4 != null && (strLIZIZ = c968330bCGLIZIZ4.LIZIZ()) != null) {
                                    arrayList.add(strLIZIZ);
                                    linkedHashMap.put(strLIZIZ, Integer.valueOf(R.id.l7));
                                    remoteViews.setViewVisibility(R.id.l7, 0);
                                }
                            }
                            C968330bCG c968330bCGLIZIZ5 = data.LIZ().get(0).LIZIZ();
                            remoteViews.setTextViewText(R.id.mz, c968330bCGLIZIZ5 != null ? c968330bCGLIZIZ5.LIZJ() : null);
                            C968330bCG c968330bCGLIZIZ6 = data.LIZ().get(0).LIZIZ();
                            remoteViews.setTextViewText(R.id._2iy_res_0x7f0ab972, c968330bCGLIZIZ6 != null ? c968330bCGLIZIZ6.LIZ() : null);
                            C968330bCG c968330bCGLIZIZ7 = data.LIZ().get(0).LIZIZ();
                            remoteViews.setTextViewText(R.id.my, c968330bCGLIZIZ7 != null ? c968330bCGLIZIZ7.LJFF() : null);
                            C968330bCG c968330bCGLIZIZ8 = data.LIZ().get(0).LIZIZ();
                            remoteViews.setTextViewText(R.id.mx, c968330bCGLIZIZ8 != null ? c968330bCGLIZIZ8.LJ() : null);
                            C968330bCG c968330bCGLIZIZ9 = data.LIZ().get(0).LIZIZ();
                            if (c968330bCGLIZIZ9 != null && (strLIZLLL = c968330bCGLIZIZ9.LIZLLL()) != null) {
                                str = strLIZLLL;
                            }
                            i2 = i2;
                            remoteViews.setOnClickPendingIntent(R.id.mg, C1117970f5c.f.LJIILLIIL(i2, context, LIZ, str, "coupon", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                            if (Intrinsics.areEqual(data.LJI(), "immersion")) {
                                remoteViews.setInt(R.id.mg, "setBackgroundColor", 0);
                            } else {
                                remoteViews.setInt(R.id.mg, "setBackgroundResource", R.drawable.__res_0x7f0801f1);
                            }
                        } else if (iIntValue12 == 2) {
                            C964730b6S c964730b6SLIZLLL6 = data.LIZ().get(0).LIZLLL();
                            if (c964730b6SLIZLLL6 == null || (strLIZ2 = c964730b6SLIZLLL6.LIZ()) == null || strLIZ2.length() == 0 || (c964730b6SLIZLLL = data.LIZ().get(0).LIZLLL()) == null || (strLIZIZ3 = c964730b6SLIZLLL.LIZIZ()) == null || strLIZIZ3.length() == 0 || (c964730b6SLIZLLL2 = data.LIZ().get(1).LIZLLL()) == null || (strLIZ3 = c964730b6SLIZLLL2.LIZ()) == null || strLIZ3.length() == 0 || (c964730b6SLIZLLL3 = data.LIZ().get(1).LIZLLL()) == null || (strLIZIZ4 = c964730b6SLIZLLL3.LIZIZ()) == null || strLIZIZ4.length() == 0) {
                                return null;
                            }
                            LJI(R.id.ms, remoteViews);
                            C964730b6S c964730b6SLIZLLL7 = data.LIZ().get(0).LIZLLL();
                            if (StringExtKt.isNotNullOrEmpty(c964730b6SLIZLLL7 != null ? c964730b6SLIZLLL7.LIZ() : null) && (c964730b6SLIZLLL5 = data.LIZ().get(0).LIZLLL()) != null && (strLIZ5 = c964730b6SLIZLLL5.LIZ()) != null) {
                                arrayList.add(strLIZ5);
                                linkedHashMap.put(strLIZ5, Integer.valueOf(R.id.mc));
                            }
                            C964730b6S c964730b6SLIZLLL8 = data.LIZ().get(0).LIZLLL();
                            remoteViews.setTextViewText(R.id.m_, c964730b6SLIZLLL8 != null ? c964730b6SLIZLLL8.LIZIZ() : null);
                            C964730b6S c964730b6SLIZLLL9 = data.LIZ().get(0).LIZLLL();
                            remoteViews.setTextViewText(R.id.m__res_0x7f0a0275, c964730b6SLIZLLL9 != null ? c964730b6SLIZLLL9.LIZJ() : null);
                            C964730b6S c964730b6SLIZLLL10 = data.LIZ().get(0).LIZLLL();
                            remoteViews.setContentDescription(R.id.m_, c964730b6SLIZLLL10 != null ? c964730b6SLIZLLL10.LIZIZ() : null);
                            C964730b6S c964730b6SLIZLLL11 = data.LIZ().get(0).LIZLLL();
                            remoteViews.setContentDescription(R.id.m__res_0x7f0a0275, c964730b6SLIZLLL11 != null ? c964730b6SLIZLLL11.LIZJ() : null);
                            C964730b6S c964730b6SLIZLLL12 = data.LIZ().get(0).LIZLLL();
                            if (StringExtKt.isNotNullOrEmpty(c964730b6SLIZLLL12 != null ? c964730b6SLIZLLL12.LIZLLL() : null)) {
                                remoteViews.setViewVisibility(R.id.nb, 0);
                                C964730b6S c964730b6SLIZLLL13 = data.LIZ().get(0).LIZLLL();
                                remoteViews.setTextViewText(R.id.nb, c964730b6SLIZLLL13 != null ? c964730b6SLIZLLL13.LIZLLL() : null);
                            } else {
                                remoteViews.setViewVisibility(R.id.nb, 8);
                            }
                            C964730b6S c964730b6SLIZLLL14 = data.LIZ().get(0).LIZLLL();
                            if (c964730b6SLIZLLL14 == null || (strLJ2 = c964730b6SLIZLLL14.LJ()) == null) {
                                strLJ2 = "snssdk1128:/feed";
                            }
                            C1117970f5c c1117970f5c2 = C1117970f5c.f;
                            AppWidgetKey appWidgetKey2 = LIZ;
                            i2 = i2;
                            remoteViews.setOnClickPendingIntent(R.id.mt, c1117970f5c2.LJIILLIIL(i2, context, appWidgetKey2, strLJ2, "friends", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                            C964730b6S c964730b6SLIZLLL15 = data.LIZ().get(1).LIZLLL();
                            if (StringExtKt.isNotNullOrEmpty(c964730b6SLIZLLL15 != null ? c964730b6SLIZLLL15.LIZ() : null) && (c964730b6SLIZLLL4 = data.LIZ().get(1).LIZLLL()) != null && (strLIZ4 = c964730b6SLIZLLL4.LIZ()) != null) {
                                arrayList.add(strLIZ4);
                                linkedHashMap.put(strLIZ4, Integer.valueOf(R.id.md));
                            }
                            C964730b6S c964730b6SLIZLLL16 = data.LIZ().get(1).LIZLLL();
                            remoteViews.setTextViewText(R.id.m__res_0x7f0a0274, c964730b6SLIZLLL16 != null ? c964730b6SLIZLLL16.LIZIZ() : null);
                            C964730b6S c964730b6SLIZLLL17 = data.LIZ().get(1).LIZLLL();
                            remoteViews.setTextViewText(R.id.na, c964730b6SLIZLLL17 != null ? c964730b6SLIZLLL17.LIZJ() : null);
                            C964730b6S c964730b6SLIZLLL18 = data.LIZ().get(1).LIZLLL();
                            remoteViews.setContentDescription(R.id.m__res_0x7f0a0274, c964730b6SLIZLLL18 != null ? c964730b6SLIZLLL18.LIZIZ() : null);
                            C964730b6S c964730b6SLIZLLL19 = data.LIZ().get(1).LIZLLL();
                            remoteViews.setContentDescription(R.id.na, c964730b6SLIZLLL19 != null ? c964730b6SLIZLLL19.LIZJ() : null);
                            C964730b6S c964730b6SLIZLLL20 = data.LIZ().get(1).LIZLLL();
                            if (StringExtKt.isNotNullOrEmpty(c964730b6SLIZLLL20 != null ? c964730b6SLIZLLL20.LIZLLL() : null)) {
                                remoteViews.setViewVisibility(R.id.nc, 0);
                                C964730b6S c964730b6SLIZLLL21 = data.LIZ().get(1).LIZLLL();
                                remoteViews.setTextViewText(R.id.nc, c964730b6SLIZLLL21 != null ? c964730b6SLIZLLL21.LIZLLL() : null);
                            } else {
                                remoteViews.setViewVisibility(R.id.nc, 8);
                            }
                            C964730b6S c964730b6SLIZLLL22 = data.LIZ().get(1).LIZLLL();
                            if (c964730b6SLIZLLL22 != null && (strLJ3 = c964730b6SLIZLLL22.LJ()) != null) {
                                str = strLJ3;
                            }
                            remoteViews.setOnClickPendingIntent(R.id.mu, c1117970f5c2.LJIILLIIL(i2, context, appWidgetKey2, str, "friends", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                        } else if (iIntValue12 == 4) {
                            C409420Fuj c409420FujLIZJ3 = data.LIZ().get(0).LIZJ();
                            if (c409420FujLIZJ3 == null || (strLIZJ = c409420FujLIZJ3.LIZJ()) == null || strLIZJ.length() == 0 || (c409420FujLIZJ = data.LIZ().get(1).LIZJ()) == null || (strLIZJ2 = c409420FujLIZJ.LIZJ()) == null || strLIZJ2.length() == 0 || (c409420FujLIZJ2 = data.LIZ().get(2).LIZJ()) == null || (strLIZJ3 = c409420FujLIZJ2.LIZJ()) == null || strLIZJ3.length() == 0) {
                                return null;
                            }
                            LJI(R.id.mj, remoteViews);
                            C409420Fuj c409420FujLIZJ4 = data.LIZ().get(0).LIZJ();
                            remoteViews.setTextViewText(R.id.m0, c409420FujLIZJ4 != null ? c409420FujLIZJ4.LIZJ() : null);
                            C409420Fuj c409420FujLIZJ5 = data.LIZ().get(0).LIZJ();
                            remoteViews.setContentDescription(R.id.m0, c409420FujLIZJ5 != null ? c409420FujLIZJ5.LIZJ() : null);
                            C409420Fuj c409420FujLIZJ6 = data.LIZ().get(0).LIZJ();
                            Integer numLIZIZ = LIZIZ(c409420FujLIZJ6 != null ? c409420FujLIZJ6.LIZ() : null);
                            if (numLIZIZ != null) {
                                int iIntValue13 = numLIZIZ.intValue();
                                remoteViews.setViewVisibility(R.id.l9, 0);
                                remoteViews.setImageViewResource(R.id.l9, iIntValue13);
                            } else {
                                remoteViews.setViewVisibility(R.id.l9, 8);
                            }
                            C409420Fuj c409420FujLIZJ7 = data.LIZ().get(0).LIZJ();
                            if (c409420FujLIZJ7 == null || (strLIZIZ5 = c409420FujLIZJ7.LIZIZ()) == null) {
                                strLIZIZ5 = "snssdk1128:/feed";
                            }
                            C1117970f5c c1117970f5c3 = C1117970f5c.f;
                            AppWidgetKey appWidgetKey3 = LIZ;
                            remoteViews.setOnClickPendingIntent(R.id.mk, c1117970f5c3.LJIILLIIL(i2, context, appWidgetKey3, strLIZIZ5, "news_list", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                            C409420Fuj c409420FujLIZJ8 = data.LIZ().get(1).LIZJ();
                            remoteViews.setTextViewText(R.id.m1, c409420FujLIZJ8 != null ? c409420FujLIZJ8.LIZJ() : null);
                            C409420Fuj c409420FujLIZJ9 = data.LIZ().get(1).LIZJ();
                            remoteViews.setContentDescription(R.id.m1, c409420FujLIZJ9 != null ? c409420FujLIZJ9.LIZJ() : null);
                            C409420Fuj c409420FujLIZJ10 = data.LIZ().get(1).LIZJ();
                            Integer numLIZIZ2 = LIZIZ(c409420FujLIZJ10 != null ? c409420FujLIZJ10.LIZ() : null);
                            if (numLIZIZ2 != null) {
                                int iIntValue14 = numLIZIZ2.intValue();
                                remoteViews.setViewVisibility(R.id.l__res_0x7f0a024a, 0);
                                remoteViews.setImageViewResource(R.id.l__res_0x7f0a024a, iIntValue14);
                            } else {
                                remoteViews.setViewVisibility(R.id.l__res_0x7f0a024a, 8);
                            }
                            C409420Fuj c409420FujLIZJ11 = data.LIZ().get(1).LIZJ();
                            if (c409420FujLIZJ11 == null || (strLIZIZ6 = c409420FujLIZJ11.LIZIZ()) == null) {
                                strLIZIZ6 = "snssdk1128:/feed";
                            }
                            i2 = i2;
                            remoteViews.setOnClickPendingIntent(R.id.ml, c1117970f5c3.LJIILLIIL(i2, context, appWidgetKey3, strLIZIZ6, "news_list", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                            C409420Fuj c409420FujLIZJ12 = data.LIZ().get(2).LIZJ();
                            remoteViews.setTextViewText(R.id.m2, c409420FujLIZJ12 != null ? c409420FujLIZJ12.LIZJ() : null);
                            C409420Fuj c409420FujLIZJ13 = data.LIZ().get(2).LIZJ();
                            remoteViews.setContentDescription(R.id.m2, c409420FujLIZJ13 != null ? c409420FujLIZJ13.LIZJ() : null);
                            C409420Fuj c409420FujLIZJ14 = data.LIZ().get(2).LIZJ();
                            Integer numLIZIZ3 = LIZIZ(c409420FujLIZJ14 != null ? c409420FujLIZJ14.LIZ() : null);
                            if (numLIZIZ3 != null) {
                                int iIntValue15 = numLIZIZ3.intValue();
                                remoteViews.setViewVisibility(R.id.l_, 0);
                                remoteViews.setImageViewResource(R.id.l_, iIntValue15);
                            } else {
                                remoteViews.setViewVisibility(R.id.l_, 8);
                            }
                            C409420Fuj c409420FujLIZJ15 = data.LIZ().get(2).LIZJ();
                            if (c409420FujLIZJ15 != null && (strLIZIZ7 = c409420FujLIZJ15.LIZIZ()) != null) {
                                str = strLIZIZ7;
                            }
                            remoteViews.setOnClickPendingIntent(R.id.mm, c1117970f5c3.LJIILLIIL(i2, context, appWidgetKey3, str, "news_list", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                        } else {
                            if (iIntValue12 != 5 || (c968090bBsLIZ = data.LIZ().get(0).LIZ()) == null || (strLIZ6 = c968090bBsLIZ.LIZ()) == null || strLIZ6.length() == 0) {
                                return null;
                            }
                            LJI(R.id.mf, remoteViews);
                            C968090bBs c968090bBsLIZ2 = data.LIZ().get(0).LIZ();
                            if (c968090bBsLIZ2 != null && (strLIZIZ8 = c968090bBsLIZ2.LIZIZ()) != null) {
                                str = strLIZIZ8;
                            }
                            if (Intrinsics.areEqual(data.LJI(), "immersion")) {
                                remoteViews.setViewVisibility(R.id.mf, 8);
                                remoteViews.setOnClickPendingIntent(R.id.rmz, C1117970f5c.f.LJIILLIIL(i2, context, LIZ, str, "activity", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                            } else {
                                C968090bBs c968090bBsLIZ3 = data.LIZ().get(0).LIZ();
                                if (c968090bBsLIZ3 != null && (strLIZ7 = c968090bBsLIZ3.LIZ()) != null) {
                                    arrayList.add(strLIZ7);
                                    linkedHashMap.put(strLIZ7, Integer.valueOf(R.id.l6));
                                    remoteViews.setOnClickPendingIntent(R.id.l6, C1117970f5c.f.LJIILLIIL(i2, context, LIZ, str, "activity", "widget", "fdslh_xiaomi_ug_fyp_dy_zm_cth_gjz_rd", null));
                                }
                            }
                        }
                    }
                } else if (StringExtKt.isNotNullOrEmpty(data.LIZLLL()) || StringExtKt.isNotNullOrEmpty(data.LJ())) {
                    LJI(R.id.mi, remoteViews);
                    if (TiktokSkinHelper.systemNightMode()) {
                        String strLIZLLL2 = data.LIZLLL();
                        if (strLIZLLL2 != null) {
                            arrayList.add(strLIZLLL2);
                            linkedHashMap.put(strLIZLLL2, Integer.valueOf(R.id.l8));
                        }
                    } else {
                        String strLJ4 = data.LJ();
                        if (strLJ4 != null) {
                            arrayList.add(strLJ4);
                            linkedHashMap.put(strLJ4, Integer.valueOf(R.id.l8));
                        }
                    }
                }
                LIZ(arrayList, i2, remoteViews, linkedHashMap);
                WidgetProcessUtil.INSTANCE.getClass();
                WidgetProcessUtil.LJIIIIZZ("FeedWidgetUIHelper", "updateRemoteViewsFromData end");
                return remoteViews;
            }
        }
        return null;
    }

    public static void LJII(RemoteViews remoteViews) {
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        WidgetProcessUtil.INSTANCE.getClass();
        WidgetProcessUtil.LJIIIIZZ("FeedWidgetAction", "setNetWorkError");
    }

    public static void LJIIIIZZ(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.l5, 8);
        remoteViews.setViewVisibility(R.id.l4, 8);
        remoteViews.setViewVisibility(R.id.l4, 0);
    }

    public static Integer LIZJ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return Integer.valueOf(R.id.mb);
                }
                return Integer.valueOf(R.id.ma);
            }
            return Integer.valueOf(R.id.l__res_0x7f0a024d);
        }
        return Integer.valueOf(R.id.l__res_0x7f0a024c);
    }

    public static Integer LIZLLL(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return Integer.valueOf(R.id.mr);
                }
                return Integer.valueOf(R.id.mq);
            }
            return Integer.valueOf(R.id.mp);
        }
        return Integer.valueOf(R.id.mo);
    }

    public static Integer LJ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return Integer.valueOf(R.id.m__res_0x7f0a0272);
                }
                return Integer.valueOf(R.id.m8);
            }
            return Integer.valueOf(R.id.m6);
        }
        return Integer.valueOf(R.id.m4);
    }

    public static Integer LJFF(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return Integer.valueOf(R.id.m9);
                }
                return Integer.valueOf(R.id.m7);
            }
            return Integer.valueOf(R.id.m5);
        }
        return Integer.valueOf(R.id.m3);
    }

    public static Integer LIZIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 1) {
                return Integer.valueOf(R.drawable.__res_0x7f081f23);
            }
            if (num.intValue() == 2) {
                return Integer.valueOf(R.drawable.__res_0x7f081f24);
            }
            if (num.intValue() == 3) {
                return Integer.valueOf(R.drawable.__res_0x7f081f25);
            }
            if (num.intValue() == 4) {
                return Integer.valueOf(R.drawable.__res_0x7f081f26);
            }
            if (num.intValue() == 5) {
                return Integer.valueOf(R.drawable.__res_0x7f081f27);
            }
            if (num.intValue() == 6) {
                return Integer.valueOf(R.drawable.__res_0x7f081f28);
            }
            return null;
        }
        return null;
    }

    public static void LJI(int i, RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.mn, 8);
        remoteViews.setViewVisibility(R.id.mi, 8);
        remoteViews.setViewVisibility(R.id.mf, 8);
        remoteViews.setViewVisibility(R.id.ms, 8);
        remoteViews.setViewVisibility(R.id.mg, 8);
        remoteViews.setViewVisibility(R.id.mj, 8);
        remoteViews.setViewVisibility(i, 0);
    }

    public static void LIZ(final List list, final int i, final RemoteViews remoteViews, final Map map) {
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncLoadBitmap start：url- ");
        sb.append(list);
        sb.append(",  view- ");
        sb.append(map);
        String strRelease = StringBuilderCache.release(sb);
        widgetProcessUtil.getClass();
        WidgetProcessUtil.LJIIIIZZ("FeedWidgetUIHelper", strRelease);
        widgetProcessUtil.LIZ(list, new Function1<Map<String, ? extends Bitmap>, Unit>() { // from class: com.bytedance.android.ug.legacy.material.widget.FeedWidgetUIHelper$asyncLoadBitmap$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Bitmap> map2) {
                Integer num;
                Map<String, ? extends Bitmap> map3 = map2;
                Intrinsics.checkNotNullParameter(map3, "map");
                if (map3.size() != list.size()) {
                    WidgetProcessUtil.INSTANCE.getClass();
                    WidgetProcessUtil.LJIIIIZZ("FeedWidgetUIHelper", "asyncLoadBitmap failed");
                } else {
                    List<String> list2 = list;
                    Map<String, Integer> map4 = map;
                    RemoteViews remoteViews2 = remoteViews;
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (map3.get(next) != null && (num = map4.get(next)) != null) {
                            int iIntValue = num.intValue();
                            Bitmap bitmap = map3.get(next);
                            if (iIntValue == R.id.mc || iIntValue == R.id.md) {
                                Bitmap bitmap2 = map3.get(next);
                                if (bitmap2 != null) {
                                    AppWidgetKey appWidgetKey = C1117980f5d.LIZ;
                                    int iMin = Math.min(bitmap2.getWidth(), bitmap2.getHeight());
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    Paint paint = new Paint();
                                    paint.setAntiAlias(true);
                                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                    paint.setShader(new BitmapShader(bitmap2, tileMode, tileMode));
                                    float f = iMin / 2.0f;
                                    canvas.drawCircle(f, f, f, paint);
                                }
                                bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                            }
                            remoteViews2.setImageViewBitmap(iIntValue, bitmap);
                        }
                    }
                    C464620I3t.LJ(i, remoteViews, null);
                    WidgetProcessUtil.INSTANCE.getClass();
                    WidgetProcessUtil.LJIIIIZZ("FeedWidgetUIHelper", "asyncLoadBitmap end");
                }
                return Unit.INSTANCE;
            }
        });
    }
}
