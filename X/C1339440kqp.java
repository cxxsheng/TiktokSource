package X;

import android.net.Uri;
import android.os.Looper;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339440kqp {
    public static final void LJ(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0Jba
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    task.invoke();
                }
            });
        } else {
            task.invoke();
        }
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, Integer num) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Map<String, String> mapLJIJ = GuideUseLunaUtils.LIZ.LJIJ(num);
        if (mapLJIJ != null) {
            for (Map.Entry entry : ((HashMap) mapLJIJ).entrySet()) {
                eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, Long l) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Map<String, String> mapLJIJI = GuideUseLunaUtils.LIZ.LJIJI(l);
        if (mapLJIJI != null) {
            for (Map.Entry entry : ((HashMap) mapLJIJI).entrySet()) {
                eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, AnchorInfo anchorInfo) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (anchorInfo != null) {
            try {
                String logExtra = anchorInfo.getLogExtra();
                if (logExtra != null) {
                    new RenamedArrayMap();
                    Object objFromJson = GsonUtil.fromJson(logExtra, (Class<Object>) RenamedArrayMap.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                        eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.mus41", "apanclex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final void LIZLLL(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("log_extra");
            if (queryParameter != null) {
                new RenamedArrayMap();
                Object objFromJson = GsonUtil.fromJson(queryParameter, (Class<Object>) RenamedArrayMap.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                    eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.mus41", "apopurlex", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
