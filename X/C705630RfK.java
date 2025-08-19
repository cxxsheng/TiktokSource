package X;

import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705630RfK {
    public static List LIZ(List infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        ArrayList arrayList = new ArrayList();
        if (!infoList.isEmpty()) {
            Iterator it = infoList.iterator();
            while (it.hasNext()) {
                BeautyComposerInfo beautyInfo = (BeautyComposerInfo) it.next();
                Intrinsics.checkNotNullParameter(beautyInfo, "beautyInfo");
                arrayList.add(new ComposerInfo(beautyInfo.a, beautyInfo.b, beautyInfo.c, null, 8));
            }
        }
        return arrayList;
    }
}
