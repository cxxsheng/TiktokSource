package X;

import com.ss.android.ugc.aweme.tools.external.duet.DuetVVICPictureDowngrade;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0cjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027540cjl {
    public static final String LIZ(ImageUrlStruct imageUrlStruct) {
        Object obj = null;
        if (((Boolean) DuetVVICPictureDowngrade.LIZ.getValue()).booleanValue()) {
            List<String> list = imageUrlStruct.urlList;
            if (list == null) {
                return null;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Intrinsics.checkNotNull((String) next);
                if (!StringsKt__StringsKt.contains$default((CharSequence) r3, (CharSequence) "_vvic~", false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
            return (String) obj;
        }
        List<String> list2 = imageUrlStruct.urlList;
        if (list2 == null) {
            return null;
        }
        return list2.get(0);
    }
}
