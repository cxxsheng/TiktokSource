package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S8C, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S8C extends AbstractC720410S7o<Unit> {
    public final Activity LIZ;
    public final VideoPublishEditModel LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final AwemeDraft LJ;
    public final Function0<Unit> LJFF;

    public C0S8C(Activity activity, VideoPublishEditModel editModel, boolean z, boolean z2, AwemeDraft draft, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(draft, "draft");
        this.LIZ = activity;
        this.LIZIZ = editModel;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = draft;
        this.LJFF = function0;
    }
}
