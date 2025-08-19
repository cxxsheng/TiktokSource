package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364960lVz implements InterfaceC1365040lW7 {
    public static final /* synthetic */ int LJFF = 0;
    public final int LIZ;
    public final int[] LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompositeTabData(detailType=");
        sb.append(this.LIZ);
        sb.append(", noticeGroupArray=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", showArrow=");
        sb.append(this.LIZLLL);
        sb.append(", showGuidePointGroup=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1365040lW7
    public final int getDetailType() {
        return this.LIZ;
    }

    public final int hashCode() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1365040lW7
    public final int getUnreadCount() {
        int[] iArr = this.LIZIZ;
        return NoticeManager.LJII(Arrays.copyOf(iArr, iArr.length));
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1364960lVz.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.socialnotice.view.diyview.CompositeTabData");
        if (this.LIZ == ((C1364960lVz) obj).LIZ) {
            return true;
        }
        return false;
    }

    public C1364960lVz(int i, int i2, String title, boolean z, int[] noticeGroupArray) {
        Intrinsics.checkNotNullParameter(noticeGroupArray, "noticeGroupArray");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = i;
        this.LIZIZ = noticeGroupArray;
        this.LIZJ = title;
        this.LIZLLL = z;
        this.LJ = i2;
    }
}
