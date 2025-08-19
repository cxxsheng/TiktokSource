package X;

import com.ss.android.ugc.aweme.lvideo.EntEntityBlockType;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2388409Hj {
    public static final EntEntityBlockType LIZ(EntTheaterBlockStruct entTheaterBlockStruct) {
        Intrinsics.checkNotNullParameter(entTheaterBlockStruct, "<this>");
        C2388509Hk c2388509Hk = EntEntityBlockType.Companion;
        Integer blockType = entTheaterBlockStruct.getBlockType();
        c2388509Hk.getClass();
        if (blockType == null) {
            return EntEntityBlockType.UNKNOWN;
        }
        EntEntityBlockType entEntityBlockType = EntEntityBlockType.map.get(blockType);
        if (entEntityBlockType != null) {
            return entEntityBlockType;
        }
        return EntEntityBlockType.UNKNOWN;
    }
}
