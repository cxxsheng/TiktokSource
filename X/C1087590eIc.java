package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ImShareLandscapePanelController;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.NestedScrollViewExt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087590eIc extends QPresenter {
    public ShareChannelModel a;
    public InterfaceC1089280eLL b;
    public IImShareLandscapePanelCallback c;
    public C1069070dok d;
    public C1086920eHX e;
    public ViewGroup f;
    public ViewGroup g;
    public NestedScrollViewExt h;
    public ViewGroup i;

    public final C1086920eHX U() {
        C1086920eHX c1086920eHX = this.e;
        if (c1086920eHX != null) {
            return c1086920eHX;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    public final InterfaceC1094210eTI T(ShareChannelModel shareChannelModel) {
        Intrinsics.checkNotNullParameter(shareChannelModel, "<this>");
        if (ShareFeedImpl.LJJI().LJIILLIIL(shareChannelModel)) {
            shareChannelModel.LJJIII();
            return shareChannelModel.q;
        }
        if (shareChannelModel instanceof AdapterChannelModel) {
            AdapterChannelModel adapterChannelModel = (AdapterChannelModel) shareChannelModel;
            if (adapterChannelModel.w) {
                return adapterChannelModel.v;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [X.0eId] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        IIMService iIMServiceLJIILLIIL;
        ShareChannelModel shareChannelModel;
        ImShareLandscapePanelController imShareLandscapePanelControllerLJLI;
        C1844060xyj c1844060xyjLJIILLIIL;
        IExternalShareService shareService;
        IExternalShareService shareService2;
        IIMService iIMServiceLJIILLIIL2;
        if (qModel != null && (qModel instanceof SharePanelModel)) {
            SharePanelModel sharePanelModel = (SharePanelModel) qModel;
            View view = sharePanelModel.g;
            InterfaceC1094210eTI interfaceC1094210eTIT = null;
            if (!(view instanceof ViewGroup)) {
                view = null;
            }
            Dialog dialog = sharePanelModel.e;
            this.d = (C1069070dok) qModel;
            if (view != null && dialog != null) {
                C1086920eHX c1086920eHXLJIIJ = sharePanelModel.LJIIJ();
                Intrinsics.checkNotNullParameter(c1086920eHXLJIIJ, "<set-?>");
                this.e = c1086920eHXLJIIJ;
                if (U() == null) {
                    return;
                }
                List<ShareChannelModel> listEmptyList = U().LJIIZILJ.get("channels");
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (Intrinsics.areEqual(((AbstractC1069140dor) obj).LJIIJ().getValue(), ChannelKey.chat_merge.getValue())) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == 1) {
                    Object obj2 = arrayList.get(0);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel");
                    this.a = (ShareChannelModel) obj2;
                }
                if (this.a != null && (iIMServiceLJIILLIIL2 = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) != null && iIMServiceLJIILLIIL2.isImReduction()) {
                    this.a = null;
                }
                this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dck);
                this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t__res_0x7f0a0389);
                this.h = (NestedScrollViewExt) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x2i);
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s1r);
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.04i6
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1213104i6.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1213104i6 viewOnClickListenerC1213104i6, View view2) {
                            String simpleName;
                            viewOnClickListenerC1213104i6.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1213104i6.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha27.di.sharepanelmodel.LandSocialPanelPresenter$onBind$4$1", "com_ss_android_ugc_aweme_sharefeed_dialog_sharepanelmodel_LandSocialPanelPresenter$onBind$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    C20647315k4.LJII(viewGroup, false);
                } else {
                    viewGroup = null;
                }
                this.i = viewGroup;
                if (U().LJI && (iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) != null && !iIMServiceLJIILLIIL.isImReduction() && (shareChannelModel = this.a) != null && T(shareChannelModel) != null) {
                    IIMService iIMServiceLJIILLIIL3 = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                    if (iIMServiceLJIILLIIL3 != null && (shareService2 = iIMServiceLJIILLIIL3.getShareService()) != null) {
                        Context context = getQContext().context();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x4__res_0x7f0a9d66);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dck);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t__res_0x7f0a0389);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                        SharePackage sharePackage = U().LJFF;
                        final InterfaceC1087550eIY interfaceC1087550eIY = U().LJIIIIZZ;
                        imShareLandscapePanelControllerLJLI = shareService2.LJLI(new C1087620eIf(context, dialog, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, sharePackage, new InterfaceC1087550eIY() { // from class: X.0eId
                            @Override // X.InterfaceC1087550eIY
                            public final void LIZ(SharePackage sharePackage2) {
                                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                InterfaceC1087550eIY interfaceC1087550eIY2 = interfaceC1087550eIY;
                                if (interfaceC1087550eIY2 != null) {
                                    interfaceC1087550eIY2.LIZ(sharePackage2);
                                }
                            }

                            @Override // X.InterfaceC1087550eIY
                            public final boolean onPreShare(SharePackage sharePackage2) {
                                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                InterfaceC1087550eIY interfaceC1087550eIY2 = interfaceC1087550eIY;
                                if (interfaceC1087550eIY2 == null) {
                                    return true;
                                }
                                return interfaceC1087550eIY2.onPreShare(sharePackage2);
                            }

                            @Override // X.InterfaceC1087550eIY
                            public final void onShareCancel(SharePackage sharePackage2) {
                                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                InterfaceC1087550eIY interfaceC1087550eIY2 = interfaceC1087550eIY;
                                if (interfaceC1087550eIY2 != null) {
                                    interfaceC1087550eIY2.onShareCancel(sharePackage2);
                                }
                            }

                            @Override // X.InterfaceC1087550eIY
                            public final void onShareFailed(SharePackage sharePackage2) {
                                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                InterfaceC1087550eIY interfaceC1087550eIY2 = interfaceC1087550eIY;
                                if (interfaceC1087550eIY2 != null) {
                                    interfaceC1087550eIY2.onShareFailed(sharePackage2);
                                }
                            }

                            @Override // X.InterfaceC1087550eIY
                            public final void LIZJ(boolean z) {
                                int i;
                                float f;
                                this.getClass();
                                ViewGroup viewGroup2 = this.f;
                                float f2 = 0.3f;
                                if (viewGroup2 != null) {
                                    if (z) {
                                        f = 0.3f;
                                    } else {
                                        f = 1.0f;
                                    }
                                    viewGroup2.setAlpha(f);
                                }
                                ViewGroup viewGroup3 = this.g;
                                if (viewGroup3 != null) {
                                    if (!z) {
                                        f2 = 1.0f;
                                    }
                                    viewGroup3.setAlpha(f2);
                                }
                                ViewGroup viewGroup4 = this.f;
                                if (viewGroup4 != null) {
                                    C20647315k4.LJII(viewGroup4, !z);
                                }
                                ViewGroup viewGroup5 = this.g;
                                if (viewGroup5 != null) {
                                    C20647315k4.LJII(viewGroup5, !z);
                                }
                                NestedScrollViewExt nestedScrollViewExt = this.h;
                                if (nestedScrollViewExt != null) {
                                    nestedScrollViewExt.setCanScroll(!z);
                                }
                                ViewGroup viewGroup6 = this.i;
                                if (viewGroup6 != null) {
                                    if (z) {
                                        i = 0;
                                    } else {
                                        i = 8;
                                    }
                                    viewGroup6.setVisibility(i);
                                }
                                InterfaceC1087550eIY interfaceC1087550eIY2 = interfaceC1087550eIY;
                                if (interfaceC1087550eIY2 != null) {
                                    interfaceC1087550eIY2.LIZJ(z);
                                }
                            }

                            @Override // X.InterfaceC1087550eIY
                            public final void onDataNotReady(SharePackage sharePackage2, Function1<? super SharePackage, Unit> function1) {
                                C1087630eIg.LIZIZ(sharePackage2, function1);
                            }

                            @Override // X.InterfaceC1087550eIY
                            public final void LIZIZ(SharePackage sharePackage2, List<? extends Object> contractList) {
                                Intrinsics.checkNotNullParameter(contractList, "contractList");
                                InterfaceC1087550eIY interfaceC1087550eIY2 = interfaceC1087550eIY;
                                if (interfaceC1087550eIY2 != null) {
                                    interfaceC1087550eIY2.LIZIZ(sharePackage2, contractList);
                                }
                            }

                            @Override // X.InterfaceC1087550eIY
                            public final void onShareSuccessWithUser(SharePackage sharePackage2, List<? extends Object> contractList) {
                                Intrinsics.checkNotNullParameter(contractList, "contractList");
                                InterfaceC1087550eIY interfaceC1087550eIY2 = interfaceC1087550eIY;
                                if (interfaceC1087550eIY2 != null) {
                                    interfaceC1087550eIY2.onShareSuccessWithUser(sharePackage2, contractList);
                                }
                            }

                            @Override // X.InterfaceC1087550eIY
                            public final void onChannelShare(String channel, SharePackage sharePackage2) {
                                Intrinsics.checkNotNullParameter(channel, "channel");
                                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                InterfaceC1087550eIY interfaceC1087550eIY2 = interfaceC1087550eIY;
                                if (interfaceC1087550eIY2 != null) {
                                    interfaceC1087550eIY2.onChannelShare(channel, sharePackage2);
                                }
                            }
                        }), this.d);
                    } else {
                        imShareLandscapePanelControllerLJLI = null;
                    }
                    this.c = imShareLandscapePanelControllerLJLI;
                    IIMService iIMServiceLJIILLIIL4 = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                    if (iIMServiceLJIILLIIL4 != null && (shareService = iIMServiceLJIILLIIL4.getShareService()) != null) {
                        FragmentActivity fragmentActivityActivity = getQContext().activity();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x45);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        FrameLayout frameLayout = new FrameLayout(getQContext().context());
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x44);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                        C1087610eIe c1087610eIe = new C1087610eIe(fragmentActivityActivity, U().LJFF, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, frameLayout, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                        IImShareLandscapePanelCallback iImShareLandscapePanelCallback = this.c;
                        Intrinsics.checkNotNull(iImShareLandscapePanelCallback);
                        c1844060xyjLJIILLIIL = shareService.LJIILLIIL(c1087610eIe, iImShareLandscapePanelCallback);
                    } else {
                        c1844060xyjLJIILLIIL = null;
                    }
                    this.b = c1844060xyjLJIILLIIL;
                    IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                    ShareChannelModel shareChannelModel2 = this.a;
                    if (shareChannelModel2 != null) {
                        interfaceC1094210eTIT = T(shareChannelModel2);
                    }
                    iShareUtilServiceLJJJLIIL.LJIL(interfaceC1094210eTIT, this.b);
                    return;
                }
                IShareUtilService iShareUtilServiceLJJJLIIL2 = ShareUtilImpl.LJJJLIIL();
                ShareChannelModel shareChannelModel3 = this.a;
                if (shareChannelModel3 != null) {
                    interfaceC1094210eTIT = T(shareChannelModel3);
                }
                iShareUtilServiceLJJJLIIL2.LJJJJLI(interfaceC1094210eTIT);
            }
        }
    }
}
