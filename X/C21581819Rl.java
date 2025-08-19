package X;

import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21581819Rl extends MensaTransformParent {
    public static final C21581819Rl b = new C21581819Rl();
    public static final MensaTransformPriority c = MensaTransformPriority.TOGGLE_TEXT;
    public static final MensaTransformPhase d = MensaTransformPhase.INVOKE_LAYOUT;
    public static final boolean e = true;

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final MensaTransformPhase LIZIZ() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final MensaTransformPriority LIZJ() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final boolean LJ() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final boolean LJFF(MensaContext mContext, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        return mContext.getMParams().LJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r15, com.ss.android.ugc.aweme.feed.model.Aweme r16) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21581819Rl.LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
