package X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.revenue.adventure.AdventureState;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0BjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300370BjE implements InterfaceC267380ATd {
    public static final C300370BjE LIZ = new C300370BjE();

    public final boolean LIZJ() {
        return C0BVB.LIZ();
    }

    static {
        new CompositeDisposable();
    }

    public final AdventureState LIZ() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        JsonObject jsonObjectX5;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) == null || (jsonObjectX5 = interfaceC314510CEkDynamicService.X5()) == null) {
            return null;
        }
        return (AdventureState) GsonProtectorUtils.fromJson(new Gson(), (JsonElement) jsonObjectX5, AdventureState.class);
    }

    public final boolean LIZIZ(boolean z) {
        C644470P9m c644470P9m = C644470P9m.LIZ;
        if (C644470P9m.LJI && z) {
            ToastUtil.centerToast(R.string.__res_0x7f119f5f);
        }
        return C644470P9m.LJI;
    }

    public static void LIZLLL(TextView textView, String str) {
        try {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.adv1.adv9", "setecolwbg", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("AdventureOutService", "text color parse error: #FFFFFF");
        }
        try {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            Drawable background = textView.getBackground();
            if (background != null) {
                background.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.SRC);
            }
            textView.setBackground(background);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.rev1.adv1.adv9", "setecolwbg", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("AdventureOutService", "text background color parse error: ".concat(str));
        }
    }
}
