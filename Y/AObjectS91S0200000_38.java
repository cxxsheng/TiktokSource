package Y;

import X.C03WM;
import X.C0IS8;
import X.C0XPH;
import X.C100K;
import X.C104F;
import X.C1050920dLT;
import X.C10QV;
import X.C10VF;
import X.C10VG;
import X.C10W7;
import X.C110E;
import X.C19312810aJ;
import X.C19326910ca;
import X.C19348710g6;
import X.C19357210hT;
import X.C19360110hw;
import X.C19362310iI;
import X.C19418810rP;
import X.InterfaceC19335310dw;
import X.InterfaceC19357410hV;
import X.InterfaceC829820Wa9;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.ui.adapter.CommonFollowingSearchAdapter;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaFollowReqView;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.recuser.core.RecUserListModule;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import com.ss.android.ugc.aweme.userview.mate.AddMateLogic;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AObjectS91S0200000_38 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
        }
    }

    public static final void onChanged$4(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        ProfileMoreFragmentV3 profileMoreFragmentV3 = (ProfileMoreFragmentV3) aObjectS91S0200000_38.l0;
        profileMoreFragmentV3.mUser = (User) obj;
        profileMoreFragmentV3.initView((View) aObjectS91S0200000_38.l1);
    }

    public static final void onChanged$5(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        List<? extends C100K> list = (List) obj;
        RecUserAdapter recUserAdapterLIZ = ((RecUserListModule) aObjectS91S0200000_38.l0).LIZ();
        Intrinsics.checkNotNull(list);
        recUserAdapterLIZ.LLLLLZL(list, ((RecUserViewModel) aObjectS91S0200000_38.l1).f.LIZLLL());
    }

    public static final void onChanged$7(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        RecUserVMWrapper recUserVMWrapper = (RecUserVMWrapper) aObjectS91S0200000_38.l0;
        if (!recUserVMWrapper.LIZJ && recUserVMWrapper.LIZ.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            ((Observer) aObjectS91S0200000_38.l1).onChanged(obj);
        }
    }

    public static final void onChanged$6(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        List list = (List) obj;
        RecUserVMWrapper recUserVMWrapper = (RecUserVMWrapper) aObjectS91S0200000_38.l0;
        if (!recUserVMWrapper.LIZJ && recUserVMWrapper.LIZ.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            ((Observer) aObjectS91S0200000_38.l1).onChanged(Integer.valueOf(list.size()));
        }
    }

    public static final void onChanged$8(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        C19312810aJ c19312810aJ = (C19312810aJ) obj;
        if (Intrinsics.areEqual(c19312810aJ.LIZ, ((C10QV) aObjectS91S0200000_38.l0).LIZ.getCurrentUID()) && c19312810aJ.LIZJ == 0 && ((List) aObjectS91S0200000_38.l1).contains(((C10QV) aObjectS91S0200000_38.l0).LIZ.getCurrentText())) {
            IMExtKt.LJI(((C10QV) aObjectS91S0200000_38.l0).LIZ);
        }
    }

    public static final void onChanged$9(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        String str = ((AddMateLogic) aObjectS91S0200000_38.l0).LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Single close friend relation changed for uid: ");
        sb.append(obj);
        RelationLog.i(str, StringBuilderCache.release(sb));
        AddMateLogic addMateLogic = (AddMateLogic) aObjectS91S0200000_38.l0;
        addMateLogic.LJIIIIZZ(new ALambdaS511S0200000_38((C19360110hw) aObjectS91S0200000_38.l1, addMateLogic, 167));
    }

    public static final void onChanged$1(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        IMUser iMUser;
        C10W7 c10w7 = (C10W7) obj;
        if (c10w7 != null) {
            CommonFollowingSearchAdapter.ViewHolder viewHolder = (CommonFollowingSearchAdapter.ViewHolder) aObjectS91S0200000_38.l0;
            if (viewHolder.f10243m != null && (iMUser = viewHolder.n) != null && TextUtils.equals(iMUser.getUid(), c10w7.LIZ)) {
                User user = ((CommonFollowingSearchAdapter.ViewHolder) aObjectS91S0200000_38.l0).f10243m;
                if (user != null) {
                    user.setRemarkName(c10w7.LIZJ);
                }
                IMUser iMUser2 = ((CommonFollowingSearchAdapter.ViewHolder) aObjectS91S0200000_38.l0).n;
                if (iMUser2 != null) {
                    iMUser2.setRemarkName(c10w7.LIZJ);
                }
                CommonFollowingSearchAdapter.ViewHolder viewHolder2 = (CommonFollowingSearchAdapter.ViewHolder) aObjectS91S0200000_38.l0;
                TextView textView = viewHolder2.c;
                IMUser iMUser3 = viewHolder2.n;
                Intrinsics.checkNotNull(iMUser3);
                C110E.LJ(textView, iMUser3, ((CommonFollowingSearchAdapter) aObjectS91S0200000_38.l1).B);
            }
        }
    }

    public static final void onChanged$0(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        User author;
        int iIntValue;
        String uid;
        User author2;
        Boolean bool = (Boolean) obj;
        if (!Intrinsics.areEqual(((C19418810rP) aObjectS91S0200000_38.l0).q, bool) && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C19362310iI c19362310iI = C19362310iI.LIZIZ;
            InterfaceC19357410hV interfaceC19357410hVLJJIFFI = c19362310iI.LJJIFFI();
            Aweme aweme = (Aweme) aObjectS91S0200000_38.l1;
            String aid = null;
            if (aweme != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            C19418810rP c19418810rP = (C19418810rP) aObjectS91S0200000_38.l0;
            Aweme aweme2 = (Aweme) aObjectS91S0200000_38.l1;
            C19326910ca c19326910ca = new C19326910ca(author);
            String str = c19418810rP.h;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c19326910ca.LIZJ = str;
            c19326910ca.LIZIZ = "impression";
            c19326910ca.LJ = "item";
            Map<String, Integer> mapLJIJJ = RelationService.INSTANCE.feedService().LJIJJ();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            Integer num = mapLJIJJ.get(aid);
            boolean z = false;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            c19326910ca.LJFF = iIntValue;
            if (aweme2 != null && !aweme2.showAddMateBtn) {
                z = true;
            }
            c19326910ca.LJI = ObjectExtKt.toInt(z);
            c19326910ca.LJIIIZ = aweme2;
            interfaceC19357410hVLJJIFFI.LIZ(new C19357210hT(c19326910ca), AFLambdaS327S0000000_29.get$arr$(382));
            C19418810rP c19418810rP2 = (C19418810rP) aObjectS91S0200000_38.l0;
            Aweme aweme3 = (Aweme) aObjectS91S0200000_38.l1;
            c19418810rP2.getClass();
            C104F c104fLJIILL = c19362310iI.LJIILL();
            if (aweme3 == null || (author2 = aweme3.getAuthor()) == null || (uid = author2.getUid()) == null) {
                uid = "";
            }
            c104fLJIILL.LIZ(new C03WM(22, CollectionsKt__CollectionsJVMKt.listOf(uid))).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(186), 59), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(187), 59));
        }
        ((C19418810rP) aObjectS91S0200000_38.l0).q = bool;
    }

    public static final void onChanged$2(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        String str;
        String str2;
        String str3;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        if (c1050920dLT != null && ((PandaFollowReqView) aObjectS91S0200000_38.l0).LJJJJLL() != null) {
            C19348710g6 c19348710g6LJJJJLL = ((PandaFollowReqView) aObjectS91S0200000_38.l0).LJJJJLL();
            ViewGroup viewGroup = null;
            if (c19348710g6LJJJJLL != null && c19348710g6LJJJJLL.LJJLL != null) {
                C19348710g6 c19348710g6LJJJJLL2 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).LJJJJLL();
                if (c19348710g6LJJJJLL2 != null) {
                    str = c19348710g6LJJJJLL2.LJJIIZI;
                } else {
                    str = null;
                }
                if (TextUtils.equals(str, c1050920dLT.LIZ) && c1050920dLT.LIZJ == 1) {
                    C19348710g6 c19348710g6LJJJJLL3 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).LJJJJLL();
                    if (c19348710g6LJJJJLL3 != null) {
                        str2 = c19348710g6LJJJJLL3.LJIJ;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual("message_fans", str2)) {
                        C19348710g6 c19348710g6LJJJJLL4 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).LJJJJLL();
                        if (c19348710g6LJJJJLL4 != null) {
                            str3 = c19348710g6LJJJJLL4.LJLI;
                        } else {
                            str3 = null;
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            C19348710g6 c19348710g6LJJJJLL5 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).LJJJJLL();
                            if (c19348710g6LJJJJLL5 != null && c19348710g6LJJJJLL5.LJLIIIL == -1) {
                                return;
                            }
                            ViewGroup viewGroup2 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).g;
                            if (viewGroup2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                                viewGroup2 = null;
                            }
                            if (viewGroup2.getChildCount() == 1) {
                                ViewGroup viewGroup3 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).g;
                                if (viewGroup3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                                    viewGroup3 = null;
                                }
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup3, 0) instanceof InterfaceC19335310dw) {
                                    ViewGroup viewGroup4 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).g;
                                    if (viewGroup4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                                        viewGroup4 = null;
                                    }
                                    KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup4, 0);
                                    Intrinsics.checkNotNull(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.socialnotice.listener.IFollowRequestBannerView");
                                    Intrinsics.checkNotNull(((PandaFollowReqView) aObjectS91S0200000_38.l0).LJJJJLL());
                                    ((InterfaceC19335310dw) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).od0();
                                    ViewGroup viewGroup5 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).g;
                                    if (viewGroup5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                                        viewGroup5 = null;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup5);
                                    ViewGroup viewGroup6 = ((PandaFollowReqView) aObjectS91S0200000_38.l0).g;
                                    if (viewGroup6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                                    } else {
                                        viewGroup = viewGroup6;
                                    }
                                    ViewUtils.LJ(viewGroup);
                                    return;
                                }
                            }
                            InterfaceC19335310dw interfaceC19335310dwLJJIIJZLJL = SocialNoticeServiceImpl.LJJIJLIJ().LJJIIJZLJL((FragmentActivity) aObjectS91S0200000_38.l1);
                            Intrinsics.checkNotNull(((PandaFollowReqView) aObjectS91S0200000_38.l0).LJJJJLL());
                            interfaceC19335310dwLJJIIJZLJL.od0();
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$3(AObjectS91S0200000_38 aObjectS91S0200000_38, Object obj) {
        String str;
        Intent intent;
        String queryParameter;
        InterfaceC829820Wa9 homeSideBarAbility;
        InterfaceC829820Wa9 homeSideBarAbility2;
        Object obj2;
        String str2;
        Integer numValueOf;
        Object obj3;
        String str3;
        final C10VF c10vf = (C10VF) obj;
        int i = C10VG.LIZ[c10vf.LIZ.ordinal()];
        if (i != 1) {
            Object objCreateFailure = null;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Map<String, Object> map = c10vf.LIZIZ;
                            if (map != null) {
                                obj3 = map.get("quick_switch_enter_from");
                            } else {
                                obj3 = null;
                            }
                            if (obj3 instanceof String) {
                                str3 = (String) obj3;
                            } else {
                                str3 = null;
                            }
                            PandaNickNameMy pandaNickNameMy = (PandaNickNameMy) ((PandaMyRoot) aObjectS91S0200000_38.l1).LJJIJ(PandaNickNameMy.class);
                            if (pandaNickNameMy != null) {
                                if (str3 == null) {
                                    str3 = LiveAudienceAvatarConfig.DEFAULT;
                                }
                                Map<String, Object> map2 = c10vf.LIZIZ;
                                if (map2 != null) {
                                    objCreateFailure = map2.get("ignore_switch_app_black_list");
                                }
                                if (Intrinsics.areEqual(objCreateFailure, ProfileManager.VERSION)) {
                                    pandaNickNameMy.LJLL(pandaNickNameMy.n, str3);
                                    return;
                                } else {
                                    if (C0IS8.LIZIZ.contains(String.valueOf(AppContextManager.INSTANCE.getAppId())) || !pandaNickNameMy.LJLLILLLL()) {
                                        return;
                                    }
                                    pandaNickNameMy.LJLL(pandaNickNameMy.n, str3);
                                    return;
                                }
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    PandaMyRoot pandaMyRoot = (PandaMyRoot) aObjectS91S0200000_38.l1;
                    try {
                        Map<String, Object> map3 = c10vf.LIZIZ;
                        if (map3 != null) {
                            obj2 = map3.get(ProfileSchemaKey.TARGET_TAB.getKeyStr());
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof String) && (str2 = (String) obj2) != null && (numValueOf = Integer.valueOf(Integer.parseInt(str2))) != null) {
                            int iIntValue = numValueOf.intValue();
                            PandaProfileMyPager pandaProfileMyPager = pandaMyRoot.A;
                            if (pandaProfileMyPager != null) {
                                if (iIntValue >= 0) {
                                    pandaProfileMyPager.LJJLJLI(pandaProfileMyPager.LJLI(iIntValue));
                                }
                                objCreateFailure = Unit.INSTANCE;
                            }
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.roo.PandaMyRoot$initMyRoot$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                    return;
                }
                C0XPH.LIZ = "scheme";
                HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
                boolean booleanQueryParameter = false;
                if (homeSideBarServiceProxy.isHomeProfileSideBarExpOpen() && (homeSideBarAbility2 = EzHomePage.INSTANCE.getHomeSideBarAbility()) != null) {
                    homeSideBarAbility2.setEnterMethod("scheme", false);
                }
                Map<String, Object> map4 = c10vf.LIZIZ;
                if (map4 != null) {
                    objCreateFailure = map4.get("intent");
                }
                if ((objCreateFailure instanceof Intent) && (intent = (Intent) objCreateFailure) != null) {
                    Uri data = intent.getData();
                    if (data != null && (queryParameter = data.getQueryParameter("enter_from")) != null) {
                        C0XPH.LIZIZ = queryParameter;
                        if (homeSideBarServiceProxy.isHomeProfileSideBarExpOpen() && (homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) != null) {
                            homeSideBarAbility.setEnterFrom(queryParameter);
                        }
                    }
                    Uri data2 = intent.getData();
                    if (data2 != null) {
                        booleanQueryParameter = data2.getBooleanQueryParameter("enter_more_page", false);
                    }
                    C0XPH.LIZLLL = booleanQueryParameter;
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PandaMyRoot$initMyRoot$1_onChanged");
                final FragmentActivity fragmentActivity = (FragmentActivity) aObjectS91S0200000_38.l0;
                transmitHandler.post(new Runnable() { // from class: X.10VE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C565630M0g c565630M0g = AbstractC21647719h2.w;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        c565630M0g.getClass();
                        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity2);
                        String str4 = C0XPH.LIZIZ;
                        String str5 = C0XPH.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PandaMyRoot_initMyRoot_");
                        sb.append(c10vf.LIZ);
                        abstractC21647719h2LIZ.Il1("page_setting", new TabRouteConfig(str4, str5, StringBuilderCache.release(sb), 0));
                    }
                });
                return;
            }
            Map<String, Object> map5 = c10vf.LIZIZ;
            if (map5 != null) {
                objCreateFailure = map5.get("scheme");
            }
            if (!(objCreateFailure instanceof String) || (str = (String) objCreateFailure) == null) {
                return;
            }
            SmartRouter.buildRoute((FragmentActivity) aObjectS91S0200000_38.l0, str).open();
        }
    }

    public AObjectS91S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
