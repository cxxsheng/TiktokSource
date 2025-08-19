package X;

import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;

/* renamed from: X.0c90, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004750c90 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:73:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1004870c9C r6) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1004750c90.LIZIZ(X.0c9C):void");
    }

    public static void LIZ(boolean z, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, String str) {
        int iIntValue;
        if (nearbyGeneralBubbleStruct == null) {
            return;
        }
        C1004930c9I c1004930c9I = new C1004930c9I();
        Integer type = nearbyGeneralBubbleStruct.getType();
        if (type != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = -1;
        }
        c1004930c9I.LIZ = iIntValue;
        c1004930c9I.LIZIZ = z;
        c1004930c9I.LIZJ = str;
        c1004930c9I.LJFF = Integer.valueOf(nearbyGeneralBubbleStruct.getAttribute());
        c1004930c9I.LJIIIZ = nearbyGeneralBubbleStruct;
        LIZIZ(c1004930c9I.LIZ());
    }
}
