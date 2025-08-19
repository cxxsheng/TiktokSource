package X;

import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344980DXp extends C611000Nr5 {
    public static final /* synthetic */ int LJFF = 0;
    public final ECUrlModel LIZLLL;
    public final ECUrlModel LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344980DXp(String id, String str, ECUrlModel selectedIconUrl, ECUrlModel unSelectedIconUrl) {
        super(id, str);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(selectedIconUrl, "selectedIconUrl");
        Intrinsics.checkNotNullParameter(unSelectedIconUrl, "unSelectedIconUrl");
        this.LIZLLL = selectedIconUrl;
        this.LJ = unSelectedIconUrl;
    }
}
