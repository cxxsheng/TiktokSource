package X;

import android.content.Context;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C951903h4 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j, Context context) {
        if (context == null) {
            return "";
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            String string = context.getString(R.string.__res_0x7f1121c2, Long.valueOf(j));
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.__res_0x7f1121c3, Float.valueOf(j / 10000.0f));
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
