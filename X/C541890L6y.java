package X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C541890L6y extends AbstractC541900L6z {
    public final List<String> LIZ;

    public C541890L6y(List<String> list) {
        this.LIZ = list;
    }

    public static ImageRequest[] LIZIZ(List list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                ImageRequest imageRequest = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
                Intrinsics.checkNotNullExpressionValue(imageRequest, "imageRequest");
                arrayList.add(imageRequest);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[0]);
    }
}
