package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.PreviewCommonBlockDialog;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07E7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07E7 {
    public final Context LIZ;
    public final C07E8 LIZIZ;
    public final C07E6 LIZJ;

    public final void LIZ() {
        String strLIZIZ;
        String strLIZ;
        String strLIZIZ2;
        String strLIZ2;
        this.LIZJ.LIZ = this.LIZIZ.LJIIIZ();
        this.LIZJ.LIZIZ = this.LIZIZ.LJ();
        this.LIZJ.LIZJ = this.LIZIZ.LJIIIIZZ();
        this.LIZJ.LIZLLL = this.LIZIZ.LJII();
        this.LIZJ.LJIIJ = this.LIZIZ.LIZLLL();
        List<String> listLIZIZ = this.LIZIZ.LIZIZ();
        int i = 0;
        if (listLIZIZ != null) {
            int i2 = 0;
            for (Object obj : listLIZIZ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            this.LIZJ.LJIIIIZZ = str;
                        }
                    } else {
                        this.LIZJ.LJI = str;
                    }
                } else {
                    this.LIZJ.LJ = str;
                }
                i2 = i3;
            }
        }
        List<C07E9> listLIZJ = this.LIZIZ.LIZJ();
        if (listLIZJ != null) {
            for (Object obj2 : listLIZJ) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C07E9 c07e9 = (C07E9) obj2;
                if (i != 0) {
                    if (i == 1) {
                        C07E6 c07e6 = this.LIZJ;
                        if (c07e9 != null) {
                            strLIZIZ2 = c07e9.LIZIZ();
                        } else {
                            strLIZIZ2 = null;
                        }
                        c07e6.LJIJJ = strLIZIZ2;
                        C07E6 c07e62 = this.LIZJ;
                        if (c07e9 != null) {
                            strLIZ2 = c07e9.LIZ();
                        } else {
                            strLIZ2 = null;
                        }
                        c07e62.LJIJJLI = strLIZ2;
                    }
                } else {
                    C07E6 c07e63 = this.LIZJ;
                    if (c07e9 != null) {
                        strLIZIZ = c07e9.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    c07e63.LJIJ = strLIZIZ;
                    C07E6 c07e64 = this.LIZJ;
                    if (c07e9 != null) {
                        strLIZ = c07e9.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    c07e64.LJIJI = strLIZ;
                }
                i = i4;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PreviewCommonBlockDialog(this.LIZ, this.LIZJ));
    }

    public C07E7(Context mContext, C07E8 mData) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mData, "mData");
        this.LIZ = mContext;
        this.LIZIZ = mData;
        this.LIZJ = new C07E6(0);
    }
}
