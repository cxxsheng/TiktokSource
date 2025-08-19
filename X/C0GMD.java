package X;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMD {
    public static C0GL0 LIZ(Context context, ShortVideoContext shortVideoContext, String str, String str2, String str3, String str4, int i) {
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        String stickerId = str;
        ShortVideoContext shortVideoContext2 = shortVideoContext;
        if ((i & 2) != 0) {
            shortVideoContext2 = null;
        }
        if ((i & 8) != 0) {
            stickerId = "";
        }
        if ((i & 16) != 0) {
            str7 = null;
        }
        if ((i & 64) != 0) {
            str6 = null;
        }
        if ((i & 128) != 0) {
            str5 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        return C0GL2.LIZ(context, shortVideoContext2, null, null, stickerId, null, str7, null, null, null, false, null, null, null, null, null, null, null, null, null, str6, null, null, null, null, null, null, null, null, null, null, null, null, false, str5, -1052764, 7);
    }
}
