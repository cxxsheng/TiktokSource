package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825690xV6 extends GenericEffectPanelModel {
    public final String LJIIIIZZ;
    public LiveDataWrapper.STATUS LJIIIZ;
    public Integer LJIIJ;

    public C1825690xV6() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825690xV6)) {
            return false;
        }
        C1825690xV6 c1825690xV6 = (C1825690xV6) obj;
        return Intrinsics.areEqual(this.LJIIIIZZ, c1825690xV6.LJIIIIZZ) && this.LJIIIZ == c1825690xV6.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1825690xV6.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LJIIIIZZ.hashCode() * 31) + this.LJIIIZ.hashCode()) * 31;
        Integer num = this.LJIIJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmptyGenericModel(fakeId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", status=");
        sb.append(this.LJIIIZ);
        sb.append(", textRes=");
        sb.append(this.LJIIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(LiveDataWrapper.STATUS status) {
        Intrinsics.checkNotNullParameter(status, "<set-?>");
        this.LJIIIZ = status;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1825690xV6(String str, int i) {
        LiveDataWrapper.STATUS status;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            status = LiveDataWrapper.STATUS.INIT;
        } else {
            status = null;
        }
        this(str, status, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1825690xV6(String fakeId, LiveDataWrapper.STATUS status, Integer num) {
        super(fakeId, null, -1, null, null, null, 1048558);
        Intrinsics.checkNotNullParameter(fakeId, "fakeId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LJIIIIZZ = fakeId;
        this.LJIIIZ = status;
        this.LJIIJ = num;
    }
}
