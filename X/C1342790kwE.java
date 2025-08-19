package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342790kwE {
    @JvmStatic
    public static HalfStickerPropDetailFragment LIZ(Bundle bundle, Function0 function0) {
        DuxBasicPanel.Builder builder;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HalfStickerPropDetailFragment halfStickerPropDetailFragment = new HalfStickerPropDetailFragment();
        C0WXY c0wxy = new C0WXY();
        try {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity == null) {
                mainActivity = ActivityStack.getValidTopActivity();
            }
            builder = C19314910ae.LIZIZ(mainActivity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ActivityStack.getValidTopActivity()), R.layout.__res_0x7f0d3728, null, false), c0wxy, function0, bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.hal1.hal12", "neins1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        }
        halfStickerPropDetailFragment.setPanelConfig(builder);
        C19314910ae.LIZ(builder, halfStickerPropDetailFragment);
        halfStickerPropDetailFragment.setArguments(bundle);
        return halfStickerPropDetailFragment;
    }
}
