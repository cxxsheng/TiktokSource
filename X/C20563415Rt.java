package X;

import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.commentv3.action.ActionType;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20563415Rt {
    public static SlcCommonAction LIZ(List actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        return SlcCommonAction.Companion.fromMap(MapsKt__MapsKt.mapOf(TuplesKt.to("type", ActionType.GROUP.getType()), TuplesKt.to("actions", actions)));
    }
}
