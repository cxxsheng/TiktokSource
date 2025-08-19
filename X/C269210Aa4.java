package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.WantListenInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aa4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269210Aa4 {
    public static final String LIZ(MusicPanel musicPanel) {
        boolean zBooleanValue;
        long jLJIILIIL;
        boolean zLJFF;
        KtvMusic music;
        WantListenInfo wantListenInfoLJJIIZ;
        String strLJJIIJ;
        String strLJJIIJ2;
        KtvMusic music2;
        Boolean boolIsAnchor;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (boolIsAnchor = interfaceC1591810rPsLJIIJ.isAnchor()) != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null) {
            jLJIILIIL = music2.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        InterfaceC269870Ab8 interfaceC269870Ab8 = C269880Ab9.LIZ;
        if (interfaceC269870Ab8 != null) {
            zLJFF = interfaceC269870Ab8.LJFF(jLJIILIIL);
        } else {
            zLJFF = false;
        }
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (wantListenInfoLJJIIZ = music.LJJIIZ()) != null) {
            long wantListenCount = wantListenInfoLJJIIZ.getWantListenCount();
            if (wantListenCount > 1) {
                if (!zBooleanValue && zLJFF) {
                    strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119efb, Long.valueOf(wantListenCount - 1));
                } else {
                    strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119e86, Long.valueOf(wantListenCount));
                }
                Intrinsics.checkNotNull(strLJJIIJ2);
                return strLJJIIJ2;
            }
            if (wantListenCount == 1) {
                if (!zBooleanValue && zLJFF) {
                    strLJJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f119e87);
                } else {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119e86, Long.valueOf(wantListenCount));
                }
                Intrinsics.checkNotNull(strLJJIIJ);
                return strLJJIIJ;
            }
            return "";
        }
        return "";
    }
}
