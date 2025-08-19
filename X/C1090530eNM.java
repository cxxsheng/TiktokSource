package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1090530eNM {
    public final Context LIZ;
    public final SharePackage LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C1090530eNM(Context mContext, SharePackage mSharePackage, Aweme aweme, String mEnterFrom, String mEnterMethod) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mSharePackage, "mSharePackage");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        this.LIZ = mContext;
        this.LIZIZ = mSharePackage;
        this.LIZJ = aweme;
        this.LIZLLL = mEnterFrom;
        this.LJ = mEnterMethod;
    }
}
