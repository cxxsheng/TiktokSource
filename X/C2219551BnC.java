package X;

import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.ligo.api.event.ILigoEventListener;
import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219551BnC implements ILigoEventListener {
    public final CopyOnWriteArraySet<String> a = new CopyOnWriteArraySet<>();

    @Override // com.bytedance.android.shopping.api.ligo.api.event.ILigoEventListener
    public void onEvent(LigoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.contains(event.getEventName())) {
            if (event instanceof AbstractC2344841Gjn) {
                ECLogService eCLogService = ECLogService.INSTANCE;
                ECLogService.ECLogger eCLoggerTag = eCLogService.tag("LigoContext");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send event to hybrid: ");
                sb.append(event.getEventName());
                sb.append(' ');
                eCLoggerTag.i(StringBuilderCache.release(sb));
                ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("LigoContext");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("params is: ");
                AbstractC2344841Gjn abstractC2344841Gjn = (AbstractC2344841Gjn) event;
                sb2.append(abstractC2344841Gjn.LIZIZ);
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                ECLiveHybridUtil.enqueueEvent(event.getEventName(), ECHybridGsonUtilKt.toJSONObject(abstractC2344841Gjn.LIZIZ));
                return;
            }
            return;
        }
        ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("LigoContext");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("event ");
        sb3.append(event.getEventName());
        sb3.append(" is not registered for hybrid");
        eCLoggerTag3.d(StringBuilderCache.release(sb3));
    }
}
