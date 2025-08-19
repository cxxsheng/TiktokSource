package X;

import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845480y11 extends AbstractC560050Lr6<IMContact> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1845490y12 LIZIZ;
    public final C1845470y10 LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1845480y11(RelationFilterParams parameters) {
        super(parameters);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.LIZIZ = new C1845490y12(parameters);
        this.LIZJ = C1845530y16.LIZ(parameters);
    }

    public final boolean LIZ(IMContact obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.LIZIZ.getClass();
        if (this.LIZJ.LIZ(obj)) {
            return true;
        }
        return false;
    }
}
