package X;

import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.vs.model.VSRoom;
import com.bytedance.android.livesdk.vs.model.VSRoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06nB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1754206nB implements InterfaceC1754606nF, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.06wH] */
    @Override // X.InterfaceC1754606nF
    public final C1810606wH LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new AbstractC1941107cE(dataCenter) { // from class: X.06wH
            public final DataCenter LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C1810706wI.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.VS_ACTIVITY_ONE;
                return new C1940907cC(toolbarButton, toolbarButton, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = dataCenter;
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00f7  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x00ea A[EDGE_INSN: B:82:0x00ea->B:46:0x00ea BREAK  A[LOOP:0: B:7:0x0024->B:84:0x0024], SYNTHETIC] */
            @Override // X.AbstractC1941107cE
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C078W LJI(X.C1888507Lc r19, boolean r20, boolean r21) {
                /*
                    Method dump skipped, instructions count: 378
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1810606wH.LJI(X.07Lc, boolean, boolean):X.078W");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.06gL] */
    @Override // X.InterfaceC1754606nF
    public final C1711806gL LIZIZ(C1792506tM env) {
        Intrinsics.checkNotNullParameter(env, "env");
        return new C06RX(env) { // from class: X.06gL
            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                IRoomAppearance appearance;
                VSRoomAppearance vSRoomAppearance;
                List<VSToolbarConfigData> toolbarConfigList;
                List<String> urls;
                VSRoom vSRoom = (VSRoom) DataCenterExtensionsKt.LJ(this.a.LIZ).castToOrNull(VSRoom.class);
                if (vSRoom != null && (appearance = vSRoom.getAppearance()) != null && (vSRoomAppearance = (VSRoomAppearance) appearance.castToOrNull(VSRoomAppearance.class)) != null && (toolbarConfigList = vSRoomAppearance.getToolbarConfigList()) != null) {
                    VSToolbarConfigData vSToolbarConfigData = (VSToolbarConfigData) CollectionsKt___CollectionsKt.firstOrNull((List) toolbarConfigList);
                    if (vSToolbarConfigData != null) {
                        HashSet hashSet = new HashSet();
                        IImageModel icon = vSToolbarConfigData.getIcon();
                        if (icon != null && (urls = icon.getUrls()) != null && (!urls.isEmpty())) {
                            ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.VS_ACTIVITY_ONE.extended();
                            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                            hashSet.add(AnonymousClass0701.LJJI().LJIIIIZZ(extendedToolbarButtonExtended, urls));
                        }
                        return CollectionsKt___CollectionsKt.toList(hashSet);
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new C06RZ(env) { // from class: X.06RX
                    public final IRoom g;

                    @Override // X.InterfaceC1791606tD
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1791606tD
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC1791606tD
                    public final void onLoad() {
                    }

                    @Override // X.InterfaceC1791606tD
                    public final void onUnLoad() {
                        this.b.removeObserver(this);
                    }

                    @Override // X.InterfaceC1792606tN
                    public final String debugName() {
                        String simpleName = getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        return simpleName;
                    }

                    @Override // androidx.lifecycle.Observer
                    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(env);
                        Intrinsics.checkNotNullParameter(env, "env");
                        this.g = C1883907Ji.LJ(this.b);
                    }
                };
                Intrinsics.checkNotNullParameter(env, "env");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.06ot] */
    @Override // X.InterfaceC1754606nF
    public final C1764806ot LIZJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new AbstractC1941107cE(dataCenter) { // from class: X.06ot
            public final DataCenter LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C1765506p0.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.VS_SELECT_EPISODE;
                toolbarButton.setPureText(true);
                return new C1940907cC(toolbarButton, toolbarButton, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = dataCenter;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                IEpisodeExtraInfo episodeExtra;
                String currentPeriod;
                Intrinsics.checkNotNullParameter(button, "button");
                IRoom iRoomLJ = DataCenterExtensionsKt.LJ(this.LJFF);
                if (!((Boolean) this.LJFF.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue() && (episodeExtra = iRoomLJ.getEpisodeExtra()) != null && (currentPeriod = episodeExtra.getCurrentPeriod()) != null && currentPeriod.length() != 0 && !iRoomLJ.getRoomAuthStatus().isDisableSelectionAlbum() && iRoomLJ.isMergeVSRoom()) {
                    return new C078W() { // from class: X.06oq
                        public DataCenter a;

                        @Override // X.C078W
                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void j0(View view, DataCenter dataCenter2) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter2);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void onDialogClose() {
                            IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void onHide(boolean z3) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z3);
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

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C1764506oq.class.getName());
                                LIZ(this, view);
                            }
                        }

                        @Override // X.C078W
                        public final void LLLLLLIL(View view, DataCenter center) {
                            InterfaceC1702406ep<C06ZD> interfaceC1702406epLJIIJJI;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(center, "center");
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, center);
                            this.a = center;
                            InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                            if (interfaceC18484075rLJIIJJI != null && (interfaceC1702406epLJIIJJI = interfaceC18484075rLJIIJJI.LJIIJJI(center)) != null) {
                                interfaceC1702406epLJIIJJI.LIZ(AFLambdaS355S0000000_3.get$arr$(416));
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:39:0x00dc A[PHI: r8
                          0x00dc: PHI (r8v3 android.net.Uri) = (r8v0 android.net.Uri), (r8v0 android.net.Uri), (r8v5 android.net.Uri) binds: [B:28:0x00a8, B:30:0x00ae, B:38:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:45:0x00ee  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LIZ(X.C1764506oq r12, android.view.View r13) {
                            /*
                                Method dump skipped, instructions count: 395
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1764506oq.LIZ(X.06oq, android.view.View):void");
                        }
                    };
                }
                return null;
            }
        };
    }
}
