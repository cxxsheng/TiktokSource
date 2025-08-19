package X;

import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19811512Wo {
    public static final void LIZ(String str, List list) {
        C370301Pe c370301Pe;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (str != null && (c370301Pe = (C370301Pe) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), str, C370301Pe.class)) != null) {
            List<String> listLIZ = c370301Pe.LIZ();
            if (listLIZ == null) {
                listLIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            list.addAll(listLIZ);
        }
    }
}
