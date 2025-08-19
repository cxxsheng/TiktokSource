package X;

import com.bytedance.android.livesdk.chatroom.model.SimpleMediaInfo;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.18QI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18QI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(SimpleMediaInfo simpleMediaInfo) {
        String mimeType = simpleMediaInfo.getMimeType();
        if (mimeType == null) {
            return false;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = mimeType.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) UGCMonitor.TYPE_VIDEO, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
