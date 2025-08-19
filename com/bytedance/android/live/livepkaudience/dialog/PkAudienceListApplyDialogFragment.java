package com.bytedance.android.live.livepkaudience.dialog;

import X.C05F3;
import X.C0BXR;
import X.C0C07;
import X.C0CAB;
import X.C2359291HGy;
import X.C267220ASn;
import X.C283190Awc;
import X.C289910BHu;
import X.C294080BXv;
import X.C294560BZr;
import X.C295260Baz;
import X.C297250BeC;
import X.C316590CMk;
import X.C849740XEz;
import X.InterfaceC292760BSt;
import X.InterfaceC294550BZq;
import X.InterfaceC295410BbE;
import X.InterfaceC316670CMs;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.livepkaudience.dialog.PkAudienceListApplyDialogFragment;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKGameInteractPanel;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceApplyListPresenter;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkInitResult;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkAudienceListApplyDialogFragment extends BasePkAudienceApplyListFragment {
    public static final /* synthetic */ int R = 0;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC292760BSt<Integer> f5988J;
    public C0BXR K;
    public boolean N;
    public boolean Q;
    public Map<Integer, View> I = new LinkedHashMap();
    public int L = -1;
    public final CompositeDisposable M = new CompositeDisposable();

    /* renamed from: O, reason: collision with root package name */
    public final C294080BXv f5989O = new InterfaceC295410BbE() { // from class: X.0BXv
        @Override // X.InterfaceC295410BbE
        public final void LIZIZ(LinkPlayerInfo linkPlayerInfo) {
            Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        }

        @Override // X.InterfaceC295410BbE
        public final void isGame() {
        }

        @Override // X.InterfaceC295410BbE
        public final void LIZ(LinkPlayerInfo linkPlayerInfo) {
            Context context;
            Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
            PkAudienceListApplyDialogFragment pkAudienceListApplyDialogFragment = this.LIZ;
            DataCenter dataCenter = pkAudienceListApplyDialogFragment.u;
            if (dataCenter == null || (context = pkAudienceListApplyDialogFragment.getContext()) == null) {
                return;
            }
            LinkPKGameInteractPanel.Companion.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0CNJ.LIZ(context, dataCenter, linkPlayerInfo, "seat"));
            C0CNM.w2.getClass();
            C0CNM c0cnmLIZ = C316690CMu.LIZ();
            if (c0cnmLIZ != null) {
                c0cnmLIZ.hideInteractDialog();
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.0BXR] */
        @Override // X.InterfaceC295410BbE
        public final void LIZJ(final LinkPlayerInfo linkPlayerInfo) {
            PkAdminLinkManager pkAdminLinkManagerR1;
            String idString;
            String str;
            String str2;
            boolean zIsSubscriber;
            Object obj;
            String str3;
            IBaseUseHonor userHonor;
            String string;
            User user;
            InterfaceC316670CMs interfaceC316670CMsLIZ;
            C0CAB c0cabLLLLIIIILLL;
            Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
            final PkAudienceListApplyDialogFragment pkAudienceListApplyDialogFragment = this.LIZ;
            pkAudienceListApplyDialogFragment.getClass();
            pkAudienceListApplyDialogFragment.K = new C0BXU() { // from class: X.0BXR
                @Override // X.C0BXU, X.C0CAA
                public final void onPermitSuccess(String uid) {
                    String idString2;
                    String idString3;
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    PkAudienceListApplyDialogFragment pkAudienceListApplyDialogFragment2 = pkAudienceListApplyDialogFragment;
                    IBaseUser user2 = linkPlayerInfo.getUser();
                    if (user2 == null || (idString2 = user2.getIdString()) == null) {
                        idString2 = "0";
                    }
                    pkAudienceListApplyDialogFragment2.getClass();
                    int size = pkAudienceListApplyDialogFragment2.g.size();
                    for (int i = 0; i < size; i++) {
                        Object obj2 = pkAudienceListApplyDialogFragment2.g.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        if (obj2 instanceof LinkPlayerInfo) {
                            IBaseUser user3 = ((LinkPlayerInfo) obj2).getUser();
                            if (user3 != null) {
                                idString3 = user3.getIdString();
                            } else {
                                idString3 = null;
                            }
                            if (Intrinsics.areEqual(idString3, idString2)) {
                                if (i >= 0 && i < pkAudienceListApplyDialogFragment2.g.size()) {
                                    Object obj3 = pkAudienceListApplyDialogFragment2.g.get(i);
                                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                                    if (obj3 instanceof LinkPlayerInfo) {
                                        ((LinkPlayerInfo) obj3).isHasApplied = true;
                                    }
                                    C849740XEz c849740XEz = pkAudienceListApplyDialogFragment2.f5985t;
                                    if (c849740XEz != null) {
                                        c849740XEz.notifyItemChanged(i);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }

                @Override // X.C0BXU, X.C0CAA
                public final void LJIILIIL(String uid, Throwable th) {
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    linkPlayerInfo.isHasApplied = false;
                }
            };
            if (pkAudienceListApplyDialogFragment.E) {
                InterfaceC316670CMs.r2.getClass();
                InterfaceC316670CMs interfaceC316670CMsLIZ2 = C316590CMk.LIZ();
                if (interfaceC316670CMsLIZ2 != null && (c0cabLLLLIIIILLL = interfaceC316670CMsLIZ2.LLLLIIIILLL()) != null) {
                    C0BXR c0bxr = pkAudienceListApplyDialogFragment.K;
                    Intrinsics.checkNotNull(c0bxr, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.SimplePkAnchorLinkListener");
                    c0cabLLLLIIIILLL.LIZ(c0bxr);
                }
                IBaseUser user2 = linkPlayerInfo.getUser();
                if (user2 != null && (user = (User) ModelXCastToKt.toModel(user2)) != null && (interfaceC316670CMsLIZ = C316590CMk.LIZ()) != null) {
                    interfaceC316670CMsLIZ.He(user);
                }
            } else if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin()) {
                InterfaceC294550BZq.q2.getClass();
                InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
                if (interfaceC294550BZqLIZ != null && (pkAdminLinkManagerR1 = interfaceC294550BZqLIZ.r1()) != null) {
                    C0BXR c0bxr2 = pkAudienceListApplyDialogFragment.K;
                    Intrinsics.checkNotNull(c0bxr2, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.base.SimplePkAnchorLinkListener");
                    pkAdminLinkManagerR1.LIZ(c0bxr2);
                }
                InterfaceC294550BZq interfaceC294550BZqLIZ2 = C294560BZr.LIZ();
                if (interfaceC294550BZqLIZ2 != null) {
                    interfaceC294550BZqLIZ2.nd(linkPlayerInfo);
                }
            } else {
                if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isAdmin()) {
                    ToastUtil.centerToast(R.string.__res_0x7f118dff);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                }
                C0CB7.LJLLLL(TalkRoomOperate.PERMIT);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("position", String.valueOf(pkAudienceListApplyDialogFragment.L));
            linkedHashMap.put("paid_amount", String.valueOf(linkPlayerInfo.paidAmount));
            IBaseUser user3 = linkPlayerInfo.getUser();
            String str4 = "0";
            if (user3 == null || (idString = user3.getIdString()) == null) {
                idString = "0";
            }
            if (pkAudienceListApplyDialogFragment.E) {
                str = "anchor";
            } else {
                str = "administrator";
            }
            List<KtvMusic> list = linkPlayerInfo.songList;
            WaitingListUserInfo waitingListUserInfo = linkPlayerInfo.waitingListUserInfo;
            if (waitingListUserInfo != null) {
                str2 = waitingListUserInfo.applyReason;
            } else {
                str2 = null;
            }
            boolean z = !TextUtils.isEmpty(str2);
            String str5 = linkPlayerInfo.fuzzyFanTicket;
            String str6 = "";
            if (str5 == null) {
                str5 = "";
            }
            String topR = linkPlayerInfo.getTopR();
            Intrinsics.checkNotNullExpressionValue(topR, "getTopR(...)");
            String relationship = linkPlayerInfo.getRelationship();
            Intrinsics.checkNotNullExpressionValue(relationship, "getRelationship(...)");
            IBaseUser user4 = linkPlayerInfo.getUser();
            if (user4 != null && (userHonor = user4.getUserHonor()) != null && (string = Integer.valueOf(userHonor.getLevel()).toString()) != null) {
                str6 = string;
            }
            IBaseUser user5 = linkPlayerInfo.getUser();
            if (user5 != null) {
                zIsSubscriber = user5.isSubscriber();
            } else {
                zIsSubscriber = false;
            }
            Long lValueOf = Long.valueOf(linkPlayerInfo.getLinkMicPosTagType());
            HashMap map = new HashMap();
            map.put("applicant_id", idString);
            map.put("pass_type", str);
            map.put("request_page", "list");
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_application", obj);
            int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            C297250BeC.LJIIIZ(Integer.valueOf(currentScene), map);
            map.put("guest_connection_type", "live_chat");
            if (currentScene != 0 && list != null && !list.isEmpty()) {
                C297250BeC.LJIILLIIL(list, map);
            }
            Integer numLIZ = C0C07.LLJJJJJIL.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 41) {
                str3 = "money_first";
            } else {
                str3 = "time_first";
            }
            map.put("ordering_mode", str3);
            map.put("money", str5);
            map.put("relationship", relationship);
            map.put("top_r", topR);
            map.put("contribution_level", str6);
            if (lValueOf != null) {
                map.put("tag_type", String.valueOf(lValueOf.longValue()));
            }
            C297250BeC.LJIILJJIL(map);
            C297250BeC.LJIIJJI(currentScene, map);
            if (zIsSubscriber) {
                str4 = ProfileManager.VERSION;
            }
            map.put("if_invitee_subscribe", str4);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_pass", map, C274780Aj3.class, Room.class);
        }
    };
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment, X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/livepkaudience/dialog/PkAudienceListApplyDialogFragment";
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment, X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PkAudienceListApplyDialogFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.I.clear();
    }

    public final void IV() {
        ViewGroup viewGroup;
        if (this.Q && !this.N && (viewGroup = this.v) != null && viewGroup.getVisibility() == 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C297250BeC.LJIIL(linkedHashMap);
            C297250BeC.LJIIJ(linkedHashMap);
            C297250BeC.LJIILL(linkedHashMap);
            C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), linkedHashMap);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_auto_link_show", linkedHashMap, Room.class);
            this.N = true;
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment, X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        PkAdminLinkManager pkAdminLinkManagerR1;
        C0CAB c0cabLLLLIIIILLL;
        super.onDestroy();
        this.M.dispose();
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZ = null;
        }
        C0BXR c0bxr = this.K;
        if (c0bxr != null) {
            if (this.E) {
                InterfaceC316670CMs.r2.getClass();
                InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                if (interfaceC316670CMsLIZ != null && (c0cabLLLLIIIILLL = interfaceC316670CMsLIZ.LLLLIIIILLL()) != null) {
                    c0cabLLLLIIIILLL.LJFF(c0bxr);
                    return;
                }
                return;
            }
            InterfaceC294550BZq.q2.getClass();
            InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
            if (interfaceC294550BZqLIZ == null || (pkAdminLinkManagerR1 = interfaceC294550BZqLIZ.r1()) == null) {
                return;
            }
            pkAdminLinkManagerR1.LJFF(c0bxr);
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.Q = z;
        IV();
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment
    public final void GV(int i) {
        int i2;
        InterfaceC292760BSt<Integer> interfaceC292760BSt = this.f5988J;
        if (interfaceC292760BSt != null) {
            if (i > 0) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            interfaceC292760BSt.run(Integer.valueOf(i2));
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.I == null) {
            this.I = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.I).get(Integer.valueOf(R.id.a2j));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a2j)) != null) {
                this.I.put(Integer.valueOf(R.id.a2j), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PkAudienceApplyListPresenter pkAudienceApplyListPresenter = new PkAudienceApplyListPresenter(this.D, this);
        this.e = pkAudienceApplyListPresenter;
        pkAudienceApplyListPresenter.LIZ = this;
        this.M.add(RxBus.LIZJ().LIZIZ(C283190Awc.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 466), 229)));
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment
    public final void HV(boolean z, boolean z2) {
        Room room;
        LinkInitResult linkInitResult;
        if (!z && !z2 && !C0C07.LLJJIJIL.LIZ().booleanValue()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.a2j);
            if (view_$_findCachedViewById != null) {
                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById);
            }
            ViewGroup viewGroup = this.v;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.a2j);
        if (view_$_findCachedViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById2);
        }
        if (!VideoTalkIntegrationUtils.INSTANCE.isAnchorIntegrationBoth(this.D) || !C0C07.LLJJIJIL.LIZ().booleanValue()) {
            return;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.VIDEO_TALK_INTEGRATION_GUIDE_ENABLE_NO_NEED_APPLY_SHOWN;
        if (pluginProperty.LIZ().booleanValue() || (room = this.D) == null || (linkInitResult = room.linkInitResult) == null || !linkInitResult.isFirstInit) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        ViewGroup viewGroup2 = this.v;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        IV();
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C849740XEz c849740XEz = this.f5985t;
        if (c849740XEz != null) {
            c849740XEz.LLLLJI(LinkPlayerInfo.class, new C295260Baz(this.f5989O, 0));
        }
        TextView textView = this.o;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 467)));
        }
        HV(false, true);
        TextView textView2 = this.w;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 468)));
        }
        ImageView imageView = this.x;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 469)));
        }
    }
}
