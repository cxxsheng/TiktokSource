package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Cc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321460Cc9 implements C0CWR {
    public final String LIZ;
    public final ECUrlModel LIZIZ;
    public final ECUrlModel LIZJ;
    public final Link LIZLLL;
    public final String LJ;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return this.LJ;
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOfNotNull(this.LIZIZ);
    }

    public C321460Cc9() {
        this(null, null, null, null, null);
    }

    public C321460Cc9(String str, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, Link link, String str2) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = eCUrlModel2;
        this.LIZLLL = link;
        this.LJ = str2;
    }
}
