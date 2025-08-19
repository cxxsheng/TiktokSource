package X;

import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.NodeType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346541GmX extends C2346561GmZ {
    public final Map<String, String> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2346541GmX(Action action, Map<String, String> info) {
        super(action, NodeType.SINGLE_NODE);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZJ = info;
    }
}
