package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionEnum;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1582700rBB implements InterfaceC1582810rBM {
    public final InputFunctionEnum LIZ;
    public final Context LIZIZ;
    public final InputSectionType LIZJ;
    public View LIZLLL;
    public int LJ;
    public boolean LJFF;
    public C2007207mt LJI;
    public String LJII;

    @Override // X.InterfaceC1582810rBM
    public void LIZIZ(AbstractC1582200rAN bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
    }

    @Override // X.InterfaceC1582810rBM
    public final void LIZJ(AbstractC1582200rAN bridges) {
        Intrinsics.checkNotNullParameter(bridges, "bridges");
    }

    public abstract int LJIIL();

    @Override // X.InterfaceC1582810rBM
    public final InputFunctionEnum LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582810rBM
    public final boolean LJI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1582810rBM
    public final InputSectionType LJII() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1582810rBM
    public final int LJIIIZ() {
        return this.LJ;
    }

    public final InputFunctionType LJIIJJI() {
        return this.LIZ.getType();
    }

    @Override // X.InterfaceC1582810rBM
    public final void LJ() {
        if (this.LJI != null) {
            C289910BHu.LJ(new PluginProperty(this.LJII, 0), 3);
            LJIIJ(false, true);
        }
    }

    @Override // X.InterfaceC1582810rBM
    public View getView() {
        if (this.LIZLLL == null) {
            View viewInflate = LayoutInflater.from(this.LIZIZ).inflate(LJIIL(), (ViewGroup) null);
            this.LIZLLL = viewInflate;
            if (viewInflate != null) {
                viewInflate.setTag(this.LIZ);
            }
        }
        return this.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1582810rBM
    public boolean canShowRedDot() {
        C2007207mt c2007207mt = this.LJI;
        if (c2007207mt == null || c2007207mt.LIZ < C468020IGv.LIZ || ((Number) new PluginProperty(this.LJII, 0).LIZ()).intValue() >= 3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1582810rBM
    public final void LJIIIIZZ(int i) {
        this.LJ = i;
    }

    @Override // X.InterfaceC1582810rBM
    public void LJFF(AbstractC1582200rAN bridges) {
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        LiveAccessibilityHelper.LIZ(getView(), this.LIZ.getA11y());
    }

    @Override // X.InterfaceC1582810rBM
    public void LIZLLL(View view, AbstractC1582200rAN bridges) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        LJIILIIL(this.LIZ.getLogValue(), bridges.LJIILLIIL());
    }

    public static void LJIILIIL(String icon, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(icon, "icon");
        HashMap map = new HashMap();
        map.put("click_icon", icon);
        map.put("screen_type", "portrait");
        if (z) {
            str = "off";
        } else {
            str = "on";
        }
        map.put("extend_mode", str);
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.buildVsRoomLog(null, map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_comment_expansion_module_click", map, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1582810rBM
    public void LJIIJ(boolean z, boolean z2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (z) {
            View view = this.LIZLLL;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot)) != null) {
                UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            if (z2) {
                PluginProperty pluginProperty = new PluginProperty(this.LJII, 0);
                C289910BHu.LJ(pluginProperty, Integer.valueOf(((Integer) pluginProperty.LIZ()).intValue() + 1));
            }
        } else {
            View view2 = this.LIZLLL;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.red_dot)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        this.LJFF = z;
    }

    public AbstractC1582700rBB(InputFunctionEnum symbol, Context context, InputSectionType inputSectionType) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = symbol;
        this.LIZIZ = context;
        this.LIZJ = inputSectionType;
        this.LJ = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("red_dot_");
        sb.append(symbol.name());
        this.LJII = StringBuilderCache.release(sb);
    }
}
