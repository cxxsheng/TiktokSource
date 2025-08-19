package com.bytedance.android.live.revlink.impl.multianchor.dialog;

import X.AbstractC1443570nYm;
import X.AbstractC20950316rq;
import X.C05F3;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1478810oTc;
import X.C1486680ogJ;
import X.C15979067i;
import X.C1614380s0H;
import X.C1621630sBy;
import X.C17G4;
import X.C20868716eg;
import X.C20881216gh;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903616kJ;
import X.C20903816kL;
import X.C20936016pX;
import X.C20950816rv;
import X.C20950916rw;
import X.C20981216wp;
import X.C20982716x4;
import X.C20982816x5;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC20867216eR;
import X.InterfaceC20896516jA;
import X.InterfaceC20907116ks;
import X.InterfaceC20941316qO;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.connect.RelinkBackendService;
import com.bytedance.android.live.revlink.impl.multianchor.ui.AnchorLinkInfoInviteView;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorRelinkWaitingDialog extends LinkCommonDialogFragment {
    public TextView inviteBtn;
    public C20982816x5 inviteParams;
    public AnchorLinkInfoInviteView linkAnchor1;
    public AnchorLinkInfoInviteView linkAnchor2;
    public Animation waveAnimation;
    public final InterfaceC20941316qO linkUserCenter = C20901916k2.LJ();
    public final CompositeDisposable cd = new CompositeDisposable();

    private final C20981216wp getRelinkService() {
        InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
        if (interfaceC20907116ksLJIJI != null) {
            return interfaceC20907116ksLJIJI.F9();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.cd.dispose();
        Animation animation = this.waveAnimation;
        if (animation != null) {
            animation.cancel();
        }
    }

    private final C17G4 getRoomContext() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            return interfaceC1487320ohL.getRoomContext();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        C20950916rw c20950916rw;
        Map<String, String> mapEmptyMap;
        String str;
        String str2;
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030c);
        this.waveAnimation = animationLoadAnimation;
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
        }
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataSk1 = interfaceC20896516jALIZ.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 25), 46))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        C20981216wp relinkService = getRelinkService();
        if (relinkService != null && (c20950916rw = relinkService.d) != null) {
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c20950916rw.e.LIZ(c20950916rw, C20950916rw.f4329m[2])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 26), 47)), this.cd);
            RxUtilKt.LIZIZ(c20950916rw.al1().onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 27), 48)), this.cd);
            AbstractC20950316rq value = c20950916rw.Zk1().getValue();
            if (value instanceof C20950816rv) {
                C20982816x5 inviteParams = ((C20950816rv) value).LIZ;
                this.inviteParams = inviteParams;
                Intrinsics.checkNotNullParameter(inviteParams, "inviteParams");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                if (c20900016jjLJJJJZI != null) {
                    mapEmptyMap = c20900016jjLJJJJZI.LJIIIIZZ();
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(mapEmptyMap);
                if (C20903616kJ.LIZLLL()) {
                    str = "pk_participate";
                } else {
                    str = "link_participate";
                }
                linkedHashMap.put("source", str);
                int i = inviteParams.LIZIZ;
                if (i != 20) {
                    if (i != 21) {
                        str2 = "";
                    } else {
                        str2 = "relink";
                    }
                } else {
                    str2 = "team_quit";
                }
                linkedHashMap.put("disconnect_scene", str2);
                linkedHashMap.put("relink_invitee_cnt", String.valueOf(inviteParams.LIZ.size()));
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_relink_wait_tab_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    public static final Unit onCreate$lambda$0(AnchorRelinkWaitingDialog anchorRelinkWaitingDialog, AbstractC1443570nYm abstractC1443570nYm) {
        anchorRelinkWaitingDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$6$lambda$2(AnchorRelinkWaitingDialog anchorRelinkWaitingDialog, ILinkerMessage iLinkerMessage) {
        anchorRelinkWaitingDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$6$lambda$4(AnchorRelinkWaitingDialog anchorRelinkWaitingDialog, ISwitchSceneData iSwitchSceneData) {
        anchorRelinkWaitingDialog.dismiss();
        return Unit.INSTANCE;
    }

    private final void loadUser(AnchorLinkInfoInviteView anchorLinkInfoInviteView, IAnchorLinkUser iAnchorLinkUser) {
        IBaseUser user;
        long followerCount;
        IFollowInfo followInfo;
        if (anchorLinkInfoInviteView == null || (user = iAnchorLinkUser.getUser()) == null) {
            return;
        }
        LiveImageUtils.LJJ(anchorLinkInfoInviteView.getIvAvatar(), user.getAvatarThumb(), anchorLinkInfoInviteView.getIvAvatar().getWidth(), anchorLinkInfoInviteView.getIvAvatar().getHeight(), R.drawable.__res_0x7f086941);
        anchorLinkInfoInviteView.getTvNickname().setText(user.getNickName());
        if (user.getGender() == 1) {
            anchorLinkInfoInviteView.getIvGender().setImageResource(R.drawable.__res_0x7f086828);
            anchorLinkInfoInviteView.getIvGender().setVisibility(0);
        } else if (user.getGender() == 2) {
            anchorLinkInfoInviteView.getIvGender().setImageResource(R.drawable.__res_0x7f086827);
            anchorLinkInfoInviteView.getIvGender().setVisibility(0);
        } else {
            anchorLinkInfoInviteView.getIvGender().setVisibility(8);
        }
        if (user.getFollowInfo() != null && (followInfo = user.getFollowInfo()) != null && followInfo.getFollowStatus() == 2) {
            anchorLinkInfoInviteView.getTvLabelTop().setVisibility(0);
        }
        anchorLinkInfoInviteView.getTvDistance().setVisibility(0);
        if (user.getFollowInfo() != null) {
            TextView tvDistance = anchorLinkInfoInviteView.getTvDistance();
            Object[] objArr = new Object[1];
            IFollowInfo followInfo2 = user.getFollowInfo();
            if (followInfo2 != null) {
                followerCount = followInfo2.getFollowerCount();
            } else {
                followerCount = 0;
            }
            objArr[0] = C1478810oTc.LIZLLL(followerCount, "w");
            tvDistance.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118ee7, objArr));
        }
        anchorLinkInfoInviteView.setVisibility(0);
        anchorLinkInfoInviteView.getAnimWave().startAnimation(this.waveAnimation);
        anchorLinkInfoInviteView.getAnimWave().setVisibility(0);
    }

    public static final Unit onViewCreated$lambda$9(AnchorRelinkWaitingDialog anchorRelinkWaitingDialog, View it) {
        Integer numValueOf;
        long id;
        int iIntValue;
        Map<String, String> mapEmptyMap;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(it, "it");
        C20982816x5 c20982816x5 = anchorRelinkWaitingDialog.inviteParams;
        if (c20982816x5 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI != null) {
                mapEmptyMap = c20900016jjLJJJJZI.LJIIIIZZ();
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            if (C20903616kJ.LIZLLL()) {
                str = "pk_participate";
            } else {
                str = "link_participate";
            }
            linkedHashMap.put("source", str);
            int i = c20982816x5.LIZIZ;
            if (i != 20) {
                if (i != 21) {
                    str2 = "";
                } else {
                    str2 = "relink";
                }
            } else {
                str2 = "team_quit";
            }
            linkedHashMap.put("disconnect_scene", str2);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_quit_relink_cancel", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        C20981216wp relinkService = anchorRelinkWaitingDialog.getRelinkService();
        if (relinkService != null) {
            C20982816x5 c20982816x52 = anchorRelinkWaitingDialog.inviteParams;
            Integer numValueOf2 = null;
            if (c20982816x52 != null) {
                numValueOf = Integer.valueOf(c20982816x52.LIZIZ);
            } else {
                numValueOf = null;
            }
            C20982816x5 c20982816x53 = anchorRelinkWaitingDialog.inviteParams;
            if (c20982816x53 != null) {
                numValueOf2 = Integer.valueOf(c20982816x53.LIZJ);
            }
            RelinkBackendService relinkBackendService = relinkService.e;
            if (relinkBackendService != null) {
                List<String> listLJIILIIL = relinkService.LJIILIIL(true);
                if (listLJIILIIL == null) {
                    listLJIILIIL = CollectionsKt__CollectionsKt.emptyList();
                }
                IRoom room = relinkService.getRoom();
                long jLIZJ = 0;
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                }
                int iIntValue2 = 0;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                }
                relinkBackendService.Zk1(new C20982716x4(id, jLIZJ, iIntValue, iIntValue2, listLJIILIIL, ""));
            }
        }
        anchorRelinkWaitingDialog.dismiss();
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        List<String> listLJIILIIL;
        IAnchorLinkUser guestInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        C20981216wp relinkService = getRelinkService();
        if (relinkService != null && (listLJIILIIL = relinkService.LJIILIIL(false)) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : listLJIILIIL) {
                InterfaceC20941316qO interfaceC20941316qO = this.linkUserCenter;
                if (interfaceC20941316qO != null && (guestInfo = interfaceC20941316qO.getGuestInfo(str, null)) != null) {
                    arrayList.add(guestInfo);
                }
            }
            if (arrayList != null) {
                if (arrayList.size() == 1) {
                    loadUser(this.linkAnchor1, (IAnchorLinkUser) arrayList.get(0));
                } else if (arrayList.size() == 2) {
                    loadUser(this.linkAnchor1, (IAnchorLinkUser) arrayList.get(0));
                    loadUser(this.linkAnchor2, (IAnchorLinkUser) arrayList.get(1));
                    AnchorLinkInfoInviteView anchorLinkInfoInviteView = this.linkAnchor1;
                    if (anchorLinkInfoInviteView != null) {
                        LayoutParamExtensionsKt.LJIIL(anchorLinkInfoInviteView, C1621630sBy.LIZJ(40.0f));
                    }
                    AnchorLinkInfoInviteView anchorLinkInfoInviteView2 = this.linkAnchor2;
                    if (anchorLinkInfoInviteView2 != null) {
                        LayoutParamExtensionsKt.LJIILIIL(anchorLinkInfoInviteView2, C1621630sBy.LIZJ(40.0f));
                    }
                }
            }
        }
        TextView textView = this.inviteBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 24)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.__res_0x7f0d3919, viewGroup);
        this.linkAnchor1 = (AnchorLinkInfoInviteView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.oux);
        this.linkAnchor2 = (AnchorLinkInfoInviteView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ouy);
        this.inviteBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vyb);
        return viewInflate;
    }
}
