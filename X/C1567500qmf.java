package X;

import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0qmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567500qmf {
    public static AdLynxContainerModel LIZ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        Object obj = null;
        if (awemeRawAd == null || (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) == null) {
            return null;
        }
        Iterator<T> it = adLynxContainerModel.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AdLynxContainerModel) next).getLynxType() == 18) {
                obj = next;
                break;
            }
        }
        return (AdLynxContainerModel) obj;
    }
}
