package X;

import android.graphics.drawable.Drawable;
import com.bytedance.android.ec.model.ECUrlModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0CcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321590CcM implements C0CWR {
    public final ECUrlModel LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Drawable LJ;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return this.LIZ;
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return this.LIZLLL;
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOfNotNull(this.LIZ);
    }

    public C321590CcM() {
        this(null, 0, null, null, null);
    }

    public C321590CcM(ECUrlModel eCUrlModel, int i, String str, String str2, Drawable drawable) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = drawable;
    }
}
