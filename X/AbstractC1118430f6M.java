package X;

import android.content.Context;
import android.net.Uri;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.widget.helper.ViewPosition;
import com.ss.android.ugc.aweme.search.widget.helper.ViewType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0f6M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1118430f6M {
    public final HashMap<String, Long> LIZ = new HashMap<>();
    public final Map<Integer, Pair<Integer, ViewType>> LIZIZ;

    public static String LIZLLL() {
        return AppWidgetKey.SEARCH_MIUI_WIDGET.getValue();
    }

    public AbstractC1118430f6M() {
        Integer numValueOf = Integer.valueOf(R.id.gd);
        ViewPosition viewPosition = ViewPosition.TOP_WORD;
        Integer numValueOf2 = Integer.valueOf(viewPosition.getPos());
        ViewType viewType = ViewType.SEARCH;
        Integer numValueOf3 = Integer.valueOf(R.id.gg);
        ViewPosition viewPosition2 = ViewPosition.LEFT_WORD;
        Integer numValueOf4 = Integer.valueOf(R.id.f9);
        Integer numValueOf5 = Integer.valueOf(viewPosition.getPos());
        ViewType viewType2 = ViewType.Text;
        this.LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf, new Pair(numValueOf2, viewType)), TuplesKt.to(Integer.valueOf(R.id.ge), new Pair(Integer.valueOf(viewPosition.getPos()), viewType)), TuplesKt.to(Integer.valueOf(R.id.f7), new Pair(Integer.valueOf(viewPosition.getPos()), viewType)), TuplesKt.to(Integer.valueOf(R.id.f8), new Pair(Integer.valueOf(viewPosition.getPos()), viewType)), TuplesKt.to(numValueOf3, new Pair(Integer.valueOf(viewPosition2.getPos()), viewType)), TuplesKt.to(Integer.valueOf(R.id.gt), new Pair(2, viewType)), TuplesKt.to(numValueOf4, new Pair(numValueOf5, viewType2)), TuplesKt.to(Integer.valueOf(R.id.f__res_0x7f0a011f), new Pair(Integer.valueOf(viewPosition2.getPos()), viewType2)), TuplesKt.to(Integer.valueOf(R.id.f__res_0x7f0a0122), new Pair(Integer.valueOf(ViewPosition.RIGHT_WORD.getPos()), viewType2)), TuplesKt.to(Integer.valueOf(R.id.f3), new Pair(Integer.valueOf(ViewPosition.HOT.getPos()), ViewType.HOT)), TuplesKt.to(Integer.valueOf(R.id.gu), new Pair(Integer.valueOf(ViewPosition.SCAN.getPos()), ViewType.SCAN)), TuplesKt.to(Integer.valueOf(R.id.gh), new Pair(Integer.valueOf(ViewPosition.MESSAGE.getPos()), ViewType.MESSAGE)));
    }

    public static String LIZJ(String str) {
        C441110HBi c441110HBiLIZJ = WidgetProcessSPHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL());
        sb.append('_');
        sb.append(str);
        return c441110HBiLIZJ.LJ(StringBuilderCache.release(sb), "manual");
    }

    public static void LJFF(Uri uri) throws JSONException {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        String queryParameter5 = null;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("words_content");
        } else {
            queryParameter = null;
        }
        jSONObject.put("words_content", queryParameter);
        if (uri != null) {
            queryParameter2 = uri.getQueryParameter("words_position");
        } else {
            queryParameter2 = null;
        }
        jSONObject.put("words_position", queryParameter2);
        if (uri != null) {
            queryParameter3 = uri.getQueryParameter("group_id");
        } else {
            queryParameter3 = null;
        }
        jSONObject.put("group_id", queryParameter3);
        if (uri != null) {
            queryParameter4 = uri.getQueryParameter("impr_id");
        } else {
            queryParameter4 = null;
        }
        jSONObject.put("impr_id", queryParameter4);
        if (uri != null) {
            queryParameter5 = uri.getQueryParameter("impr_id");
        }
        jSONObject.put("request_id", queryParameter5);
        jSONObject.put("words_source", "widget_search_box");
        jSONObject.put("widget_install_type", "manufacturer");
        widgetProcessUtil.getClass();
        WidgetProcessUtil.LJII("trending_words_click", jSONObject);
    }

    public static void LJ(Uri uri, String str) throws JSONException {
        String queryParameter;
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", "search_widget_click");
        jSONObject.put("widget_type", LIZLLL());
        jSONObject.put("widget_click_type", str);
        if (uri != null) {
            queryParameter = uri.getQueryParameter("widget_id");
        } else {
            queryParameter = null;
        }
        jSONObject.put("add_widget_type", LIZJ(String.valueOf(queryParameter)));
        jSONObject.put("widget_install_type", "manufacturer");
        widgetProcessUtil.getClass();
        WidgetProcessUtil.LJII("search_widget", jSONObject);
    }

    public final void LIZIZ(int i, Context context, RemoteViews remoteViews, AppWidgetKey key) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        Intrinsics.checkNotNullParameter(key, "key");
        LJI(context, remoteViews, key, i, 0, null, null);
        LIZ(i, context, remoteViews, true);
    }

    public static void LIZ(int i, Context context, RemoteViews remoteViews, boolean z) {
        if (z) {
            String string = context.getString(R.string.__res_0x7f110057);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            remoteViews.setTextColor(R.id.f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0613e5));
            remoteViews.setTextViewText(R.id.f9, string);
            remoteViews.setViewVisibility(R.id.fz, 8);
            remoteViews.setViewVisibility(R.id.fy, 0);
        } else {
            remoteViews.setTextColor(R.id.f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0600cb));
            remoteViews.setViewVisibility(R.id.fz, 0);
            remoteViews.setViewVisibility(R.id.fy, 8);
        }
        C464620I3t.LJ(i, remoteViews, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.content.Context r30, android.widget.RemoteViews r31, com.example.ug.explore.api.widget.AppWidgetKey r32, int r33, int r34, com.ss.android.ugc.aweme.discover.model.suggest.Word r35, com.ss.android.ugc.aweme.discover.model.suggest.TypeWords r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1118430f6M.LJI(android.content.Context, android.widget.RemoteViews, com.example.ug.explore.api.widget.AppWidgetKey, int, int, com.ss.android.ugc.aweme.discover.model.suggest.Word, com.ss.android.ugc.aweme.discover.model.suggest.TypeWords):void");
    }
}
