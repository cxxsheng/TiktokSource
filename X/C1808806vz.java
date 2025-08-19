package X;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.PanelWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1808806vz extends C06RW {
    public final Function1<String, Unit> h;
    public final SparseArray<ExtendedToolbarButton.NetworkIcon> i;

    public final C078V LJFF() {
        if (DataCenterExtensionsKt.isPortrait(this.b, true)) {
            C06RT c06rtLIZJ = C1673506aA.LIZJ();
            if (c06rtLIZJ instanceof C078V) {
                return c06rtLIZJ;
            }
        } else {
            C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
            if (c06rtLIZLLL instanceof C078V) {
                return c06rtLIZLLL;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        List<PanelWidget> listT21;
        List<PanelWidget> listT212;
        InterfaceC1808906w0 value;
        AbstractC1941107cE abstractC1941107cED3;
        ToolbarButton toolbarButtonLJIIJJI;
        InterfaceC1702406ep<InterfaceC1808906w0> interfaceC1702406epVm1;
        ArrayList arrayList = new ArrayList();
        InterfaceC1806606vd interfaceC1806606vd = (InterfaceC1806606vd) MorePanelDynamicControllerViewModel.w.getInstance(this.b);
        if (interfaceC1806606vd != null) {
            listT21 = interfaceC1806606vd.t21(new ALambdaS887S0100000_3(this, 623));
        } else {
            listT21 = null;
        }
        if (listT21 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (PanelWidget panelWidget : listT21) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702406epVm1 = roomContextLIZLLL.Vm1()) != null) {
                    value = interfaceC1702406epVm1.getValue();
                } else {
                    value = null;
                }
                if ((value instanceof InterfaceC1808906w0) && value != null && (abstractC1941107cED3 = value.D3(panelWidget.id)) != null && (toolbarButtonLJIIJJI = abstractC1941107cED3.LJIIJJI(false, true)) != null) {
                    toolbarButtonLJIIJJI.setServerId(panelWidget.id);
                    C1888507Lc c1888507Lc = new C1888507Lc();
                    c1888507Lc.LIZ = panelWidget.id;
                    String str = panelWidget.name;
                    if (str == null) {
                        str = "";
                    }
                    c1888507Lc.LIZIZ = str;
                    c1888507Lc.LIZJ = ImageModel.genBy(panelWidget.imageUrl);
                    c1888507Lc.LJI = panelWidget.showType;
                    c1888507Lc.LJIILIIL = panelWidget.payload;
                    C078W c078wLJII = abstractC1941107cED3.LJII(c1888507Lc, true, Boolean.FALSE);
                    C078V c078vLJFF = LJFF();
                    if (c078vLJFF != null) {
                        c078vLJFF.LIZJ(c078wLJII, toolbarButtonLJIIJJI);
                    }
                    arrayList2.add(toolbarButtonLJIIJJI);
                }
            }
            arrayList.addAll(arrayList2);
        }
        if (interfaceC1806606vd != null && (listT212 = interfaceC1806606vd.t21(new ALambdaS887S0100000_3(this, 624))) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (final PanelWidget panelWidget2 : listT212) {
                ExtendedToolbarButton.NetworkIcon networkIcon = this.i.get(panelWidget2.id);
                if (networkIcon == null) {
                    String[] strArr = new String[1];
                    String str2 = panelWidget2.imageUrl;
                    if (str2 == null) {
                        str2 = "";
                    }
                    strArr[0] = str2;
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(strArr);
                    String str3 = panelWidget2.title;
                    if (str3 == null) {
                        str3 = "";
                    }
                    networkIcon = new ExtendedToolbarButton.NetworkIcon(str3, String.valueOf(panelWidget2.id), arrayListArrayListOf, false);
                    this.i.put(panelWidget2.id, networkIcon);
                    C078V c078vLJFF2 = LJFF();
                    if (c078vLJFF2 != null) {
                        c078vLJFF2.LIZIZ(networkIcon, new C078W(panelWidget2) { // from class: X.06Pk
                            public final PanelWidget a;

                            @Override // X.C078W
                            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc2) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc2, this);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void KC(C1888507Lc c1888507Lc2) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc2, this);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void onDialogClose() {
                                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void onHide(boolean z) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ RedDot q() {
                                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void setAlpha(float f) {
                                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ boolean showRedDot() {
                                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                            }

                            {
                                Intrinsics.checkNotNullParameter(panelWidget2, "widget");
                                this.a = panelWidget2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, C1644906Pk.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(C1644906Pk c1644906Pk, View view) {
                                String simpleName;
                                Context context;
                                Activity activityLIZ;
                                ILiveActionHandler iLiveActionHandlerLIZ;
                                String str4 = c1644906Pk.a.scheme;
                                if (str4 != null && str4.length() > 0 && view != null && (context = view.getContext()) != null && (activityLIZ = C1295704vQ.LIZ(context)) != null && (iLiveActionHandlerLIZ = C1713006gX.LIZLLL().LIZ()) != null) {
                                    iLiveActionHandlerLIZ.handle(activityLIZ, c1644906Pk.a.scheme);
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(c1644906Pk.toString());
                                        sb.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.con7.MorePanelPureDynamicBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_control_MorePanelPureDynamicBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                }
                C1806206vZ c1806206vZ = new C1806206vZ(networkIcon);
                c1806206vZ.h = panelWidget2.id;
                c1806206vZ.j = 2;
                String[] strArr2 = new String[1];
                String str4 = panelWidget2.imageUrl;
                if (str4 == null) {
                    str4 = "";
                }
                strArr2[0] = str4;
                c1806206vZ.d = CollectionsKt__CollectionsKt.arrayListOf(strArr2);
                String str5 = panelWidget2.title;
                if (str5 == null) {
                    str5 = "";
                }
                c1806206vZ.g = str5;
                c1806206vZ.b = true;
                arrayList3.add(c1806206vZ);
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    public final boolean LJI(int i) {
        if (i == 3) {
            return true;
        }
        if (((Boolean) this.b.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            if (i == 1) {
                return true;
            }
            return false;
        }
        if (i == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1808806vz(C1792506tM env, Context context, Function1<? super String, Unit> update) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(update, "update");
        this.h = update;
        this.i = new SparseArray<>();
    }
}
