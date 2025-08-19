package X;

import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oDF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1468660oDF {
    public final OpenPlatformContext LIZ;

    public abstract boolean LIZ();

    public abstract void LIZIZ(String str, String str2, boolean z);

    public abstract void LIZJ(String str, String str2, boolean z);

    public abstract void LIZLLL(String str, String str2, String str3);

    public abstract void LJ(LinkScreenCastType linkScreenCastType, String str, String str2);

    public abstract void LJFF(LinkScreenCastType linkScreenCastType, String str);

    public abstract void LJI();

    public abstract void LJII(String str, int i, int i2, LinkScreenCastType linkScreenCastType, boolean z);

    public abstract void LJIIIIZZ(LinkScreenCastType linkScreenCastType, String str, boolean z);

    public AbstractC1468660oDF(OpenPlatformContext openPlatformContext) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.LIZ = openPlatformContext;
    }
}
