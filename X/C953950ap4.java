package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.ExtraInfo;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ap4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C953950ap4 implements InterfaceC954050apE {
    public InterfaceC954850aqW a;

    @Override // X.InterfaceC954050apE
    public InterfaceC953990ap8 LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC954050apE
    public final void LJ() {
    }

    @Override // X.InterfaceC954140apN
    public final void setProfileContext(InterfaceC954850aqW interfaceC954850aqW) {
        this.a = interfaceC954850aqW;
    }

    @Override // X.InterfaceC954050apE
    public final void LJII(HonorWallElement elementInfo) {
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
    }

    @Override // X.InterfaceC954050apE
    public final void LJIILIIL(HonorWallElement elementInfo) {
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
    }

    @Override // X.InterfaceC954050apE
    public void LJIIL(HonorWallElement elementInfo) {
        String showEvent;
        Map<String, String> showEventParams;
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        ExtraInfo extraInfo = elementInfo.getExtraInfo();
        if (extraInfo != null && (showEvent = extraInfo.getShowEvent()) != null) {
            ExtraInfo extraInfo2 = elementInfo.getExtraInfo();
            if (extraInfo2 != null) {
                showEventParams = extraInfo2.getShowEventParams();
            } else {
                showEventParams = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (showEventParams != null) {
                linkedHashMap.putAll(showEventParams);
            }
            InterfaceC954850aqW interfaceC954850aqW = this.a;
            if (interfaceC954850aqW != null) {
                interfaceC954850aqW.sendLog(showEvent, linkedHashMap, new Object[0]);
            }
        }
    }

    @Override // X.InterfaceC954050apE
    public final boolean LJIILL(HonorWallElement elementInfo, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        ExtraInfo extraInfo = elementInfo.getExtraInfo();
        if (extraInfo != null) {
            return extraInfo.isDismissAfterClick();
        }
        return true;
    }

    public static void LJIIZILJ(C953950ap4 c953950ap4, HonorWallElement elementInfo) {
        String clickEvent;
        Map<String, String> clickEventParams;
        c953950ap4.getClass();
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        ExtraInfo extraInfo = elementInfo.getExtraInfo();
        if (extraInfo != null && (clickEvent = extraInfo.getClickEvent()) != null) {
            ExtraInfo extraInfo2 = elementInfo.getExtraInfo();
            if (extraInfo2 != null) {
                clickEventParams = extraInfo2.getClickEventParams();
            } else {
                clickEventParams = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (clickEventParams != null) {
                linkedHashMap.putAll(clickEventParams);
            }
            InterfaceC954850aqW interfaceC954850aqW = c953950ap4.a;
            if (interfaceC954850aqW != null) {
                interfaceC954850aqW.sendLog(clickEvent, linkedHashMap, new Object[0]);
            }
        }
    }

    @Override // X.InterfaceC954050apE
    public View LIZJ(InterfaceC954850aqW profileContext, Context context) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(context, "context");
        if (profileContext.I().useStandardHonorWallV3()) {
            return new C953980ap7(context, null, 0);
        }
        return new C953970ap6(context, null, 0);
    }

    @Override // X.InterfaceC954050apE
    public final boolean LJIILJJIL(HonorWallElement elementInfo, NewProfileUser user, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        ExtraInfo extraInfo = elementInfo.getExtraInfo();
        if (extraInfo != null) {
            return extraInfo.isCanClick();
        }
        return false;
    }

    @Override // X.InterfaceC954050apE
    public void LJIIIIZZ(Fragment fragment, View honourCardView, HonorWallElement elementInfo, NewProfileUser user, InterfaceC954850aqW profileContext) {
        String scheme;
        String scheme2;
        IBaseLiveActionHandler iBaseLiveActionHandler;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(honourCardView, "honourCardView");
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        try {
            LJIIZILJ(this, elementInfo);
            ExtraInfo extraInfo = elementInfo.getExtraInfo();
            if (extraInfo != null && (scheme2 = extraInfo.getScheme()) != null && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)) != null) {
                iBaseLiveActionHandler.handle(honourCardView.getContext(), scheme2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.hon1.ite.sta39", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle schame: ");
            ExtraInfo extraInfo2 = elementInfo.getExtraInfo();
            if (extraInfo2 != null) {
                scheme = extraInfo2.getScheme();
            } else {
                scheme = null;
            }
            sb.append(scheme);
            sb.append(", error: ");
            sb.append(e.getMessage());
            ALogger.e("StandardHonourCardItem", StringBuilderCache.release(sb));
            SafetyGuard.ensureNotReachHere(e, (String) null);
        }
    }
}
