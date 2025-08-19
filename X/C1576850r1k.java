package X;

import com.bytedance.android.livesdk.event.ImageSendInfo;
import com.bytedance.android.livesdk.event.MentionSendInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576850r1k implements InterfaceC2582409xT {
    public final String LIZ;
    public final List<ImageSendInfo> LIZIZ;
    public final List<MentionSendInfo> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1576850r1k) {
            return CheckNpe.checkEqual(((C1576850r1k) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelfRichTextInfo:%s,%s,%s", LIZIZ());
    }

    @Override // X.InterfaceC2582409xT
    public final boolean LIZ() {
        return !this.LIZIZ.isEmpty();
    }

    public C1576850r1k(String content, List<ImageSendInfo> selfImageSendInfoList, List<MentionSendInfo> selfMentionSendInfoList) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(selfImageSendInfoList, "selfImageSendInfoList");
        Intrinsics.checkNotNullParameter(selfMentionSendInfoList, "selfMentionSendInfoList");
        this.LIZ = content;
        this.LIZIZ = selfImageSendInfoList;
        this.LIZJ = selfMentionSendInfoList;
    }
}
