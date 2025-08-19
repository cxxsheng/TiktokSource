package X;

import Y.ACListenerS249S0200000_16;
import Y.ACListenerS543S0100000_16;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rk2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708550Rk2 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        AVServiceImpl.LIZIZ().avSettingsService().showMvThemeRecordMode();
    }

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ).getAbsolutePath());
        sb.append(File.separator);
        sb.append("mvtheme");
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        String strLIZJ = LIZJ(str);
        if (!new File(strLIZJ).exists()) {
            new File(strLIZJ).mkdirs();
        }
        return strLIZJ;
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZLLL(MvThemeData mvThemeData) {
        Effect effect;
        if (mvThemeData == null || (effect = mvThemeData.a) == null || C619602Nb.LIZ(effect.getTags())) {
            return false;
        }
        return mvThemeData.a.getTags().contains("NeedLocalAlgorithm");
    }

    public static boolean LJ(MvThemeData mvThemeData) {
        Effect effect;
        if (mvThemeData == null || (effect = mvThemeData.a) == null || C619602Nb.LIZ(effect.getTags())) {
            return false;
        }
        return mvThemeData.a.getTags().contains("NeedServerAlgorithm");
    }

    public static void LJFF(Activity activity, MvThemeData mvThemeData, DialogInterfaceOnClickListenerC433830Gt0 dialogInterfaceOnClickListenerC433830Gt0, DialogInterface.OnCancelListener onCancelListener) throws Resources.NotFoundException {
        Effect effect;
        if (activity != null && !activity.isFinishing() && mvThemeData != null && (effect = mvThemeData.a) != null) {
            String key = effect.getId();
            Intrinsics.checkNotNullParameter(key, "key");
            if (KevaSpAopHook.getSharedPreferences(C2317371Fga.LIZ, "mv_template", 0).getBoolean(key, false)) {
                if (dialogInterfaceOnClickListenerC433830Gt0 != null) {
                    dialogInterfaceOnClickListenerC433830Gt0.onClick(null, 0);
                    return;
                }
                return;
            }
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = activity.getResources().getString(R.string.tip);
            String string = activity.getResources().getString(R.string.__res_0x7f1100cb);
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZ = string;
            c2260271DSc.LJIJJLI = onCancelListener;
            c1drd.LIZIZ(activity.getResources().getString(R.string.__res_0x7f1100c7), new ACListenerS249S0200000_16(mvThemeData, dialogInterfaceOnClickListenerC433830Gt0, 2));
            c1drd.LIZ(activity.getResources().getString(R.string.__res_0x7f1100c8), new ACListenerS543S0100000_16(onCancelListener, 18));
            CreativeStyleDialogFactory.LIZ(activity, 1413, c1drd).show();
        }
    }
}
