package X;

import android.content.Context;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.social.edit.EditComposerSourceParser;
import com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432080GqB {
    public final Context LIZ;
    public final Creation LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final C0LBY LIZ() {
        if (this.LIZIZ.getEditor() != null) {
            return new EditComposerSourceParser(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
        }
        if (this.LIZIZ.getInfiniEditor() != null) {
            return new InfiniEditComposerSourceParser(this.LIZ, this.LIZIZ, this.LIZJ);
        }
        return null;
    }

    public C432080GqB(Context context, Creation creation, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        this.LIZ = context;
        this.LIZIZ = creation;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
