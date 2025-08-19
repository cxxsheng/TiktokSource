package X;

import com.bd.im.model.share.MobParams;
import com.ss.android.ugc.aweme.im.service.model.ShareGroupParams;
import com.ss.android.ugc.aweme.share.improve.pkg.GroupSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093900eSn {
    public final SharePackage LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final MobParams LIZLLL;
    public final ShareGroupParams LJ;

    public C1093900eSn(GroupSharePackage sharePackage, boolean z, String str, MobParams mobParams, ShareGroupParams shareGroupParams) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZ = sharePackage;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = mobParams;
        this.LJ = shareGroupParams;
    }
}
