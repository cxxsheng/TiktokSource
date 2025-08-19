package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ErrorReason;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ToolbarQuickLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.more.MorePanelHandler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarContainerDataManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarContainerFactory$createDataManager$1;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ComponentConfigManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.07eG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1953707eG {
    public static void LIZ(AbstractC1617200s4p container, ContainerContextEnv env) {
        InterfaceC1953307eC interfaceC1953307eC;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(env, "env");
        if (Intrinsics.areEqual(container, C1617190s4o.LIZ)) {
            C1953807eH c1953807eH = new C1953807eH(env);
            c1953807eH.LIZ.e = new BottomToolbarContainerDataManager(c1953807eH.LIZ.f, new BottomToolbarContainerFactory$createDataManager$1(c1953807eH.LIZ));
            ContainerContextEnv containerContextEnv = c1953807eH.LIZ;
            final InterfaceC1621920sCR interfaceC1621920sCR = containerContextEnv.c;
            if (interfaceC1621920sCR != null) {
                final DataCenter dataCenter = containerContextEnv.f;
                interfaceC1953307eC = new InterfaceC1953307eC(interfaceC1621920sCR, dataCenter) { // from class: X.0sCb
                    public final InterfaceC1621920sCR a;
                    public final DataCenter b;
                    public final LinkedList<C2073007xV> c;

                    @Override // X.InterfaceC1953507eE
                    public final void LJJL(String str) {
                    }

                    @Override // X.InterfaceC1953307eC
                    public final boolean LJI(int i) {
                        View viewLIZ = LIZ(i);
                        if (viewLIZ == null || viewLIZ.getVisibility() != 0) {
                            return false;
                        }
                        return true;
                    }

                    public final void LIZJ(String str) {
                        String strLIZ = C1623080sEJ.LIZIZ.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("view ");
                        sb.append(str);
                        ALogger.i(strLIZ, StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC1953307eC
                    public final View LIZ(int i) {
                        C2073007xV next;
                        Iterator<C2073007xV> it = this.c.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next.LIZ == i) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C2073007xV c2073007xV = next;
                        if (c2073007xV == null) {
                            return null;
                        }
                        return c2073007xV.LIZIZ;
                    }

                    @Override // X.InterfaceC1953307eC
                    public final int LIZLLL(int i) {
                        ViewGroup containerView;
                        Sequence<View> sequenceLJII;
                        View viewLIZ = LIZ(i);
                        if (viewLIZ != null && (containerView = this.a.getContainerView()) != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(containerView)) != null) {
                            int i2 = 0;
                            for (View view : sequenceLJII) {
                                if (Intrinsics.areEqual(viewLIZ, view)) {
                                    return i2;
                                }
                                if (view.getVisibility() == 0) {
                                    i2++;
                                }
                            }
                            return -1;
                        }
                        return -1;
                    }

                    @Override // X.InterfaceC1953307eC
                    public final void LJ(C1888507Lc model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(model);
                        sb.append(" view gone");
                        LIZJ(StringBuilderCache.release(sb));
                        View viewLIZ = LIZ(model.LIZ);
                        if (viewLIZ != null) {
                            this.a.onChildViewChanged(false, model.LIZ, viewLIZ);
                            UtilityKotlinExtentionsKt.LJIJI(viewLIZ);
                        }
                    }

                    @Override // X.InterfaceC1953307eC
                    public final View LJFF(C1888507Lc model) {
                        int iAttachToContainer;
                        boolean zBooleanValue;
                        boolean zBooleanValue2;
                        Boolean bool;
                        Intrinsics.checkNotNullParameter(model, "model");
                        int i = model.LIZ;
                        View viewLIZ = LIZ(i);
                        if (viewLIZ == null) {
                            DataCenter dataCenter2 = this.b;
                            if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                                zBooleanValue2 = bool.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            ToolbarButton toolbarButtonLIZIZ = C1622900sE1.LIZIZ(model, zBooleanValue2, false);
                            if (toolbarButtonLIZIZ == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(model);
                                sb.append(" get ToolbarButton null.");
                                LIZJ(StringBuilderCache.release(sb));
                            }
                            viewLIZ = this.a.createCustomView(model.LIZ, toolbarButtonLIZIZ);
                            if (viewLIZ == null) {
                                C1940607c9.LIZ(String.valueOf(model.LIZ), this.b, model.LJIIJJI.LIZIZ, ErrorReason.TOOLBAR_ITEM_VIEW_IS_NULL.getValue(), null);
                                C1623170sES.LIZ(model.LIZ, ToolbarReasonTag.MUTEX_ERROR, "create view is null");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(model);
                                sb2.append(" create view is null.");
                                LIZJ(StringBuilderCache.release(sb2));
                                return null;
                            }
                            this.c.add(new C2073007xV(i, viewLIZ));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("add ");
                            sb3.append(model);
                            sb3.append(" view");
                            LIZJ(StringBuilderCache.release(sb3));
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(i);
                            sb4.append(" view exist");
                            LIZJ(StringBuilderCache.release(sb4));
                        }
                        if (viewLIZ instanceof ViewGroup) {
                            Boolean boolLJJJJZI = C313670CBe.LJI(0L, this.b).LJJJJZI();
                            if (boolLJJJJZI != null) {
                                zBooleanValue = boolLJJJJZI.booleanValue();
                            } else {
                                zBooleanValue = true;
                            }
                            if (C1622050sCe.LIZ.getValue().LIZIZ() && zBooleanValue && !DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false)) {
                                Set<Integer> set = ToolbarQuickLoader.LIZ;
                                if (ToolbarQuickLoader.LIZ.contains(Integer.valueOf(model.LIZ))) {
                                    if (model.LJIIL) {
                                        Set<Integer> set2 = ToolbarQuickLoader.LIZ;
                                        ToolbarQuickLoader.LIZ((ViewGroup) viewLIZ, model);
                                    } else {
                                        ViewGroup viewGroup = (ViewGroup) viewLIZ;
                                        if (viewGroup.getChildAt(0) instanceof ImageView) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, 0);
                                        }
                                    }
                                }
                            }
                        }
                        if (viewLIZ.getParent() == null) {
                            int i2 = model.LIZ;
                            iAttachToContainer = this.a.attachToContainer(i2, viewLIZ);
                            if (iAttachToContainer >= 0) {
                                this.a.onChildViewChanged(true, i2, viewLIZ);
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(model);
                            sb5.append(" view attach to parent at ");
                            sb5.append(iAttachToContainer);
                            LIZJ(StringBuilderCache.release(sb5));
                            if (iAttachToContainer < 0) {
                                C1623170sES.LIZ(model.LIZ, ToolbarReasonTag.VIEW_CONTAINER, "view index error");
                                C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
                                c1623080sEJ.LJII(model.LIZ, c1623080sEJ.LJFF(), "ViewIndexError");
                                C1940607c9.LIZ(String.valueOf(model.LIZ), this.b, model.LJIIJJI.LIZIZ, ErrorReason.TOOLBAR_ITEM_VIEW_ATTACH_FAILED.getValue(), null);
                            }
                        } else {
                            iAttachToContainer = -1;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(model);
                        sb6.append(" view showed.");
                        LIZJ(StringBuilderCache.release(sb6));
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZLLL = C1622960sE7.LIZ(null, 3).LIZLLL();
                        if (interfaceC1162204ZtLIZLLL != null && interfaceC1162204ZtLIZLLL.getValue().booleanValue() && viewLIZ.getVisibility() != 0) {
                            C07GT c07gtLIZLLL = C07GT.LIZLLL();
                            DataCenter dataCenter3 = this.b;
                            int i3 = model.LIZ;
                            c07gtLIZLLL.getClass();
                            C07GT.LJ(dataCenter3, "livesdk_toolbar_icon_show", i3, iAttachToContainer, model);
                        }
                        viewLIZ.setVisibility(0);
                        return viewLIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1621920sCR, "viewContainer");
                        this.a = interfaceC1621920sCR;
                        this.b = dataCenter;
                        this.c = new LinkedList<>();
                    }
                };
            } else {
                interfaceC1953307eC = null;
            }
            containerContextEnv.b = interfaceC1953307eC;
            ContainerContextEnv containerContextEnv2 = c1953807eH.LIZ;
            BottomToolbarHandler bottomToolbarHandler = new BottomToolbarHandler(containerContextEnv2);
            InterfaceC1953607eF<C1888507Lc> interfaceC1953607eF = c1953807eH.LIZ.e;
            if (interfaceC1953607eF != null) {
                interfaceC1953607eF.LJIIJ("showing", bottomToolbarHandler);
            }
            containerContextEnv2.d = bottomToolbarHandler;
            final ContainerContextEnv containerContextEnv3 = c1953807eH.LIZ;
            for (Pair pair : CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("ready", new MorePanelHandler(true, c1953807eH.LIZ)), TuplesKt.to("ready", new InterfaceC1623380sEn<C1888507Lc>(containerContextEnv3) { // from class: X.07eB
                public final ContainerContextEnv a;

                {
                    Intrinsics.checkNotNullParameter(containerContextEnv3, "env");
                    this.a = containerContextEnv3;
                }

                public final void LIZ(C1888507Lc c1888507Lc, boolean z) {
                    ComponentConfigManager componentConfigManager;
                    AbstractC1941107cE abstractC1941107cED3;
                    if (C1953107eA.LIZ.contains(Integer.valueOf(c1888507Lc.LIZ)) && (componentConfigManager = this.a.a) != null && (abstractC1941107cED3 = componentConfigManager.D3(c1888507Lc.LIZ)) != null) {
                        abstractC1941107cED3.LJIILIIL(z);
                    }
                }

                @Override // X.InterfaceC1623380sEn
                public final void LIZJ(C1888507Lc c1888507Lc, ListActionEnum action) {
                    C1888507Lc data = c1888507Lc;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(action, "action");
                    int i = C1623200sEV.LIZ[action.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            LIZ(data, false);
                            return;
                        }
                        return;
                    }
                    LIZ(data, true);
                }
            })})) {
                InterfaceC1953607eF<C1888507Lc> interfaceC1953607eF2 = c1953807eH.LIZ.e;
                if (interfaceC1953607eF2 != null) {
                    interfaceC1953607eF2.LJIIJ((String) pair.getFirst(), (InterfaceC1623380sEn) pair.getSecond());
                }
            }
            return;
        }
        if (Intrinsics.areEqual(container, C1617210s4q.LIZ)) {
            C1953907eI c1953907eI = new C1953907eI(env);
            c1953907eI.LIZ.e = new AbstractC1623140sEP() { // from class: X.0sER
                {
                    this.a.put("showing", new C1623350sEk(new ArrayList(), new ArrayList()));
                }

                public final void LJIILIIL(String str) {
                    String strLIZJ = C1623080sEJ.LIZIZ.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("data ");
                    sb.append(str);
                    ALogger.i(strLIZJ, StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1953607eF
                public final boolean LJII(C1888507Lc data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    C1623350sEk c1623350sEkLJIIL = LJIIL();
                    if (c1623350sEkLJIIL == null) {
                        return false;
                    }
                    c1623350sEkLJIIL.LIZIZ(data, ListActionEnum.ADD);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add ");
                    sb.append(data);
                    LJIILIIL(StringBuilderCache.release(sb));
                    return true;
                }

                @Override // X.InterfaceC1953607eF
                public final boolean LJIIIIZZ(C1888507Lc data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    C1623350sEk c1623350sEkLJIIL = LJIIL();
                    if (c1623350sEkLJIIL == null) {
                        return false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove ");
                    sb.append(data);
                    LJIILIIL(StringBuilderCache.release(sb));
                    return c1623350sEkLJIIL.LIZIZ(data, ListActionEnum.REMOVE);
                }

                @Override // X.InterfaceC1953607eF
                public final boolean LJIIJJI(C1888507Lc data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    C1623350sEk c1623350sEkLJIIL = LJIIL();
                    if (c1623350sEkLJIIL == null) {
                        return false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update ");
                    sb.append(data);
                    LJIILIIL(StringBuilderCache.release(sb));
                    return c1623350sEkLJIIL.LIZIZ(data, ListActionEnum.UPDATE);
                }
            };
            ContainerContextEnv containerContextEnv4 = c1953907eI.LIZ;
            MorePanelHandler morePanelHandler = new MorePanelHandler(false, containerContextEnv4);
            InterfaceC1953607eF<C1888507Lc> interfaceC1953607eF3 = c1953907eI.LIZ.e;
            if (interfaceC1953607eF3 != null) {
                interfaceC1953607eF3.LJIIJ("showing", morePanelHandler);
            }
            containerContextEnv4.d = morePanelHandler;
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
