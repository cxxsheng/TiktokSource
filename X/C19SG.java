package X;

import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19SG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SG extends MensaTransformParent {
    public static final C19SG b = new C19SG();
    public static final MensaTransformPriority c = MensaTransformPriority.VIDEO_JUMP_PHOTO;
    public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final MensaTransformPhase LIZIZ() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final MensaTransformPriority LIZJ() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final boolean LJFF(MensaContext mContext, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        return C21588319Ty.LIZIZ.LIZJ(C19RT.LIZJ(mContext), aweme, C19RT.LJ(mContext));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r20, com.ss.android.ugc.aweme.feed.model.Aweme r21) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19SG.LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
