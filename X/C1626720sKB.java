package X;

import com.bytedance.android.livesdk.gift.model.IEffectUtilImageInfo;
import com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo;
import com.bytedance.android.livesdk.message.model.ITopEffectMessage;
import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sKB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626720sKB implements Comparable<C1626720sKB> {
    public final long a;
    public final String b;
    public final PrizeNoticeMessage.ImageInfo c;
    public final long d;
    public long e;
    public final long f;
    public final long g;
    public final PrizeNoticeMessage h;
    public final List<IEffectUtilImageInfo> i;
    public final List<IEffectUtilTextInfo> j;
    public final ITopEffectMessage k;

    public C1626720sKB() {
        throw null;
    }

    public final String LIZIZ() {
        if (this.h != null) {
            return "PrizeNoticeMessage";
        }
        if (this.k != null) {
            return "TopEffectMessage";
        }
        return "unknown";
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1626720sKB c1626720sKB) {
        C1626720sKB other = c1626720sKB;
        Intrinsics.checkNotNullParameter(other, "other");
        int i = (int) (this.d - other.d);
        if (i > 0) {
            return -1;
        }
        if (i < 0) {
            return 1;
        }
        return 0;
    }

    public C1626720sKB(long j, String filePath, PrizeNoticeMessage.ImageInfo imageInfo, long j2, long j3, long j4, PrizeNoticeMessage prizeNoticeMessage, List list, List list2, ITopEffectMessage iTopEffectMessage, int i) {
        long j5 = j4;
        List list3 = list2;
        List list4 = list;
        long j6 = (i & 32) != 0 ? 0L : j3;
        j5 = (i & 64) != 0 ? 0L : j5;
        list4 = (i & 256) != 0 ? null : list4;
        list3 = (i & 512) != 0 ? null : list3;
        ITopEffectMessage iTopEffectMessage2 = (i & 1024) == 0 ? iTopEffectMessage : null;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.a = j;
        this.b = filePath;
        this.c = imageInfo;
        this.d = j2;
        this.e = 0L;
        this.f = j6;
        this.g = j5;
        this.h = prizeNoticeMessage;
        this.i = list4;
        this.j = list3;
        this.k = iTopEffectMessage2;
    }
}
