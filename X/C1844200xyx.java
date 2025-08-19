package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844200xyx {
    public final Context LIZ;
    public final SharePackage LIZIZ;
    public final List<IMContact> LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final Function2<Boolean, List<? extends IMContact>, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1844200xyx(Context ctx, SharePackage sharePackage, List<IMContact> contactList, boolean z, String message, Function2<? super Boolean, ? super List<? extends IMContact>, Unit> function2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = ctx;
        this.LIZIZ = sharePackage;
        this.LIZJ = contactList;
        this.LIZLLL = z;
        this.LJ = message;
        this.LJFF = function2;
    }
}
