package X;

import android.content.Context;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081730e9A {
    public final SharePackage LIZ;
    public final Context LIZIZ;
    public final ArrayList<String> LIZJ;
    public final String LIZLLL;

    public C1081730e9A(SharePackage mSharePackage, Context mContext, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(mSharePackage, "mSharePackage");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mSharePackage;
        this.LIZIZ = mContext;
        this.LIZJ = arrayList;
        this.LIZLLL = "social_network_share";
    }
}
