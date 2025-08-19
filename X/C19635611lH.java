package X;

import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailNetRequestImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19635611lH {
    @JvmStatic
    public static GameDetailNetRequestImpl LIZ(C19632911kq request, InterfaceC19635711lI listener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GameDetailNetRequestImpl gameDetailNetRequestImpl = new GameDetailNetRequestImpl(request);
        gameDetailNetRequestImpl.LIZIZ = C19636911lU.LIZ;
        gameDetailNetRequestImpl.LIZLLL = listener;
        listener.LIZJ(gameDetailNetRequestImpl.LIZ);
        gameDetailNetRequestImpl.LIZJ = gameDetailNetRequestImpl.LIZLLL();
        return gameDetailNetRequestImpl;
    }
}
