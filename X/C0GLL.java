package X;

import android.content.Context;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLL {
    public static C0GL0 LIZ(Context context, String str, String str2, AiPortraitModelListResponse aiPortraitModelListResponse, int i) {
        String stickerId;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        String str3 = str2;
        String str4 = str;
        if ((i & 8) != 0) {
            stickerId = "";
        } else {
            stickerId = null;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & 128) != 0) {
            str3 = null;
        }
        if ((i & 256) != 0) {
            aiPortraitModelListResponse2 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        return C0GL2.LIZ(context, null, null, null, stickerId, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, str4, null, null, null, null, null, null, null, null, null, aiPortraitModelListResponse2, null, null, false, str3, 2146430884, 7);
    }
}
