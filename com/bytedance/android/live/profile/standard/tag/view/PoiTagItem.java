package com.bytedance.android.live.profile.standard.tag.view;

import X.C0BZY;
import X.C1442240nWd;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C945080aal;
import X.C946150acU;
import X.C954270apa;
import X.C954330apg;
import X.C954780aqP;
import X.InterfaceC1162204Zt;
import X.InterfaceC1448270ngM;
import X.InterfaceC1591810rPs;
import X.InterfaceC918970Zue;
import X.InterfaceC954200apT;
import X.InterfaceC954770aqO;
import X.InterfaceC954850aqW;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfilePoiInfo;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PoiTagItem implements InterfaceC954200apT {
    @Override // X.InterfaceC954200apT
    public final boolean LIZIZ(ProfileTagContent tagContent, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        return false;
    }

    @Override // X.InterfaceC954200apT
    public final boolean LJI(ProfileTagContent tagContent, NewProfileUser user, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        return true;
    }

    @Override // X.InterfaceC954200apT
    public final long getType() {
        return ProfileTagContent.TAG_TYPE_POI;
    }

    @Override // X.InterfaceC954200apT
    public final ViewGroup.LayoutParams LIZ() {
        return new ViewGroup.LayoutParams(-1, -2);
    }

    @Override // X.InterfaceC954200apT
    public final View LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C946150acU(context);
    }

    @Override // X.InterfaceC954200apT
    public final void LJII(NewProfileUser user, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        HashMap map = new HashMap();
        map.put("tag_type", "poi");
        map.put("tag_order", ProfileManager.VERSION);
        MiddlewareLiveLogger.inst().sendLog("livesdk_tag_show", map, C274780Aj3.class, IRoom.class);
    }

    @Override // X.InterfaceC954200apT
    public final void LIZLLL(ProfileTagContent profileTagContent, NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW) {
        C954270apa.LIZ(newProfileUser, profileTagContent, interfaceC954850aqW);
    }

    @Override // X.InterfaceC954200apT
    public final void LJ(ProfileTagContent profileTagContent, NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW) {
        C954270apa.LIZIZ(newProfileUser, profileTagContent, interfaceC954850aqW);
    }

    @Override // X.InterfaceC954200apT
    public final void LJFF(final Fragment fragment, final View view, ProfileTagContent tagContent, InterfaceC954850aqW profileContext, final NewProfileUser user) {
        Context context;
        boolean zAreEqual;
        ProfilePoiInfo profilePoiInfo;
        IRoom value;
        String idString;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        String string;
        IBaseUser owner;
        InterfaceC1162204Zt<IRoom> room;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(user, "user");
        if (view == null || (context = fragment.getContext()) == null) {
            return;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        if (interfaceC1591810rPsLIZ != null) {
            zAreEqual = Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            BaseProfileInfo baseProfileInfo = user.baseProfileInfo;
            if (baseProfileInfo != null && (profilePoiInfo = baseProfileInfo.poiInfo) != null) {
                final long poiId = profilePoiInfo.getPoiId();
                if (poiId <= 0) {
                    return;
                }
                InterfaceC1448270ngM interfaceC1448270ngM = new InterfaceC1448270ngM() { // from class: com.bytedance.android.live.profile.standard.tag.view.PoiTagItem$onTagClick$searchCallback$1
                    @Override // X.InterfaceC1448270ngM
                    public final void LIZ(C1442240nWd poiInfo) throws NumberFormatException {
                        long liveRoomId;
                        long j;
                        InterfaceC918970Zue interfaceC918970Zue;
                        InterfaceC1162204Zt<IRoom> room2;
                        IRoom value2;
                        Intrinsics.checkNotNullParameter(poiInfo, "poiInfo");
                        if (poiInfo.LIZ && TextUtils.equals(String.valueOf(poiId), poiInfo.LIZJ)) {
                            ToastUtil.centerToast(R.string.__res_0x7f119176);
                            return;
                        }
                        InterfaceC1591810rPs interfaceC1591810rPsLIZ2 = C0BZY.LIZ();
                        Long lValueOf = null;
                        if (interfaceC1591810rPsLIZ2 != null && (room2 = interfaceC1591810rPsLIZ2.getRoom()) != null && (value2 = room2.getValue()) != null) {
                            lValueOf = Long.valueOf(value2.getRoomId());
                        }
                        InterfaceC954770aqO iBroadcastService = C0BZY.LIZJ().getIBroadcastService();
                        if (iBroadcastService != null) {
                            if (lValueOf != null) {
                                liveRoomId = lValueOf.longValue();
                            } else {
                                liveRoomId = user.getLiveRoomId();
                            }
                            if (poiInfo.LIZJ.length() > 0) {
                                j = Long.parseLong(poiInfo.LIZJ);
                            } else {
                                j = -1;
                            }
                            Observable<C954780aqP> observableLJ = iBroadcastService.LJ(liveRoomId, j);
                            if (observableLJ != null) {
                                C1637570sbg c1637570sbg = RxUtil.LIZ;
                                Observable<R> observableCompose = observableLJ.compose(new C945080aal());
                                if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LIZLLL(fragment))) != null) {
                                    interfaceC918970Zue.LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS100S0400000_22(this, poiInfo, view, user, 3), 26), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(48), 26));
                                }
                            }
                        }
                    }
                };
                C954330apg c954330apg = new C954330apg();
                c954330apg.LIZJ = (int) (C1621630sBy.LJIL() * 0.7d);
                String strValueOf = String.valueOf(user.baseProfileInfo.poiInfo.getPoiId());
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c954330apg.LIZ = strValueOf;
                InterfaceC1591810rPs interfaceC1591810rPsLIZ2 = C0BZY.LIZ();
                DialogFragment poiSearchModalDialog = null;
                if (interfaceC1591810rPsLIZ2 != null && (room = interfaceC1591810rPsLIZ2.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                Map<String, String> map = c954330apg.LIZLLL;
                String str = "";
                if (value == null || (owner = value.getOwner()) == null || (idString = owner.getIdString()) == null) {
                    idString = "";
                }
                map.put("anchor_id", idString);
                c954330apg.LIZLLL.put("live_status", "living");
                Map<String, String> map2 = c954330apg.LIZLLL;
                if (value != null && (string = Long.valueOf(value.getId()).toString()) != null) {
                    str = string;
                }
                map2.put("room_id", str);
                c954330apg.LIZIZ = true;
                IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
                if (iMiddlewareHostBusiness != null) {
                    poiSearchModalDialog = iMiddlewareHostBusiness.getPoiSearchModalDialog(context, c954330apg, interfaceC1448270ngM);
                }
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && poiSearchModalDialog != null) {
                    poiSearchModalDialog.showNow(supportFragmentManager, "ProfileTag");
                    return;
                }
                return;
            }
            return;
        }
        ProfilePoiInfo profilePoiInfo2 = user.baseProfileInfo.poiInfo;
        if (profilePoiInfo2 != null && profilePoiInfo2.getJumpSchema() != null) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(fragment.getContext(), user.baseProfileInfo.poiInfo.getJumpSchema());
            new HashMap();
            HashMap map3 = new HashMap();
            map3.put("enter_method", "material_card");
            MiddlewareLiveLogger.inst().sendLogWithPrefixCheck("enter_poi_detail", false, true, map3, C274780Aj3.class, IRoom.class);
        }
    }
}
