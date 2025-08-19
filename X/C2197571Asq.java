package X;

import android.app.Dialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle11Dialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle12Dialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle13Dialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle14Dialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle2Dialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle6Dialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle7Dialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Asq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197571Asq {
    public static final C2197571Asq LIZ = new C2197571Asq();

    public static boolean LIZ(Context context, C2197541Asn config, GuideUseLunaDialogScene scene, Function0 function0) {
        Dialog guideUseLunaNewStyle6Dialog;
        C2196331Aqq c2196331Aqq;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!GuideUseLunaUtils.LJJIFFI() || ((c2196331Aqq = config.LJIILJJIL) != null && c2196331Aqq.LIZ())) {
            config.LJIJJ.c = System.currentTimeMillis();
            int i = config.LJIILIIL;
            if (i != 6) {
                if (i != 7) {
                    switch (i) {
                        case 11:
                            guideUseLunaNewStyle6Dialog = new GuideUseLunaNewStyle11Dialog(context, config);
                            break;
                        case 12:
                            guideUseLunaNewStyle6Dialog = new GuideUseLunaNewStyle12Dialog(context, config);
                            break;
                        case 13:
                            guideUseLunaNewStyle6Dialog = new GuideUseLunaNewStyle13Dialog(context, config);
                            break;
                        case 14:
                            guideUseLunaNewStyle6Dialog = new GuideUseLunaNewStyle14Dialog(context, config);
                            break;
                        default:
                            guideUseLunaNewStyle6Dialog = new GuideUseLunaNewStyle2Dialog(context, config);
                            break;
                    }
                } else {
                    guideUseLunaNewStyle6Dialog = new GuideUseLunaNewStyle7Dialog(context, config);
                }
            } else {
                guideUseLunaNewStyle6Dialog = new GuideUseLunaNewStyle6Dialog(context, config);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(guideUseLunaNewStyle6Dialog);
            return true;
        }
        function0.invoke();
        return false;
    }
}
