package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755130Tcy {
    public final NLEModel LIZ;
    public final AwemeDraft LIZIZ;
    public final String LIZJ;
    public final C750940TQz LIZLLL;

    public C755130Tcy(NLEModel nModel, AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(nModel, "nModel");
        Intrinsics.checkNotNullParameter(draft, "draft");
        this.LIZ = nModel;
        this.LIZIZ = draft;
        this.LIZJ = C755520Tdb.LIZIZ(draft);
        this.LIZLLL = C750920TQx.LIZ(draft);
    }
}
