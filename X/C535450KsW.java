package X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C535450KsW extends AbstractC535460KsX {
    public final List<String> LIZ;

    public C535450KsW(List<String> list) {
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
                ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
                Intrinsics.checkNotNull(imageRequestBuild);
                arrayList.add(imageRequestBuild);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[0]);
    }
}
