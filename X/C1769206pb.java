package X;

import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1769206pb {
    public static final C1769206pb LIZ = new C1769206pb();

    public static boolean LIZLLL(Room room) {
        if ((new SSettingKey<Boolean>() { // from class: X.06pc
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() || C1770106pk.LIZ.getValue().booleanValue()) && ((ArrayList) LIZ(room)).size() > 1) {
            return true;
        }
        return false;
    }

    public static List LIZ(Room room) {
        ArrayList arrayList = new ArrayList();
        if (C1952607e5.LJFF(room, true)) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a43b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            arrayList.add(new C1768906pY(1, ContextCompat.getDrawable(C1621630sBy.LJI(), R.drawable.__res_0x7f086a42), strLJJIII));
        }
        if (C1773706qK.LIZJ() && C1773706qK.LIZIZ()) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118e90);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            arrayList.add(new C1768906pY(2, LIZJ(true, true), strLJJIII2));
        }
        return arrayList;
    }

    public final boolean LJ(Room room, boolean z) {
        if (new SSettingKey<Boolean>() { // from class: X.06pd
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && ((ArrayList) LIZIZ(this, z, room)).size() > 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.drawable.Drawable LIZJ(boolean r4, boolean r5) {
        /*
            r2 = 1
            if (r4 == 0) goto L38
            X.06ph r0 = X.C1769806ph.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            if (r1 <= 0) goto L34
            if (r1 == r2) goto L30
            r0 = 2
            if (r1 == r0) goto L2c
            r0 = 3
            if (r1 == r0) goto L28
            r0 = 4
            if (r1 != r0) goto L34
            r1 = 2131257484(0x7f08688c, float:1.8131785E38)
        L1f:
            android.content.Context r0 = X.C1621630sBy.LJI()
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r0, r1)
            return r0
        L28:
            r1 = 2131257486(0x7f08688e, float:1.8131789E38)
            goto L1f
        L2c:
            r1 = 2131257487(0x7f08688f, float:1.813179E38)
            goto L1f
        L30:
            r1 = 2131257485(0x7f08688d, float:1.8131787E38)
            goto L1f
        L34:
            r1 = 2131257483(0x7f08688b, float:1.8131783E38)
            goto L1f
        L38:
            X.06pi r0 = X.C1769906pi.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L66
            long r3 = r0.longValue()
            r1 = 60
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L66
            if (r5 == 0) goto L5a
            android.content.Context r1 = X.C1621630sBy.LJI()
            r0 = 2131258340(0x7f086be4, float:1.813352E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            return r0
        L5a:
            android.content.Context r1 = X.C1621630sBy.LJI()
            r0 = 2131258341(0x7f086be5, float:1.8133523E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            return r0
        L66:
            if (r5 == 0) goto L74
            android.content.Context r1 = X.C1621630sBy.LJI()
            r0 = 2131258335(0x7f086bdf, float:1.813351E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            return r0
        L74:
            android.content.Context r1 = X.C1621630sBy.LJI()
            r0 = 2131258336(0x7f086be0, float:1.8133513E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1769206pb.LIZJ(boolean, boolean):android.graphics.drawable.Drawable");
    }

    public static List LIZIZ(C1769206pb c1769206pb, boolean z, Room room) {
        Drawable drawable;
        c1769206pb.getClass();
        ArrayList arrayList = new ArrayList();
        if (C1952607e5.LJFF(room, false)) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a43b);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            if (z) {
                drawable = ContextCompat.getDrawable(C1621630sBy.LJI(), R.drawable.__res_0x7f086a42);
            } else {
                drawable = ContextCompat.getDrawable(C1621630sBy.LJI(), R.drawable.__res_0x7f086b2b);
            }
            arrayList.add(new C1768906pY(1, drawable, strLJJIII));
        }
        if (C1952607e5.LJ(room)) {
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a026, C1769906pi.LIZ.getValue());
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
            arrayList.add(new C1768906pY(3, LIZJ(false, z), strLJJIIJ));
        }
        return arrayList;
    }
}
