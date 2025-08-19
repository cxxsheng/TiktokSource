package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0SpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737390SpS {
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(2001, 2003, 2004, 2008, 2009, 2011, 2013, 2014, 2016, 2017, 2021, 24, 2027, 2028);

    public static final int LIZIZ(int i) {
        int i2 = i % Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 17) {
            return 6;
        }
        if (i2 == 3) {
            return 1;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 == 6) {
            return 4;
        }
        if (i2 != 16) {
            return i2;
        }
        return 5;
    }

    public static final int LIZ(int i) {
        int i2 = i % Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        if (i2 == 1) {
            return -1;
        }
        if (i2 == 4) {
            return 4;
        }
        if (i2 == 17) {
            return 22;
        }
        if (i2 == 16) {
            return 21;
        }
        if (i2 == 8) {
            return 8;
        }
        if (i2 == 9) {
            return 9;
        }
        if (i2 == 14) {
            return 18;
        }
        if (i2 == 2) {
            return 2;
        }
        if (i2 == 20) {
            return 20;
        }
        if (i2 == 23) {
            return 23;
        }
        if (i2 == 31) {
            return 31;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid InteractType: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
