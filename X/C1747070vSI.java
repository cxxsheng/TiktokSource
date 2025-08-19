package X;

import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoClickType;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoShowType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747070vSI {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public ImBanInfoShowType LIZJ;
    public ImBanInfoClickType LIZLLL;

    public final void LIZ() {
        String value;
        String value2;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        ImBanInfoClickType imBanInfoClickType = this.LIZLLL;
        if (imBanInfoClickType != null && (value2 = imBanInfoClickType.getValue()) != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("click_type", value2);
        }
        ImBanInfoShowType imBanInfoShowType = this.LIZJ;
        if (imBanInfoShowType != null && (value = imBanInfoShowType.getValue()) != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("show_type", value);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", this.LIZ);
        C1866710yZG.LJFF(this.LIZIZ, c1849320y7D.builder());
    }

    public final void LIZIZ(ImBanInfoShowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZJ = type;
    }

    public C1747070vSI(String enterFrom, String eventName) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = enterFrom;
        this.LIZIZ = eventName;
    }
}
