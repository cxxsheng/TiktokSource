package X;

import com.bytedance.android.live.broadcast.corepath.TaskLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446730nds extends AbstractC1446650ndk {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1446730nds(String name) {
        super(TaskLevel.Normal);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }
}
