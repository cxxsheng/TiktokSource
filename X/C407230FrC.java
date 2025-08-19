package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0FrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407230FrC {
    @JvmStatic
    public static final int LIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        if (!C21629519e6.LJJJIL(aweme) || aweme == null || (list = aweme.images) == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ImageUrlStruct imageUrlStruct = (ImageUrlStruct) obj;
            if (imageUrlStruct.clipType == 1 && imageUrlStruct.video != null) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }
}
