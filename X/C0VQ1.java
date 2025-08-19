package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VQ1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VQ1 extends C0VHZ {
    public static final C0VQ1 LIZ = new C0VQ1();

    @Override // X.C0VHZ
    public final String LIZ() {
        return "SwitchAccount";
    }

    @JvmStatic
    public static final void LIZJ(Integer num, String str) {
        C0VQ1 c0vq1 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch account fail, errorCode: ");
        sb.append(num);
        sb.append(", errorMsg: ");
        sb.append(str);
        c0vq1.LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZLLL(String fromUid, String switchToUid, String str, String from) {
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(switchToUid, "switchToUid");
        Intrinsics.checkNotNullParameter(from, "from");
        C0VQ1 c0vq1 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start switch account, from: ");
        sb.append(from);
        sb.append(", fromUid: ");
        sb.append(fromUid);
        sb.append(", toUid: ");
        sb.append(switchToUid);
        sb.append(", all uids: ");
        sb.append(str);
        c0vq1.LIZIZ(StringBuilderCache.release(sb));
    }
}
