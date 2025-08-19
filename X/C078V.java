package X;

import Y.ACListenerS5S0300000_3;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.078V, reason: invalid class name */
/* loaded from: classes34.dex */
public class C078V implements InterfaceC1673906aE {
    public final boolean LIZ;
    public DataCenter LIZIZ;
    public InterfaceC18534077p LJIIIZ;
    public final boolean LJIIJ;
    public final Map<ExtendedToolbarButton, View> LIZJ = new HashMap();
    public final Map<ExtendedToolbarButton, C078W> LIZLLL = new HashMap();
    public final Map<ExtendedToolbarButton, C078W> LJ = new HashMap();
    public final Map<ExtendedToolbarButton, C1888507Lc> LJFF = new HashMap();
    public final Map<ExtendedToolbarButton, String> LJI = new HashMap();
    public final PublishSubject<C078X> LJII = PublishSubject.create();
    public final PublishSubject<C1671606Zr> LJIIIIZZ = PublishSubject.create();
    public boolean LJIIJJI = false;
    public boolean LJIIL = false;
    public boolean LJIILIIL = false;

    public final boolean LJIL() {
        Iterator<ExtendedToolbarButton> it = AnonymousClass0787.LIZJ.iterator();
        while (it.hasNext()) {
            if (LJIJJ(it.next())) {
                return true;
            }
        }
        return false;
    }

    public final void LJJI() {
        InterfaceC18534077p interfaceC18534077p;
        ArrayList<ExtendedToolbarButton> arrayListLIZLLL;
        if (this.LJIIJJI || (interfaceC18534077p = this.LJIIIZ) == null || (arrayListLIZLLL = interfaceC18534077p.LIZLLL()) == null) {
            return;
        }
        for (int i = 0; i < arrayListLIZLLL.size(); i++) {
            C07GT c07gtLIZLLL = C07GT.LIZLLL();
            ExtendedToolbarButton extendedToolbarButton = arrayListLIZLLL.get(i);
            c07gtLIZLLL.getClass();
            C07GT.LJI("livesdk_toolbar_icon_show", extendedToolbarButton, i);
        }
    }

    public final void LJII(ToolbarButton toolbarButton) {
        ExtendedToolbarButton.g.getClass();
        LJI(C1673706aC.LIZ(toolbarButton));
    }

    public C078W LJIIL(ExtendedToolbarButton extendedToolbarButton) {
        return (C078W) ((HashMap) this.LIZLLL).get(extendedToolbarButton);
    }

    public final C078W LJIILIIL(ToolbarButton toolbarButton) {
        ExtendedToolbarButton.g.getClass();
        return LJIIL(C1673706aC.LIZ(toolbarButton));
    }

    public final String LJIILL(ToolbarButton toolbarButton) {
        ExtendedToolbarButton.g.getClass();
        return LJIILJJIL(C1673706aC.LIZ(toolbarButton));
    }

    public final C1888507Lc LJIILLIIL(ExtendedToolbarButton extendedToolbarButton) {
        Map<ExtendedToolbarButton, C1888507Lc> map = this.LJFF;
        if (map == null) {
            return null;
        }
        return (C1888507Lc) ((HashMap) map).get(extendedToolbarButton);
    }

    public final void LJIIZILJ(Object obj) {
        if (obj instanceof InterfaceC18534077p) {
            this.LJIIIZ = (InterfaceC18534077p) obj;
        }
    }

    public final boolean LJIJI(ToolbarButton toolbarButton) {
        ExtendedToolbarButton.g.getClass();
        return LJIJ(C1673706aC.LIZ(toolbarButton));
    }

    @Override // X.InterfaceC1673906aE
    public final void LIZ(ExtendedToolbarButton extendedToolbarButton) {
        if (extendedToolbarButton == null) {
            return;
        }
        if (NewCommonSlotOpt.LIZIZ() && LJIIJJI(extendedToolbarButton, "show ")) {
            return;
        }
        LJIIIIZZ(extendedToolbarButton, true);
    }

    @Override // X.InterfaceC1673906aE
    public final void LJ(ExtendedToolbarButton extendedToolbarButton) {
        if (extendedToolbarButton == null) {
            return;
        }
        extendedToolbarButton.LJFF().equals("FAST_GIFT");
        if (NewCommonSlotOpt.LIZIZ() && LJIIJJI(extendedToolbarButton, "dismiss ")) {
            return;
        }
        LJIIIIZZ(extendedToolbarButton, false);
    }

    public final void LJI(ExtendedToolbarButton extendedToolbarButton) {
        ((HashMap) this.LJI).remove(extendedToolbarButton);
        this.LJIIIIZZ.onNext(new C1671606Zr(extendedToolbarButton, false));
    }

    public final boolean LJIJJ(ExtendedToolbarButton extendedToolbarButton) {
        View view;
        if (extendedToolbarButton == null || (view = (View) ((HashMap) this.LIZJ).get(extendedToolbarButton)) == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJIJJLI(ToolbarButton toolbarButton) {
        if (toolbarButton == null) {
            return false;
        }
        Map<ExtendedToolbarButton, View> map = this.LIZJ;
        ExtendedToolbarButton.g.getClass();
        View view = (View) ((HashMap) map).get(C1673706aC.LIZ(toolbarButton));
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public C078V(boolean z) {
        this.LJIIJ = false;
        this.LIZ = z;
        if (z) {
            this.LJIIJ = C07HU.LIZ.getValue().booleanValue();
        }
    }

    public final String LJIILJJIL(ExtendedToolbarButton extendedToolbarButton) {
        if (extendedToolbarButton == null) {
            return "";
        }
        if (((HashMap) this.LJI).containsKey(extendedToolbarButton)) {
            return (String) ((HashMap) this.LJI).get(extendedToolbarButton);
        }
        String strLJI = extendedToolbarButton.LJI();
        if (TextUtils.isEmpty(strLJI)) {
            return "";
        }
        for (Map.Entry entry : ((HashMap) this.LJI).entrySet()) {
            if (TextUtils.equals(strLJI, ((ExtendedToolbarButton) entry.getKey()).LJI())) {
                return (String) entry.getValue();
            }
        }
        return "";
    }

    public final boolean LJIJ(ExtendedToolbarButton extendedToolbarButton) {
        if (extendedToolbarButton == null) {
            return false;
        }
        if (((HashMap) this.LJI).containsKey(extendedToolbarButton)) {
            return true;
        }
        if (extendedToolbarButton instanceof C1673606aB) {
            return false;
        }
        String strLJI = extendedToolbarButton.LJI();
        if (TextUtils.isEmpty(strLJI)) {
            return false;
        }
        Iterator it = ((HashMap) this.LJI).keySet().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(strLJI, ((ExtendedToolbarButton) it.next()).LJI())) {
                return true;
            }
        }
        return ((HashMap) this.LJI).containsKey(extendedToolbarButton);
    }

    public final void LJJIII(DataCenter dataCenter) {
        String strValueOf;
        String str;
        boolean zBooleanValue;
        if (dataCenter == null) {
            strValueOf = "null";
        } else {
            strValueOf = String.valueOf(dataCenter.hashCode());
        }
        if (this.LIZ) {
            str = "unfold";
        } else {
            str = "fold";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" tm dataCenter ");
        sb.append(strValueOf);
        sb.append(" tm:");
        sb.append(String.valueOf(hashCode()));
        String string = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(string, "string");
        ALogger.i("NewToolbarLog", string);
        this.LIZIZ = dataCenter;
        if (this.LJIIL && dataCenter != null) {
            if (((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                zBooleanValue = false;
            } else {
                zBooleanValue = LiveInfraSettingKeys.LIVE_DYNAMIC_TOOLBAR_MODIFY_PERMUTATION.getValue().booleanValue();
            }
            this.LJIIJJI = zBooleanValue;
        }
    }

    public final void LJJIIZI(boolean z) {
        for (Map.Entry entry : ((HashMap) this.LIZJ).entrySet()) {
            if (((HashMap) this.LIZJ).get(entry.getKey()) != null) {
                LJJIFFI((View) entry.getValue(), (ExtendedToolbarButton) entry.getKey());
                if (z && NewCommonSlotOpt.LIZIZ()) {
                    Object key = entry.getKey();
                    C078W c078w = (C078W) ((HashMap) this.LJ).get(key);
                    if (!this.LJIIJJI && new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_TOOLBAR_MANAGER_DOU_LITE_FIX_ON_HIDE
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        c078w = (C078W) ((HashMap) this.LIZLLL).get(key);
                    }
                    if (((HashMap) this.LJFF).get(key) != null && c078w != null) {
                        ((HashMap) this.LJFF).remove(key);
                        c078w.onHide(false);
                    }
                    if ((c078w instanceof InterfaceC1814406wt) && this.LIZIZ != null) {
                        ((InterfaceC1814406wt) c078w).onDestroy();
                    }
                }
            }
        }
        ((HashMap) this.LIZJ).clear();
        if (LiveInfraSettingKeys.FIX_TOOLBAR_MANAGER_LEAK_CONTEXT.getValue().booleanValue()) {
            ((HashMap) this.LJFF).clear();
        }
        if (z) {
            ((HashMap) this.LIZLLL).clear();
            ((HashMap) this.LJ).clear();
        }
    }

    @Override // X.InterfaceC1673906aE
    public final void LIZJ(C078W c078w, ToolbarButton toolbarButton) {
        ExtendedToolbarButton.g.getClass();
        LIZIZ(C1673706aC.LIZ(toolbarButton), c078w);
    }

    @Override // X.InterfaceC1673906aE
    public final void LJFF(C078W c078w, ToolbarButton toolbarButton) {
        ExtendedToolbarButton.g.getClass();
        LJJIIJZLJL(C1673706aC.LIZ(toolbarButton), c078w);
    }

    public final void LJIIJ(ToolbarButton toolbarButton, String str) {
        ExtendedToolbarButton.g.getClass();
        LJIIIZ(C1673706aC.LIZ(toolbarButton), str);
    }

    public final void LJIIIZ(ExtendedToolbarButton extendedToolbarButton, String str) {
        ((HashMap) this.LJI).put(extendedToolbarButton, str);
        this.LJIIIIZZ.onNext(new C1671606Zr(extendedToolbarButton, true));
    }

    public final void LJJIJ(C1888507Lc c1888507Lc, C078W c078w) {
        if (!this.LJIIJJI && NewCommonSlotOpt.LIZIZ() && ((HashMap) this.LIZLLL).containsValue(c078w)) {
            c078w.KC(c1888507Lc);
        }
    }

    @Override // X.InterfaceC1673906aE
    public final void LIZLLL(ToolbarButton toolbarButton, AbstractC1128204Mr abstractC1128204Mr) {
        ALogger.i("ToolbarCommand", abstractC1128204Mr.getClass().getSimpleName());
        Map<ExtendedToolbarButton, C078W> map = this.LIZLLL;
        ExtendedToolbarButton.g.getClass();
        C078W c078w = (C078W) ((HashMap) map).get(C1673706aC.LIZ(toolbarButton));
        if (c078w != null) {
            c078w.qd(abstractC1128204Mr);
        }
    }

    public final boolean LJIIJJI(ExtendedToolbarButton extendedToolbarButton, String str) {
        if ((!this.LJIIJJI || !NewCommonSlotOpt.stopToolbarManager()) && !C077T.LIZ.contains(extendedToolbarButton.LJFF())) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop ");
        sb.append(str);
        sb.append(extendedToolbarButton.LJFF());
        ALogger.i("COMMON_SLOT_FILTER", StringBuilderCache.release(sb));
        return true;
    }

    public final void LJJIFFI(View view, ExtendedToolbarButton extendedToolbarButton) {
        C078W c078w;
        if (!this.LJIIJJI && (c078w = (C078W) ((HashMap) this.LIZLLL).get(extendedToolbarButton)) != null) {
            DataCenter dataCenter = this.LIZIZ;
            if (dataCenter != null) {
                c078w.j0(view, dataCenter);
            }
            view.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
    }

    public final void LJJIIJZLJL(ExtendedToolbarButton extendedToolbarButton, C078W c078w) {
        View view = (View) ((HashMap) this.LIZJ).get(extendedToolbarButton);
        if (view != null) {
            LJJIFFI(view, extendedToolbarButton);
        }
        C078W c078w2 = (C078W) ((HashMap) this.LIZLLL).remove(extendedToolbarButton);
        if (extendedToolbarButton.a) {
            DataCenter dataCenter = this.LIZIZ;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("tool_bar_button_unload", extendedToolbarButton);
            }
            if (c078w == null) {
                c078w = c078w2;
            }
            this.LJII.onNext(new C078X(extendedToolbarButton, c078w, false));
        }
        LJIIIIZZ(extendedToolbarButton, false);
    }

    @Override // X.InterfaceC1673906aE
    public void LIZIZ(ExtendedToolbarButton extendedToolbarButton, C078W c078w) {
        if (c078w == null) {
            return;
        }
        View view = (View) ((HashMap) this.LIZJ).get(extendedToolbarButton);
        if (view != null) {
            LJJIFFI(view, extendedToolbarButton);
        }
        ((HashMap) this.LIZLLL).put(extendedToolbarButton, c078w);
        if (view != null) {
            LJJII(view, extendedToolbarButton);
        }
        if (extendedToolbarButton instanceof C1673606aB) {
            ToolbarButton toolbarButton = ((C1673606aB) extendedToolbarButton).i;
            if (toolbarButton == ToolbarButton.GIFT) {
                ALogger.i("ttlive_gift", "load Gift icon");
            } else if (toolbarButton == ToolbarButton.FAST_GIFT) {
                ALogger.i("ttlive_gift", "load FastGift icon");
            } else if (toolbarButton == ToolbarButton.COMMERCE) {
                ALogger.i("ttlive_gift", "load commerce icon");
            }
            DataCenter dataCenter = this.LIZIZ;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("tool_bar_button_load", extendedToolbarButton);
            }
            this.LJII.onNext(new C078X(extendedToolbarButton, c078w, true));
        }
    }

    public final void LJIIIIZZ(ExtendedToolbarButton extendedToolbarButton, boolean z) {
        int i;
        InterfaceC18534077p interfaceC18534077p;
        if (this.LIZ && (interfaceC18534077p = this.LJIIIZ) != null) {
            if (this.LJIIJJI) {
                return;
            }
            if (z) {
                interfaceC18534077p.LJFF(extendedToolbarButton, this);
                return;
            } else {
                interfaceC18534077p.LIZ(extendedToolbarButton, this);
                return;
            }
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        LJJIIJ(extendedToolbarButton, i);
        if (this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mutex is null when handle ");
            sb.append(extendedToolbarButton.LJFF());
            sb.append(", show: ");
            sb.append(z);
            C078U.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final void LJJIIZ(C1888507Lc c1888507Lc, C078W c078w) {
        DataCenter dataCenter;
        ExtendedToolbarButton extendedToolbarButtonExtended;
        if (!NewCommonSlotOpt.LIZIZ() || (dataCenter = this.LIZIZ) == null) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) dataCenter.get("data_is_anchor", (String) bool)).booleanValue();
        boolean z = !this.LIZ;
        Intrinsics.checkNotNullParameter(c1888507Lc, "<this>");
        ToolbarButton toolbarButtonLIZIZ = C1622900sE1.LIZIZ(c1888507Lc, zBooleanValue, z);
        if (toolbarButtonLIZIZ != null && (extendedToolbarButtonExtended = toolbarButtonLIZIZ.extended()) != null) {
            if (c1888507Lc.LIZ == 26 && ((Boolean) this.LIZIZ.get("data_has_interact_more", (String) bool)).booleanValue()) {
                LJ(ToolbarButton.INTERACTION.extended());
            }
            LJJIIJZLJL(extendedToolbarButtonExtended, c078w);
            if (((HashMap) this.LJFF).get(extendedToolbarButtonExtended) != null) {
                ((HashMap) this.LJFF).remove(extendedToolbarButtonExtended);
                if (!this.LJIIJJI && c078w != null) {
                    c078w.onHide(c1888507Lc.LJIIJJI.LIZIZ);
                }
            }
        }
    }

    public final void LJJ(C1888507Lc c1888507Lc, C078W c078w) {
        ExtendedToolbarButton extendedToolbarButtonExtended;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarManager#loadNetButton, buttonId = ");
        sb.append(c1888507Lc.toString());
        ALogger.e("dzy-toolbar", StringBuilderCache.release(sb));
        if (!NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dataCenter is null, when tm:");
            sb2.append(String.valueOf(hashCode()));
            String string = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(string, "string");
            ALogger.e("NewToolbarLog", string);
            C1623170sES.LIZ(c1888507Lc.LIZ, ToolbarReasonTag.TOOLBAR_MANAGER_ERROR, "dataCenter is null");
            return;
        }
        ToolbarButton toolbarButtonLIZIZ = C1622900sE1.LIZIZ(c1888507Lc, ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue(), !this.LIZ);
        if (toolbarButtonLIZIZ != null && (extendedToolbarButtonExtended = toolbarButtonLIZIZ.extended()) != null) {
            ((HashMap) this.LJFF).put(extendedToolbarButtonExtended, c1888507Lc);
            if (((HashMap) this.LIZJ).get(extendedToolbarButtonExtended) == null && this.LIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("view is null, when tm:");
                sb3.append(String.valueOf(hashCode()));
                String string2 = StringBuilderCache.release(sb3);
                Intrinsics.checkNotNullParameter(string2, "string");
                ALogger.e("NewToolbarLog", string2);
                C1623170sES.LIZ(c1888507Lc.LIZ, ToolbarReasonTag.TOOLBAR_MANAGER_ERROR, "view is null");
            }
            LIZIZ(extendedToolbarButtonExtended, c078w);
            return;
        }
        C1623170sES.LIZ(c1888507Lc.LIZ, ToolbarReasonTag.TOOLBAR_MANAGER_ERROR, "local button is null");
    }

    public final void LJJII(View view, ExtendedToolbarButton extendedToolbarButton) {
        C078W c078w = (C078W) ((HashMap) this.LIZLLL).get(extendedToolbarButton);
        if (this.LJIIJJI) {
            return;
        }
        boolean z = true;
        if (c078w != null) {
            if (!(c078w instanceof InterfaceC1702206en)) {
                view.setVisibility(0);
            }
            LJIIIIZZ(extendedToolbarButton, true);
            if (extendedToolbarButton == ToolbarButton.COMMERCE.extended()) {
                ALogger.i("ToolbarPreload", "commerce new set");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS5S0300000_3(this, extendedToolbarButton, c078w, 6));
            long jUptimeMillis = SystemClock.uptimeMillis();
            DataCenter dataCenter = this.LIZIZ;
            if (dataCenter != null) {
                c078w.LLLLLLIL(view, dataCenter);
                if (this.LJIIJ && extendedToolbarButton.a) {
                    c078w.ry(((C1673606aB) extendedToolbarButton).i);
                }
                if (NewCommonSlotOpt.LIZIZ() && ((HashMap) this.LJFF).get(extendedToolbarButton) != null) {
                    c078w.Fq((C1888507Lc) ((HashMap) this.LJFF).get(extendedToolbarButton));
                }
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis2 >= 10) {
                ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toolbar_loading_");
                sb.append(extendedToolbarButton.LJFF());
                iLiveUxTracer.traceDirectDuration(StringBuilderCache.release(sb), jUptimeMillis2);
            }
        } else {
            z = false;
        }
        if (extendedToolbarButton instanceof C1673606aB) {
            ToolbarButton toolbarButton = ((C1673606aB) extendedToolbarButton).i;
            if (toolbarButton == ToolbarButton.GIFT) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Gift onToolbarButtonReady(), behavior valid: ");
                sb2.append(z);
                ALogger.i("ToolbarManager", StringBuilderCache.release(sb2));
                return;
            }
            if (toolbarButton == ToolbarButton.FAST_GIFT) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("FastGift onToolbarButtonReady(), behavior valid: ");
                sb3.append(z);
                ALogger.i("ToolbarManager", StringBuilderCache.release(sb3));
                return;
            }
            if (toolbarButton != ToolbarButton.COMMERCE) {
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Commerce onToolbarButtonReady(), behavior valid: ");
            sb4.append(z);
            ALogger.i("ToolbarManager", StringBuilderCache.release(sb4));
        }
    }

    public final void LJJIIJ(ExtendedToolbarButton extendedToolbarButton, int i) {
        DataCenter dataCenter;
        View view = (View) ((HashMap) this.LIZJ).get(extendedToolbarButton);
        if (view != null && extendedToolbarButton != null && ((HashMap) this.LIZLLL).get(extendedToolbarButton) != null) {
            UIUtils.setViewVisibility(view, i);
            if (this.LIZIZ != null && i == 0 && (TextUtils.equals(extendedToolbarButton.LJFF(), "GIFT") || TextUtils.equals(extendedToolbarButton.LJFF(), "FAST_GIFT") || TextUtils.equals(extendedToolbarButton.LJFF(), "COMMERCE") || TextUtils.equals(extendedToolbarButton.LJFF(), "GROUP_PURCHASE"))) {
                this.LIZIZ.lambda$put$1("data_toolbar_visible", extendedToolbarButton.LJFF());
            }
            if (extendedToolbarButton instanceof C1673606aB) {
                LIZLLL(((C1673606aB) extendedToolbarButton).i, new C078Z(i));
            }
            if (this.LIZ && (dataCenter = this.LIZIZ) != null && ((Boolean) dataCenter.get("cmd_hide_other_toolbar", (String) Boolean.FALSE)).booleanValue()) {
                this.LIZIZ.lambda$put$1("cmd_toolbar_visibility_controller", new Pair(extendedToolbarButton, Integer.valueOf(i)));
            }
        }
    }
}
