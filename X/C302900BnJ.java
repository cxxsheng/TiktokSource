package X;

import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BnJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302900BnJ {
    @JvmStatic
    public static LinkMatchType LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LinkMatchType linkMatchType = LinkMatchType.MATCH;
        if (!Intrinsics.areEqual(value, linkMatchType.getValue())) {
            LinkMatchType linkMatchType2 = LinkMatchType.SHAKE_MATCH;
            if (!Intrinsics.areEqual(value, linkMatchType2.getValue())) {
                LinkMatchType linkMatchType3 = LinkMatchType.SING_MATCH;
                if (!Intrinsics.areEqual(value, linkMatchType3.getValue())) {
                    LinkMatchType linkMatchType4 = LinkMatchType.TRY_AGAIN;
                    if (!Intrinsics.areEqual(value, linkMatchType4.getValue())) {
                        LinkMatchType linkMatchType5 = LinkMatchType.RECOMMEND_ROOM;
                        if (!Intrinsics.areEqual(value, linkMatchType5.getValue())) {
                            return LinkMatchType.NONE;
                        }
                        return linkMatchType5;
                    }
                    return linkMatchType4;
                }
                return linkMatchType3;
            }
            return linkMatchType2;
        }
        return linkMatchType;
    }
}
