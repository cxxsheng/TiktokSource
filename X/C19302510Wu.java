package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19302510Wu {
    public final Activity LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final void LIZ(EventMapBuilder eventMapBuilder) {
        String uid;
        User author;
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        Aweme aweme = this.LIZIZ;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ.LIZIZ("LPPNotSeeHimPostAction", uid)));
    }

    public C19302510Wu(Activity mContext, Aweme aweme, String mEnterFrom, String mEnterMethod) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        this.LIZ = mContext;
        this.LIZIZ = aweme;
        this.LIZJ = mEnterFrom;
        this.LIZLLL = mEnterMethod;
    }
}
