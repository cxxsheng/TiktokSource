package X;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.text.font.AndroidFontLoader;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FC2, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FC2 {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0FBV] */
    public static final C390290FBw LIZ(Context context) {
        final int i;
        AndroidFontLoader androidFontLoader = new AndroidFontLoader(context);
        if (Build.VERSION.SDK_INT >= 31) {
            i = context.getResources().getConfiguration().fontWeightAdjustment;
        } else {
            i = 0;
        }
        return new C390290FBw(androidFontLoader, new C0FC5(i) { // from class: X.0FBV
            public final int LIZ;

            @Override // X.C0FC5
            public final int LIZ(int i2) {
                return i2;
            }

            @Override // X.C0FC5
            public final C0FOV LIZJ(C0FOV c0fov) {
                return c0fov;
            }

            @Override // X.C0FC5
            public final int LIZLLL(int i2) {
                return i2;
            }

            public final Object[] LJ() {
                return new Object[]{Integer.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0FBV) {
                    return CheckNpe.checkEqual(((C0FBV) obj).LJ(), LJ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LJ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("AndroidFontResolveInterceptor:%s", LJ());
            }

            {
                this.LIZ = i;
            }

            @Override // X.C0FC5
            public final C387540F1h LIZIZ(C387540F1h c387540F1h) {
                int i2 = this.LIZ;
                if (i2 != 0 && i2 != Integer.MAX_VALUE) {
                    return new C387540F1h(RangesKt___RangesKt.coerceIn(c387540F1h.a + i2, 1, 1000));
                }
                return c387540F1h;
            }
        });
    }
}
