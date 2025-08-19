package X;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.example.ug.explore.api.experiment.SearchWidgetStyleV2DefaultData;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.example.ug.explore.api.widget.signal.config.SignalInfo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118530f6W {
    public static ConcurrentHashMap LIZ() {
        String leftToolData;
        String midToolData;
        String rightToolData;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        DesktopSignal[] desktopSignalArr = new DesktopSignal[3];
        SearchWidgetStyleV2DefaultData searchWidgetStyleV2DefaultData = C1118700f6n.LIZ;
        SearchWidgetStyleV2DefaultData.ToolEntrance toolEntrance = searchWidgetStyleV2DefaultData.getToolEntrance();
        if (toolEntrance == null || (leftToolData = toolEntrance.getLeftToolData()) == null) {
            leftToolData = "{\"name\":\"photo_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/photo_search.png\",\"widget_shown_title\":\"拍照搜索\",\"landing_page_params\":{\"authority\":\"scan\"}}";
        }
        desktopSignalArr[0] = new DesktopSignal("search_business", new SignalInfo("default", leftToolData));
        SearchWidgetStyleV2DefaultData.ToolEntrance toolEntrance2 = searchWidgetStyleV2DefaultData.getToolEntrance();
        if (toolEntrance2 == null || (midToolData = toolEntrance2.getMidToolData()) == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                midToolData = "{\"name\":\"voice_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/widget_transfer_voice_search.png\",\"widget_shown_title\":\"语音搜索\",\"widget_shown_desc\":\"智能识别语音，便捷搜索\",\"landing_page_params\":{\"authority\":\"voice_search\"}}";
            } else {
                midToolData = "{\"name\":\"translation\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/translation.png\",\"widget_shown_title\":\"词典翻译\",\"landing_page_params\":{\"authority\":\"search\",\"query\":\"翻译\"},\"bind_alasrc\":\"translate\"}";
            }
        }
        desktopSignalArr[1] = new DesktopSignal("search_business", new SignalInfo("default", midToolData));
        SearchWidgetStyleV2DefaultData.ToolEntrance toolEntrance3 = searchWidgetStyleV2DefaultData.getToolEntrance();
        if (toolEntrance3 == null || (rightToolData = toolEntrance3.getRightToolData()) == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                rightToolData = "{\"name\":\"ai_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/ai_search.png\",\"widget_shown_title\":\"AI搜索\",\"widget_shown_desc\":\"AI智能对话，极致搜索体验\",\"landing_page_params\":{\"authority\":\"aigc\"}}";
            } else {
                rightToolData = "{\"name\":\"message\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/message_detail_tips.png\",\"widget_shown_title\":\"消息\",\"landing_page_params\":{\"authority\":\"notification\"}}";
            }
        }
        desktopSignalArr[2] = new DesktopSignal("search_business", new SignalInfo("default", rightToolData));
        final C1118610f6e c1118610f6e = new C1118610f6e(CollectionsKt__CollectionsKt.listOf((Object[]) desktopSignalArr), AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2.getValue());
        concurrentHashMap.put("search_business", new AbstractC1118840f71(c1118610f6e) { // from class: X.0f6z
            public final C1118610f6e LIZ;
            public final String LIZIZ;
            public final String LIZJ;
            public final Object LIZLLL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1118610f6e);
                Intrinsics.checkNotNullParameter(c1118610f6e, "signalStrategyConfigInfo");
                this.LIZ = c1118610f6e;
                this.LIZIZ = "QueueSignalStrategy";
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1118610f6e.LIZ);
                sb.append("_queue_signal_strategy_");
                this.LIZJ = StringBuilderCache.release(sb);
                this.LIZLLL = new Object();
            }

            public final ConcurrentLinkedQueue<DesktopSignal> LIZJ(String str) {
                String str2 = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCurrentDataInfoFromKeva: source: ");
                sb.append(str);
                sb.append(", key: ");
                sb.append(this.LIZJ);
                sb.append(str);
                ALog.i(str2, StringBuilderCache.release(sb));
                Keva keva = C1118320f6B.LIZ;
                Keva keva2 = C1118320f6B.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZJ);
                sb2.append(str);
                String string = keva2.getString(StringBuilderCache.release(sb2), "");
                if (TextUtils.isEmpty(string)) {
                    ALog.i(this.LIZIZ, "QueueSignalStrategyDataInfo is empty, use default data");
                    List<DesktopSignal> list = this.LIZ.LIZIZ;
                    if (list != null) {
                        ConcurrentLinkedQueue<DesktopSignal> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                        concurrentLinkedQueue.addAll(list);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZJ);
                        sb3.append(str);
                        keva2.storeString(StringBuilderCache.release(sb3), GsonProtectorUtils.toJson(new Gson(), concurrentLinkedQueue));
                        return concurrentLinkedQueue;
                    }
                    return new ConcurrentLinkedQueue<>();
                }
                String str3 = this.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("QueueSignalStrategyDataInfo from keva: ");
                sb4.append(string);
                ALog.i(str3, StringBuilderCache.release(sb4));
                try {
                    ConcurrentLinkedQueue<DesktopSignal> concurrentLinkedQueue2 = (ConcurrentLinkedQueue) new Gson().fromJson(string, new TypeToken<ConcurrentLinkedQueue<DesktopSignal>>() { // from class: X.0f72
                    }.getType());
                    if (concurrentLinkedQueue2 == null) {
                        return new ConcurrentLinkedQueue<>();
                    }
                    return concurrentLinkedQueue2;
                } catch (Exception unused) {
                    return new ConcurrentLinkedQueue<>();
                }
            }

            @Override // X.AbstractC1118840f71
            public final List<DesktopSignal> LIZ(String str, String consumerScene) {
                List<DesktopSignal> list;
                Intrinsics.checkNotNullParameter(consumerScene, "consumerScene");
                String str2 = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Retrieving signal infos for consumerScene: ");
                sb.append(consumerScene);
                ALog.i(str2, StringBuilderCache.release(sb));
                synchronized (this.LIZLLL) {
                    list = CollectionsKt___CollectionsKt.toList(LIZJ(str));
                }
                return list;
            }

            @Override // X.AbstractC1118840f71
            public final void LIZIZ(String str, String operationType, List signal, boolean z) {
                boolean z2;
                boolean z3;
                Intrinsics.checkNotNullParameter(signal, "signal");
                Intrinsics.checkNotNullParameter(operationType, "operationType");
                String str2 = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Received operationType: ");
                sb.append(operationType);
                sb.append(" with signals: ");
                sb.append(signal);
                sb.append(", source: ");
                sb.append(str);
                ALog.i(str2, StringBuilderCache.release(sb));
                ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(this.LIZ.LIZJ);
                synchronized (this.LIZLLL) {
                    z2 = true;
                    if (!Intrinsics.areEqual(str, "new") && concurrentLinkedQueue.isEmpty()) {
                        ConcurrentLinkedQueue<DesktopSignal> concurrentLinkedQueueLIZJ = LIZJ(str);
                        if (!concurrentLinkedQueueLIZJ.isEmpty()) {
                            concurrentLinkedQueue.addAll(concurrentLinkedQueueLIZJ);
                            String str3 = this.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Initialized queue with current data: ");
                            sb2.append(concurrentLinkedQueueLIZJ);
                            ALog.i(str3, StringBuilderCache.release(sb2));
                        }
                    }
                }
                String str4 = this.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Before operation, current data: ");
                sb3.append(concurrentLinkedQueue);
                ALog.i(str4, StringBuilderCache.release(sb3));
                if (Intrinsics.areEqual(operationType, "set")) {
                    synchronized (this.LIZLLL) {
                        concurrentLinkedQueue.clear();
                        concurrentLinkedQueue.addAll(signal);
                    }
                } else if (Intrinsics.areEqual(operationType, "update")) {
                    synchronized (this.LIZLLL) {
                        Iterator it = signal.iterator();
                        while (it.hasNext()) {
                            DesktopSignal desktopSignal = (DesktopSignal) it.next();
                            if (!concurrentLinkedQueue.isEmpty()) {
                                concurrentLinkedQueue.poll();
                            }
                            concurrentLinkedQueue.offer(desktopSignal);
                        }
                    }
                } else {
                    String str5 = this.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Unknown operationType: ");
                    sb4.append(operationType);
                    ALog.i(str5, StringBuilderCache.release(sb4));
                }
                String str6 = this.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Update operation: updated queue with signals: ");
                sb5.append(concurrentLinkedQueue);
                ALog.i(str6, StringBuilderCache.release(sb5));
                Keva keva = C1118320f6B.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.LIZJ);
                sb6.append(str);
                keva.storeString(StringBuilderCache.release(sb6), GsonProtectorUtils.toJson(new Gson(), concurrentLinkedQueue));
                keva.storeBoolean("is_installed_by_add_pop", Intrinsics.areEqual(str, "new"));
                Iterator it2 = signal.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (TextUtils.equals(((DesktopSignal) it2.next()).getSignalInfo().getSignalSource(), "from_search_page_net")) {
                            z3 = true;
                            break;
                        }
                    } else {
                        z3 = false;
                        break;
                    }
                }
                if (z) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    Bundle bundle = new Bundle();
                    bundle.putString("refresh_type", "type_task_smart_card");
                    bundle.putBoolean("is_new_widget_added", Intrinsics.areEqual(str, "new"));
                    if (!Intrinsics.areEqual(str, "new") || !z3) {
                        z2 = false;
                    }
                    bundle.putBoolean("force_update_when_default_data", z2);
                    C464620I3t.LIZJ(applicationContext, bundle, appWidgetKeyLIZIZ);
                }
            }
        });
        return concurrentHashMap;
    }
}
