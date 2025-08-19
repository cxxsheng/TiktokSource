package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.ui.image.ECFlattenUIImage2;
import com.lynx.tasm.ui.image.ECFrescoImageView;
import com.lynx.tasm.ui.image.ECLynxImageManager2;
import com.lynx.tasm.ui.image.ECUIImage;
import com.lynx.tasm.ui.image.UIImageClassWarmer;

/* renamed from: X.0zFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892980zFd extends UIImageClassWarmer {
    @Override // com.lynx.tasm.ui.image.UIImageClassWarmer, com.lynx.tasm.BehaviorClassWarmer
    public final void warmClass() {
        super.warmClass();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ECFlattenUIImage2.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ECLynxImageManager2.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ECUIImage.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ECFrescoImageView.class.getName());
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco56.ECUIImageClassWarmer2", "war1cla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
