package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.Iterator;

/* renamed from: X.098T, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C098T {
    public static boolean LIZ(Aweme aweme) {
        if (aweme == null || !aweme.isForwardAweme() || !TextUtils.isEmpty(aweme.getDesc())) {
            return false;
        }
        if (!CollectionUtils.isEmpty(aweme.getTextExtra())) {
            Iterator<TextExtraStruct> it = aweme.getTextExtra().iterator();
            while (it.hasNext()) {
                if (it.next().getType() == 4) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }
}
