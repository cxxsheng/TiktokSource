package com.bytedance.android.livesdk.interactivity.medialink.widget.mixer;

import X.C0PCQ;
import X.C0PCR;
import X.C641740OzZ;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class MediaLinkSeiCreator {
    public long LIZIZ;
    public List<C641740OzZ> LIZJ = new ArrayList();
    public final C0PCQ LIZ = new C0PCQ() { // from class: X.0PCP
        @Override // X.C0PCQ
        public final boolean LIZ(C641740OzZ c641740OzZ, C641740OzZ c641740OzZ2) {
            if (c641740OzZ == null || c641740OzZ2 == null || !TextUtils.equals(c641740OzZ.LIZIZ, c641740OzZ2.LIZIZ) || !TextUtils.equals(c641740OzZ.LIZJ, c641740OzZ2.LIZJ) || c641740OzZ.LIZLLL != c641740OzZ2.LIZLLL || c641740OzZ.LJ != c641740OzZ2.LJ || c641740OzZ.LJFF != c641740OzZ2.LJFF || c641740OzZ.LJI != c641740OzZ2.LJI || c641740OzZ.LJII != c641740OzZ2.LJII || c641740OzZ.LJIIJ != c641740OzZ2.LJIIJ) {
                return false;
            }
            return true;
        }
    };

    static {
        C0PCR.LIZ.getValue().floatValue();
    }
}
