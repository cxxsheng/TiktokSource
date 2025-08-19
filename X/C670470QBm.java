package X;

import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0QBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670470QBm {
    public final InterfaceC269540Aab LIZ;

    public final IChorusInfo LIZJ() {
        return this.LIZ.getChorusInfo();
    }

    public final int LIZLLL() {
        return this.LIZ.LJJJJI();
    }

    public final boolean LJ() {
        return this.LIZ.tg();
    }

    public C670470QBm(InterfaceC269540Aab original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }

    public final void LIZ(String channelId) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        InterfaceC269540Aab interfaceC269540Aab = this.LIZ;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(channelId);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        interfaceC269540Aab.m5(1, jLongValue);
    }

    public final void LIZIZ(String channelId) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        InterfaceC269540Aab interfaceC269540Aab = this.LIZ;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(channelId);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        interfaceC269540Aab.m5(9, jLongValue);
    }

    public final void LJFF(String channelId) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        InterfaceC269540Aab interfaceC269540Aab = this.LIZ;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(channelId);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        interfaceC269540Aab.a5(jLongValue);
    }
}
