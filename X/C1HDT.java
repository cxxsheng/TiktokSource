package X;

import android.content.Context;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HDT, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HDT {
    public static final C1HDT LIZ = new C1HDT();

    public static C1HDR LIZ(C1HDT c1hdt, Context context, int i, int i2, List sourceImageList, List list, C0WPM c0wpm, C827130WQa c827130WQa, int i3) {
        boolean z;
        List<String> list2;
        if ((i3 & 16) != 0) {
            list = null;
        }
        if ((i3 & 128) != 0) {
            c0wpm = null;
        }
        int i4 = 0;
        if ((i3 & 512) != 0) {
            z = false;
        } else {
            z = true;
        }
        if ((i3 & 8192) != 0) {
            c827130WQa = null;
        }
        c1hdt.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceImageList, "sourceImageList");
        C2358291HDc c2358291HDc = new C2358291HDc();
        if (list == null) {
            list = sourceImageList;
        }
        c2358291HDc.LIZIZ = list;
        c2358291HDc.LIZ = sourceImageList;
        c2358291HDc.LIZJ = null;
        c2358291HDc.LIZLLL = new C2358381HDl();
        c2358291HDc.LJ = new C2358351HDi();
        c2358291HDc.LJFF = true;
        c2358291HDc.LJI = c0wpm;
        c2358291HDc.LJIIIIZZ = null;
        c2358291HDc.LJIIIZ = z;
        c2358291HDc.LJII = false;
        c2358291HDc.LJIIJ = c827130WQa;
        C1HDW c1hdw = new C1HDW();
        c1hdw.LIZ = 0;
        c1hdw.LIZIZ = R.drawable.__res_0x7f08220a;
        c1hdw.LIZJ = ViewCompat.MEASURED_STATE_MASK;
        c1hdw.LIZLLL = 100L;
        c1hdw.LJ = true;
        if (!CollectionUtils.isEmpty(c2358291HDc.LIZ)) {
            c1hdw.LJIJI = c2358291HDc.LIZ.size();
            c1hdw.LJII = c2358291HDc.LIZ;
            c1hdw.LJIIIIZZ = c2358291HDc.LIZIZ;
            c1hdw.LJIIIZ = c2358291HDc.LIZJ;
        }
        c1hdw.LJIIJ = c2358291HDc.LIZLLL;
        c1hdw.LJIIJJI = c2358291HDc.LJ;
        c1hdw.LJIILIIL = c2358291HDc.LJFF;
        c1hdw.LJIILJJIL = c2358291HDc.LJII;
        c1hdw.LJIILL = c2358291HDc.LJI;
        c1hdw.LJIJ = c2358291HDc.LJIIIIZZ;
        c1hdw.LJIILLIIL = c2358291HDc.LJIIIZ;
        c1hdw.LJIIZILJ = c2358291HDc.LJIIJ;
        C1HDR c1hdr = new C1HDR(context);
        if (i >= i2) {
            c1hdw.LIZ = i2 - 1;
        } else if (i < 0) {
            c1hdw.LIZ = 0;
        } else {
            c1hdw.LIZ = i;
        }
        c1hdw.LJFF = i2;
        if (!c1hdr.e) {
            c1hdr.d = c1hdw;
            ArrayList arrayList = new ArrayList();
            C1HDW c1hdw2 = c1hdr.d;
            if (c1hdw2 != null && (list2 = c1hdw2.LJII) != null) {
                int size = list2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList.add(null);
                }
            }
            C1HDW c1hdw3 = c1hdr.d;
            if (c1hdw3 != null) {
                c1hdw3.LJI = arrayList;
                List<String> list3 = c1hdw3.LJII;
                if (list3 != null && !list3.isEmpty()) {
                    C1HDW c1hdw4 = c1hdr.d;
                    int i6 = c1hdw4.LIZ;
                    if (i6 >= 0) {
                        i4 = i6;
                    }
                    c1hdw4.LIZ = i4;
                    long j = c1hdw4.LIZLLL;
                    if (j <= 0) {
                        j = 300;
                    }
                    c1hdw4.LIZLLL = j;
                    C2358381HDl c2358381HDl = c1hdw4.LJIIJ;
                    if (c2358381HDl == null) {
                        c2358381HDl = new C2358381HDl();
                    }
                    c1hdw4.LJIIJ = c2358381HDl;
                    C1HDW c1hdw5 = c1hdr.d;
                    C2358351HDi c2358351HDi = c1hdw5.LJIIJJI;
                    if (c2358351HDi == null) {
                        c2358351HDi = new C2358351HDi();
                    }
                    c1hdw5.LJIIJJI = c2358351HDi;
                } else {
                    throw new IllegalArgumentException("the parameter sourceImageList can't be empty");
                }
            }
            C1HDQ c1hdq = c1hdr.c;
            if (c1hdq != null) {
                c1hdq.d = c1hdw;
                if (c1hdw.LJIILLIIL) {
                    c1hdq.k = new C2358311HDe(c1hdq);
                }
            }
        }
        if (!c1hdr.e) {
            AlertDialog alertDialog = c1hdr.b;
            if (alertDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
            }
            c1hdr.e = true;
        }
        Intrinsics.checkNotNull(c1hdr);
        return c1hdr;
    }
}
