package X;

import Y.ACListenerS40S0200000_28;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralCoverType;
import com.ss.android.ugc.aweme.socialnotice.bean.general.GeneralNoticeButtonType;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.110m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194733110m {
    public final InterfaceC1324510kSk LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public final Lazy LJI;

    public final ViewGroup LIZ() {
        return ((C1324520kSl) this.LIZ).LIZ.u2;
    }

    public final User LIZJ() {
        C2242301Cin c2242301CinLIZIZ = LIZIZ();
        if (c2242301CinLIZIZ != null) {
            return c2242301CinLIZIZ.getUser();
        }
        return null;
    }

    public final C2242301Cin LIZIZ() {
        BaseNotice baseNotice = ((C1324520kSl) this.LIZ).LIZ.I;
        if (baseNotice != null) {
            return baseNotice.getInteractiveGeneralNoticeStruct();
        }
        return null;
    }

    public final boolean LJFF() {
        C2242301Cin c2242301CinLIZIZ;
        C2242301Cin c2242301CinLIZIZ2;
        C783020Ugr c783020UgrLJIJI;
        C2242301Cin c2242301CinLIZIZ3;
        if (!C233600oV.LIZ() || (c2242301CinLIZIZ = LIZIZ()) == null || c2242301CinLIZIZ.getUser() == null || (c2242301CinLIZIZ2 = LIZIZ()) == null || (c783020UgrLJIJI = c2242301CinLIZIZ2.LJIJI()) == null || c783020UgrLJIJI.LIZ() != GeneralNoticeButtonType.Follow.getValue() || (c2242301CinLIZIZ3 = LIZIZ()) == null || c2242301CinLIZIZ3.LJIILL() != GeneralCoverType.TYPE_BUTTON.getType()) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        ViewGroup viewGroupLIZ = LIZ();
        if (viewGroupLIZ != null) {
            ViewExtensionsKt.makeGone(viewGroupLIZ);
        }
        View view = (View) this.LIZIZ.getValue();
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        View view2 = (View) this.LIZJ.getValue();
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        C19442610vF c19442610vF = (C19442610vF) this.LJI.getValue();
        c19442610vF.getClass();
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJLL(c19442610vF.n);
        C19442610vF c19442610vF2 = (C19442610vF) this.LJI.getValue();
        c19442610vF2.getClass();
        iUserService.LIZIZ(c19442610vF2);
    }

    public final void LIZLLL() {
        String strLJIIJ;
        User user;
        if (!C233600oV.LIZ()) {
            return;
        }
        if (!this.LJFF) {
            this.LJFF = true;
            FollowUserButton followUserButton = (FollowUserButton) this.LIZIZ.getValue();
            if (followUserButton != null) {
                C1065250dia.LJ(followUserButton);
                followUserButton.LIZ(R.drawable.__res_0x7f080ea7, R.drawable.__res_0x7f080eac, R.drawable.__res_0x7f080ea9);
                followUserButton.setUnFollowBgResId(R.drawable.__res_0x7f08528e);
                followUserButton.setShowFollowBackState(true ^ RelationService.INSTANCE.abService().LJIJJLI());
            }
            if (NotificationDetailAdaptLargeFontExp.LIZ()) {
                C19448610wD.LJ(LIZ(), -1, 28);
            }
            TextView textView = (TextView) this.LIZJ.getValue();
            if (textView != null) {
                float textSize = textView.getTextSize();
                float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                if (f > 1.15f) {
                    textSize = (textSize / f) * 1.15f;
                }
                textView.setTextSize(0, textSize);
            }
            ((C2244551CmQ) this.LIZLLL.getValue()).LJJ(new InterfaceC19343410fF() { // from class: X.110n
                @Override // X.InterfaceC19343410fF
                public final void de0() {
                    User userLIZJ = this.a.LIZJ();
                    if (userLIZJ != null) {
                        userLIZJ.setFollowerReqStatus(0);
                        userLIZJ.setFollowerStatus(1);
                        if (userLIZJ.getFollowStatus() == 1 && userLIZJ.getFollowerStatus() == 1) {
                            userLIZJ.setFollowStatus(2);
                        }
                    }
                    this.a.LIZLLL();
                }

                @Override // X.InterfaceC19343410fF
                public final void J60(Exception exc) {
                    Context context;
                    ApiException apiException;
                    MutableLiveData<?> mutableLiveData;
                    MutableLiveData<?> mutableLiveDataPutIfAbsent;
                    ViewGroup viewGroupLIZ = this.a.LIZ();
                    if (viewGroupLIZ != null && (context = viewGroupLIZ.getContext()) != null) {
                        C819590Vyk.LJFF(context, exc, R.string.__res_0x7f110b41);
                        String nid = null;
                        if ((exc instanceof ApiServerException) && (apiException = (ApiException) exc) != null && apiException.getErrorCode() == 3078) {
                            User userLIZJ = this.a.LIZJ();
                            if (userLIZJ != null) {
                                userLIZJ.setFollowerReqStatus(0);
                            }
                            BaseNoticeVM baseNoticeVM = (BaseNoticeVM) this.a.LJ.getValue();
                            if (baseNoticeVM != null) {
                                BaseNotice baseNotice = ((C1324520kSl) this.a.LIZ).LIZ.I;
                                if (baseNotice != null) {
                                    nid = baseNotice.getNid();
                                }
                                C194736110p c194736110p = new C194736110p(nid);
                                String qualifiedName = Reflection.getOrCreateKotlinClass(C194736110p.class).getQualifiedName();
                                if (qualifiedName != null) {
                                    ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = baseNoticeVM.Zk1();
                                    MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk1.get(qualifiedName);
                                    if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                                        mutableLiveData2 = mutableLiveDataPutIfAbsent;
                                    }
                                    if ((mutableLiveData2 instanceof MutableLiveData) && (mutableLiveData = mutableLiveData2) != null) {
                                        C280560AsN.LIZIZ(mutableLiveData, c194736110p);
                                    }
                                }
                            }
                        }
                    }
                }
            });
            View view = (View) this.LIZJ.getValue();
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0200000_28(view, this, 20));
            }
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJJJ(C08CP.LIZ(new ALambdaS912S0100000_28(this, 359)), new AObjectS175S0100000_38(this, 224));
            iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS912S0100000_28(this, 359)), new AObjectS175S0100000_38(this, 225));
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind call, shouldShow = ");
        sb.append(LJFF());
        sb.append(", hashCode = ");
        sb.append(hashCode());
        sb.append(", content = ");
        C2242301Cin c2242301CinLIZIZ = LIZIZ();
        User user2 = null;
        if (c2242301CinLIZIZ != null) {
            strLJIIJ = c2242301CinLIZIZ.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        sb.append(strLJIIJ);
        sb.append(", user.isRequested() = ");
        sb.append(C19315810an.LJIIJJI(LIZJ()));
        socialLog.LIZLLL("NotificationRelationBtnHelper", StringBuilderCache.release(sb));
        LJ();
        if (!LJFF()) {
            LJ();
            return;
        }
        if (C19315810an.LJIIJJI(LIZJ())) {
            ViewGroup viewGroupLIZ = LIZ();
            if (viewGroupLIZ != null) {
                ViewExtensionsKt.LJIIIIZZ(viewGroupLIZ);
            }
            View view2 = (View) this.LIZJ.getValue();
            if (view2 == null) {
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(view2);
            return;
        }
        ViewGroup viewGroupLIZ2 = LIZ();
        if (viewGroupLIZ2 != null) {
            ViewExtensionsKt.LJIIIIZZ(viewGroupLIZ2);
        }
        View view3 = (View) this.LIZIZ.getValue();
        if (view3 != null) {
            ViewExtensionsKt.LJIIIIZZ(view3);
        }
        FollowUserButton followUserButton2 = (FollowUserButton) this.LIZIZ.getValue();
        if (followUserButton2 != null) {
            C2242301Cin c2242301CinLIZIZ2 = LIZIZ();
            if (c2242301CinLIZIZ2 != null) {
                user = c2242301CinLIZIZ2.getUser();
            } else {
                user = null;
            }
            followUserButton2.setUser(user);
        }
        C19442610vF c19442610vF = (C19442610vF) this.LJI.getValue();
        C2242301Cin c2242301CinLIZIZ3 = LIZIZ();
        if (c2242301CinLIZIZ3 != null) {
            user2 = c2242301CinLIZIZ3.getUser();
        }
        c19442610vF.LJ(user2);
    }

    public C194733110m(C1324520kSl contextProvider) {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.LIZ = contextProvider;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 793));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 794));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(711));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 624));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 795));
    }
}
