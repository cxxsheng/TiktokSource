package X;

import android.text.TextUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ROi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699290ROi extends C0G78 {
    public static final C699290ROi LIZ = new C699290ROi();

    @Override // X.C0G78
    public final boolean LIZ(Effect sticker, String category) {
        boolean z;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!C699860RQn.LJIILLIIL(sticker) && !C699860RQn.LJIIIZ(sticker) && !C699860RQn.LJIIJJI(sticker) && !C699860RQn.LJIJJLI(sticker) && !C699860RQn.LJJ(sticker) && !TextUtils.equals(C699860RQn.LJIIIIZZ(sticker, "AIType"), "aidance") && !C699860RQn.LJIJ(sticker)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
