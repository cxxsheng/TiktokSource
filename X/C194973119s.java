package X;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.119s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194973119s {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Intent intent) {
        boolean z;
        Intrinsics.checkNotNullParameter(intent, "intent");
        int intExtra = intent.getIntExtra("from_where", -1);
        String stringExtra = intent.getStringExtra("land_type");
        if (stringExtra == null) {
            stringExtra = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter NotificationDetailActivity, type is ");
        sb.append(intExtra);
        sb.append(", land_type is ");
        sb.append(stringExtra);
        CrashlyticsWrapper.log(4, "NotificationDetailActivity", StringBuilderCache.release(sb));
        if (intExtra == AnonymousClass0356.LIZ + 1000 || intExtra == AnonymousClass0356.LIZIZ + 1000) {
            intent.putExtra("notice_fold_item", true);
        }
        if (!TextUtils.equals(stringExtra, "notice_digg") && !TextUtils.equals(stringExtra, "notice_at") && !TextUtils.equals(stringExtra, "notice_comment") && !TextUtils.equals(stringExtra, "notice_default") && !TextUtils.equals(stringExtra, "notice_other")) {
            z = false;
        } else {
            z = true;
        }
        boolean zLJFF = C158Z.LIZIZ.LJFF(intExtra);
        if (z || zLJFF || intExtra > 1000) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("wrong params:");
        sb2.append(intExtra);
        CrashlyticsWrapper.log(4, "NotificationDetailActivity", StringBuilderCache.release(sb2));
        return false;
    }
}
