package X;

import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174630gZ0 {
    public BulletContainerView LIZ;
    public InterfaceC1095650eVc LIZIZ;

    public static FrameLayout.LayoutParams LIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 3226745) {
                if (iHashCode != 3337239) {
                    if (iHashCode == 3556653 && str.equals("text")) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        layoutParams.setMarginStart((int) C938603ev.LIZ(12));
                        layoutParams.setMarginEnd((int) C938603ev.LIZ(16));
                        return layoutParams;
                    }
                    return null;
                }
                if (str.equals("lynx")) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 17;
                    layoutParams2.setMarginStart((int) C938603ev.LIZ(8));
                    layoutParams2.setMarginEnd((int) C938603ev.LIZ(8));
                    return layoutParams2;
                }
                return null;
            }
            if (str.equals("icon")) {
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams3.gravity = 17;
                layoutParams3.setMarginStart((int) C938603ev.LIZ(8));
                layoutParams3.setMarginEnd((int) C938603ev.LIZ(8));
                return layoutParams3;
            }
            return null;
        }
        return null;
    }

    public final void LIZIZ(String result, String schema, String schema2) {
        Map<String, Object> mapProvideMapLynxData;
        String str;
        AbstractC621880OKp<C1174720gZ9> abstractC621880OKp = new AbstractC621880OKp<C1174720gZ9>() { // from class: X.0gZ9
        };
        Intrinsics.checkNotNullParameter(result, "result");
        abstractC621880OKp.LIZJ("result", result);
        Intrinsics.checkNotNullParameter(schema, "schema");
        abstractC621880OKp.LIZJ("schema", schema);
        Intrinsics.checkNotNullParameter(schema2, "schema");
        abstractC621880OKp.LIZJ(MiPushCommandMessage.KEY_REASON, schema2);
        InterfaceC1095650eVc interfaceC1095650eVc = this.LIZIZ;
        if (interfaceC1095650eVc != null && (mapProvideMapLynxData = interfaceC1095650eVc.provideMapLynxData()) != null) {
            for (Map.Entry<String, Object> entry : mapProvideMapLynxData.entrySet()) {
                try {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        str = (String) value;
                    } else {
                        str = null;
                    }
                    abstractC621880OKp.LIZJ(key, str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mob.sea217", "app", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        abstractC621880OKp.LIZLLL();
    }
}
