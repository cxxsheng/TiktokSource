package X;

import com.bytedance.live.kmp.message.MessageDescriptorImpl;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17D9, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17D9 {
    public final C17E5 LIZ;

    public C17D9(C17M4 revMessageHub) {
        Intrinsics.checkNotNullParameter(revMessageHub, "revMessageHub");
        this.LIZ = revMessageHub;
    }

    public final Observable LIZ(MessageDescriptorImpl desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return this.LIZ.LIZ(desc.getType().getType(), desc.getName());
    }
}
