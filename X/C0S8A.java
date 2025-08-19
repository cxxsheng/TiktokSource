package X;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S8A, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S8A extends AbstractC720410S7o<Unit> {
    public final Activity LIZ;
    public final VideoPublishEditModel LIZIZ;
    public final Boolean LIZJ;
    public final Intent LIZLLL;

    public C0S8A(FragmentActivity activity, VideoPublishEditModel editModel, Boolean bool, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.LIZ = activity;
        this.LIZIZ = editModel;
        this.LIZJ = bool;
        this.LIZLLL = intent;
    }
}
