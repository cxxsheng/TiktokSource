package X;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0F1A, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F1A implements C0FOO<int[]> {
    public final Function2<Integer, Integer, int[]> LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;
    public final ParcelableSnapshotMutableIntState LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;
    public final ParcelableSnapshotMutableIntState LJ;
    public boolean LJFF;
    public Object LJI;
    public final C387210F0a LJII;

    @Override // X.C0FOO
    public final /* synthetic */ void LIZ() {
    }

    public static int LIZJ(int[] iArr) {
        int i = UserPublishActiveness.INVALID_VALUE;
        for (int i2 : iArr) {
            if (i2 <= 0) {
                return 0;
            }
            if (i > i2) {
                i = i2;
            }
        }
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    @Override // X.C0FOO
    public final boolean LIZIZ(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    public static int LIZLLL(int[] iArr, int[] iArr2) {
        int iLIZJ = LIZJ(iArr);
        int length = iArr2.length;
        int iMin = UserPublishActiveness.INVALID_VALUE;
        for (int i = 0; i < length; i++) {
            if (iArr[i] == iLIZJ) {
                iMin = Math.min(iMin, iArr2[i]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0F1A(int[] iArr, int[] iArr2, Function2<? super Integer, ? super Integer, int[]> function2) {
        int iIntValue;
        this.LIZ = function2;
        this.LIZIZ = C388910F6o.LJ(iArr, this);
        this.LIZJ = C0F07.LIZ(LIZJ(iArr));
        this.LIZLLL = C388910F6o.LJ(iArr2, this);
        this.LJ = C0F07.LIZ(LIZLLL(iArr, iArr2));
        Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArr);
        if (numMinOrNull != null) {
            iIntValue = numMinOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        this.LJII = new C387210F0a(iIntValue, 90, CameraPositionSearchWaitTime.DEFAULT);
    }
}
