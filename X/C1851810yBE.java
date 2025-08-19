package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yBE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851810yBE implements InterfaceC1852260yBx {
    public final IconInfo LIZ;
    public final AbstractC1851800yBD LIZIZ;
    public final Boolean LIZJ;
    public final Pair<Integer, Integer> LIZLLL;

    public C1851810yBE() {
        this(null, null, null, new Pair(0, 0));
    }

    public C1851810yBE(IconInfo iconInfo, AbstractC1851800yBD abstractC1851800yBD, Boolean bool, Pair<Integer, Integer> avatarResizeWH) {
        Intrinsics.checkNotNullParameter(avatarResizeWH, "avatarResizeWH");
        this.LIZ = iconInfo;
        this.LIZIZ = abstractC1851800yBD;
        this.LIZJ = bool;
        this.LIZLLL = avatarResizeWH;
    }
}
