package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickRedPointKey;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712300uYD {
    public static final ArrayList<LongClickRedPointKey> LIZ = new ArrayList<>();

    public static void LIZIZ(LongClickRedPointKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().getUidKeva().storeBoolean(key.getSaveKey(), true);
    }

    public static boolean LIZ(LongClickRedPointKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList<LongClickRedPointKey> arrayList = LIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<LongClickRedPointKey> it = arrayList.iterator();
        while (it.hasNext()) {
            LongClickRedPointKey next = it.next();
            if (next.getPriority() > key.getPriority()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            LongClickRedPointKey longClickRedPointKey = (LongClickRedPointKey) it2.next();
            IMKevaConfig.Companion.getClass();
            if (!C1750190vXK.LIZ().getUidKeva().getBoolean(longClickRedPointKey.getSaveKey(), false)) {
                z = true;
            }
        }
        if (z) {
            return false;
        }
        IMKevaConfig.Companion.getClass();
        return !C1750190vXK.LIZ().getUidKeva().getBoolean(key.getSaveKey(), false);
    }
}
