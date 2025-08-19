package X;

import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0eEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085090eEa {
    public static int LIZ;

    public static final String LIZ(String str, boolean z) {
        if (z) {
            return "landscape";
        }
        ArrayList<String> arrayList = C1084950eEM.LIZ;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (!listEmptyList.isEmpty()) {
            int i = LIZ;
            LIZ = i + 1;
            return (String) listEmptyList.get(i % listEmptyList.size());
        }
        if (str == null) {
            return ShareExperimentImpl.LJIILIIL().getDialogType();
        }
        return str;
    }
}
