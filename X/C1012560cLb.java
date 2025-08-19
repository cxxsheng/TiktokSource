package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.LifeCardTransImageInfoStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0cLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012560cLb {
    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct;
        if (aweme == null || (specialImageStruct = aweme.specialImageInfo) == null || (lifeCardTransImageInfoStruct = specialImageStruct.lifeCardTransImageInfo) == null || lifeCardTransImageInfoStruct.type != 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct;
        if (aweme == null || (specialImageStruct = aweme.specialImageInfo) == null || (lifeCardTransImageInfoStruct = specialImageStruct.lifeCardTransImageInfo) == null || lifeCardTransImageInfoStruct.type != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0026  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(int r4, com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            if (r5 == 0) goto L17
            com.ss.ugc.aweme.SpecialImageStruct r0 = r5.specialImageInfo
            if (r0 == 0) goto L17
            com.ss.ugc.aweme.LifeCardTransImageInfoStruct r0 = r0.lifeCardTransImageInfo
            if (r0 == 0) goto L17
            java.util.List<com.ss.ugc.aweme.LifeCardImageTabInfo> r1 = r0.tabInfo
            if (r1 == 0) goto L18
            int r0 = r1.size()
        L12:
            java.lang.String r3 = ""
            if (r0 > 0) goto L1a
            return r3
        L17:
            r1 = 0
        L18:
            r0 = 0
            goto L12
        L1a:
            if (r1 == 0) goto L33
            java.util.Iterator r2 = r1.iterator()
        L20:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r1 = r2.next()
            com.ss.ugc.aweme.LifeCardImageTabInfo r1 = (com.ss.ugc.aweme.LifeCardImageTabInfo) r1
            int r0 = r1.index
            if (r4 != r0) goto L20
            java.lang.String r0 = r1.tabName
            return r0
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1012560cLb.LIZ(int, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }
}
