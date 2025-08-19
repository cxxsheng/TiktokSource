package X;

import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.JumpMallMethodType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595190NFy {
    public static final C595190NFy LIZ = new C595190NFy();

    public static String LIZ(String str) {
        if (str != null && str.length() != 0) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "ecom_tab_toast_message_5", false, 2, (Object) null)) {
                return JumpMallMethodType.CLICK_BUBBLE.getJumpType();
            }
            if (Intrinsics.areEqual("video_feed_tomall", str)) {
                return JumpMallMethodType.CLICK_GUIDE_TAB.getJumpType();
            }
            return JumpMallMethodType.OTHERS.getJumpType();
        }
        return JumpMallMethodType.OTHERS.getJumpType();
    }
}
