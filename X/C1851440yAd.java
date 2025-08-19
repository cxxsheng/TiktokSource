package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;

/* renamed from: X.0yAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851440yAd {
    public static final boolean LIZ(BaseInfo baseInfo) {
        if ((baseInfo instanceof IconInfo) && ((IconInfo) baseInfo).LJJI() == TopWindowType.SelfInvisibleAvatar.getType()) {
            return true;
        }
        return false;
    }
}
