package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageUrl;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Wwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843810Wwi {
    public static final boolean LIZIZ(Course course) {
        if (course == null || course.getCourseStatus() != 2) {
            return false;
        }
        return true;
    }

    public static final BaseImageUrlModel LIZ(List<ImageInfo> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<ImageUrl> urlList = ((ImageInfo) it.next()).getUrlList();
                if (urlList != null) {
                    Iterator<T> it2 = urlList.iterator();
                    while (it2.hasNext()) {
                        String url = ((ImageUrl) it2.next()).getUrl();
                        if (url != null) {
                            arrayList.add(url);
                        }
                    }
                }
            }
        }
        return new BaseImageUrlModel(arrayList);
    }
}
