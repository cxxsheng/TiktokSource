package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTDotDesensitizationConfigSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1D4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254261D4z implements InterfaceC2254221D4v {
    public final C2254151D4o LIZ;

    @Override // X.InterfaceC1024860cfR
    public final void LIZ() {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIILIIL(String str, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC1024860cfR
    public final String getTag() {
        return "FTDotDesensitizationStrategy";
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LIZJ() {
        return C1D52.LIZJ(this);
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJ() {
        return C1D52.LJFF(this);
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJII() {
        return C1D52.LJ(this);
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJIIJJI() {
        return C1D52.LIZLLL(this);
    }

    @Override // X.InterfaceC2254221D4v
    public final C1D58 getConfig() {
        return (C1D58) FTDotDesensitizationConfigSetting.LIZIZ.getValue();
    }

    @Override // X.InterfaceC2254221D4v
    public final boolean LJIILJJIL() {
        if (LJIILL() >= ((C1D53) FTDotDesensitizationConfigSetting.LIZIZ.getValue()).LIZJ()) {
            return true;
        }
        return false;
    }

    public final int LJIILL() {
        Integer intOrNull;
        C2254151D4o c2254151D4o = this.LIZ;
        String[] strArrLIZIZ = C1024920cfX.LIZIZ(c2254151D4o.LIZ, c2254151D4o.LJIJI());
        ArrayList arrayList = new ArrayList(strArrLIZIZ.length);
        int i = 0;
        for (String str : strArrLIZIZ) {
            if (str != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            } else {
                intOrNull = null;
            }
            arrayList.add(intOrNull);
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            i = 0;
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                if (num != null && num.intValue() >= ((C1D53) FTDotDesensitizationConfigSetting.LIZIZ.getValue()).LIZIZ() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJFF(C1024850cfQ avatarInfo) {
        Intrinsics.checkNotNullParameter(avatarInfo, "avatarInfo");
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC1024860cfR
    public final void LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public C2254261D4z(C2254151D4o dataRecordStrategy) {
        Intrinsics.checkNotNullParameter(dataRecordStrategy, "dataRecordStrategy");
        this.LIZ = dataRecordStrategy;
    }

    @Override // X.InterfaceC1024860cfR
    public final void LIZIZ(int i, FamiliarDotType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC1024860cfR
    public final String[] LJIIIZ(Keva keva, String str) {
        return C1D52.LIZIZ(keva, str);
    }
}
