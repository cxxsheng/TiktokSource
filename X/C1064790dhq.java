package X;

import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.LongPressIMItemModel;
import com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.SocialStatus;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064790dhq extends AbstractC1066610dkm {
    public C1032680cs3 c;

    @Override // X.AbstractC1066610dkm
    public final void V(int i) {
    }

    public C1064790dhq() {
        ChannelKey channelKey = ChannelKey.f66default;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [X.0cs1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0di5] */
    @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(final QModel qModel) throws Throwable {
        final SharePackage sharePackageLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        TextView textView2;
        TextView textView3;
        RemoteImageView remoteImageView;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.panelmodel.base.PanelModel");
        C1069070dok c1069070dok = (C1069070dok) qModel;
        final QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
        if (!(qModel2 instanceof LongPressIMItemModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ = null;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            sharePackageLIZIZ = null;
        }
        LongPressIMItemModel longPressIMItemModel = (LongPressIMItemModel) qModel2;
        Fragment fragment = longPressIMItemModel.b;
        IMContact iMContact = longPressIMItemModel.j;
        ?? r3 = new InterfaceC1032650cs0() { // from class: X.0di5
            @Override // X.InterfaceC1032650cs0
            public final void LIZ(View view, Function1 function1) {
                SharePackage sharePackage;
                Bundle extras;
                Lazy lazy = IMSendMessageLinkUtils.LIZ;
                IMSendMessageLinkUtils.LIZ(view, sharePackageLIZIZ, LinkScene.OUT_SHARE);
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                C1032680cs3 c1032680cs3 = this.c;
                if (c1032680cs3 != null) {
                    c1032680cs3.LIZIZ(SocialStatus.SEND_MSG);
                }
                if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLZ() && (sharePackage = sharePackageLIZIZ) != null && (extras = sharePackage.getExtras()) != null) {
                    extras.putString("enter_method", "long_press_more");
                }
                IMProxy.get().getShareService().LJJIJ(this.getQContext().context(), ((LongPressIMItemModel) qModel2).j, sharePackageLIZIZ, new Callback() { // from class: X.038S
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final /* bridge */ /* synthetic */ void run(Object obj) {
                    }
                });
            }

            @Override // X.InterfaceC1032650cs0
            public final void LIZIZ(View view, Function1 function1) {
                Integer numValueOf;
                DialogFragment dialogFragment;
                Bundle extras;
                Lazy lazy = IMSendMessageLinkUtils.LIZ;
                IMSendMessageLinkUtils.LIZ(view, sharePackageLIZIZ, LinkScene.OUT_SHARE);
                SharePackage sharePackage = sharePackageLIZIZ;
                if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                    numValueOf = Integer.valueOf(extras.getInt("moment_snack_bar_bottom_margin"));
                } else {
                    numValueOf = null;
                }
                IExternalShareService shareService = IMProxy.get().getShareService();
                LongPressIMItemModel longPressIMItemModel2 = (LongPressIMItemModel) qModel2;
                shareService.LJIJ(longPressIMItemModel2.j, sharePackageLIZIZ, longPressIMItemModel2.getActivity(), new FloatingTipsParams(null, numValueOf, null, null, null, null, 61));
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                AbstractC1069060doj abstractC1069060doj2 = ((C1069070dok) qModel).l;
                if (abstractC1069060doj2 != null && (dialogFragment = abstractC1069060doj2.LIZLLL) != null) {
                    dialogFragment.dismiss();
                }
            }
        };
        C1064800dhr c1064800dhr = new C1064800dhr(iMContact);
        Z().LJIIIIZZ();
        Intrinsics.checkNotNullParameter(Z().LJIIL(), "<set-?>");
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C1032680cs3 c1032680cs3 = new C1032680cs3(context, fragment, c1064800dhr, r3);
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup rootView = (ViewGroup) view;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1032680cs3.LIZ), c1032680cs3.LJFF, rootView, true);
        c1032680cs3.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yn4)) != null) {
            IMProxy.get().getGroupService().LJJJJIZL(remoteImageView, c1032680cs3.LIZJ.LIZ);
            FrescoHelper.LJIIJJI(c1032680cs3.LIZJ.LIZ.getDisplayAvatar(), remoteImageView);
        }
        View view2 = c1032680cs3.LJI;
        if (view2 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yog)) != null) {
            textView3.setText(c1032680cs3.LIZJ.LIZ.getDisplayName());
        }
        View view3 = c1032680cs3.LJI;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yn3);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        c1032680cs3.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view4 = c1032680cs3.LJI;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.yoj);
        } else {
            textView = null;
        }
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) textView.getText());
            sb.append("，按钮");
            textView.setContentDescription(StringBuilderCache.release(sb));
            Lazy lazy = IMSendMessageLinkUtils.LIZ;
            IMSendMessageLinkUtils.LIZIZ(textView, c1032680cs3.LIZJ.LIZ.getUidS());
        }
        c1032680cs3.LJIIIIZZ = textView;
        View view5 = c1032680cs3.LJI;
        if (view5 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.xtb);
            if (textView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) textView2.getText());
                sb2.append("，按钮");
                textView2.setContentDescription(StringBuilderCache.release(sb2));
                Lazy lazy2 = IMSendMessageLinkUtils.LIZ;
                IMSendMessageLinkUtils.LIZIZ(textView2, c1032680cs3.LIZJ.LIZ.getUidS());
            }
        } else {
            textView2 = null;
        }
        c1032680cs3.LJIIIZ = textView2;
        c1032680cs3.LIZIZ(SocialStatus.PREPARE);
        final ?? r1 = new InterfaceC1032700cs5() { // from class: X.0cs1
            @Override // X.InterfaceC1032700cs5
            public final void LIZIZ(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // X.InterfaceC1032700cs5
            public final void LIZ() {
                C1032680cs3 c1032680cs32 = c1032680cs3;
                SocialStatus socialStatus = c1032680cs32.LJ;
                if (socialStatus == SocialStatus.INIT || socialStatus == SocialStatus.PREPARE) {
                    c1032680cs32.LJIIJ = true;
                    c1032680cs32.LIZIZ(SocialStatus.PREPARE);
                }
            }
        };
        View view6 = c1032680cs3.LJI;
        if (view6 != null) {
            IMContact contact = c1032680cs3.LIZJ.LIZ;
            Fragment fragment2 = c1032680cs3.LIZIZ;
            Intrinsics.checkNotNullParameter(contact, "contact");
            InterfaceC781030Ude interfaceC781030Ude = new InterfaceC781030Ude() { // from class: X.0cs4
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair<Boolean, String> pair) {
                    if (pair.getFirst().booleanValue()) {
                        r1.LIZ();
                    }
                    String second = pair.getSecond();
                    if (second != null && second.length() != 0) {
                        InterfaceC1032700cs5 interfaceC1032700cs5 = r1;
                        String second2 = pair.getSecond();
                        if (second2 == null) {
                            second2 = "";
                        }
                        interfaceC1032700cs5.LIZIZ(second2);
                    }
                }
            };
            IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
            if (userActiveStatusService != null) {
                activeStatusViewHolderHolderLIZIZ = userActiveStatusService.LIZIZ(new ImageView(view6.getContext()), UserActiveFetchScene.SHARE_PULL, fragment2);
            }
            if (contact instanceof IMUser) {
                if (activeStatusViewHolderHolderLIZIZ != null) {
                    activeStatusViewHolderHolderLIZIZ.LIZIZ(contact.getSecUid(), 0, interfaceC781030Ude);
                }
            } else if ((contact instanceof IMConversation) && activeStatusViewHolderHolderLIZIZ != null) {
                activeStatusViewHolderHolderLIZIZ.LIZIZ(((IMConversation) contact).getConversationId(), 1, interfaceC781030Ude);
            }
        }
        View view7 = c1032680cs3.LJIIIIZZ;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS61S0100000_24(c1032680cs3, 12));
        }
        View view8 = c1032680cs3.LJIIIZ;
        if (view8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS61S0100000_24(c1032680cs3, 13));
        }
        View view9 = c1032680cs3.LJIIIIZZ;
        if (view9 != null) {
            C1032680cs3.LIZ(c1032680cs3, view9);
        }
        View view10 = c1032680cs3.LJIIIZ;
        if (view10 != null) {
            C1032680cs3.LIZ(c1032680cs3, view10);
        }
        rootView.setContentDescription(c1032680cs3.LIZJ.LIZ.getDisplayName());
        rootView.setImportantForAccessibility(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new View.OnClickListener() { // from class: X.04fv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view11) {
                ViewEventTracker.onViewClick(view11);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view11);
                } else {
                    OperateMonitor.onClick(view11, ViewOnClickListenerC1199604fv.class.getName());
                    LIZ(this, view11);
                }
            }

            public static void LIZ(ViewOnClickListenerC1199604fv viewOnClickListenerC1199604fv, View view11) {
                String simpleName;
                viewOnClickListenerC1199604fv.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(viewOnClickListenerC1199604fv.toString());
                        sb3.append(',');
                        if (view11 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view11.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.longpresspanel.ImVerLargeView$bindUI$2", "com_ss_android_ugc_aweme_closefriends_moment_longpresspanel_ImVerLargeView$bindUI$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.c = c1032680cs3;
    }
}
