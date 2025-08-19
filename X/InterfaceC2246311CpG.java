package X;

import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1CpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2246311CpG {
    void LIZ(long j, boolean z, boolean z2, boolean z3, TraceLog traceLog);

    String LIZIZ(InnerPushRequest innerPushRequest);

    void LIZJ(boolean z);

    Map<String, Integer> LIZLLL();

    void LJ(BannerInfo bannerInfo, Function1<? super BannerWindowConfig, Unit> function1);

    void LJFF(C2246341CpJ c2246341CpJ);

    boolean LJI();

    InnerPushMessage LJII(NotificationContent notificationContent, long j, String str);
}
