package X;

import com.bytedance.android.livesdk.utils.guide.LongPressGuideScene;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Akt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275920Akt {
    public final LongPressGuideScene LIZ;
    public final CharSequence LIZIZ;
    public final long LIZJ;
    public Function1<? super Boolean, Unit> LIZLLL;

    public C275920Akt(LongPressGuideScene scene, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = charSequence;
        this.LIZJ = PageSessionHandleDelay.DEFAULT;
    }
}
