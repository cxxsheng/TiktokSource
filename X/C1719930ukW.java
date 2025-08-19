package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719930ukW {
    public final InputApi LIZ;
    public final InputMenuApi LIZIZ;
    public final SessionInfo LIZJ;
    public Function0<Unit> LIZLLL;
    public Function0<Unit> LJ;

    public C1719930ukW(InputApi inputApi, InputMenuApi inputMenuApi, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = inputApi;
        this.LIZIZ = inputMenuApi;
        this.LIZJ = sessionInfo;
    }
}
