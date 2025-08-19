package X;

import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0qmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567550qmk {
    @JvmStatic
    public static final AdLynxContainerModel LIZ(List<AdLynxContainerModel> list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AdLynxContainerModel) next).getLynxType() == 13) {
                obj = next;
                break;
            }
        }
        return (AdLynxContainerModel) obj;
    }

    @JvmStatic
    public static final boolean LIZIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null || LIZ(awemeRawAd.getAdLynxContainerModel()) == null || awemeRawAd.getPlayFunModel() != null) {
            return false;
        }
        return true;
    }
}
