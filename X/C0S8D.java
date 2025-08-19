package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S8D, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S8D extends AbstractC720410S7o<Unit> {
    public final FragmentActivity LIZ;
    public final Intent LIZIZ;
    public final VideoPublishEditModel LIZJ;

    public C0S8D(FragmentActivity activity, Intent intent, VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.LIZ = activity;
        this.LIZIZ = intent;
        this.LIZJ = editModel;
    }
}
