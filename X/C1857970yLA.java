package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yLA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857970yLA {
    public static int LIZ(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof C0FTY) {
            Integer num = ((C0FTY) item).LIZ;
            if (num != null) {
                if (num.intValue() == 1) {
                    return 10104;
                }
                if (num.intValue() == 2) {
                    return 10105;
                }
                if (num.intValue() == 3 || num.intValue() == 4) {
                    return 10107;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RecommendData type error position, item = ");
            sb.append(item);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        if (item instanceof C503710JiQ) {
            return 10106;
        }
        if (item instanceof C1859870yOE) {
            return 42;
        }
        if (item instanceof C1861370yQe) {
            return 10102;
        }
        if (item instanceof C1857710yKk) {
            return 52;
        }
        if (item instanceof C1857620yKb) {
            if (((C1857620yKb) item).LJIJ() == 3) {
                return 57;
            }
            return 51;
        }
        if (item instanceof InterfaceC1857730yKm) {
            InterfaceC1857730yKm interfaceC1857730yKm = (InterfaceC1857730yKm) item;
            if (interfaceC1857730yKm.getType() != 27 && interfaceC1857730yKm.getType() != 2000) {
                return 51;
            }
            return interfaceC1857730yKm.getType();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("type error position = , item = ");
        sb2.append(item);
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public static int LIZIZ(int i) {
        if (i != 51 && i != 57) {
            if (i != 0 && i != 20 && i != 50) {
                if (i == 27) {
                    return C1857950yL8.LIZ();
                }
                if (i != 2000 && i != 49 && i != 1000 && i != 23 && i != 2 && i != 32 && i != -1 && i != 44 && i != 45 && i != 33) {
                    if (i == 42) {
                        return R.layout.__res_0x7f0d1a37;
                    }
                    if (i == 52) {
                        return R.layout.__res_0x7f0d1a38;
                    }
                    if (i == 10102) {
                        return 10102;
                    }
                    if (i == 10104) {
                        return R.layout.__res_0x7f0d1a35;
                    }
                    if (i == 10105) {
                        return R.layout.__res_0x7f0d1a36;
                    }
                    if (i == 10106) {
                        return R.layout.__res_0x7f0d1a3d;
                    }
                    if (i == 10107) {
                        return R.layout.__res_0x7f0d191a;
                    }
                    return -1;
                }
                return R.layout.__res_0x7f0d1a42;
            }
            return R.layout.__res_0x7f0d1a45;
        }
        if (IMMessageTabBigFontOpt.LIZ()) {
            return R.layout.__res_0x7f0d1a46;
        }
        if (IMMsgTabUIOptExp.LIZ()) {
            return R.layout.__res_0x7f0d1a48;
        }
        return R.layout.__res_0x7f0d1a47;
    }
}
