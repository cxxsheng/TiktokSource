package X;

import android.widget.TextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.05lZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1489405lZ {
    public final Keva LIZ = Keva.getRepo("fe-storage");
    public final Keva LIZIZ = Keva.getRepo("content_pref_notice");
    public final /* synthetic */ DebugActivity LIZJ;

    public final void LIZIZ() {
        long jLongValue;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        int i = this.LIZIZ.getInt(LIZJ("shown_but_not_click_times"), 0);
        long jLongValue2 = 0;
        long j = this.LIZIZ.getLong(LIZJ("last_shown_ts"), 0L);
        long j2 = this.LIZIZ.getLong(LIZJ("active_close_or_shown_exceed_ts"), 0L);
        String string = this.LIZ.getString(LIZJ("dislike_content_pref_last_config_timestamp"), "0");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String string2 = this.LIZ.getString("dislike_content_pref_last_config_timestamp", "0");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(string2);
        if (longOrNull2 != null) {
            jLongValue2 = longOrNull2.longValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("新版内容偏好提示条:\n\n当前UID: ");
        sb.append(curUserId);
        sb.append("\n当前连续展示次数: ");
        sb.append(i);
        sb.append("\n上次展示时间: ");
        sb.append(LIZ(j));
        sb.append("\n上次写入的开始限制展示时间: ");
        sb.append(LIZ(j2));
        sb.append("\n上次进行偏好操作的时间Uid维度: ");
        sb.append(LIZ(jLongValue));
        sb.append("\n上次进行偏好操作的时间Did维度-旧版: ");
        sb.append(LIZ(jLongValue2));
        ((TextView) this.LIZJ.findViewById(R.id.fdx)).setText(StringBuilderCache.release(sb));
    }

    public C1489405lZ(DebugActivity debugActivity) {
        this.LIZJ = debugActivity;
    }

    public static String LIZJ(String str) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(long j) {
        if (j <= 0) {
            return "未记录";
        }
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
