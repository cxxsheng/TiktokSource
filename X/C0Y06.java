package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.search.components.monitor.ChannelLogHandler;
import com.ss.android.ugc.aweme.search.pipeline.event.SearchParamsTools;
import com.ss.android.ugc.aweme.search.utils.channellog.handler.AnchorEntranceEventLogHandler;
import com.ss.android.ugc.aweme.search.utils.channellog.handler.CommonChannelLogHandler;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "收敛逻辑存在一些问题并且通道化完成后作用不大，弃用")
/* renamed from: X.0Y06, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y06 implements C0Y0O, C0Y0A {
    public static final C0Y06 LIZ;

    static {
        C0Y06 c0y06 = new C0Y06();
        LIZ = c0y06;
        C0Y0B c0y0b = C0Y0B.LIZJ;
        c0y0b.getClass();
        c0y0b.LIZIZ.add(c0y06);
    }

    public static void LJ(ChannelLogHandler channelLogHandler) {
        Intrinsics.checkNotNullParameter(channelLogHandler, "channelLogHandler");
        C0Y0B.LIZJ.LIZIZ(channelLogHandler, null);
    }

    @Override // X.C0Y0A
    public final boolean LIZ(Activity destActivity) {
        boolean z;
        Intrinsics.checkNotNullParameter(destActivity, "destActivity");
        String stringExtra = destActivity.getIntent().getStringExtra("search_params");
        if (stringExtra != null && stringExtra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static void LIZLLL(Activity activity, AnchorEntranceEventLogHandler channelLogHandler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channelLogHandler, "channelLogHandler");
        C0Y0B.LIZJ.LIZIZ(channelLogHandler, activity);
    }

    @Override // X.C0Y0A
    public final void LIZJ(ParamsBundle paramsBundle, Activity destActivity) {
        Intrinsics.checkNotNullParameter(destActivity, "destActivity");
        if (paramsBundle != null && paramsBundle.get("channel_log_handler") == null) {
            Pair[] pairArr = new Pair[1];
            String stringExtra = destActivity.getIntent().getStringExtra("search_params");
            if (stringExtra == null) {
                stringExtra = "";
            }
            pairArr[0] = TuplesKt.to("search_params", stringExtra);
            paramsBundle.put("channel_log_handler", (String) new CommonChannelLogHandler(MapsKt__MapsKt.mutableMapOf(pairArr)));
        }
    }

    @Override // X.C0Y0O
    public final Map<String, String> LIZIZ(Activity activity, String eventName, ParamsBundle paramsBundle) {
        Map<String, String> mapHandleLogData;
        String strLJ;
        FragmentActivity fragmentActivity;
        ParamsBundle paramsBundle2;
        ChannelLogHandler channelLogHandler;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String str = null;
        if (activity == null) {
            return null;
        }
        C0Y0B.LIZJ.getClass();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (paramsBundle2 = ((C0Y09) ViewModelProviders.of(fragmentActivity).get(C0Y09.class)).a) != null && (channelLogHandler = (ChannelLogHandler) paramsBundle2.get("channel_log_handler")) != null) {
            mapHandleLogData = channelLogHandler.handleLogData(eventName, paramsBundle);
        } else {
            mapHandleLogData = null;
        }
        if (mapHandleLogData != null) {
            str = mapHandleLogData.get("search_params");
        }
        Aweme aweme = (Aweme) paramsBundle.get(Aweme.class);
        if (str != null && str.length() != 0 && aweme != null && aweme.getDcmInfo() != null && (strLJ = SearchParamsTools.LIZ.LJ(str, aweme.getDcmInfo())) != null) {
            mapHandleLogData.put("search_params", strLJ);
        }
        return mapHandleLogData;
    }
}
