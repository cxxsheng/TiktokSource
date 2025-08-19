package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21142717hm extends AbstractC1564450qhk<HybridCard> implements C17MI {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C17MI
    public final View Md() {
        return (View) this.b;
    }

    @Override // X.AbstractC1546330qEW
    public final void LIZ() {
        ((ArrayList) this.d).clear();
        ((HybridCard) this.b).release();
    }

    @Override // X.C17MI
    public final void yB0() {
        View hybridView;
        HybridCard hybridCard = (HybridCard) this.b;
        if (hybridCard != null && (hybridView = hybridCard.getHybridView()) != null) {
            try {
                if (!(hybridView instanceof LynxView)) {
                    return;
                }
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("m.l.lynx.svs.svsimpl.LynxSoLibLoader");
                Method[] declaredMethods = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                for (Method method : declaredMethods) {
                    if (Intrinsics.areEqual(method.getName(), "onLynxViewCreated")) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, Reflect.on(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName).field("INSTANCE", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName).get(), new Object[]{hybridView});
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.hy.im.ui.hyb41", "regkryser5", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21142717hm(HybridCard originalCard, C17ZN model) {
        super(originalCard, model);
        Intrinsics.checkNotNullParameter(originalCard, "originalCard");
        Intrinsics.checkNotNullParameter(model, "model");
    }
}
