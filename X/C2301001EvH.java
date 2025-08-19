package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301001EvH {
    public static final /* synthetic */ int LIZ = 0;

    public static C2301011EvI LIZ(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (i != -1002 && i != 7507) {
            if (i != 7535 && i != 7601) {
                if (i != 7803) {
                    if (i != 0 && i != 1) {
                        switch (i) {
                            default:
                                switch (i) {
                                    case 7519:
                                        break;
                                    case 7520:
                                    case 7521:
                                    case 7522:
                                        break;
                                    default:
                                        switch (i) {
                                            case 7697:
                                            case 7698:
                                            case 7699:
                                            case 7700:
                                            case 7701:
                                            case 7702:
                                                break;
                                            default:
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("im code=");
                                                sb.append(i);
                                                sb.append(", im errMsg=");
                                                sb.append(msg);
                                                return new C2301011EvI(21001, 6, "F", StringBuilderCache.release(sb), false);
                                        }
                                }
                            case 7514:
                            case 7515:
                            case 7516:
                            case 7517:
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("im code=");
                                sb2.append(i);
                                sb2.append(", im errMsg=");
                                sb2.append(msg);
                                return new C2301011EvI(21000, 5, "U", StringBuilderCache.release(sb2), false);
                        }
                    }
                }
            }
            return new C2301011EvI(0, 0, "", "", true);
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("im code=");
        sb22.append(i);
        sb22.append(", im errMsg=");
        sb22.append(msg);
        return new C2301011EvI(21000, 5, "U", StringBuilderCache.release(sb22), false);
    }
}
