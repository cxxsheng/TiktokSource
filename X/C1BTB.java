package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.service.PadAutoplayIconServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BTB, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BTB implements InterfaceC2209471BSs {
    public final /* synthetic */ PadAutoplayIconServiceImpl a;

    public C1BTB(PadAutoplayIconServiceImpl padAutoplayIconServiceImpl) {
        this.a = padAutoplayIconServiceImpl;
    }

    public final void LIZ(String tabTag, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNull(tabTag);
        Map<String, C20191813sn> map = C2208701BPt.LIZ;
        Intrinsics.checkNotNullParameter(tabTag, "tabTag");
        String strLJJI = C1BTA.LIZIZ.LJJI(tabTag);
        if (strLJJI == null) {
            strLJJI = "";
        }
        int iHashCode = strLJJI.hashCode();
        if (iHashCode != -1289597002) {
            if (iHashCode != -376425896) {
                if (iHashCode == 910467728 && strLJJI.equals("homepage_home")) {
                    PadAutoplayIconServiceImpl padAutoplayIconServiceImpl = this.a;
                    padAutoplayIconServiceImpl.LJIJ(padAutoplayIconServiceImpl.LJIIIIZZ);
                    return;
                }
                return;
            }
            if (!strLJJI.equals("homepage_profile")) {
                return;
            }
        } else if (!strLJJI.equals("homepage_familiar")) {
            return;
        }
        this.a.LIZJ(true);
    }

    @Override // X.InterfaceC2209471BSs
    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
        LIZ(str, str2, z, z2);
    }
}
