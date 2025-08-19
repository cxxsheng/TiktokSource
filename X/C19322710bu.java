package X;

import com.ss.android.ugc.aweme.bizlogic.follow.autoback.RefreshNoticeAfterApproveSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19322710bu {
    public final String LIZ;
    public Function1<? super User, Unit> LIZIZ;
    public final AbstractC19343310fE LIZJ;

    public C19322710bu(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = enterFrom;
        AbstractC19343310fE abstractC19343310fELJIJI = SocialNoticeServiceImpl.LJJIJLIJ().LJIJI();
        abstractC19343310fELJIJI.b = ((Boolean) RefreshNoticeAfterApproveSettings.LIZ.getValue()).booleanValue();
        this.LIZJ = abstractC19343310fELJIJI;
    }
}
