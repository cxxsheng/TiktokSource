package X;

import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0CgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractViewOnClickListenerC324150CgU implements View.OnClickListener {
    public static final Map<String, Long> e;
    public static final long f;
    public final String a;
    public final long b;
    public long c;
    public final long d;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractViewOnClickListenerC324150CgU() {
        this(null, 0 == true ? 1 : 0, 3);
    }

    public abstract void LIZ(View view);

    static {
        new Object() { // from class: X.0CQ5
        };
        e = new LinkedHashMap();
        f = ECSettingKeys.getEC_CLIENT_CLICK_INTERVAL_TIME();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long jLongValue;
        ViewEventTracker.onViewClick(view);
        String str = this.a;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Map<String, Long> map = e;
            Long l = (Long) ((LinkedHashMap) map).get(str);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            long j = jUptimeMillis - jLongValue;
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("FreqLimitClickListener");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canBindClick bindKey=");
            sb.append(this.a);
            sb.append(", nowTime=");
            sb.append(jUptimeMillis);
            sb.append(", lastClickTime=");
            sb.append(jLongValue);
            sb.append(", duration=");
            sb.append(j);
            sb.append(", bindKeyClickDisableDuration=");
            sb.append(this.d);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            if (j > this.d) {
                map.put(str, Long.valueOf(jUptimeMillis));
            } else {
                return;
            }
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        long j2 = jUptimeMillis2 - this.c;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("FreqLimitClickListener");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canClick nowTime=");
        sb2.append(jUptimeMillis2);
        sb2.append(", lastClickTime=");
        sb2.append(this.c);
        sb2.append(", duration=");
        sb2.append(j2);
        sb2.append(", clickDisableDuration=");
        sb2.append(this.b);
        eCLoggerTag2.d(StringBuilderCache.release(sb2));
        if (j2 > this.b) {
            this.c = jUptimeMillis2;
            if (view != null) {
                eCLogService.tag("FreqLimitClickListener").d("doClick");
                LIZ(view);
            }
        }
    }

    public AbstractViewOnClickListenerC324150CgU(Long l, String str) {
        long jLongValue;
        long jLongValue2;
        this.a = str;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = f;
        }
        this.b = jLongValue;
        if (l != null) {
            jLongValue2 = l.longValue();
        } else {
            jLongValue2 = f;
        }
        this.d = jLongValue2;
    }

    public /* synthetic */ AbstractViewOnClickListenerC324150CgU(Long l, String str, int i) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str);
    }
}
