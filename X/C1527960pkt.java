package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.lite.flow.base.dispatch.FlowTaskType;
import com.bytedance.android.anniex.lite.flow.web.AnnieXWebDispatchManager;
import com.bytedance.android.anniex.lite.flow.web.AnnieXWebDispatchManager$dispatchFlow$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0pkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527960pkt {
    public static final void LIZ(Uri uri, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (C1526280piB.LIZ.LIZ(sessionId) == null) {
            AnnieXWebDispatchManager annieXWebDispatchManager = new AnnieXWebDispatchManager(bid, sessionId);
            BuildersKt__Builders_commonKt.launch$default(annieXWebDispatchManager.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXWebDispatchManager$dispatchFlow$1(annieXWebDispatchManager, new C1527980pkv(FlowTaskType.RouterInitTask, bid, sessionId, uri), null), 2, null);
            BuildersKt__Builders_commonKt.launch$default(annieXWebDispatchManager.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXWebDispatchManager$dispatchFlow$1(annieXWebDispatchManager, new C1527980pkv(FlowTaskType.EnginePreloadTask, bid, sessionId, uri), null), 2, null);
        }
    }
}
