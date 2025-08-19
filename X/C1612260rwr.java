package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG_V2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612260rwr extends AbstractC1612110rwc implements InterfaceC1612810rxk {
    public final ViewGroup d;
    public View e;
    public ViewGroup f;
    public ViewGroup g;
    public ViewGroup h;
    public InterfaceC1614080rzn i;

    @Override // X.AbstractC1612110rwc
    public final void LJI() {
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIJ(IRoom iRoom) {
    }

    @Override // X.AbstractC1612110rwc
    public final void LJII() {
        this.i = C1635900sYz.LIZJ();
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIIZZ() {
        if (!LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE.getValue().LIZJ()) {
            InterfaceC1614080rzn interfaceC1614080rzn = this.i;
            if (interfaceC1614080rzn != null) {
                interfaceC1614080rzn.ww0();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
            ALogger.i("EntranceMVI", "On EntranceContainer Unload All Views.");
        }
        this.i = null;
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIZ() {
        InterfaceC1614080rzn interfaceC1614080rzn;
        boolean zLIZIZ;
        View viewR;
        ViewGroup viewGroupCb0;
        ViewGroup viewGroupSv;
        LIVE_LANDSCAPE_OPT_CONFIG_V2 live_landscape_opt_config_v2 = LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE;
        if (live_landscape_opt_config_v2.getValue() != null && live_landscape_opt_config_v2.getValue().LIZJ()) {
            if (getContext() != null) {
                InterfaceC1614080rzn interfaceC1614080rzn2 = this.i;
                if (interfaceC1614080rzn2 != null) {
                    interfaceC1614080rzn2.KR(getContext(), getDataCenter(), this.d, this.e, this.f, this.g, this.h);
                }
                InterfaceC1614080rzn interfaceC1614080rzn3 = this.i;
                ViewGroup viewGroupBI0 = null;
                if (interfaceC1614080rzn3 != null) {
                    viewR = interfaceC1614080rzn3.R();
                } else {
                    viewR = null;
                }
                this.e = viewR;
                InterfaceC1614080rzn interfaceC1614080rzn4 = this.i;
                if (interfaceC1614080rzn4 != null) {
                    viewGroupCb0 = interfaceC1614080rzn4.cb0();
                } else {
                    viewGroupCb0 = null;
                }
                this.f = viewGroupCb0;
                InterfaceC1614080rzn interfaceC1614080rzn5 = this.i;
                if (interfaceC1614080rzn5 != null) {
                    viewGroupSv = interfaceC1614080rzn5.Sv();
                } else {
                    viewGroupSv = null;
                }
                this.g = viewGroupSv;
                InterfaceC1614080rzn interfaceC1614080rzn6 = this.i;
                if (interfaceC1614080rzn6 != null) {
                    viewGroupBI0 = interfaceC1614080rzn6.bI0();
                }
                this.h = viewGroupBI0;
                return;
            }
            return;
        }
        if (getContext() == null || (interfaceC1614080rzn = this.i) == null) {
            return;
        }
        Context context = getContext();
        DataCenter dataCenter = getDataCenter();
        ViewGroup viewGroup = this.d;
        InterfaceC1612240rwp interfaceC1612240rwp = this.a;
        if (interfaceC1612240rwp != null) {
            zLIZIZ = interfaceC1612240rwp.LIZIZ();
        } else {
            zLIZIZ = true;
        }
        interfaceC1614080rzn.Zl0(context, dataCenter, viewGroup, false, zLIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612260rwr(C1612020rwT userInfoAbility, ViewGroup mEntranceContainer) {
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        Intrinsics.checkNotNullParameter(mEntranceContainer, "mEntranceContainer");
        this.d = mEntranceContainer;
    }
}
