package X;

import Y.AComparatorS58S0000000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.widget.ControlButton;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08U8, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08U8 extends RecyclerView.Adapter<C08U9> {
    public final C08UC a;
    public final Lazy b;

    public final List<C08UB> LLLLJI() {
        return (List) this.b.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLJI().size();
    }

    public C08U8(C1451950nmI menuBtnClickListener) {
        Intrinsics.checkNotNullParameter(menuBtnClickListener, "menuBtnClickListener");
        this.a = menuBtnClickListener;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(18));
    }

    public final boolean LLLLIL(int i) {
        Object next;
        Iterator<T> it = LLLLJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C08UB) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C08UB c08ub = (C08UB) next;
        if (c08ub == null) {
            return false;
        }
        return c08ub.LIZIZ;
    }

    public final void LLLLL(List<C08UB> list) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (C08UB c08ub : list) {
            if (hashSet.add(Integer.valueOf(c08ub.LIZ))) {
                arrayList.add(c08ub);
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS58S0000000_4(0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshAllMenuList menuListSize=");
        sb.append(((ArrayList) list).size());
        sb.append(", handledListSize=");
        sb.append(arrayList.size());
        ALogger.i("LiveGameControlMenuListAdapter", StringBuilderCache.release(sb));
        LLLLJI().clear();
        LLLLJI().addAll(arrayList);
    }

    public final boolean LLLLLIL(C08UB menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Iterator<C08UB> it = LLLLJI().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().LIZ == menuItem.LIZ) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendOrRefreshMenuItem findIndex=");
        sb.append(i);
        sb.append(", menuTyp=");
        sb.append(menuItem.LIZ);
        sb.append(", checkedStatus=");
        sb.append(menuItem.LIZIZ);
        ALogger.i("LiveGameControlMenuListAdapter", StringBuilderCache.release(sb));
        if (i < 0) {
            ArrayList arrayList = new ArrayList(LLLLJI());
            arrayList.add(menuItem);
            LLLLL(arrayList);
            ((C1451950nmI) this.a).LIZ(menuItem.LIZ, true);
            notifyDataSetChanged();
            return true;
        }
        if (LLLLJI().get(i).LIZIZ == menuItem.LIZIZ) {
            return false;
        }
        LLLLJI().get(i).LIZIZ = menuItem.LIZIZ;
        notifyItemChanged(i);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d423d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08U9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        final ControlButton controlButton;
        int i2;
        int i3;
        int i4;
        int i5;
        ControlButton controlButton2;
        C08U9 viewHolder2 = (C08U9) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        final C08UB floatWindowMenuItem = LLLLJI().get(i);
        final C08UC menuBtnClickListener = this.a;
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(floatWindowMenuItem, "floatWindowMenuItem");
        Intrinsics.checkNotNullParameter(menuBtnClickListener, "menuBtnClickListener");
        C08UB c08ub = viewHolder2.b;
        if (c08ub != null && c08ub.LIZ == floatWindowMenuItem.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            viewHolder2.b = floatWindowMenuItem;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.e7l);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ControlButton) && (controlButton2 = (ControlButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                controlButton2.setChecked(floatWindowMenuItem.LIZIZ);
                return;
            }
            return;
        }
        viewHolder2.b = floatWindowMenuItem;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.e7l);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ControlButton) || (controlButton = (ControlButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) == null) {
            return;
        }
        int i6 = floatWindowMenuItem.LIZ;
        if (i6 != 0) {
            if (i6 != 2) {
                if (i6 != 4) {
                    if (i6 != 8) {
                        if (i6 != 16 && i6 == 32) {
                            i4 = R.string.__res_0x7f11ae92;
                            i3 = R.drawable.__res_0x7f086963;
                        } else {
                            i4 = R.string.__res_0x7f119807;
                            i3 = R.drawable.__res_0x7f086971;
                        }
                    } else {
                        i4 = R.string.__res_0x7f1198ff;
                        i3 = R.drawable.__res_0x7f086972;
                    }
                } else {
                    i2 = R.drawable.__res_0x7f08661a;
                    i3 = R.drawable.__res_0x7f086619;
                    i4 = R.string.__res_0x7f1197a8;
                    i5 = R.string.__res_0x7f1197a7;
                }
            } else {
                i4 = R.string.__res_0x7f1197a5;
                i3 = R.drawable.__res_0x7f086b60;
            }
            i5 = i4;
            i2 = i3;
        } else {
            i2 = R.drawable.__res_0x7f086a85;
            i3 = R.drawable.__res_0x7f086a86;
            i4 = R.string.__res_0x7f1197a9;
            i5 = R.string.__res_0x7f1197aa;
        }
        boolean z2 = floatWindowMenuItem.LIZIZ;
        controlButton.b = i2;
        controlButton.c = i3;
        controlButton.d = R.color.__res_0x7f061f62;
        controlButton.e = R.color.__res_0x7f061f62;
        controlButton.f = i4;
        controlButton.g = i5;
        controlButton.j = z2;
        controlButton.LIZ();
        controlButton.setVisibility(0);
        controlButton.setDescVisibility(0);
        controlButton.setOnViewClickListener(new C08TR() { // from class: X.0nmG
            @Override // X.C08TR
            public final void onClick() {
                String strRelease;
                C08U8 c08u8;
                DataCenter dataCenter;
                boolean z3 = controlButton.j;
                C08UB c08ub2 = floatWindowMenuItem;
                c08ub2.LIZIZ = z3;
                C08UC c08uc = menuBtnClickListener;
                int i7 = c08ub2.LIZ;
                C1451950nmI c1451950nmI = (C1451950nmI) c08uc;
                c1451950nmI.getClass();
                if (i7 == 4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("currentIsPause:");
                    sb.append(c1451950nmI.LIZ.k.LLLLIL(4));
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                FloatWindowTrace.LJII(i7, "game_float_window_click_menu_item", strRelease);
                if (i7 != 0 && i7 != 2) {
                    if (i7 != 4) {
                        if (i7 != 8 && i7 != 16 && i7 != 32) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onMenuClick, but type not identify: ");
                            sb2.append(i7);
                            ALogger.e("FloatWindow#LiveGameControlView", StringBuilderCache.release(sb2));
                            return;
                        }
                    } else {
                        C1451960nmJ c1451960nmJ = c1451950nmI.LIZ;
                        if (c1451960nmJ.k == null) {
                            ALogger.e("FloatWindow#LiveGameControlView", "handlePauseMenuClick mMenuListAdapter is null");
                            return;
                        }
                        DataCenter dataCenter2 = c1451960nmJ.h;
                        if (dataCenter2 != null && ((Integer) dataCenter2.get("cmd_broadcast_game_live_intercept_state", (String) 0)).intValue() != 0) {
                            DataCenter dataCenter3 = c1451960nmJ.h;
                            if (dataCenter3 == null) {
                                return;
                            }
                            dataCenter3.lambda$put$1("cmd_broadcast_game_live_recover_error", Boolean.TRUE);
                            return;
                        }
                        boolean zLLLLIL = c1451960nmJ.k.LLLLIL(4);
                        if (((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode() != 0 || ((dataCenter = c1451960nmJ.h) != null && ((Integer) dataCenter.get("data_link_state", (String) 0)).intValue() != 0)) {
                            C1478810oTc.LIZJ(c1451960nmJ.getContext(), C1621630sBy.LJJIII(R.string.__res_0x7f1197f2), 1L);
                            c1451960nmJ.k.LLLLLIL(new C08UB(4, true));
                        } else if (!zLLLLIL) {
                            QmiHandler.removeCallbacksAndMessages2(c1451960nmJ.f, null);
                            HashMap map = new HashMap();
                            map.put("is_anchor", ProfileManager.VERSION);
                            C2359291HGy.LIZLLL().sendLog("livesdk_live_suspend_button_click", map, Room.class, C274780Aj3.class);
                            PluginProperty<Integer> pluginProperty = LivePluginProperties.BROADCAST_PAUSE_TIMES_PER_EACH;
                            int iIntValue = pluginProperty.LIZ().intValue();
                            if (iIntValue > 0) {
                                if (!C0QIQ.LIZ.getValue().booleanValue()) {
                                    C289910BHu.LJ(pluginProperty, Integer.valueOf(iIntValue - 1));
                                }
                                c1451960nmJ.e = 0L;
                                InterfaceC1451940nmH interfaceC1451940nmH = c1451960nmJ.l;
                                if (interfaceC1451940nmH != null) {
                                    interfaceC1451940nmH.LIZ(4, true);
                                }
                                c1451960nmJ.c.setVisibility(0);
                                c1451960nmJ.f.sendEmptyMessageDelayed(10, PageSessionHandleDelay.DEFAULT);
                                HashMap map2 = new HashMap();
                                map2.put("is_anchor", ProfileManager.VERSION);
                                map2.put("suspend_count", String.valueOf((C1451280nlD.LIZ.getValue().LIZIZ - iIntValue) + 1));
                                C2359291HGy.LIZLLL().sendLog("livesdk_live_suspend", map2, Room.class, C274780Aj3.class);
                                HashMap map3 = new HashMap();
                                map3.put("is_anchor", ProfileManager.VERSION);
                                C2359291HGy.LIZLLL().sendLog("livesdk_live_recover_button_show", map3, Room.class, C274780Aj3.class);
                                return;
                            }
                            ToastUtil.centerToastBySdk(R.string.__res_0x7f118e96, 1);
                            c1451960nmJ.k.LLLLLIL(new C08UB(4, true));
                        } else {
                            c1451960nmJ.d.setVisibility(8);
                            c1451960nmJ.c.setVisibility(8);
                            InterfaceC1451940nmH interfaceC1451940nmH2 = c1451960nmJ.l;
                            if (interfaceC1451940nmH2 != null) {
                                interfaceC1451940nmH2.LIZ(4, false);
                            }
                            HashMap map4 = new HashMap();
                            map4.put("is_anchor", ProfileManager.VERSION);
                            C2359291HGy.LIZLLL().sendLog("livesdk_live_recover_button_click", map4, Room.class, C274780Aj3.class);
                            HashMap map5 = new HashMap();
                            map5.put("is_anchor", ProfileManager.VERSION);
                            map5.put("over_type", "close");
                            map5.put("duration", String.valueOf(c1451960nmJ.e));
                            C2359291HGy.LIZLLL().sendLog("livesdk_live_suspend_over", map5, Room.class, C274780Aj3.class);
                            return;
                        }
                        controlButton.setChecked(!z3);
                        floatWindowMenuItem.LIZIZ = !z3;
                        return;
                    }
                }
                C1451960nmJ c1451960nmJ2 = c1451950nmI.LIZ;
                if (c1451960nmJ2.l == null || (c08u8 = c1451960nmJ2.k) == null) {
                    return;
                }
                c1451950nmI.LIZ.l.LIZ(i7, c08u8.LLLLIL(i7));
            }
        });
    }
}
