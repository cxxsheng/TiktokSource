package com.bytedance.android.live.profile.ui.component;

import X.C0BCM;
import X.C0E5W;
import X.C1416405Zn;
import X.C1576730r1Y;
import X.C1621630sBy;
import X.C1917407Wf;
import X.C1917507Wg;
import X.C269940AbF;
import X.C954840aqV;
import X.C957930avU;
import X.InterfaceC1609120rrn;
import X.InterfaceC1609200rrv;
import X.InterfaceC20862516dg;
import X.InterfaceC312150C5i;
import X.InterfaceC953360ao7;
import X.InterfaceC954800aqR;
import X.InterfaceC955240ar9;
import X.InterfaceC958000avb;
import Y.ACListenerS23S0300000_22;
import Y.ACListenerS35S0200000_22;
import Y.ACListenerS43S0300000_48;
import Y.ACListenerS53S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ActionConfig;
import com.bytedance.android.live.base.model.user.ActionConfigs;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfilePotentialCustomerInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_APK_SIZE_RESOURCE_OPT;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.model.ActionExtra;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.component.ProfileDynamicOperateComponent;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.interactivity.api.IBaseDiggService;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.actionsheet.ActionItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class ProfileDynamicOperateComponent implements InterfaceC955240ar9 {
    public static final int LJIL = UtilityKotlinExtentionsKt.LJIIJ(16);
    public static final int LJJ = UtilityKotlinExtentionsKt.LJIIJ(16);
    public static final int LJJI = UtilityKotlinExtentionsKt.LJIIJ(16);
    public static final int LJJIFFI = UtilityKotlinExtentionsKt.LJIIJ(16);
    public static final int LJJII = UtilityKotlinExtentionsKt.LJIIJ(25);
    public static final int LJJIII = UtilityKotlinExtentionsKt.LJIIJ(30);
    public static final float LJJIIJ = UtilityKotlinExtentionsKt.LJIIIZ(10);
    public final InterfaceC953360ao7 LIZ;
    public final Fragment LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public C957930avU LJIIJ;
    public InterfaceC958000avb LJIIJJI;
    public final Boolean LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public long LJIJJ;
    public final C269940AbF LJIJJLI;

    @Override // X.InterfaceC955240ar9
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
    }

    @Override // X.InterfaceC955240ar9
    public final void LJII(Object obj) {
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.DynamicOperate.INSTANCE;
    }

    public final LinearLayout LJIIIZ() {
        return (LinearLayout) this.LJII.getValue();
    }

    public final FrameLayout LJIIJ() {
        return (FrameLayout) this.LJIIIIZZ.getValue();
    }

    public final LinearLayout LJIIJJI() {
        return (LinearLayout) this.LIZJ.getValue();
    }

    public final FrameLayout LJIIL() {
        return (FrameLayout) this.LJIILIIL.getValue();
    }

    public final HSImageView LJIILIIL() {
        return (HSImageView) this.LIZLLL.getValue();
    }

    public final HSImageView LJIILJJIL() {
        return (HSImageView) this.LJ.getValue();
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZJ() {
        InterfaceC958000avb interfaceC958000avb = this.LJIIJJI;
        if (interfaceC958000avb != null) {
            interfaceC958000avb.unload();
        }
        InterfaceC958000avb interfaceC958000avb2 = this.LJIIJJI;
        if (interfaceC958000avb2 != null) {
            interfaceC958000avb2.clear();
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.LJIILL.getValue();
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        C269940AbF c269940AbF = this.LJIJJLI;
        List<String> list = c269940AbF.LIZ.get("actions");
        if (list != null) {
            list.clear();
        }
        List<String> list2 = c269940AbF.LIZ.get("others");
        if (list2 != null) {
            list2.clear();
        }
    }

    public final void LJIILLIIL() {
        String userId;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) == null || (userId = currentUser.getUserId()) == null) {
            userId = "";
        }
        IBaseUser iBaseUserL5 = this.LIZ.LIZIZ().L5();
        String userId2 = iBaseUserL5.getUserId();
        Intrinsics.checkNotNullExpressionValue(userId2, "getUserId(...)");
        if (C1576730r1Y.LIZ(userId, userId2)) {
            this.LIZ.LIZIZ().dismiss();
        } else {
            C1576730r1Y.LIZJ(iBaseUserL5, OpenInputSource.SecretChat, null, 1);
            this.LIZ.LIZIZ().dismiss();
        }
    }

    public static int LJI(List list) {
        ArrayList arrayList = (ArrayList) list;
        int width = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        ActionConfig actionConfig = (ActionConfig) arrayList.get(0);
        if (actionConfig.actionType == ActionConfig.TYPE_DIGG) {
            return UtilityKotlinExtentionsKt.LJIIJ(57);
        }
        IImageModel iImageModel = actionConfig.action;
        if (iImageModel != null) {
            width = iImageModel.getWidth();
        }
        return UtilityKotlinExtentionsKt.LJIIJ(width + 20);
    }

    public ProfileDynamicOperateComponent(InterfaceC953360ao7 hostBehavior) {
        String str;
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        this.LIZ = hostBehavior;
        this.LIZIZ = hostBehavior.LIZLLL();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 36));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 40));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 42));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 41));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 35));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 33));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 342));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 34));
        this.LJIIL = new SettingKey<Boolean>() { // from class: X.07zk
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 38));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 39));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 37));
        if (new SettingKey<Boolean>() { // from class: X.07zl
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            str = null;
        } else {
            str = "";
        }
        this.LJIILLIIL = str;
        this.LJIJJLI = new C269940AbF();
    }

    @Override // X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String str = this.LJIILLIIL;
        if (str != null) {
            this.LIZ.LIZ().y.LJIIJ(str);
        }
        if (this.LJIIZILJ) {
            this.LIZ.LIZ().y.LJIIJJI();
        }
        if (this.LJIJ) {
            this.LIZ.LIZ().y.LJIILIIL();
        }
        if (this.LJIJI) {
            this.LIZ.LIZ().y.LJIILLIIL("show");
        }
        long j = this.LJIJJ;
        if (j == ActionConfig.TYPE_INVITE_ADVENTURE) {
            this.LIZ.LIZ().y.LJIIIIZZ();
        } else if (j == ActionConfig.TYPE_CHECK_ADVENTURE) {
            this.LIZ.LIZ().y.LJI();
        } else if (j == ActionConfig.TYPE_GUEST_LINK_INVITE) {
            this.LIZ.LIZ().y.LJIILL();
        }
        C269940AbF c269940AbF = this.LJIJJLI;
        C954840aqV profileContext = this.LIZ.LIZIZ();
        c269940AbF.getClass();
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        List<String> list = c269940AbF.LIZ.get("actions");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                profileContext.bi(TrackArea.TopWhiteArea, (String) it.next());
            }
        }
        List<String> list2 = c269940AbF.LIZ.get("others");
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                profileContext.bi(TrackArea.TopWhiteArea, (String) it2.next());
            }
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileDynamicOperateComponent update");
        C269940AbF c269940AbF = this.LJIJJLI;
        List<String> list = c269940AbF.LIZ.get("actions");
        if (list != null) {
            list.clear();
        }
        List<String> list2 = c269940AbF.LIZ.get("others");
        if (list2 != null) {
            list2.clear();
        }
        LinearLayout linearLayoutLJIIJJI = LJIIJJI();
        if (linearLayoutLJIIJJI != null) {
            linearLayoutLJIIJJI.setVisibility(8);
        }
        LinearLayout linearLayoutLJIIIZ = LJIIIZ();
        if (linearLayoutLJIIIZ != null) {
            linearLayoutLJIIIZ.setVisibility(8);
        }
        View view = (View) this.LJIIIZ.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayoutLJIIJ = LJIIJ();
        if (frameLayoutLJIIJ != null) {
            frameLayoutLJIIJ.setVisibility(8);
        }
        FrameLayout frameLayoutLJIIJ2 = LJIIJ();
        if (frameLayoutLJIIJ2 != null) {
            LayoutParamExtensionsKt.LJIIL(frameLayoutLJIIJ2, 0);
        }
        HSImageView hSImageViewLJIILIIL = LJIILIIL();
        if (hSImageViewLJIILIIL != null) {
            hSImageViewLJIILIIL.setVisibility(0);
        }
        HSImageView hSImageViewLJIILIIL2 = LJIILIIL();
        if (hSImageViewLJIILIIL2 != null) {
            hSImageViewLJIILIIL2.setImageDrawable(null);
        }
        HSImageView hSImageViewLJIILJJIL = LJIILJJIL();
        if (hSImageViewLJIILJJIL != null) {
            hSImageViewLJIILJJIL.setVisibility(0);
        }
        HSImageView hSImageViewLJIILJJIL2 = LJIILJJIL();
        if (hSImageViewLJIILJJIL2 != null) {
            hSImageViewLJIILJJIL2.setImageDrawable(null);
        }
        View view2 = (View) this.LJFF.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
        InterfaceC958000avb interfaceC958000avb = this.LJIIJJI;
        if (interfaceC958000avb != null) {
            interfaceC958000avb.unload();
        }
        InterfaceC958000avb interfaceC958000avb2 = this.LJIIJJI;
        if (interfaceC958000avb2 != null) {
            interfaceC958000avb2.clear();
        }
        FrameLayout frameLayoutLJIIL = LJIIL();
        if (frameLayoutLJIIL != null) {
            frameLayoutLJIIL.setVisibility(8);
        }
        FrameLayout frameLayoutLJIIL2 = LJIIL();
        if (frameLayoutLJIIL2 != null) {
            LayoutParamExtensionsKt.LJIIL(frameLayoutLJIIL2, UtilityKotlinExtentionsKt.LJIIJ(88));
        }
        View view3 = (View) this.LJIILJJIL.getValue();
        if (view3 != null) {
            view3.setVisibility(0);
        }
        ImageView imageView = (ImageView) this.LJIILL.getValue();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.LJIILLIIL = null;
        this.LJIIZILJ = false;
        this.LJIJ = false;
        this.LJIJI = false;
        this.LJIJJ = 0L;
        LIZLLL(newUser);
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        boolean z;
        LinearLayout linearLayoutLJIIIZ;
        LinearLayout linearLayoutLJIIJJI;
        IImageModel iImageModel;
        IImageModel.IContent imageContent;
        String name;
        boolean z2;
        ActionConfig actionConfig;
        ActionConfig actionConfig2;
        Triple triple;
        Object objCreateFailure;
        TextView textView;
        String str;
        String str2;
        String str3;
        List<ActionConfig> list;
        Intrinsics.checkNotNullParameter(user, "user");
        final ArrayList arrayList = new ArrayList();
        ActionConfigs actionConfigs = user.actionConfigs;
        if (actionConfigs != null && (list = actionConfigs.entrances) != null) {
            arrayList.addAll(list);
        }
        if (C1917407Wf.LIZIZ) {
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((ActionConfig) it.next()).actionType == ActionConfig.TYPE_SECRET_CHAT) {
                    C1917507Wg c1917507Wg = C1917407Wf.LIZ;
                    if (!C1917407Wf.LIZIZ(this.LIZ.LIZIZ().L5()) || ProfileContextKt.LJIIL(this.LIZ.LIZIZ())) {
                        if (i >= 0) {
                            arrayList.remove(i);
                        }
                    }
                }
                i++;
            }
        }
        if (!arrayList.isEmpty()) {
            if (C1416405Zn.LIZ.getValue().booleanValue()) {
                Object obj = null;
                if (user.potentialCustomerInfo != null) {
                    actionConfig = new ActionConfig();
                    ProfilePotentialCustomerInfo profilePotentialCustomerInfo = user.potentialCustomerInfo;
                    if (profilePotentialCustomerInfo != null) {
                        str2 = profilePotentialCustomerInfo.text;
                    } else {
                        str2 = null;
                    }
                    actionConfig.title = str2;
                    if (profilePotentialCustomerInfo != null) {
                        str3 = profilePotentialCustomerInfo.jumpSchema;
                    } else {
                        str3 = null;
                    }
                    actionConfig.scheme = str3;
                } else {
                    actionConfig = null;
                }
                Iterator it2 = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((ActionConfig) it2.next()).actionType == ActionConfig.TYPE_ANCHOR_RELATION) {
                        if (i2 >= 0) {
                            actionConfig2 = (ActionConfig) arrayList.remove(i2);
                        }
                    } else {
                        i2++;
                    }
                }
                actionConfig2 = null;
                if (actionConfig != null) {
                    List<String> list2 = this.LJIJJLI.LIZ.get("others");
                    if (list2 != null) {
                        list2.add("potential_anchor_user_relation");
                    }
                    ProfilePotentialCustomerInfo profilePotentialCustomerInfo2 = user.potentialCustomerInfo;
                    if (profilePotentialCustomerInfo2 != null) {
                        str = profilePotentialCustomerInfo2.subPanelJson;
                    } else {
                        str = null;
                    }
                    triple = new Triple(actionConfig, str, "potential_anchor_user_relation");
                } else {
                    if (actionConfig2 != null) {
                        this.LJIJJLI.LIZ(actionConfig2.actionName);
                        triple = new Triple(actionConfig2, user.anchorAudienceRelationInfo, actionConfig2.actionName);
                    }
                    z = false;
                }
                final ActionConfig actionConfig3 = (ActionConfig) triple.getFirst();
                String str4 = (String) triple.getSecond();
                final String str5 = (String) triple.getThird();
                final String str6 = "";
                LinearLayout linearLayoutLJIIIZ2 = LJIIIZ();
                if (linearLayoutLJIIIZ2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(linearLayoutLJIIIZ2);
                }
                LinearLayout linearLayoutLJIIIZ3 = LJIIIZ();
                if (linearLayoutLJIIIZ3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJIIIZ3, R.id.r7a)) != null) {
                    textView.setText(actionConfig3.title);
                }
                try {
                    if (str4 == null) {
                        str4 = "";
                    }
                    objCreateFailure = new JSONObject(str4).optString("msg_type");
                    if (objCreateFailure == null) {
                        objCreateFailure = "";
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.pr.ui.com3.pro105", "prancrel1ic", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                String str7 = (String) obj;
                if (str7 != null) {
                    str6 = str7;
                }
                this.LJIILLIIL = str6;
                LinearLayout linearLayoutLJIIIZ4 = LJIIIZ();
                if (linearLayoutLJIIIZ4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLJIIIZ4, new View.OnClickListener() { // from class: X.0avS
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC957910avS.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC957910avS viewOnClickListenerC957910avS, View view) {
                            String str8 = str5;
                            String simpleName = null;
                            if (str8 != null) {
                                this.LIZ.LIZIZ().jb1(str8, null);
                            }
                            ProfileDynamicOperateComponent profileDynamicOperateComponent = this;
                            IImageModel iImageModel2 = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                            iImageModel2.setSchema(actionConfig3.scheme);
                            ActionConfig actionConfig4 = actionConfig3;
                            boolean z3 = actionConfig4.enable;
                            profileDynamicOperateComponent.LJIILL(actionConfig4.actionType, iImageModel2, actionConfig4.tips, z3);
                            this.LIZ.LIZ().y.LJIIIZ(str6);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC957910avS.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileDynamicOperateComponent$processAnchorRelationIcon$1", "com_bytedance_android_live_profile_ui_component_ProfileDynamicOperateComponent$processAnchorRelationIcon$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                z = true;
            } else {
                z = false;
            }
            int size = arrayList.size();
            if (size != 0) {
                if (size != 1 && size != 2) {
                    LinearLayout linearLayoutLJIIJJI2 = LJIIJJI();
                    if (linearLayoutLJIIJJI2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(linearLayoutLJIIJJI2);
                    }
                    LIZ((ActionConfig) arrayList.get(0), LJIILIIL(), 0, arrayList);
                    View view = (View) this.LJFF.getValue();
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJIL(view);
                    }
                    HSImageView hSImageViewLJIILJJIL = LJIILJJIL();
                    if (hSImageViewLJIILJJIL != null) {
                        hSImageViewLJIILJJIL.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086b05));
                    }
                    this.LJIJJLI.LIZ("more");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    int i3 = 0;
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ActionConfig actionConfig4 = (ActionConfig) next;
                        if (i3 != 0 && (iImageModel = actionConfig4.action) != null && (imageContent = iImageModel.getImageContent()) != null && (name = imageContent.getName()) != null) {
                            if (actionConfig4.actionType != ActionConfig.TYPE_DIGG) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            arrayList2.add(new ActionItem(i3, name, z2));
                        }
                        i3 = i4;
                    }
                    HSImageView hSImageViewLJIILJJIL2 = LJIILJJIL();
                    if (hSImageViewLJIILJJIL2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageViewLJIILJJIL2, new ACListenerS43S0300000_48(this, arrayList2, arrayList, 1));
                    }
                } else {
                    LinearLayout linearLayoutLJIIJJI3 = LJIIJJI();
                    if (linearLayoutLJIIJJI3 != null) {
                        UtilityKotlinExtentionsKt.LJIL(linearLayoutLJIIJJI3);
                    }
                    LIZ((ActionConfig) arrayList.get(0), LJIILIIL(), 0, arrayList);
                    if (arrayList.size() == 2) {
                        View view2 = (View) this.LJFF.getValue();
                        if (view2 != null) {
                            UtilityKotlinExtentionsKt.LJIL(view2);
                        }
                        LIZ((ActionConfig) arrayList.get(1), LJIILJJIL(), 1, arrayList);
                    }
                }
            } else if (C1416405Zn.LIZ.getValue().booleanValue()) {
                LinearLayout linearLayoutLJIIJJI4 = LJIIJJI();
                if (linearLayoutLJIIJJI4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(linearLayoutLJIIJJI4);
                }
            } else {
                LinearLayout linearLayoutLJIIJJI5 = LJIIJJI();
                if (linearLayoutLJIIJJI5 != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(linearLayoutLJIIJJI5);
                }
            }
            if (!arrayList.isEmpty() && (linearLayoutLJIIJJI = LJIIJJI()) != null) {
                TimonTransmit.android_view_View_post(linearLayoutLJIIJJI, new Runnable() { // from class: X.0avY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        HSImageView hSImageViewLJIILJJIL3;
                        Object parent;
                        HSImageView hSImageViewLJIILIIL;
                        Object parent2;
                        View view3;
                        HSImageView hSImageViewLJIILIIL2;
                        Object parent3;
                        View view4 = null;
                        if (arrayList.size() == 1) {
                            ProfileDynamicOperateComponent profileDynamicOperateComponent = this;
                            List<ActionConfig> list3 = arrayList;
                            profileDynamicOperateComponent.getClass();
                            if (!list3.isEmpty() && (hSImageViewLJIILIIL2 = profileDynamicOperateComponent.LJIILIIL()) != null) {
                                LinearLayout linearLayoutLJIIJJI6 = this.LJIIJJI();
                                if (linearLayoutLJIIJJI6 != null) {
                                    parent3 = linearLayoutLJIIJJI6.getParent();
                                } else {
                                    parent3 = null;
                                }
                                if (parent3 instanceof View) {
                                    view4 = (View) parent3;
                                }
                                C836820WlR.LIZ(ProfileDynamicOperateComponent.LJIL, ProfileDynamicOperateComponent.LJJ, ProfileDynamicOperateComponent.LJJI, ProfileDynamicOperateComponent.LJJIFFI, hSImageViewLJIILIIL2, view4);
                                return;
                            }
                            return;
                        }
                        ProfileDynamicOperateComponent profileDynamicOperateComponent2 = this;
                        List<ActionConfig> list4 = arrayList;
                        profileDynamicOperateComponent2.getClass();
                        if (!list4.isEmpty() && (hSImageViewLJIILIIL = profileDynamicOperateComponent2.LJIILIIL()) != null) {
                            LinearLayout linearLayoutLJIIJJI7 = this.LJIIJJI();
                            if (linearLayoutLJIIJJI7 != null) {
                                parent2 = linearLayoutLJIIJJI7.getParent();
                            } else {
                                parent2 = null;
                            }
                            if (parent2 instanceof View) {
                                view3 = (View) parent2;
                            } else {
                                view3 = null;
                            }
                            C836820WlR.LIZ(ProfileDynamicOperateComponent.LJIL, ProfileDynamicOperateComponent.LJJ, 0, ProfileDynamicOperateComponent.LJJIFFI, hSImageViewLJIILIIL, view3);
                        }
                        ProfileDynamicOperateComponent profileDynamicOperateComponent3 = this;
                        List<ActionConfig> list5 = arrayList;
                        profileDynamicOperateComponent3.getClass();
                        if (list5.size() <= 1 || (hSImageViewLJIILJJIL3 = profileDynamicOperateComponent3.LJIILJJIL()) == null) {
                            return;
                        }
                        LinearLayout linearLayoutLJIIJJI8 = this.LJIIJJI();
                        if (linearLayoutLJIIJJI8 != null) {
                            parent = linearLayoutLJIIJJI8.getParent();
                        } else {
                            parent = null;
                        }
                        if (parent instanceof View) {
                            view4 = (View) parent;
                        }
                        C836820WlR.LIZ(0, ProfileDynamicOperateComponent.LJJ, ProfileDynamicOperateComponent.LJJI, ProfileDynamicOperateComponent.LJJIFFI, hSImageViewLJIILJJIL3, view4);
                    }
                });
            }
            if (z && (linearLayoutLJIIIZ = LJIIIZ()) != null) {
                TimonTransmit.android_view_View_post(linearLayoutLJIIIZ, new Runnable() { // from class: X.0avT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int measuredWidth;
                        int measuredWidth2;
                        IImageModel.IContent imageContent2;
                        String name2;
                        boolean z3;
                        if (arrayList.size() > 1) {
                            LinearLayout linearLayoutLJIIIZ5 = this.LJIIIZ();
                            if (linearLayoutLJIIIZ5 != null) {
                                measuredWidth = linearLayoutLJIIIZ5.getMeasuredWidth();
                            } else {
                                measuredWidth = 0;
                            }
                            LinearLayout linearLayoutLJIIJJI6 = this.LJIIJJI();
                            if (linearLayoutLJIIJJI6 != null) {
                                measuredWidth2 = linearLayoutLJIIJJI6.getMeasuredWidth();
                            } else {
                                measuredWidth2 = 0;
                            }
                            if (measuredWidth + measuredWidth2 > C953400aoB.LIZ() - UtilityKotlinExtentionsKt.LJIIJ(32)) {
                                this.getClass();
                                LinearLayout linearLayoutLJIIJJI7 = this.LJIIJJI();
                                if (linearLayoutLJIIJJI7 != null) {
                                    UtilityKotlinExtentionsKt.LJIL(linearLayoutLJIIJJI7);
                                }
                                View view3 = (View) this.LJFF.getValue();
                                if (view3 != null) {
                                    UtilityKotlinExtentionsKt.LJIJI(view3);
                                }
                                HSImageView hSImageViewLJIILJJIL3 = this.LJIILJJIL();
                                if (hSImageViewLJIILJJIL3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageViewLJIILJJIL3, null);
                                }
                                HSImageView hSImageViewLJIILIIL = this.LJIILIIL();
                                if (hSImageViewLJIILIIL != null) {
                                    UtilityKotlinExtentionsKt.LJIL(hSImageViewLJIILIIL);
                                }
                                HSImageView hSImageViewLJIILIIL2 = this.LJIILIIL();
                                if (hSImageViewLJIILIIL2 != null) {
                                    ProfileDynamicOperateComponent profileDynamicOperateComponent = this;
                                    int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(54);
                                    profileDynamicOperateComponent.getClass();
                                    hSImageViewLJIILIIL2.getLayoutParams().width = iLJIIJ;
                                    hSImageViewLJIILIIL2.requestLayout();
                                }
                                HSImageView hSImageViewLJIILIIL3 = this.LJIILIIL();
                                if (hSImageViewLJIILIIL3 != null) {
                                    hSImageViewLJIILIIL3.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086b05));
                                }
                                ArrayList arrayList3 = new ArrayList();
                                int i5 = 0;
                                for (Object obj2 : arrayList) {
                                    int i6 = i5 + 1;
                                    if (i5 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    ActionConfig actionConfig5 = (ActionConfig) obj2;
                                    IImageModel iImageModel2 = actionConfig5.action;
                                    if (iImageModel2 != null && (imageContent2 = iImageModel2.getImageContent()) != null && (name2 = imageContent2.getName()) != null) {
                                        if (actionConfig5.actionType != ActionConfig.TYPE_DIGG) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        arrayList3.add(new ActionItem(i5, name2, z3));
                                    }
                                    i5 = i6;
                                }
                                HSImageView hSImageViewLJIILIIL4 = this.LJIILIIL();
                                if (hSImageViewLJIILIIL4 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageViewLJIILIIL4, new ACListenerS43S0300000_48(this, arrayList3, arrayList, 0));
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    public final void LJIILL(long j, IImageModel iImageModel, String str, boolean z) {
        Context context;
        InterfaceC20862516dg interfaceC20862516dg;
        InterfaceC20862516dg interfaceC20862516dg2;
        InterfaceC312150C5i interfaceC312150C5i;
        if (j == ActionConfig.TYPE_LINK && (interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class)) != null && interfaceC312150C5i.LLFZ()) {
            ToastUtil.centerToast("相机连接过程中暂不支持设置");
            return;
        }
        if (j == ActionConfig.TYPE_LINK && (interfaceC20862516dg = (InterfaceC20862516dg) ServiceManager.getService(InterfaceC20862516dg.class)) != null && interfaceC20862516dg.LJJIJIIJIL() && (interfaceC20862516dg2 = (InterfaceC20862516dg) ServiceManager.getService(InterfaceC20862516dg.class)) != null && interfaceC20862516dg2.j1()) {
            ToastUtil.centerToast("正在使用外接手机摄像头，暂不支持该功能");
            return;
        }
        if (!z) {
            if (str != null && str.length() > 0) {
                ToastUtil.centerToast(str);
                return;
            }
            return;
        }
        if (iImageModel.getSchema() != null && (context = this.LIZIZ.getContext()) != null) {
            NewProfileInfoViewModel newProfileInfoViewModelLIZ = this.LIZ.LIZ();
            String schema = iImageModel.getSchema();
            Intrinsics.checkNotNullExpressionValue(schema, "getSchema(...)");
            newProfileInfoViewModelLIZ.el1(context, schema);
        }
    }

    public final void LIZ(ActionConfig actionConfig, final HSImageView hSImageView, int i, List<ActionConfig> list) {
        FrameLayout frameLayoutLJIIL;
        IImageModel.IContent imageContent;
        final InterfaceC958000avb interfaceC958000avbCl1;
        IBaseDiggService iBaseDiggService;
        InterfaceC1609200rrv defaultTapController;
        FrameLayout frameLayoutLJIIJ;
        int iLJFF;
        if (hSImageView == null) {
            return;
        }
        int iLJFF2 = 0;
        String name = null;
        if (actionConfig.actionType == ActionConfig.TYPE_DIGG) {
            this.LJIJJLI.LIZ(actionConfig.actionName);
            hSImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086473));
            UtilityKotlinExtentionsKt.LJIL(hSImageView);
            View view = (View) this.LJIIIZ.getValue();
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            FrameLayout frameLayoutLJIIJ2 = LJIIJ();
            if (frameLayoutLJIIJ2 != null) {
                UtilityKotlinExtentionsKt.LJIL(frameLayoutLJIIJ2);
            }
            if (i > 0 && (frameLayoutLJIIJ = LJIIJ()) != null) {
                FrameLayout frameLayoutLJIIJ3 = LJIIJ();
                if (frameLayoutLJIIJ3 != null) {
                    iLJFF = LayoutParamExtensionsKt.LJFF(frameLayoutLJIIJ3);
                } else {
                    iLJFF = 0;
                }
                LayoutParamExtensionsKt.LJIIL(frameLayoutLJIIJ, iLJFF + LJI(list));
            }
            final FrameLayout frameLayoutLJIIJ4 = LJIIJ();
            if (frameLayoutLJIIJ4 != null) {
                if (this.LJIIL.booleanValue()) {
                    Context context = this.LIZIZ.getContext();
                    if (context != null) {
                        Context context2 = this.LIZIZ.getContext();
                        if (context2 != null) {
                            interfaceC958000avbCl1 = this.LIZ.LIZ().cl1(context2);
                        } else {
                            interfaceC958000avbCl1 = null;
                        }
                        this.LJIIJJI = interfaceC958000avbCl1;
                        if (interfaceC958000avbCl1 != null && (iBaseDiggService = (IBaseDiggService) ServiceManager.getService(IBaseDiggService.class)) != null && (defaultTapController = iBaseDiggService.getDefaultTapController(context, new InterfaceC1609120rrn() { // from class: X.0avZ
                            public final float LIZ;
                            public final float LIZIZ;
                            public final float LIZJ;

                            @Override // X.InterfaceC1609120rrn
                            public final ViewGroup LIZJ() {
                                return frameLayoutLJIIJ4;
                            }

                            @Override // X.InterfaceC1609120rrn
                            public final float LIZLLL() {
                                return this.LIZ;
                            }

                            @Override // X.InterfaceC1609120rrn
                            public final float LJ() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC1609120rrn
                            public final float LJFF() {
                                return this.LIZJ;
                            }

                            @Override // X.InterfaceC1609120rrn
                            public final View LIZ() {
                                return interfaceC958000avbCl1.getTapView();
                            }

                            @Override // X.InterfaceC1609120rrn
                            public final Bitmap LIZIZ() {
                                return interfaceC958000avbCl1.LIZ();
                            }

                            @Override // X.InterfaceC1609120rrn
                            public final boolean LLLII() {
                                return this.LIZ.LIZ().kl1();
                            }

                            {
                                float f = ProfileDynamicOperateComponent.LJJII;
                                this.LIZ = f;
                                this.LIZIZ = f;
                                this.LIZJ = ProfileDynamicOperateComponent.LJJIIJ;
                            }
                        })) != null) {
                            interfaceC958000avbCl1.LIZIZ(defaultTapController);
                            interfaceC958000avbCl1.init();
                            interfaceC958000avbCl1.load();
                        }
                    }
                } else {
                    this.LJIIJ = new C957930avU(frameLayoutLJIIJ4);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS35S0200000_22(this, actionConfig, 6));
            IImageModel iImageModel = actionConfig.action;
            if (iImageModel != null && (imageContent = iImageModel.getImageContent()) != null) {
                name = imageContent.getName();
            }
            LiveAccessibilityHelper.addContentDescription(hSImageView, name, Button.class);
            View view2 = (View) this.LJIIIZ.getValue();
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS53S0100000_16(this, 11));
            }
            this.LJIIZILJ = true;
            return;
        }
        IImageModel iImageModel2 = actionConfig.action;
        if (iImageModel2 != null) {
            this.LJIJJLI.LIZ(actionConfig.actionName);
            if (iImageModel2.getWidth() != 0 && iImageModel2.getHeight() != 0) {
                int iLIZJ = C1621630sBy.LIZJ(iImageModel2.getWidth());
                int iLIZJ2 = C1621630sBy.LIZJ(iImageModel2.getHeight());
                ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iLIZJ;
                    layoutParams.height = iLIZJ2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
                }
            }
            ImageLoader.LJFF(hSImageView, iImageModel2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS23S0300000_22(actionConfig, this, iImageModel2, 0));
            hSImageView.setImportantForAccessibility(1);
            IImageModel.IContent imageContent2 = iImageModel2.getImageContent();
            if (imageContent2 != null) {
                name = imageContent2.getName();
            }
            LiveAccessibilityHelper.addContentDescription(hSImageView, name, Button.class);
            long j = actionConfig.actionType;
            if (j == ActionConfig.TYPE_SEND_GIFT) {
                this.LJIJ = true;
            } else if (j == ActionConfig.TYPE_LINK) {
                this.LJIJI = true;
            }
        }
        long j2 = actionConfig.actionType;
        long j3 = ActionConfig.TYPE_GUEST_LINK_INVITE;
        if (j2 == j3) {
            this.LJIJJ = j3;
        }
        if (j2 == ActionConfig.TYPE_INVITE_ADVENTURE || j2 == ActionConfig.TYPE_CHECK_ADVENTURE) {
            try {
                ActionExtra actionExtra = (ActionExtra) C0E5W.LIZJ.fromJson(actionConfig.extraInfo, ActionExtra.class);
                if (actionExtra != null) {
                    long j4 = actionConfig.actionType;
                    if (j4 == ActionConfig.TYPE_INVITE_ADVENTURE) {
                        int size = ((ArrayList) list).size();
                        if (i > 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("TYPE_INVITE_ADVENTURE index is ");
                            sb.append(i);
                            ALogger.i("ProfileDynamicOperateComponent", StringBuilderCache.release(sb));
                        } else {
                            final Ref.IntRef intRef = new Ref.IntRef();
                            Integer numLIZ = C0BCM.LJFF.LIZ();
                            Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
                            intRef.element = numLIZ.intValue();
                            int sweepCount = actionExtra.getSweepCount();
                            if (sweepCount > intRef.element) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("showSweepAnim, maxAnimCount = ");
                                sb2.append(sweepCount);
                                sb2.append(", curAnimCount = ");
                                sb2.append(intRef.element);
                                ALogger.i("ProfileDynamicOperateComponent", StringBuilderCache.release(sb2));
                                final LottieAnimationView lottieAnimationView = (LottieAnimationView) this.LJIILL.getValue();
                                if (lottieAnimationView != null) {
                                    lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0B5w
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            intRef.element++;
                                        }

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            View view3 = hSImageView;
                                            if (view3 != null) {
                                                UtilityKotlinExtentionsKt.LJJII(view3, false);
                                            }
                                        }

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            View view3 = hSImageView;
                                            if (view3 != null) {
                                                UtilityKotlinExtentionsKt.LJJII(view3, true);
                                            }
                                            UtilityKotlinExtentionsKt.LJJIFFI(lottieAnimationView, false);
                                            int i2 = intRef.element;
                                            PluginProperty<Integer> pluginProperty = C0BCM.LJFF;
                                            Integer numValueOf = Integer.valueOf(i2);
                                            pluginProperty.getClass();
                                            C289910BHu.LJ(pluginProperty, numValueOf);
                                        }

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            View view3 = hSImageView;
                                            if (view3 != null) {
                                                UtilityKotlinExtentionsKt.LJJII(view3, true);
                                            }
                                            UtilityKotlinExtentionsKt.LJJIFFI(lottieAnimationView, false);
                                            Ref.IntRef intRef2 = intRef;
                                            int i2 = intRef2.element + 1;
                                            intRef2.element = i2;
                                            PluginProperty<Integer> pluginProperty = C0BCM.LJFF;
                                            Integer numValueOf = Integer.valueOf(i2);
                                            pluginProperty.getClass();
                                            C289910BHu.LJ(pluginProperty, numValueOf);
                                        }
                                    });
                                    UtilityKotlinExtentionsKt.LJJIFFI(lottieAnimationView, true);
                                    if (size == 1) {
                                        if (LIVE_APK_SIZE_RESOURCE_OPT.INSTANCE.getValue().booleanValue()) {
                                            OfflineImageUtils.INSTANCE.loadOfflineLottie(lottieAnimationView, "/profile/lottie/profile_dynamic_sweep_anim_1.json");
                                        } else {
                                            lottieAnimationView.setAnimation("profile_dynamic_sweep_anim_1.json");
                                        }
                                    } else if (LIVE_APK_SIZE_RESOURCE_OPT.INSTANCE.getValue().booleanValue()) {
                                        OfflineImageUtils.INSTANCE.loadOfflineLottie(lottieAnimationView, "/profile/lottie/profile_dynamic_sweep_anim_2.json");
                                    } else {
                                        lottieAnimationView.setAnimation("profile_dynamic_sweep_anim_2.json");
                                    }
                                    lottieAnimationView.setRepeatCount((sweepCount - intRef.element) - 1);
                                    lottieAnimationView.setRepeatMode(1);
                                }
                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.LJIILL.getValue();
                                if (lottieAnimationView2 != null) {
                                    lottieAnimationView2.playAnimation();
                                }
                            }
                        }
                        this.LJIJJ = ActionConfig.TYPE_INVITE_ADVENTURE;
                        return;
                    }
                    if (j4 == ActionConfig.TYPE_CHECK_ADVENTURE) {
                        if (LJIIL() != null && (!StringsKt__StringsKt.isBlank(actionExtra.getInviteText()))) {
                            if (i > 0 && (frameLayoutLJIIL = LJIIL()) != null) {
                                FrameLayout frameLayoutLJIIL2 = LJIIL();
                                if (frameLayoutLJIIL2 != null) {
                                    iLJFF2 = LayoutParamExtensionsKt.LJFF(frameLayoutLJIIL2);
                                }
                                LayoutParamExtensionsKt.LJIIL(frameLayoutLJIIL, iLJFF2 + LJI(list));
                            }
                            FrameLayout frameLayoutLJIIL3 = LJIIL();
                            if (frameLayoutLJIIL3 != null) {
                                UtilityKotlinExtentionsKt.LJJIFFI(frameLayoutLJIIL3, true);
                            }
                            TextView textView = (TextView) this.LJIILJJIL.getValue();
                            if (textView != null) {
                                textView.setText(actionExtra.getInviteText());
                            }
                        }
                        this.LJIJJ = ActionConfig.TYPE_CHECK_ADVENTURE;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.pro105", "biactcon55v", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("extra info parse failed! ----- ");
                sb3.append(e.getMessage());
                ALogger.i("ProfileDynamicOperateComponent", StringBuilderCache.release(sb3));
            }
        }
    }
}
