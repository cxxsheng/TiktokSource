package X;

import X.C0BZY;
import X.C1442240nWd;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C945080aal;
import X.C954780aqP;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC918970Zue;
import X.InterfaceC954770aqO;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IIndustryCertification;
import com.bytedance.android.live.base.model.user.IIndustryCertificationProfile;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfilePoiInfo;
import com.bytedance.android.live.base.model.user.WhiteCategoryCert;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS32S0500000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0apf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954320apf implements InterfaceC953490aoK<C946140acT> {
    public final Fragment LIZ;
    public final InterfaceC953690aoe LIZIZ;

    public C954320apf(Fragment fragment, NewProfileInfoViewModel mNewProfileInfoViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mNewProfileInfoViewModel, "mNewProfileInfoViewModel");
        this.LIZ = fragment;
        this.LIZIZ = mNewProfileInfoViewModel;
    }

    @Override // X.InterfaceC953490aoK
    public final void LIZ(final View view, final NewProfileUser user, C946140acT c946140acT) {
        WhiteCategoryCert whiteCategoryCert;
        String schema;
        String schema2;
        IImageModel authenticationBadge;
        IImageModel authenticationBadge2;
        String schema3;
        IIndustryCertificationProfile profile;
        IIndustryCertificationProfile profile2;
        Context context;
        ProfilePoiInfo profilePoiInfo;
        IRoom value;
        String idString;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        String string;
        IBaseUser owner;
        InterfaceC1162204Zt<IRoom> room;
        final C946140acT data = c946140acT;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LIZ;
        String str = "";
        WhiteCategoryCert.SubCertInfo subCertInfo = null;
        DialogFragment poiSearchModalDialog = null;
        schema = null;
        String schema4 = null;
        schema = null;
        String schema5 = null;
        String schema6 = null;
        if (i != 0) {
            if (i == 7 && (context = this.LIZ.getContext()) != null) {
                final InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
                if (interfaceC1591810rPsLIZ != null && Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE)) {
                    BaseProfileInfo baseProfileInfo = user.baseProfileInfo;
                    if (baseProfileInfo != null && (profilePoiInfo = baseProfileInfo.poiInfo) != null) {
                        final long poiId = profilePoiInfo.getPoiId();
                        if (poiId > 0) {
                            InterfaceC1448270ngM interfaceC1448270ngM = new InterfaceC1448270ngM() { // from class: com.bytedance.android.live.profile.ui.component.click.ProfileTagClickListener$onClick$searchCallback$1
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
                                    InterfaceC1591810rPs interfaceC1591810rPs = interfaceC1591810rPsLIZ;
                                    Long lValueOf = null;
                                    if (interfaceC1591810rPs != null && (room2 = interfaceC1591810rPs.getRoom()) != null && (value2 = room2.getValue()) != null) {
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
                                            if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LIZLLL(this.LIZ))) != null) {
                                                interfaceC918970Zue.LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS32S0500000_22(this, poiInfo, view, user, data, 2), 29), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(50), 29));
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
                            if (interfaceC1591810rPsLIZ != null && (room = interfaceC1591810rPsLIZ.getRoom()) != null) {
                                value = room.getValue();
                            } else {
                                value = null;
                            }
                            Map<String, String> map = c954330apg.LIZLLL;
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
                    return;
                }
                if (user.baseProfileInfo.poiInfo.getJumpSchema() == null) {
                    return;
                }
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.LIZ.getContext(), user.baseProfileInfo.poiInfo.getJumpSchema());
                InterfaceC953690aoe interfaceC953690aoe = this.LIZIZ;
                if (interfaceC953690aoe == null) {
                    return;
                }
                interfaceC953690aoe.N31(NewProfileTrackUseCase.LogProfileType.POI_VIEW_CLK, new HashMap<>());
                return;
            }
            return;
        }
        Context context2 = this.LIZ.getContext();
        if (context2 == null) {
            return;
        }
        Object tag = view.getTag(R.id._1a0_res_0x7f0ab1e8);
        if (!(tag instanceof AbstractC954380apl)) {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, new AbstractC954380apl() { // from class: X.0api
        })) {
            IIndustryCertification iIndustryCertification = user.industryCertification;
            if (iIndustryCertification != null && (profile2 = iIndustryCertification.getProfile()) != null) {
                schema3 = profile2.getSchema();
            } else {
                schema3 = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(schema3, "", false, 2, null)) {
                return;
            }
            InterfaceC953690aoe interfaceC953690aoe2 = this.LIZIZ;
            IIndustryCertification iIndustryCertification2 = user.industryCertification;
            if (iIndustryCertification2 != null && (profile = iIndustryCertification2.getProfile()) != null) {
                schema4 = profile.getSchema();
            }
            interfaceC953690aoe2.PH0(context2, schema4);
            return;
        }
        if (Intrinsics.areEqual(tag, new AbstractC954380apl() { // from class: X.0apj
        })) {
            IAuthenticationInfo iAuthenticationInfo = user.mAuthenticationInfo;
            if (iAuthenticationInfo != null && (authenticationBadge2 = iAuthenticationInfo.getAuthenticationBadge()) != null) {
                schema2 = authenticationBadge2.getSchema();
            } else {
                schema2 = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(schema2, "", false, 2, null)) {
                return;
            }
            InterfaceC953690aoe interfaceC953690aoe3 = this.LIZIZ;
            IAuthenticationInfo iAuthenticationInfo2 = user.mAuthenticationInfo;
            if (iAuthenticationInfo2 != null && (authenticationBadge = iAuthenticationInfo2.getAuthenticationBadge()) != null) {
                schema5 = authenticationBadge.getSchema();
            }
            interfaceC953690aoe3.K30(context2, schema5);
            return;
        }
        if (Intrinsics.areEqual(tag, new AbstractC954380apl() { // from class: X.0aph
        })) {
            IIndustryCertificationProfile iIndustryCertificationProfile = user.industryCertificationProfile;
            if (iIndustryCertificationProfile != null) {
                schema = iIndustryCertificationProfile.getSchema();
            } else {
                schema = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(schema, "", false, 2, null)) {
                return;
            }
            InterfaceC953690aoe interfaceC953690aoe4 = this.LIZIZ;
            IIndustryCertificationProfile iIndustryCertificationProfile2 = user.industryCertificationProfile;
            if (iIndustryCertificationProfile2 != null) {
                schema6 = iIndustryCertificationProfile2.getSchema();
            }
            interfaceC953690aoe4.bh1(context2, schema6);
            return;
        }
        if (!Intrinsics.areEqual(tag, new AbstractC954380apl() { // from class: X.0apk
        }) || (whiteCategoryCert = user.whiteCategoryCert) == null || whiteCategoryCert.subCertInfo == null) {
            return;
        }
        InterfaceC953690aoe interfaceC953690aoe5 = this.LIZIZ;
        if (whiteCategoryCert != null) {
            subCertInfo = whiteCategoryCert.subCertInfo;
        }
        interfaceC953690aoe5.EB0(context2, subCertInfo);
    }
}
