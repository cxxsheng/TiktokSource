package X;

import X.AbstractC1118430f6M;
import X.C1117830f5O;
import X.C441100HBh;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0f5V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117900f5V extends AbstractC1113480eyN {
    public static final C1117900f5V f = new C1117900f5V();
    public static final C1117930f5Y g = new C1117930f5Y();

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return this;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.SEARCH_MIUI_WIDGET;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return WidgetProcessSPHelper.LIZJ().LIZLLL(WidgetProcessSPHelper.State.SEARCH_UPDATE_INTERVAL.getValue(), 600000L);
    }

    @Override // X.InterfaceC464590I3q
    public final void LJIIJJI(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<AbstractC464630I3u> listLJJIIJZLJL = LJJIIJZLJL(key, bundle, new InterfaceC1116160f2h() { // from class: X.0f5X
            @Override // X.InterfaceC1116160f2h
            public final void LIZ(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZIZ(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZJ(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116160f2h
            public final void onCancel() {
            }

            @Override // X.InterfaceC1116160f2h
            public final void onClickClose() {
            }
        });
        if (!listLJJIIJZLJL.isEmpty()) {
            return listLJJIIJZLJL;
        }
        C1112940exV c1112940exV = new C1112940exV();
        c1112940exV.LIZ(key);
        c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f5W
            @Override // X.InterfaceC1117050f48
            public final void LIZ(Bundle bundle2) {
                C1117900f5V.f.LJJIJIIJI("click", "add_pop", "close", null, null, null);
            }

            @Override // X.InterfaceC1117050f48
            public final void LIZIZ(Bundle bundle2) {
                C1117900f5V.f.LJJIJIIJI("show", "add_pop", "", null, null, null);
            }

            @Override // X.InterfaceC1117050f48
            public final void LIZJ(Bundle bundle2) {
                C1117900f5V.f.LJJIJIIJI("click", "add_pop", "confirm", null, null, null);
            }
        };
        return CollectionsKt__CollectionsJVMKt.listOf(new C1117000f43(new C1113350eyA(c1112940exV)));
    }

    @Override // X.InterfaceC464590I3q
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C383510Eu2.LIZIZ(context, intent);
        if (g.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("miui widget onReceive: ");
            sb.append(intent.getAction());
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC464590I3q
    public final void LJIIJ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1117930f5Y c1117930f5Y = g;
        c1117930f5Y.getClass();
        C1117940f5Z c1117940f5Z = c1117930f5Y.LIZ;
        if (c1117940f5Z != null) {
            if (WidgetProcessSPHelper.LIZJ().LIZIZ(WidgetProcessSPHelper.State.SEARCH_ENABLE_UPDATE_BY_CLICKED.getValue(), true)) {
                c1117940f5Z.LIZ.clear();
                C464620I3t.LIZJ(context, bundle, AppWidgetKey.SEARCH_MIUI_WIDGET);
            }
            try {
                Uri uri = Uri.parse(bundle.getString("origin_schema"));
                String string = bundle.getString("click_target");
                if (string != null) {
                    switch (string.hashCode()) {
                        case -354634647:
                            if (string.equals("view_index_0")) {
                                AbstractC1118430f6M.LJFF(uri);
                                AbstractC1118430f6M.LJ(uri, "click_default_word");
                                break;
                            }
                            break;
                        case -354634646:
                            if (string.equals("view_index_1")) {
                                AbstractC1118430f6M.LJFF(uri);
                                AbstractC1118430f6M.LJ(uri, "click_recom_word1");
                                break;
                            }
                            break;
                        case -354634645:
                            if (string.equals("view_index_2")) {
                                AbstractC1118430f6M.LJFF(uri);
                                AbstractC1118430f6M.LJ(uri, "click_recom_word2");
                                break;
                            }
                            break;
                        case -354634644:
                            if (string.equals("view_index_3")) {
                                AbstractC1118430f6M.LJ(uri, "click_watch_hottop");
                                break;
                            }
                            break;
                        case -354634643:
                            if (string.equals("view_index_4")) {
                                AbstractC1118430f6M.LJ(uri, "click_scan");
                                break;
                            }
                            break;
                        case -354634642:
                            if (string.equals("view_index_5")) {
                                AbstractC1118430f6M.LJ(uri, "click_message");
                                break;
                            }
                            break;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.miu.co.bas74", "mviecl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i, Bundle bundle, Uri uri) {
        return super.LJIJ(i, bundle, uri);
    }

    @Override // X.InterfaceC464590I3q
    public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        C383510Eu2.LIZ(context, widgetIds);
    }

    @Override // X.InterfaceC464590I3q
    public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        C383510Eu2.LIZJ(context, widgetIds);
        C1117930f5Y c1117930f5Y = g;
        c1117930f5Y.getClass();
        C1117940f5Z c1117940f5Z = c1117930f5Y.LIZ;
    }

    @Override // X.InterfaceC464590I3q
    public final void LIZJ(Context context, int i, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        C1117930f5Y c1117930f5Y = g;
        c1117930f5Y.getClass();
        if (c1117930f5Y.LIZ != null) {
            WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", "search_widget_delete");
            jSONObject.put("widget_type", AbstractC1118430f6M.LIZLLL());
            jSONObject.put("add_widget_type", AbstractC1118430f6M.LIZJ(String.valueOf(i)));
            jSONObject.put("widget_install_type", "manufacturer");
            widgetProcessUtil.getClass();
            WidgetProcessUtil.LJII("search_widget", jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    @Override // X.InterfaceC464590I3q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r7, android.content.Context r8, android.os.Bundle r9, java.lang.String r10) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "addWidgetType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0f5Y r0 = X.C1117900f5V.g
            r0.getClass()
            X.0f5Z r0 = r0.LIZ
            if (r0 == 0) goto L84
            com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil r5 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil.INSTANCE
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "event_type"
            java.lang.String r0 = "search_widget_create"
            r2.put(r1, r0)
            java.lang.String r1 = "widget_type"
            java.lang.String r0 = X.AbstractC1118430f6M.LIZLLL()
            r2.put(r1, r0)
            int r1 = r10.hashCode()
            r0 = -1500278046(0xffffffffa69392e2, float:-1.0239987E-15)
            java.lang.String r4 = "page_button"
            if (r1 == r0) goto L85
            r0 = 1432595258(0x5563ab3a, float:1.56452845E13)
            if (r1 == r0) goto L8c
            r0 = 1439045137(0x55c61611, float:2.72247596E13)
            if (r1 != r0) goto L94
            java.lang.String r0 = "auto_add"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L94
            java.lang.String r4 = "manual"
        L49:
            X.0HBi r0 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper.LIZJ()
            X.0HBh r3 = r0.LIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = X.AbstractC1118430f6M.LIZLLL()
            r1.append(r0)
            r0 = 95
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.content.ContentValues r0 = r3.LIZIZ
            r0.put(r1, r4)
            r3.LIZ()
            java.lang.String r0 = "add_widget_type"
            r2.put(r0, r4)
            java.lang.String r1 = "widget_install_type"
            java.lang.String r0 = "manufacturer"
            r2.put(r1, r0)
            r5.getClass()
            java.lang.String r0 = "search_widget"
            com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil.LJII(r0, r2)
        L84:
            return
        L85:
            boolean r0 = r10.equals(r4)
            if (r0 != 0) goto L49
            goto L94
        L8c:
            java.lang.String r0 = "auth_pop"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L49
        L94:
            java.lang.String r4 = "default"
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1117900f5V.LJIIIIZZ(int, android.content.Context, android.os.Bundle, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.Integer] */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(final Context context, final AppWidgetKey key, final int i, Bundle bundle) throws JSONException {
        int iIntValue;
        long jLongValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widgetId = ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        widgetProcessUtil.getClass();
        WidgetProcessUtil.LJIIIIZZ("SearchMiuiWidgetAction", strRelease);
        if (key == AppWidgetKey.SEARCH_MIUI_WIDGET) {
            String packageName = context.getPackageName();
            C1117930f5Y c1117930f5Y = g;
            if (c1117930f5Y.LIZ != null) {
                CallScope callScope = new CallScope();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Integer.valueOf(R.layout.__res_0x7f0d005c);
                }
                iIntValue = ((Number) callScope.getCallResult().value).intValue();
            } else {
                iIntValue = 0;
            }
            final RemoteViews remoteViews = new RemoteViews(packageName, iIntValue);
            final C1117940f5Z c1117940f5Z = c1117930f5Y.LIZ;
            if (c1117940f5Z != null) {
                c1117940f5Z.LJI(context, remoteViews, key, i, 3, null, null);
                c1117940f5Z.LJI(context, remoteViews, key, i, 4, null, null);
                c1117940f5Z.LJI(context, remoteViews, key, i, 5, null, null);
                if (C1117830f5O.LIZ()) {
                    c1117940f5Z.LIZIZ(i, context, remoteViews, key);
                    return remoteViews;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = c1117940f5Z.LIZ.get(String.valueOf(i));
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jCurrentTimeMillis - jLongValue > 9000) {
                    c1117940f5Z.LIZ.put(String.valueOf(i), Long.valueOf(jCurrentTimeMillis));
                    final Function1<SuggestWordResponse, Unit> function1 = new Function1<SuggestWordResponse, Unit>() { // from class: com.ss.android.ugc.aweme.search.widget.miuiwidget.core.BaseSearchWidgetReceiverManager$refreshWidget$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SuggestWordResponse suggestWordResponse) throws JSONException {
                            TypeWords typeWords;
                            int size;
                            List<Word> listLIZLLL;
                            List<Word> listLIZLLL2;
                            List<Word> listLIZLLL3;
                            List<Word> listLIZLLL4;
                            String jSONString;
                            List<Word> listLIZLLL5;
                            List<TypeWords> listLIZ;
                            List<Word> listLIZLLL6;
                            SuggestWordResponse suggestWordResponse2 = suggestWordResponse;
                            Integer numValueOf = null;
                            if (suggestWordResponse2 != null && (listLIZ = suggestWordResponse2.LIZ()) != null) {
                                typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
                                if (typeWords != null && (listLIZLLL6 = typeWords.LIZLLL()) != null) {
                                    for (Word word : listLIZLLL6) {
                                        word.setImprId(suggestWordResponse2.LIZJ());
                                        word.setRequestId(suggestWordResponse2.LIZJ());
                                    }
                                }
                            } else {
                                typeWords = null;
                            }
                            if (C1117830f5O.LIZ()) {
                                c1117940f5Z.LIZIZ(i, context, remoteViews, key);
                            } else {
                                if (typeWords != null && (listLIZLLL5 = typeWords.LIZLLL()) != null) {
                                    size = listLIZLLL5.size();
                                } else {
                                    size = 0;
                                }
                                String str = "";
                                if (size >= 3) {
                                    C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
                                    String value = WidgetProcessSPHelper.State.SEARCH_WIDGET_GUESS_WORDS_CACHE.getValue();
                                    if (typeWords != null && (jSONString = FormatExtensionKtKt.toJSONString(typeWords)) != null) {
                                        str = jSONString;
                                    }
                                    c441100HBhLIZ.LIZIZ.put(value, str);
                                    c441100HBhLIZ.LIZ();
                                    if (typeWords != null && (listLIZLLL4 = typeWords.LIZLLL()) != null) {
                                        AbstractC1118430f6M abstractC1118430f6M = c1117940f5Z;
                                        Context context2 = context;
                                        RemoteViews remoteViews2 = remoteViews;
                                        AppWidgetKey appWidgetKey = key;
                                        int i2 = i;
                                        int i3 = 0;
                                        for (Object obj : listLIZLLL4) {
                                            int i4 = i3 + 1;
                                            if (i3 < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            abstractC1118430f6M.LJI(context2, remoteViews2, appWidgetKey, i2, i3, (Word) obj, typeWords);
                                            i3 = i4;
                                        }
                                    }
                                    AbstractC1118430f6M abstractC1118430f6M2 = c1117940f5Z;
                                    Context context3 = context;
                                    RemoteViews remoteViews3 = remoteViews;
                                    int i5 = i;
                                    abstractC1118430f6M2.getClass();
                                    AbstractC1118430f6M.LIZ(i5, context3, remoteViews3, false);
                                } else {
                                    try {
                                        TypeWords typeWords2 = (TypeWords) new GsonBuilder().create().fromJson(WidgetProcessSPHelper.LIZJ().LJ(WidgetProcessSPHelper.State.SEARCH_WIDGET_GUESS_WORDS_CACHE.getValue(), ""), TypeWords.class);
                                        if (typeWords2 != null && (listLIZLLL = typeWords2.LIZLLL()) != null && listLIZLLL.size() >= 3) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("猜搜词数量<3个使用上次数据");
                                            if (typeWords2 != null && (listLIZLLL3 = typeWords2.LIZLLL()) != null) {
                                                numValueOf = Integer.valueOf(listLIZLLL3.size());
                                            }
                                            sb2.append(numValueOf);
                                            StringBuilderCache.release(sb2);
                                            if (typeWords2 != null && (listLIZLLL2 = typeWords2.LIZLLL()) != null) {
                                                AbstractC1118430f6M abstractC1118430f6M3 = c1117940f5Z;
                                                Context context4 = context;
                                                RemoteViews remoteViews4 = remoteViews;
                                                AppWidgetKey appWidgetKey2 = key;
                                                int i6 = i;
                                                int i7 = 0;
                                                for (Object obj2 : listLIZLLL2) {
                                                    int i8 = i7 + 1;
                                                    if (i7 < 0) {
                                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                    }
                                                    abstractC1118430f6M3.LJI(context4, remoteViews4, appWidgetKey2, i6, i7, (Word) obj2, typeWords);
                                                    i7 = i8;
                                                }
                                            }
                                            AbstractC1118430f6M abstractC1118430f6M4 = c1117940f5Z;
                                            Context context5 = context;
                                            RemoteViews remoteViews5 = remoteViews;
                                            int i9 = i;
                                            abstractC1118430f6M4.getClass();
                                            AbstractC1118430f6M.LIZ(i9, context5, remoteViews5, false);
                                        } else {
                                            c1117940f5Z.LIZIZ(i, context, remoteViews, key);
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.miu.co.BaseSearchWidgetReceiverManager$refreshWidget$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                        c1117940f5Z.LIZIZ(i, context, remoteViews, key);
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0ey7
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ int a = 3;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SuggestWordResponse suggestWordResponse;
                            int i2 = this.a;
                            HashMap map = new HashMap();
                            WidgetProcessUtil.INSTANCE.getClass();
                            Map mapLIZLLL = WidgetProcessUtil.LIZLLL();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("count", String.valueOf(i2));
                            linkedHashMap.put("business_id", "30118");
                            linkedHashMap.put("teen_mode", String.valueOf(0));
                            linkedHashMap.putAll(mapLIZLLL);
                            try {
                                suggestWordResponse = (SuggestWordResponse) new Gson().fromJson(NetworkClient.getDefault().get(ToolUtils.LIZJ("https://tsearch.amemv.com/api/suggest_words/", linkedHashMap), map, new NetworkClient.ReqContext()), SuggestWordResponse.class);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.miu.n.sea231", "gwidsug1wor1", "java/lang/Exception", ProfileManager.VERSION);
                                suggestWordResponse = null;
                            }
                            function1.invoke(suggestWordResponse);
                        }
                    }));
                    return remoteViews;
                }
            }
            return null;
        }
        super.LJIJJ(context, key, i, bundle);
        return null;
    }
}
