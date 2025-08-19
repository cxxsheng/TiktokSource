package com.bytedance.android.livesdk.chatroom.room.business.previewmerge;

import X.C01MF;
import X.C0E5W;
import X.C1295704vQ;
import X.C1617070s4c;
import X.C1618500s6v;
import X.C1618510s6w;
import X.C1618590s74;
import X.C18516076x;
import X.C950980akH;
import X.InterfaceC1184804dX;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.commerce.LiveAdViewModel;
import com.bytedance.android.livesdk.locallife.LiveLocalLifeDataViewModel;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PreviewLocalLifeEnterParser implements InterfaceC1184804dX {
    public final DataCenter LIZ;
    public final Lazy LIZIZ;
    public final EnterKey.PreviewLifeIcon LIZJ;

    @Override // X.InterfaceC1184804dX
    public final /* synthetic */ void LIZJ(Context context, Room room, Bundle bundle, Bundle bundle2, RoomSession roomSession) {
        C1617070s4c.LIZIZ(context, room, bundle, bundle2, roomSession);
    }

    @Override // X.InterfaceC1184804dX
    public final /* synthetic */ void LIZLLL(Context context, Room room, Bundle bundle, Bundle bundle2, RoomSession roomSession) {
        C1617070s4c.LIZ(context, room, bundle, bundle2, roomSession);
    }

    @Override // X.InterfaceC1184804dX
    public final EnterKey LIZ() {
        return this.LIZJ;
    }

    public final IHostLiveLocalLife LJ() {
        return (IHostLiveLocalLife) this.LIZIZ.getValue();
    }

    public PreviewLocalLifeEnterParser(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(459));
        this.LIZJ = EnterKey.PreviewLifeIcon.INSTANCE;
    }

    public final void LJFF(Context context, Map<String, ? extends Object> map) {
        DialogFragment liveGoodsShelvesDialogFragment;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Object obj;
        Long l;
        long jLongValue;
        Object obj2;
        long jLongValue2;
        String strLJ;
        String strLJ2;
        String strLJ3;
        String strLJ4;
        boolean zLIZJ;
        boolean zLIZJ2;
        String strLJ5;
        String strLJ6;
        String strLJ7;
        String strLJ8;
        String strLJ9;
        String strLJ10;
        boolean zLIZJ3;
        String str;
        String strLJ11;
        Object obj3;
        Long l2;
        Long l3;
        IHostLiveLocalLife iHostLiveLocalLifeLJ = LJ();
        String strLJ12 = null;
        if (iHostLiveLocalLifeLJ != null) {
            String strLIZ = DataCenterExtensionsKt.LIZ(null, this.LIZ);
            Bundle bundle = new Bundle();
            if (map != null) {
                obj = map.get("room_id");
            } else {
                obj = null;
            }
            if (obj instanceof Long) {
                l = (Long) obj;
            } else {
                l = null;
            }
            long jLongValue3 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            bundle.putLong("room_id", jLongValue);
            if (map != null) {
                obj2 = map.get("anchor_id");
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof Long) && (l3 = (Long) obj2) != null) {
                jLongValue2 = l3.longValue();
            } else {
                jLongValue2 = 0;
            }
            bundle.putLong("anchor_id", jLongValue2);
            if (map == null || (strLJ = C950980akH.LJ(map, "icon_type")) == null) {
                strLJ = "house";
            }
            bundle.putString("icon_type", strLJ);
            if (map != null) {
                strLJ2 = C950980akH.LJ(map, "lynx_url");
            } else {
                strLJ2 = null;
            }
            bundle.putString("lynx_url", strLJ2);
            if (map != null) {
                strLJ3 = C950980akH.LJ(map, "url");
            } else {
                strLJ3 = null;
            }
            bundle.putString("url", strLJ3);
            if (map != null) {
                strLJ4 = C950980akH.LJ(map, MiPushMessage.KEY_TITLE);
            } else {
                strLJ4 = null;
            }
            bundle.putString(MiPushMessage.KEY_TITLE, strLJ4);
            if (map != null) {
                zLIZJ = C950980akH.LIZJ(map, "is_portrait");
            } else {
                zLIZJ = false;
            }
            bundle.putBoolean("is_portrait", zLIZJ);
            if (map != null) {
                zLIZJ2 = C950980akH.LIZJ(map, "is_landscape_room");
            } else {
                zLIZJ2 = false;
            }
            bundle.putBoolean("is_landscape_room", zLIZJ2);
            if (map != null) {
                strLJ5 = C950980akH.LJ(map, "enter_from_merge");
            } else {
                strLJ5 = null;
            }
            bundle.putString("enter_from_merge", strLJ5);
            if (map != null) {
                strLJ6 = C950980akH.LJ(map, "action_type");
            } else {
                strLJ6 = null;
            }
            bundle.putString("action_type", strLJ6);
            if (map != null) {
                strLJ7 = C950980akH.LJ(map, "request_id");
            } else {
                strLJ7 = null;
            }
            bundle.putString("request_id", strLJ7);
            if (map != null) {
                strLJ8 = C950980akH.LJ(map, "is_other_channel");
            } else {
                strLJ8 = null;
            }
            bundle.putString("is_other_channel", strLJ8);
            if (map != null) {
                strLJ9 = C950980akH.LJ(map, "enter_method");
            } else {
                strLJ9 = null;
            }
            bundle.putString("enter_method", strLJ9);
            if (map != null) {
                strLJ10 = C950980akH.LJ(map, "log_extra");
            } else {
                strLJ10 = null;
            }
            bundle.putString("log_extra", strLJ10);
            if (map != null) {
                strLJ12 = C950980akH.LJ(map, "video_id");
            }
            bundle.putString("video_id", strLJ12);
            if (map != null) {
                zLIZJ3 = C950980akH.LIZJ(map, "auto_open_shelf");
            } else {
                zLIZJ3 = false;
            }
            bundle.putString("shelf_from_position", "life_preview_icon_click");
            bundle.putBoolean("auto_open_shelf", zLIZJ3);
            bundle.putBoolean("is_from_preview", true);
            if (zLIZJ3) {
                str = "a1128.b0438.c565869.d0";
            } else {
                str = "a1128.b0438.c9398.d208721";
            }
            Activity activityLIZ = C1295704vQ.LIZ(context);
            if ((activityLIZ instanceof AppCompatActivity) && activityLIZ != null && LJ() != null) {
                IHostLiveLocalLife iHostLiveLocalLifeLJ2 = LJ();
                Intrinsics.checkNotNull(iHostLiveLocalLifeLJ2);
                Pair[] pairArr = new Pair[2];
                if (map == null || (strLJ11 = C950980akH.LJ(map, "request_id")) == null) {
                    strLJ11 = "";
                }
                pairArr[0] = TuplesKt.to("life_req_id", strLJ11);
                if (map != null) {
                    obj3 = map.get("room_id");
                } else {
                    obj3 = null;
                }
                if ((obj3 instanceof Long) && (l2 = (Long) obj3) != null) {
                    jLongValue3 = l2.longValue();
                }
                pairArr[1] = TuplesKt.to("life_room_id", String.valueOf(jLongValue3));
                bundle.putString("source_btm_token", iHostLiveLocalLifeLJ2.createBtmSourceToken(activityLIZ, str, MapsKt__MapsKt.mutableMapOf(pairArr)));
            }
            liveGoodsShelvesDialogFragment = iHostLiveLocalLifeLJ.getLiveGoodsShelvesDialogFragment(strLIZ, bundle);
        } else {
            liveGoodsShelvesDialogFragment = null;
        }
        Activity activityLIZ2 = C1295704vQ.LIZ(context);
        if ((activityLIZ2 instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) activityLIZ2) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && liveGoodsShelvesDialogFragment != null) {
            liveGoodsShelvesDialogFragment.show(supportFragmentManager, "live_goods_shelves_dialog_fragment");
        }
    }

    @Override // X.InterfaceC1184804dX
    public final void LIZIZ(Context context, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession) {
        FragmentActivity fragmentActivity;
        C1618590s74 c1618590s74;
        AppCompatActivity appCompatActivity;
        String strCreateBtmSourceToken;
        String strLIZIZ;
        String strLIZJ;
        String strLIZ;
        Map<String, String> mapLIZLLL;
        IHostLiveLocalLife iHostLiveLocalLifeLJ;
        Map<String, Object> mapLIZ;
        String strCreateBtmSourceToken2;
        String strLIZIZ2;
        String strLIZJ2;
        String strLIZ2;
        Map<String, String> mapLIZLLL2;
        IHostLiveLocalLife iHostLiveLocalLifeLJ2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
        Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            IHostLiveLocalLife iHostLiveLocalLifeLJ3 = LJ();
            if (iHostLiveLocalLifeLJ3 != null) {
                iHostLiveLocalLifeLJ3.setLiveActivity(fragmentActivity, DataCenterExtensionsKt.LIZ(Long.valueOf(room.getId()), this.LIZ), false);
            }
            String string = businessArgs.getString("locallife_live_params");
            if (string != null && string.length() != 0) {
                try {
                    c1618590s74 = (C1618590s74) GsonProtectorUtils.fromJson(C0E5W.LIZJ, string, C1618590s74.class);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.bu.pre60.pre61", "oroen", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    c1618590s74 = null;
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C18516076x.LIZ(roomSession));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                ((LiveAdViewModel) ViewModelProviders.of(fragmentActivity).get(LiveAdViewModel.class)).Yk1().setValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                DataCenter dataCenter = roomSession.LJI;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("log_enter_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                ((LiveLocalLifeDataViewModel) ViewModelProviders.of(fragmentActivity).get(LiveLocalLifeDataViewModel.class)).fl1(roomSession, IsNotNullOrEmptyKt.isNotNullOrEmpty(LiveAdLog.inst().getCreativeId()));
                if (c1618590s74 != null && c1618590s74.LIZJ() != null) {
                    ((IMiddlewareLiveService) ServiceManager.LJIIJ(ILiveService.class)).getCurrentInteractionUiAction().showInteractionMask(String.valueOf(room.getRoomId()));
                    C1618500s6v c1618500s6vLIZJ = c1618590s74.LIZJ();
                    try {
                        String strLIZ3 = DataCenterExtensionsKt.LIZ(null, this.LIZ);
                        Activity activityLIZ = C1295704vQ.LIZ(context);
                        if (activityLIZ instanceof AppCompatActivity) {
                            appCompatActivity = (AppCompatActivity) activityLIZ;
                        } else {
                            appCompatActivity = null;
                        }
                        String strLIZ4 = c1618500s6vLIZJ.LIZ();
                        if (strLIZ4 != null) {
                            int iHashCode = strLIZ4.hashCode();
                            String str = "";
                            if (iHashCode != -1226775255) {
                                if (iHashCode != 690915317) {
                                    if (iHashCode == 2073137034 && strLIZ4.equals("jump_by_card_button")) {
                                        if (appCompatActivity != null && (iHostLiveLocalLifeLJ2 = LJ()) != null) {
                                            strCreateBtmSourceToken2 = iHostLiveLocalLifeLJ2.createBtmSourceToken(appCompatActivity, "c2627.d6587", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_req_id", room.getRequestId()), TuplesKt.to("life_room_id", String.valueOf(room.getRoomId()))));
                                        } else {
                                            strCreateBtmSourceToken2 = null;
                                        }
                                        IHostLiveLocalLife iHostLiveLocalLifeLJ4 = LJ();
                                        if (iHostLiveLocalLifeLJ4 != null) {
                                            C1618510s6w c1618510s6wLIZJ = c1618500s6vLIZJ.LIZJ();
                                            if (c1618510s6wLIZJ != null) {
                                                strLIZIZ2 = c1618510s6wLIZJ.LIZIZ();
                                            } else {
                                                strLIZIZ2 = null;
                                            }
                                            C1618510s6w c1618510s6wLIZJ2 = c1618500s6vLIZJ.LIZJ();
                                            if (c1618510s6wLIZJ2 != null) {
                                                strLIZJ2 = c1618510s6wLIZJ2.LIZJ();
                                            } else {
                                                strLIZJ2 = null;
                                            }
                                            C1618510s6w c1618510s6wLIZJ3 = c1618500s6vLIZJ.LIZJ();
                                            if (c1618510s6wLIZJ3 == null || (strLIZ2 = c1618510s6wLIZJ3.LIZ()) == null) {
                                                strLIZ2 = "";
                                            }
                                            C1618510s6w c1618510s6wLIZJ4 = c1618500s6vLIZJ.LIZJ();
                                            if (c1618510s6wLIZJ4 != null) {
                                                mapLIZLLL2 = c1618510s6wLIZJ4.LIZLLL();
                                            } else {
                                                mapLIZLLL2 = null;
                                            }
                                            String strLIZIZ3 = c1618500s6vLIZJ.LIZIZ();
                                            if (strLIZIZ3 != null) {
                                                str = strLIZIZ3;
                                            }
                                            iHostLiveLocalLifeLJ4.jumpByPreviewCardInfo(strLIZ3, strLIZIZ2, strLIZJ2, strLIZ2, mapLIZLLL2, str, strCreateBtmSourceToken2);
                                        }
                                    }
                                } else if (strLIZ4.equals("open_shelf")) {
                                    IHostLiveLocalLife iHostLiveLocalLifeLJ5 = LJ();
                                    if (iHostLiveLocalLifeLJ5 != null) {
                                        iHostLiveLocalLifeLJ5.setEnterModuleName(strLIZ3, "open_shelf", "");
                                    }
                                    C01MF c01mfLIZLLL = c1618500s6vLIZJ.LIZLLL();
                                    if (c01mfLIZLLL != null) {
                                        mapLIZ = c01mfLIZLLL.LIZ();
                                    } else {
                                        mapLIZ = null;
                                    }
                                    LJFF(context, mapLIZ);
                                }
                            } else if (strLIZ4.equals("jump_by_card_container")) {
                                if (appCompatActivity != null && (iHostLiveLocalLifeLJ = LJ()) != null) {
                                    String requestId = room.getRequestId();
                                    requestId.toString();
                                    strCreateBtmSourceToken = iHostLiveLocalLifeLJ.createBtmSourceToken(appCompatActivity, "c2627.d4434", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_req_id", requestId), TuplesKt.to("life_room_id", String.valueOf(room.getRoomId()))));
                                } else {
                                    strCreateBtmSourceToken = null;
                                }
                                IHostLiveLocalLife iHostLiveLocalLifeLJ6 = LJ();
                                if (iHostLiveLocalLifeLJ6 != null) {
                                    C1618510s6w c1618510s6wLIZJ5 = c1618500s6vLIZJ.LIZJ();
                                    if (c1618510s6wLIZJ5 != null) {
                                        strLIZIZ = c1618510s6wLIZJ5.LIZIZ();
                                    } else {
                                        strLIZIZ = null;
                                    }
                                    C1618510s6w c1618510s6wLIZJ6 = c1618500s6vLIZJ.LIZJ();
                                    if (c1618510s6wLIZJ6 != null) {
                                        strLIZJ = c1618510s6wLIZJ6.LIZJ();
                                    } else {
                                        strLIZJ = null;
                                    }
                                    C1618510s6w c1618510s6wLIZJ7 = c1618500s6vLIZJ.LIZJ();
                                    if (c1618510s6wLIZJ7 == null || (strLIZ = c1618510s6wLIZJ7.LIZ()) == null) {
                                        strLIZ = "";
                                    }
                                    C1618510s6w c1618510s6wLIZJ8 = c1618500s6vLIZJ.LIZJ();
                                    if (c1618510s6wLIZJ8 != null) {
                                        mapLIZLLL = c1618510s6wLIZJ8.LIZLLL();
                                    } else {
                                        mapLIZLLL = null;
                                    }
                                    String strLIZIZ4 = c1618500s6vLIZJ.LIZIZ();
                                    if (strLIZIZ4 != null) {
                                        str = strLIZIZ4;
                                    }
                                    iHostLiveLocalLifeLJ6.jumpByPreviewCardInfo(strLIZ3, strLIZIZ, strLIZJ, strLIZ, mapLIZLLL, str, strCreateBtmSourceToken);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.r.bu.pre60.pre61", "prpre4enro", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                businessArgs.remove("locallife_live_params");
            }
        }
    }
}
