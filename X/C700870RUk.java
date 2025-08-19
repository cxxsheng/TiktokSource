package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700870RUk {
    public static List LIZ(List infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        ArrayList arrayList = new ArrayList();
        if (!infoList.isEmpty()) {
            Iterator it = infoList.iterator();
            while (it.hasNext()) {
                C700880RUl c700880RUl = (C700880RUl) it.next();
                String strRelease = c700880RUl.LIZ;
                if (!StringsKt__StringsKt.isBlank(c700880RUl.LJ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(':');
                    sb.append(c700880RUl.LJ);
                    strRelease = StringBuilderCache.release(sb);
                }
                if (c700880RUl.LJFF != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(':');
                    sb2.append(c700880RUl.LJFF);
                    strRelease = StringBuilderCache.release(sb2);
                }
                arrayList.add(new ComposerInfo(strRelease, c700880RUl.LIZIZ, c700880RUl.LIZJ, null, 8));
            }
        }
        return arrayList;
    }
}
