package com.bytedance.android.livesdk.chatroom.utils;

import X.AbstractC1129704Ng;
import X.C04QX;
import X.C07PI;
import X.C1756906nc;
import X.C907970Zcu;
import X.InterfaceC1129404Nd;
import X.InterfaceC1129904Ni;
import X.InterfaceC1768006pP;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ContentDurationLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.eventbus.VSCameraChangeEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VSMultiCameraDelegate {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.04Nf] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.04NV] */
    @JvmStatic
    public static final void LIZ(final DataCenter dataCenter, final RoomContext roomContext, final Function0<? extends C04QX> getInteractionFragment, final Function0<? extends ILivePlayerWidget> getPlayerWidget, final Function0<C07PI> getPaidPlayerWidget, final C907970Zcu c907970Zcu, final ContentDurationLogger contentDurationLogger, final Function0<Unit> injectSwitchToPortrait) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(getInteractionFragment, "getInteractionFragment");
        Intrinsics.checkNotNullParameter(getPlayerWidget, "getPlayerWidget");
        Intrinsics.checkNotNullParameter(getPaidPlayerWidget, "getPaidPlayerWidget");
        Intrinsics.checkNotNullParameter(injectSwitchToPortrait, "injectSwitchToPortrait");
        if (dataCenter == null) {
            return;
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ != 0) {
            interfaceC1129404NdLIZ.LLLLIL(dataCenter, new InterfaceC1768006pP() { // from class: X.04NV
                @Override // X.InterfaceC1768006pP
                public final void U6() {
                    injectSwitchToPortrait.invoke();
                }

                @Override // X.InterfaceC1768006pP
                public final boolean isPortraitView() {
                    C04QX c04qxInvoke = getInteractionFragment.invoke();
                    if (c04qxInvoke != null) {
                        return c04qxInvoke.isPortraitView();
                    }
                    return true;
                }

                @Override // X.InterfaceC1768006pP
                public final void changeCameraStream(VSCameraInfo vSCameraInfo, boolean z) {
                    ILivePlayerWidget iLivePlayerWidgetInvoke = getPlayerWidget.invoke();
                    if (iLivePlayerWidgetInvoke != null) {
                        iLivePlayerWidgetInvoke.changeCameraStream(vSCameraInfo, z);
                    }
                }

                @Override // X.InterfaceC1768006pP
                public final void hideWidget(boolean z, boolean z2, IMultiCameraView.Source source) {
                    IMultiCameraView iMultiCameraView;
                    Intrinsics.checkNotNullParameter(source, "source");
                    C04QX c04qxInvoke = getInteractionFragment.invoke();
                    if ((c04qxInvoke instanceof IMultiCameraView) && (iMultiCameraView = (IMultiCameraView) c04qxInvoke) != null) {
                        iMultiCameraView.hideWidget(z, z2, source);
                    }
                }

                @Override // X.InterfaceC1768006pP
                public final void reloadWidget(boolean z, boolean z2, IMultiCameraView.Source source) {
                    IMultiCameraView iMultiCameraView;
                    Intrinsics.checkNotNullParameter(source, "source");
                    C04QX c04qxInvoke = getInteractionFragment.invoke();
                    if ((c04qxInvoke instanceof IMultiCameraView) && (iMultiCameraView = (IMultiCameraView) c04qxInvoke) != null) {
                        iMultiCameraView.reloadWidget(z, z2, source);
                    }
                }

                @Override // X.InterfaceC1768006pP
                public final void changeCameraStreamWithAnim(VSCameraInfo vSCameraInfo, boolean z, boolean z2, boolean z3) {
                    ILivePlayerWidget iLivePlayerWidgetInvoke = getPlayerWidget.invoke();
                    if (iLivePlayerWidgetInvoke != null) {
                        iLivePlayerWidgetInvoke.changeCameraStreamWithAnim(vSCameraInfo, z, z2, z3);
                    }
                }
            }, roomContext.getCameraId().getValue().longValue());
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ2 = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ2 != 0) {
            interfaceC1129404NdLIZ2.LLLLIIL(new InterfaceC1129904Ni() { // from class: X.04Nf
                @Override // X.InterfaceC1129904Ni
                public final boolean LIZ(VSCameraInfo targetCamera) {
                    Intrinsics.checkNotNullParameter(targetCamera, "targetCamera");
                    DataCenter dataCenter2 = dataCenter;
                    if (dataCenter2 == null || !Intrinsics.areEqual(dataCenter2.get("data_broadcast_pause_state_new", (String) Boolean.FALSE), Boolean.TRUE)) {
                        return false;
                    }
                    ToastUtil.centerToast("主播暂时离开，暂时无法切换");
                    return true;
                }
            });
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ3 = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ3 != null) {
            interfaceC1129404NdLIZ3.LLLLJI(new AbstractC1129704Ng() { // from class: X.04Nc
                @Override // X.AbstractC1129704Ng
                public final void LIZLLL(VSCameraInfo vSCameraInfo, VSCameraInfo targetCamera) {
                    boolean z;
                    Room room;
                    Intrinsics.checkNotNullParameter(targetCamera, "targetCamera");
                    DataCenter dataCenter2 = dataCenter;
                    RoomContext roomContext2 = roomContext;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDo1 = roomContext2.Do1();
                    if (C18470075d.LIZ(targetCamera) == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC1162204ZtDo1.setValue(Boolean.valueOf(z));
                    if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null && C1884107Jk.LIZIZ(room)) {
                        roomContext2.getCameraId().setValue(Long.valueOf(targetCamera.cameraId));
                        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
                        if (interfaceC1876707GoLJIIJJI != null) {
                            roomContext2.wl1().setValue(Long.valueOf(interfaceC1876707GoLJIIJJI.LIZIZ(dataCenter2)));
                            return;
                        }
                        return;
                    }
                    roomContext2.getCameraId().setValue(0L);
                }
            });
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ4 = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ4 != null) {
            interfaceC1129404NdLIZ4.LLLLJI(new AbstractC1129704Ng() { // from class: X.04Ne
                @Override // X.AbstractC1129704Ng
                public final void LIZ(VSCameraInfo vSCameraInfo, VSCameraInfo targetCamera, Bundle bundle, boolean z, String str) {
                    Intrinsics.checkNotNullParameter(targetCamera, "targetCamera");
                    if (vSCameraInfo != null) {
                        RxBus.LIZJ().LIZ(new VSCameraChangeEvent(C07WG.LIZ(vSCameraInfo, null, false, null), C07WG.LIZ(targetCamera, bundle, z, str)));
                    }
                }
            });
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ5 = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ5 != null) {
            interfaceC1129404NdLIZ5.LLLLJI(new AbstractC1129704Ng() { // from class: X.04NT
                @Override // X.AbstractC1129704Ng
                public final void LIZIZ(VSCameraInfo targetCamera, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(targetCamera, "targetCamera");
                    C907970Zcu c907970Zcu2 = c907970Zcu;
                    if (c907970Zcu2 != null) {
                        c907970Zcu2.LJI();
                    }
                    ContentDurationLogger contentDurationLogger2 = contentDurationLogger;
                    if (contentDurationLogger2 != null) {
                        contentDurationLogger2.LIZ();
                    }
                }
            });
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ6 = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ6 != null) {
            interfaceC1129404NdLIZ6.LLLLJI(new AbstractC1129704Ng() { // from class: X.04Nb
                @Override // X.AbstractC1129704Ng
                public final void LIZLLL(VSCameraInfo vSCameraInfo, VSCameraInfo targetCamera) {
                    long contentId;
                    Map<String, String> map;
                    Intrinsics.checkNotNullParameter(targetCamera, "targetCamera");
                    long jLongValue = roomContext.pl1().getValue().longValue();
                    CameraMatchInfo cameraMatchInfo = targetCamera.cameraMatchInfo;
                    if (cameraMatchInfo != null) {
                        contentId = cameraMatchInfo.getContentId();
                    } else {
                        contentId = jLongValue;
                    }
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
                    if (contentId != jLongValue && filter != null && (map = filter.getMap()) != null) {
                        map.put("vs_content_id", String.valueOf(contentId));
                    }
                    if (vSCameraInfo != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onEvent: VSJumpCameraEvent, last camera`s group id is ");
                        sb.append(vSCameraInfo.groupId);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // X.AbstractC1129704Ng
                public final void LIZIZ(VSCameraInfo targetCamera, Bundle bundle) {
                    Room room;
                    ILiveLogFilter filter;
                    Bundle bundle2;
                    String str;
                    Intrinsics.checkNotNullParameter(targetCamera, "targetCamera");
                    DataCenter dataCenter2 = dataCenter;
                    if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null && (filter = C2359291HGy.LIZLLL().getFilter(Room.class)) != null && room.getEpisodeComponentData() != null) {
                        HashMap map = new HashMap();
                        map.put("vs_machine_id", String.valueOf(targetCamera.cameraId));
                        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
                        if (interfaceC1876707GoLJIIJJI != null) {
                            map.put("vs_machine_type", interfaceC1876707GoLJIIJJI.LJIJ(targetCamera.cameraId, room));
                            VSCameraInfo vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI.LJIILLIIL(dataCenter2);
                            if (vSCameraInfoLJIILLIIL != null && vSCameraInfoLJIILLIIL.isPaidCamera()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            map.put("is_paid_machine", str);
                        }
                        filter.putAll(map);
                        if (bundle != null) {
                            bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1");
                        } else {
                            bundle2 = null;
                        }
                        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                        if (filter2 != null) {
                            HashMap map2 = new HashMap();
                            if (bundle2 != null && bundle2.containsKey("is_game_data")) {
                                map2.put("is_game_data", bundle2.getString("is_game_data"));
                            } else {
                                filter2.remove("is_game_data");
                            }
                            if (bundle2 != null && bundle2.containsKey("is_tag")) {
                                map2.put("is_tag", bundle2.getString("is_tag"));
                            } else {
                                filter2.remove("is_tag");
                            }
                            if (bundle2 != null && bundle2.containsKey("enter_from_game")) {
                                map2.put("enter_from_game", bundle2.getString("enter_from_game"));
                            } else {
                                filter2.remove("enter_from_game");
                            }
                            filter2.putAll(map2);
                        }
                    }
                }

                @Override // X.AbstractC1129704Ng
                public final void LIZ(VSCameraInfo vSCameraInfo, VSCameraInfo targetCamera, Bundle bundle, boolean z, String str) {
                    Intrinsics.checkNotNullParameter(targetCamera, "targetCamera");
                    C07PI c07piInvoke = getPaidPlayerWidget.invoke();
                    if (c07piInvoke != null) {
                        c07piInvoke.Lg();
                    }
                }
            });
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ7 = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ7 != null) {
            interfaceC1129404NdLIZ7.LLLLJI(new AbstractC1129704Ng() { // from class: com.bytedance.android.livesdk.chatroom.utils.VSMultiCameraDelegate$initMultiCameraService$7
                @Override // X.AbstractC1129704Ng
                public final void LIZJ() {
                    VSCameraInfo vSCameraInfoLLLLII;
                    CameraMatchInfo cameraMatchInfo;
                    roomContext.am1().LIZ(new ALambdaS475S0200000_2(DataCenterExtensionsKt.room(dataCenter), dataCenter, 9));
                    C907970Zcu c907970Zcu2 = c907970Zcu;
                    if (c907970Zcu2 != null) {
                        c907970Zcu2.LIZLLL(0L);
                    }
                    InterfaceC1129404Nd interfaceC1129404NdLIZ8 = C1756906nc.LIZ();
                    if (interfaceC1129404NdLIZ8 != null && (vSCameraInfoLLLLII = interfaceC1129404NdLIZ8.LLLLII()) != null && (cameraMatchInfo = vSCameraInfoLLLLII.cameraMatchInfo) != null) {
                        long contentId = cameraMatchInfo.getContentId();
                        ContentDurationLogger contentDurationLogger2 = contentDurationLogger;
                        if (contentDurationLogger2 != null) {
                            contentDurationLogger2.LIZIZ(contentId);
                        }
                    }
                }
            });
        }
    }
}
