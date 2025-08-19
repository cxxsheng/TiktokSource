package X;

import android.net.Uri;
import bytedance.io.BdFileSystem;
import com.bytedance.common.utility.io.FileUtils;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7P, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7P {
    public static List LIZ(List imageList) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : imageList) {
            MediaHelper.INSTANCE.getClass();
            String strLJ = MediaHelper.LJ(obj);
            if (strLJ != null && strLJ.length() != 0) {
                if (C1900090zR6.LJIILL(strLJ)) {
                    if (FileUtils.exists(strLJ)) {
                        arrayList.add(obj);
                    }
                } else if (BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(strLJ))) {
                    arrayList.add(obj);
                }
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }
}
