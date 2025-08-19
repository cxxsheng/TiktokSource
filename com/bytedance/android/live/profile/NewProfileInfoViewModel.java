package com.bytedance.android.live.profile;

import X.AbstractC1443570nYm;
import X.AbstractC21098317ac;
import X.C07Y1;
import X.C0BCM;
import X.C0BZY;
import X.C0C7G;
import X.C0PBC;
import X.C0UXU;
import X.C1408090mdY;
import X.C1443580nYn;
import X.C1458150nwI;
import X.C1478540oTB;
import X.C1486650ogG;
import X.C1575390qzO;
import X.C1575430qzS;
import X.C1579790r6U;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C18349070m;
import X.C18BG;
import X.C1952207e1;
import X.C21097817aX;
import X.C21248617yr;
import X.C270180Abd;
import X.C274780Aj3;
import X.C289910BHu;
import X.C633810Omm;
import X.C669090Q6e;
import X.C936610aN6;
import X.C946120acR;
import X.C951130akW;
import X.C953280anz;
import X.C953400aoB;
import X.C953710aog;
import X.C954390apm;
import X.C954580aq5;
import X.C955480arX;
import X.C955810as4;
import X.C955830as6;
import X.C956610atM;
import X.C956630atO;
import X.C956670atS;
import X.C956740atZ;
import X.C956760atb;
import X.C956810atg;
import X.C956960atv;
import X.C957130auC;
import X.C957370aua;
import X.C957410aue;
import X.C957420auf;
import X.C957550aus;
import X.C957590auw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1614080rzn;
import X.InterfaceC1636390sZm;
import X.InterfaceC1951207dr;
import X.InterfaceC21058917Mi;
import X.InterfaceC953690aoe;
import X.InterfaceC954850aqW;
import X.InterfaceC955840as7;
import X.InterfaceC956550atG;
import X.InterfaceC956570atI;
import X.InterfaceC956700atV;
import X.InterfaceC957220auL;
import X.InterfaceC957230auM;
import X.InterfaceC957390auc;
import X.InterfaceC958000avb;
import Y.ACListenerS548S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.ConsumerCentreInfo;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.EcomInfo;
import com.bytedance.android.live.base.model.user.GiftExhibitionHomeStats;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IFansGroupInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileConstant$ProfileType;
import com.bytedance.android.live.base.model.user.ShopEntrance;
import com.bytedance.android.live.base.model.user.ShopHeaderInfo;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.base.model.user.WhiteCategoryCert;
import com.bytedance.android.live.base.model.user.WindowHeaderInfo;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.api.setting.models.ProfileLoginGuideConfig;
import com.bytedance.android.live.profile.event.EventHub;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.model.ProfileRoomProxy;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.monitor.TimeType;
import com.bytedance.android.live.profile.p008enum.DressClickArea;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.profilecontext.ProfileContextUseCase;
import com.bytedance.android.live.profile.ui.component.ProfileCommonComponent;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.android.live.profile.usecase.NewProfileEnterExitUseCase;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.live.profile.whitetag.WhiteCertSubDialogFragment;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.IBaseDiggService;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapWithDefaultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class NewProfileInfoViewModel extends ViewModel implements InterfaceC956700atV, InterfaceC953690aoe, InterfaceC954850aqW {
    public final NewProfileEnterExitUseCase A;
    public final PropertyOwner B;
    public final PropertyOwner<C0UXU> C;
    public ProfileMode D;
    public ProfileMonitor E;
    public final PropertyOwner<AbstractC1443570nYm<NewProfileUser>> F;
    public boolean G;
    public final EventHub H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C956960atv f6038J;
    public InterfaceC957390auc K;
    public boolean L;
    public DataCenter c;
    public NewProfileUser d;
    public IBaseUser e;
    public Map<String, String> g;
    public String j;
    public IRoom l;
    public boolean p;
    public UserProfileEvent q;

    /* renamed from: t, reason: collision with root package name */
    public C956630atO f6040t;
    public C956760atb u;
    public final ProfileContextUseCase z;
    public final MutableLiveData<NewProfileUser> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public NewProfileUser f = new NewProfileUser();
    public IBaseUser h = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
    public String i = "0";
    public ProfileRoomProxy k = new ProfileRoomProxy();

    /* renamed from: m, reason: collision with root package name */
    public String f6039m = GeckoXAdapter.INVALID_BUCKET_ID;
    public String n = "";
    public String o = "";
    public final C957410aue r = new C957410aue();
    public C955830as6 s = new C955830as6(this.k, this.f6039m, this.i, false);
    public final C956740atZ v = new C956740atZ(this);
    public final C957370aua w = new C957370aua(this);
    public final C956670atS x = new C956670atS(this);
    public final NewProfileTrackUseCase y = new NewProfileTrackUseCase(this);

    @Override // X.InterfaceC953690aoe
    public final void xq(Fragment context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final DataCenter Bc() {
        return this.c;
    }

    @Override // X.InterfaceC956700atV
    public final C957410aue Bq0() {
        return this.r;
    }

    @Override // X.InterfaceC954850aqW
    public final Property Em() {
        return this.F;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final ProfileMonitor Fe() {
        return this.E;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final NewProfileUser I() {
        return this.f;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final IBaseUser L5() {
        return this.h;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final C955830as6 Qi() {
        return this.s;
    }

    @Override // X.InterfaceC954850aqW
    public final boolean aa0() {
        return this.G;
    }

    @Override // X.InterfaceC954850aqW
    public final Property<C955810as4> ao0() {
        return this.B;
    }

    @Override // X.InterfaceC956700atV
    public final IRoom f50() {
        return this.l;
    }

    @Override // X.InterfaceC954850aqW
    public final EventHub getEventHub() {
        return this.H;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final InterfaceC955840as7 getRoom() {
        return this.k;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final UserProfileEvent ic() {
        return this.q;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final ProfileMode lb() {
        return this.D;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final NewProfileTrackUseCase ph() {
        return this.y;
    }

    @Override // X.InterfaceC954850aqW
    public final NewProfileUser tn() {
        return this.d;
    }

    @Override // X.InterfaceC956700atV
    public final boolean vV() {
        return this.p;
    }

    @Override // X.InterfaceC956700atV
    public final Map<String, String> yy0() {
        return this.g;
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC953690aoe, X.InterfaceC954850aqW
    public final void dismiss() {
        this.b.postValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC954850aqW
    public final boolean isPad() {
        return PadConfigUtils.LIZJ();
    }

    @Override // X.InterfaceC953690aoe
    public final MutableLiveData k00() {
        return this.v.LIZJ;
    }

    @Override // X.InterfaceC953690aoe
    public final MutableLiveData xP0() {
        return this.x.LIZLLL;
    }

    @Override // X.InterfaceC953690aoe
    public final boolean Ml0() {
        C956630atO c956630atO = this.f6040t;
        if (c956630atO != null) {
            return c956630atO.LIZ().canJumpToLiveRoom();
        }
        return true;
    }

    public final void il1() {
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.LJJ("livesdk_ksong_mark_label_show", newProfileTrackUseCase.LIZJ());
    }

    @Override // X.InterfaceC956700atV, X.InterfaceC954850aqW
    public final boolean LLIIIL() {
        Boolean bool;
        DataCenter dataCenter = this.c;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait")) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean fl1() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin();
    }

    public final boolean kl1() {
        IBaseDiggService iBaseDiggService = (IBaseDiggService) ServiceManager.getService(IBaseDiggService.class);
        if (iBaseDiggService == null || iBaseDiggService.needPerformHapticFeedback(this.c, 0L)) {
            return true;
        }
        return false;
    }

    public final void ql1() {
        C956960atv c956960atv = this.f6038J;
        if (c956960atv != null) {
            IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
            if (iMiddlewareHostAction != null) {
                iMiddlewareHostAction.unregisterPublicGroupCreatePageCallback(c956960atv);
            }
            this.f6038J = null;
        }
    }

    public final boolean Yk1() {
        if (this.s.LJFF) {
            ToastUtil.centerToast(R.string.__res_0x7f11a795);
            return false;
        }
        if (C0BZY.LIZIZ(null, 3).isRecording()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
            return false;
        }
        return true;
    }

    public final void bl1() {
        ProfileMonitor profileMonitor = this.E;
        if (profileMonitor != null) {
            profileMonitor.LJIIIIZZ(TimeType.FinalDataAvailable);
        }
        NewProfileUser newProfileUser = this.f;
        PropertyOwner<AbstractC1443570nYm<NewProfileUser>> propertyOwner = this.F;
        Intrinsics.checkNotNullParameter(propertyOwner, "<this>");
        propertyOwner.LIZJ(C1579790r6U.LIZ(newProfileUser));
        if (this.I) {
            ALogger.i("NewUserProfile_ProfilePre", "continue attention after final user available");
            this.I = false;
            ActivityUtil.LIZ.getClass();
            Cb1(ActivityUtil.LIZLLL());
        }
    }

    @Override // X.InterfaceC954850aqW
    public final String ug0() {
        AbstractC21098317ac abstractC21098317ac;
        C21097817aX c21097817aXLIZ = this.z.LIZ();
        if (c21097817aXLIZ != null && (abstractC21098317ac = (AbstractC21098317ac) MapsKt__MapWithDefaultKt.getOrImplicitDefaultNullable(c21097817aXLIZ.LIZLLL, C21097817aX.LJII[0].getName())) != null) {
            return (String) C957130auC.LIZ(abstractC21098317ac);
        }
        return null;
    }

    public final void hl1() {
        String str;
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        String toUserId = this.i;
        newProfileTrackUseCase.getClass();
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(newProfileTrackUseCase.LIZIZ(toUserId));
        if (newProfileTrackUseCase.LIZ.lb() != ProfileMode.NONE) {
            str = "open_package";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        mutableMap.put("show_from", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_profile_card_package_show", mutableMap, newProfileTrackUseCase.LIZIZ, newProfileTrackUseCase.LIZJ, IRoom.class);
    }

    public final void jl1() {
        String str;
        String userSuitId;
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        HashMap map = new HashMap();
        NewProfileUser newProfileUserI = newProfileTrackUseCase.LIZ.I();
        DressSuitInfo dressSuitInfo = newProfileUserI.getDressSuitInfo();
        String userSuitId2 = null;
        if (dressSuitInfo != null && (userSuitId = dressSuitInfo.getUserSuitId()) != null && userSuitId.length() != 0) {
            DressSuitInfo dressSuitInfo2 = newProfileUserI.getDressSuitInfo();
            if (dressSuitInfo2 != null) {
                userSuitId2 = dressSuitInfo2.getUserSuitId();
            }
            Intrinsics.checkNotNull(userSuitId2);
        } else {
            userSuitId2 = "none";
        }
        map.put("package_id", userSuitId2);
        if (newProfileTrackUseCase.LIZ.lb() != ProfileMode.NONE) {
            str = "open_package";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("show_from", str);
        newProfileTrackUseCase.LJJ("livesdk_profile_card_personal_center_show", map);
    }

    public final void ol1() {
        Animator animator;
        final NewProfileEnterExitUseCase newProfileEnterExitUseCase = this.A;
        final ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 296);
        newProfileEnterExitUseCase.getClass();
        ALogger.i("NewUserProfile", "profile exit");
        Disposable disposable = newProfileEnterExitUseCase.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        Animator animator2 = newProfileEnterExitUseCase.LJI;
        if (animator2 != null && animator2.isRunning() && (animator = newProfileEnterExitUseCase.LJI) != null) {
            animator.end();
        }
        newProfileEnterExitUseCase.LJI = null;
        Animator animator3 = newProfileEnterExitUseCase.LJII;
        if (animator3 != null && animator3.isRunning()) {
            return;
        }
        ValueAnimator valueAnimatorLIZIZ = newProfileEnterExitUseCase.LIZIZ(newProfileEnterExitUseCase.LIZLLL, false);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZIZ, new AnimatorListenerAdapter() { // from class: X.0atX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                ProfileMonitor profileMonitorLJ = newProfileEnterExitUseCase.LJ();
                if (profileMonitorLJ != null) {
                    profileMonitorLJ.LJIIIIZZ(TimeType.ExitAnimStart);
                }
                newProfileEnterExitUseCase.LIZIZ.LIZJ(new C955810as4(EnterExitStateType.EXIT_START));
                ALogger.i("NewUserProfile", "EnterExitUseCase: EXIT_START");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ProfileMonitor profileMonitorLJ = newProfileEnterExitUseCase.LJ();
                if (profileMonitorLJ != null) {
                    profileMonitorLJ.LJIIIIZZ(TimeType.ExitAnimEnd);
                }
                newProfileEnterExitUseCase.LIZIZ.LIZJ(new C955810as4(EnterExitStateType.EXIT_END));
                ALogger.i("NewUserProfile", "EnterExitUseCase: EXIT_END");
                Function0<Unit> function0 = aLambdaS853S0100000_22;
                if (function0 != null) {
                    function0.invoke();
                }
                newProfileEnterExitUseCase.LIZIZ.LIZJ(new C955810as4(EnterExitStateType.COMPLETE));
                ALogger.i("NewUserProfile", "EnterExitUseCase: COMPLETE");
                newProfileEnterExitUseCase.LIZIZ.onComplete();
            }
        });
        valueAnimatorLIZIZ.start();
        newProfileEnterExitUseCase.LJII = valueAnimatorLIZIZ;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Animator animator;
        Animator animator2;
        IMessageManager iMessageManager;
        super.onCleared();
        C956760atb c956760atb = this.u;
        if (c956760atb != null && (iMessageManager = c956760atb.e) != null) {
            iMessageManager.removeMessageListener(c956760atb);
        }
        this.r.LIZ.clear();
        this.y.getClass();
        InterfaceC957390auc interfaceC957390auc = this.K;
        if (interfaceC957390auc != null) {
            interfaceC957390auc.dispose();
        }
        NewProfileEnterExitUseCase newProfileEnterExitUseCase = this.A;
        newProfileEnterExitUseCase.LIZJ = null;
        ((ArrayList) newProfileEnterExitUseCase.LJ).clear();
        Disposable disposable = newProfileEnterExitUseCase.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        Animator animator3 = newProfileEnterExitUseCase.LJI;
        if (animator3 != null && animator3.isRunning() && (animator2 = newProfileEnterExitUseCase.LJI) != null) {
            animator2.end();
        }
        newProfileEnterExitUseCase.LJI = null;
        Animator animator4 = newProfileEnterExitUseCase.LJII;
        if (animator4 != null && animator4.isRunning() && (animator = newProfileEnterExitUseCase.LJII) != null) {
            animator.end();
        }
        newProfileEnterExitUseCase.LJII = null;
        ql1();
    }

    public NewProfileInfoViewModel() {
        ProfileContextUseCase profileContextUseCase = new ProfileContextUseCase(this);
        this.z = profileContextUseCase;
        this.A = new NewProfileEnterExitUseCase(this, profileContextUseCase.LIZJ);
        this.B = profileContextUseCase.LIZJ;
        this.C = profileContextUseCase.LIZLLL;
        this.D = ProfileMode.NONE;
        this.F = new PropertyOwner<>(C1443580nYn.LIZ);
        this.H = new EventHub();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    @Override // X.InterfaceC954850aqW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R31() {
        /*
            r9 = this;
            com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase r6 = r9.y
            java.lang.String r8 = r9.i
            java.lang.String r7 = r9.f6039m
            r6.getClass()
            java.lang.String r0 = "targetId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "selfId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r2 = r1.getFilter(r0)
            java.lang.String r5 = ""
            if (r2 == 0) goto L56
            java.util.Map r0 = r2.getMap()
            java.lang.String r1 = "enter_from_merge"
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L33
            r0 = r5
        L33:
            r4.put(r1, r0)
            java.util.Map r0 = r2.getMap()
            java.lang.String r1 = "enter_method"
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L43
            r0 = r5
        L43:
            r4.put(r1, r0)
            java.util.Map r0 = r2.getMap()
            java.lang.String r1 = "action_type"
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L53
            r0 = r5
        L53:
            r4.put(r1, r0)
        L56:
            X.0rPs r0 = X.C0BZY.LIZ()
            r1 = 0
            if (r0 == 0) goto Lc8
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Lc8
            java.lang.Object r3 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r3 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r3
            if (r3 == 0) goto Lc9
            java.lang.String r0 = r3.getOwnerUserIdString()
        L6f:
            java.lang.String r2 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r2)
            if (r3 == 0) goto L82
            long r0 = r3.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L82:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "room_id"
            r4.put(r0, r1)
            if (r3 == 0) goto L94
            java.lang.String r0 = r3.getRequestId()
            if (r0 == 0) goto L94
            r5 = r0
        L94:
            java.lang.String r0 = "request_id"
            r4.put(r0, r5)
            java.lang.String r1 = com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase.LIZLLL(r2, r7, r8)
            java.lang.String r0 = "card_type"
            r4.put(r0, r1)
            X.0atV r0 = r6.LIZ
            com.bytedance.android.live.profile.enum.ProfileMode r1 = r0.lb()
            com.bytedance.android.live.profile.enum.ProfileMode r0 = com.bytedance.android.live.profile.p008enum.ProfileMode.NONE
            if (r1 == r0) goto Lc5
            java.lang.String r1 = "open_package"
        Lae:
            java.lang.String r0 = "show_from"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdk.log.model.LiveDrawerLog> r0 = com.bytedance.android.livesdk.log.model.LiveDrawerLog.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_profile_card_livevip_show"
            r3.sendLog(r0, r4, r2)
            return
        Lc5:
            java.lang.String r1 = "normal"
            goto Lae
        Lc8:
            r3 = r1
        Lc9:
            r0 = r1
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewProfileInfoViewModel.R31():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean ll1() {
        /*
            r10 = this;
            X.0as6 r0 = r10.s
            boolean r0 = r0.LJ
            java.lang.String r6 = "data_card_hourly_rank"
            r5 = 0
            r9 = 0
            r7 = 1
            if (r0 != 0) goto L97
            com.bytedance.android.livesdk.chatroom.event.UserProfileEvent r0 = r10.q
            if (r0 == 0) goto L94
            java.lang.String r0 = r0.mReportTypeForLog
        L11:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L97
            r8 = 0
        L18:
            X.07zW r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.07zW
                static {
                    /*
                        X.07zW r0 = new X.07zW
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.07zW) X.07zW.LIZ X.07zW
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2085507zW.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "媒体直播间是否展示粉丝群"
                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                        java.lang.String r0 = "fans_group_enable_media_room"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2085507zW.<init>():void");
                }
            }
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r4 = r1.booleanValue()
            com.bytedance.android.live.base.model.user.NewProfileUser r0 = r10.f
            com.bytedance.android.live.api.IAuthenticationInfo r0 = r0.mAuthenticationInfo
            if (r0 == 0) goto L92
            com.bytedance.android.live.api.IAccountTypeInfo r0 = r0.getAccountTypeInfo()
            if (r0 == 0) goto L92
            java.util.Map r2 = r0.getTypeMap()
            if (r2 == 0) goto L92
            r0 = 1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r2.get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L92
            boolean r3 = r0.booleanValue()
        L4d:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "needShowFansGroup-"
            r2.append(r0)
            r2.append(r7)
            r1 = 45
            r2.append(r1)
            X.0as6 r0 = r10.s
            boolean r0 = r0.LJ
            r2.append(r0)
            r2.append(r1)
            com.bytedance.android.livesdk.chatroom.event.UserProfileEvent r0 = r10.q
            if (r0 == 0) goto L6e
            java.lang.String r5 = r0.mReportTypeForLog
        L6e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            r2.append(r0)
            r2.append(r1)
            r2.append(r4)
            r2.append(r1)
            r2.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "profile_fans_group_scheme"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            if (r8 == 0) goto L91
            if (r4 != 0) goto L90
            if (r3 != 0) goto L91
        L90:
            r9 = 1
        L91:
            return r9
        L92:
            r3 = 0
            goto L4d
        L94:
            r0 = r5
            goto L11
        L97:
            r8 = 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewProfileInfoViewModel.ll1():boolean");
    }

    public final boolean ml1() {
        int iIntValue;
        boolean z;
        Integer num;
        DataCenter dataCenter = this.c;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue != 32 && iIntValue != 8) {
            z = false;
        } else {
            z = true;
        }
        boolean zLIZ = C270180Abd.LIZ(iIntValue, 4);
        if (z && C0BZY.LIZJ().getLinkPlayerState().getData() == 2) {
            C1478540oTB c1478540oTBLinkRoomFightService = C0BZY.LIZJ().getIInteractService().linkRoomFightService();
            if ((c1478540oTBLinkRoomFightService != null && c1478540oTBLinkRoomFightService.LJIIIZ()) || C0BZY.LIZJ().getIInteractService().isInLinkMicGameAnchorLinkMode() || !new SettingKey<Boolean>() { // from class: X.07zp
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return true;
            }
        } else if (zLIZ && C0BZY.LIZJ().getLinkPlayerState().getData() == 2) {
            if (!new SettingKey<Boolean>() { // from class: X.07zv
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return true;
            }
        } else if (C0BZY.LIZJ().getLinkPlayerState().getData() == 2) {
            return true;
        }
        return false;
    }

    public final InterfaceC958000avb cl1(Context context) {
        IBaseDiggService iBaseDiggService;
        DataCenter dataCenter = this.c;
        if (dataCenter != null && (iBaseDiggService = (IBaseDiggService) ServiceManager.getService(IBaseDiggService.class)) != null) {
            return iBaseDiggService.getLikeView(context, dataCenter);
        }
        return null;
    }

    @Override // X.InterfaceC954850aqW
    public final IImageModel nl(DressType dressType) {
        Intrinsics.checkNotNullParameter(dressType, "dressType");
        ProfileContextUseCase profileContextUseCase = this.z;
        profileContextUseCase.getClass();
        return C956810atg.LIZ(profileContextUseCase.LIZ.I(), dressType, profileContextUseCase.LIZ());
    }

    @Override // X.InterfaceC953690aoe
    public final void xm0(Context context) {
        if (this.f6040t != null) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, "aweme://im/FansGroup/MasterState?biz_line=3&check_source=4&biz_scene=anchor_profile_card&enter_method=fan_group_manage&enter_from=live_room&panel_height_bias=0.75&float_mode=1&need_float_mode=1&&force_loading_time=1");
        }
    }

    @Override // X.InterfaceC954850aqW
    public final void z10(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        C954390apm c954390apm = newProfileTrackUseCase.LJI;
        c954390apm.getClass();
        c954390apm.LIZIZ.putAll(map);
    }

    @Override // X.InterfaceC954850aqW
    public final int En(Boolean bool) {
        if (bool == null) {
            ProfileContextUseCase profileContextUseCase = this.z;
            boolean zLLIIIL = LLIIIL();
            profileContextUseCase.getClass();
            if (zLLIIIL) {
                return C953400aoB.LIZ();
            }
            return UtilityKotlinExtentionsKt.LJIIJ(340);
        }
        ProfileContextUseCase profileContextUseCase2 = this.z;
        boolean zBooleanValue = bool.booleanValue();
        profileContextUseCase2.getClass();
        if (zBooleanValue) {
            return C953400aoB.LIZ();
        }
        return UtilityKotlinExtentionsKt.LJIIJ(340);
    }

    @Override // X.InterfaceC954850aqW
    public final void Eu0(Observable<Object> wait) {
        Intrinsics.checkNotNullParameter(wait, "wait");
        NewProfileEnterExitUseCase newProfileEnterExitUseCase = this.A;
        newProfileEnterExitUseCase.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterWaitFor: ");
        sb.append(wait);
        ALogger.i("NewUserProfile", StringBuilderCache.release(sb));
        List<Observable<Object>> list = newProfileEnterExitUseCase.LJ;
        Observable<Object> observableOnErrorReturnItem = wait.onErrorReturnItem(Unit.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturnItem, "onErrorReturnItem(...)");
        ((ArrayList) list).add(observableOnErrorReturnItem);
    }

    @Override // X.InterfaceC953690aoe
    public final void Oh0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C953280anz.LIZ.getValue().booleanValue()) {
            dismiss();
        }
        Dialog ensureKickOutDialog = C0BZY.LIZIZ(null, 3).getEnsureKickOutDialog(context, this.k.getId(), this.k.getOwnerUserIdStr(), this.i, this.j);
        if (ensureKickOutDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(ensureKickOutDialog);
        }
    }

    @Override // X.InterfaceC953690aoe
    public final void Cb1(Context context) throws JSONException {
        String clickUserPosition;
        if (context == null) {
            return;
        }
        if (!fl1()) {
            dl1(context);
            return;
        }
        if (!NetworkUtils.LJ(context)) {
            ToastUtil.centerToast(R.string.__res_0x7f11947c);
            return;
        }
        if (C0PBC.LIZ(this.F) != null) {
            C956670atS c956670atS = this.x;
            UserProfileEvent userProfileEvent = this.q;
            if (userProfileEvent == null || (clickUserPosition = userProfileEvent.getClickUserPosition()) == null) {
                clickUserPosition = "";
            }
            c956670atS.LIZ(context, clickUserPosition, this.n);
            return;
        }
        ALogger.i("NewUserProfile_ProfilePre", "click follow button before final user available");
        this.I = true;
    }

    public final void nl1(DressClickArea area) {
        String userSuitId;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(area, "area");
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        DressSuitInfo dressSuitInfo = newProfileTrackUseCase.LIZ.I().getDressSuitInfo();
        if (dressSuitInfo == null || (userSuitId = dressSuitInfo.getUserSuitId()) == null) {
            userSuitId = "";
        }
        boolean z = newProfileTrackUseCase.LIZ.Qi().LIZLLL;
        Pair[] pairArr = new Pair[3];
        int i = C955480arX.LIZIZ[area.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "background";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "frame_left";
            }
        } else {
            str = "frame_right";
        }
        pairArr[0] = TuplesKt.to("click_position", str);
        pairArr[1] = TuplesKt.to("package_id", userSuitId);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[2] = TuplesKt.to("is_self", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(newProfileTrackUseCase.LJ());
        newProfileTrackUseCase.LJJ("livesdk_profile_card_package_skin_click", mapMutableMapOf);
    }

    @Override // X.InterfaceC953690aoe
    public final void pF0(FragmentActivity fragmentActivity) {
        if (!Yk1()) {
            return;
        }
        if (ml1()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a7a1);
            return;
        }
        if (!C633810Omm.LIZ.getValue().booleanValue()) {
            C956630atO c956630atO = this.f6040t;
            if (c956630atO != null) {
                c956630atO.LJ(fragmentActivity, this.o, this.h);
            }
            this.y.LJIILJJIL(this.f.getLiveRoomId(), this.i);
            dismiss();
            return;
        }
        IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class);
        if (iMiddlewareRoomService != null) {
            iMiddlewareRoomService.checkUerLiveFilterReason(String.valueOf(this.h.getLiveRoomId()), "183", new ALambdaS495S0200000_22(this, fragmentActivity, 25));
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0atv] */
    @Override // X.InterfaceC953690aoe
    public final void wi1(final Context context) {
        if (this.f6040t != null) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, "aweme://im/public_group_create?biz_line=3&check_source=4&enter_chat_on_create=0&biz_scene=anchor_profile_card&enter_method=profile_card&enter_from=live_room&height_bias=0.75&float_mode=1");
        }
        this.y.getClass();
        MiddlewareLiveLogger.inst().sendLogNoPrefix("click_create_public_group_entry", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "profile_card"), TuplesKt.to("enter_from", "live_room")), new Object[0]);
        ql1();
        this.f6038J = new C18BG() { // from class: X.0atv
            @Override // X.C18BG
            public final void LIZ() {
            }

            @Override // X.C18BG
            public final void LIZJ() {
                this.LIZIZ.ql1();
            }

            @Override // X.C18BG
            public final void LIZIZ() {
                Context context2;
                this.LIZIZ.dismiss();
                if (this.LIZIZ.f6040t != null && (context2 = context) != null) {
                    ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context2, "aweme://im/FansGroup/MasterState?biz_line=3&check_source=4&biz_scene=anchor_profile_card&enter_method=fan_group_manage&enter_from=live_room&panel_height_bias=0.75&float_mode=1&need_float_mode=1&&force_loading_time=1");
                }
            }
        };
        IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
        if (iMiddlewareHostAction != null) {
            iMiddlewareHostAction.registerPublicGroupCreatePageCallback(this.f6038J);
        }
    }

    @Override // X.InterfaceC953690aoe
    public final void Bo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        dismiss();
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        long id = this.k.getId();
        String roomOwnerId = this.k.getOwnerUserIdStr();
        newProfileTrackUseCase.getClass();
        Intrinsics.checkNotNullParameter(roomOwnerId, "roomOwnerId");
        HashMap map = new HashMap(5);
        map.put("page_name", "user_detail");
        map.put("button_for", "定向闪购");
        map.put("room_id", String.valueOf(id));
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("anchor_id", roomOwnerId);
        newProfileTrackUseCase.LJJ("livesdk_click_button", map);
        newProfileTrackUseCase.LJJ("livesdk_flash_shop_click", MapsKt__MapsKt.emptyMap());
        PluginProperty<Boolean> pluginProperty = C0BCM.LIZLLL;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        Bundle bundle = new Bundle();
        bundle.putString("target_id", this.h.getIdString());
        bundle.putLong("click_time", System.currentTimeMillis());
        bundle.putString("target_name", this.h.getRealNickName());
        C0BZY.LIZJ().getIHostCommerceServiceLive().tryShowLiveFlashFragment(context, bundle, null);
    }

    @Override // X.InterfaceC953690aoe
    public final void OE(final Context context) {
        Object obj;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        final C956740atZ c956740atZ = this.v;
        c956740atZ.getClass();
        NewProfileTrackUseCase newProfileTrackUseCasePh = c956740atZ.LIZ.ph();
        boolean z = c956740atZ.LIZIZ;
        newProfileTrackUseCasePh.getClass();
        HashMap map = new HashMap();
        String str = "unmute";
        if (z) {
            obj = "unmute";
        } else {
            obj = "mute";
        }
        map.put("mute_type", obj);
        newProfileTrackUseCasePh.LJJ("livesdk_mute_click", map);
        final InterfaceC955840as7 room = c956740atZ.LIZ.getRoom();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        if (c956740atZ.LIZIZ) {
            i = R.string.__res_0x7f11b1b2;
        } else {
            i = R.string.__res_0x7f11af71;
        }
        builder.LIZ.LIZLLL = C1621630sBy.LJJIII(i);
        builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11b115), new DialogInterface.OnClickListener() { // from class: X.0ata
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0, types: [X.0atn] */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                c956740atZ.LIZ("confirm");
                final C956740atZ c956740atZ2 = c956740atZ;
                Context context2 = context;
                final boolean z2 = !c956740atZ2.LIZIZ;
                Disposable disposableLJIIIIZZ = C0BZY.LIZIZ(null, 3).LJIIIIZZ(room.getId(), z2, new Consumer() { // from class: X.0atn
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        NewProfileUser newProfileUserI = c956740atZ2.LIZ.I();
                        boolean z3 = z2;
                        newProfileUserI.isMuted = z3;
                        C956740atZ c956740atZ3 = c956740atZ2;
                        c956740atZ3.LIZIZ = z3;
                        c956740atZ3.LIZJ.postValue(Boolean.valueOf(z3));
                    }
                }, new AConsumerS109S0100000_22(context2, 38));
                if (disposableLJIIIIZZ != null) {
                    C957410aue c957410aueBq0 = c956740atZ2.LIZ.Bq0();
                    c957410aueBq0.getClass();
                    c957410aueBq0.LIZ.add(disposableLJIIIIZZ);
                }
                dialogInterface.dismiss();
            }
        });
        builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11b10f), new ACListenerS548S0100000_22(c956740atZ, 1));
        builder.LIZ.LJII = new DialogInterface.OnCancelListener() { // from class: X.0auD
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                c956740atZ.LIZ("cancel");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
        HashMap map2 = new HashMap();
        if (!c956740atZ.LIZIZ) {
            str = "mute";
        }
        map2.put("mute_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_mute_toast_show", map2, IRoom.class);
    }

    @Override // X.InterfaceC953690aoe
    public final void ba1(Context context) {
        String userSuitId;
        String str;
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        HashMap map = new HashMap();
        NewProfileUser newProfileUserI = newProfileTrackUseCase.LIZ.I();
        DressSuitInfo dressSuitInfo = newProfileUserI.getDressSuitInfo();
        String userSuitId2 = null;
        if (dressSuitInfo != null) {
            userSuitId = dressSuitInfo.getUserSuitId();
        } else {
            userSuitId = null;
        }
        int i = 0;
        if (userSuitId != null && userSuitId.length() != 0) {
            DressSuitInfo dressSuitInfo2 = newProfileUserI.getDressSuitInfo();
            if (dressSuitInfo2 != null) {
                userSuitId2 = dressSuitInfo2.getUserSuitId();
            }
            Intrinsics.checkNotNull(userSuitId2);
        } else {
            userSuitId2 = "none";
        }
        map.put("package_id", userSuitId2);
        newProfileTrackUseCase.LJJ("livesdk_profile_card_at_click", map);
        newProfileTrackUseCase.LJJ("livesdk_profile_card_atTA_click", map);
        if (!fl1()) {
            dl1(context);
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().interceptOperation(LiveInteractFunction.AT)) {
            ALogger.i("NewUserProfile", "livesdk_new_profile_load_interceptOperation-at");
            return;
        }
        dismiss();
        BaseProfileInfo baseProfileInfo = this.f.baseProfileInfo;
        String str2 = "";
        if (baseProfileInfo == null || (str = baseProfileInfo.nickName) == null) {
            str = "";
        }
        boolean z = this.s.LJ;
        if (UserIdCompat.Companion.isValidUid(this.i)) {
            str2 = this.i;
            str2.toString();
        }
        C1575430qzS c1575430qzS = new C1575430qzS("personal_profile", 3, str2, 0L, z, str, this.h.getWebcastId());
        c1575430qzS.LJIIIZ = this.h;
        C1575390qzO c1575390qzO = new C1575390qzO(str);
        c1575390qzO.LJIIJJI = OpenInputSource.ProfileAt;
        c1575390qzO.LJ = c1575430qzS;
        UserProfileEvent userProfileEvent = this.q;
        if (userProfileEvent != null) {
            i = userProfileEvent.fromRoomChannelType;
        }
        c1575390qzO.LJIIL = i;
        RxBus.LIZJ().LIZ(c1575390qzO);
        DataCenter dataCenter = this.c;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_wanna_send_message", c1575390qzO);
        }
    }

    public final void dl1(Context context) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String strLJJIII;
        String imageUrlFromFollow;
        if (context == null) {
            return;
        }
        Bundle bundle = new Bundle();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            C951130akW c951130akW = new SettingKey<ProfileLoginGuideConfig>() { // from class: X.0akW
                {
                    new ProfileLoginGuideConfig();
                    new ProfileLoginGuideConfig();
                }
            };
            ProfileLoginGuideConfig value = c951130akW.getValue();
            if (value != null && !TextUtils.isEmpty(value.getFromFollow())) {
                strLJJIII = value.getFromFollow();
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119471);
            }
            builder.setMsg(strLJJIII);
            ProfileLoginGuideConfig value2 = c951130akW.getValue();
            if (value2 == null) {
                imageUrlFromFollow = null;
            } else {
                imageUrlFromFollow = value2.getImageUrlFromFollow();
            }
            builder.setImageUrl(imageUrlFromFollow);
            builder.setEnterFrom("live_detail");
            builder.setBundle(bundle);
            builder.setActionType("newprofile");
            builder.setSource("live");
            builder.setFromType(-1);
            Observable<IBaseUser> observableLogin = iMiddlewareUserCenterUser.login(context, builder.build());
            if (observableLogin != null) {
                observableLogin.subscribe(new LiveEmptyObserver());
            }
        }
        if (!LLIIIL()) {
            dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    @Override // X.InterfaceC953690aoe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fH(androidx.fragment.app.FragmentActivity r15) {
        /*
            r14 = this;
            r7 = r15
            if (r7 == 0) goto L33
            X.0atZ r3 = r14.v
            com.bytedance.android.livesdk.chatroom.event.UserProfileEvent r12 = r14.q
            r3.getClass()
            X.0atV r0 = r3.LIZ
            X.0as7 r6 = r0.getRoom()
            X.0atV r0 = r3.LIZ
            boolean r11 = r0.LLIIIL()
            boolean r0 = com.bytedance.android.live.core.utils.NetworkUtils.LJ(r7)
            if (r0 != 0) goto L34
            r0 = 2131858556(0x7f11947c, float:1.9350903E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L22:
            X.0anz r0 = X.C953280anz.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L33
            r14.dismiss()
        L33:
            return
        L34:
            X.0atV r0 = r3.LIZ
            com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase r5 = r0.ph()
            r5.getClass()
            X.0rPs r2 = X.C0BZY.LIZ()
            if (r2 == 0) goto L9c
            boolean r1 = r2.isMediaRoom()
            r0 = 1
            if (r1 != r0) goto L9c
        L4a:
            java.lang.String r4 = "livesdk_anchor_room_manage_click"
            if (r0 == 0) goto L96
            if (r2 == 0) goto L96
            java.lang.Boolean r1 = r2.isAnchor()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L96
            java.util.HashMap r2 = new java.util.HashMap
            java.util.Map<java.lang.String, java.lang.String> r0 = r5.LJFF
            r2.<init>(r0)
            java.lang.String r1 = "live_type"
            java.lang.String r0 = "media"
            r2.put(r1, r0)
            r5.LJJ(r4, r2)
        L6d:
            X.0atV r0 = r3.LIZ
            X.0as6 r0 = r0.Qi()
            boolean r10 = r0.LIZLLL
            X.0atV r0 = r3.LIZ
            com.bytedance.android.live.base.model.user.IBaseUser r9 = r0.L5()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r8 = r6.LIZIZ()
            boolean r0 = r8 instanceof com.bytedance.android.livesdkapi.depend.model.live.IRoom
            r1 = 0
            if (r0 != 0) goto L85
            r8 = r1
        L85:
            r0 = 3
            X.0atc r6 = X.C0BZY.LIZIZ(r1, r0)
            android.os.Bundle r13 = android.os.Bundle.EMPTY
            android.app.Dialog r0 = r6.LJIIIZ(r7, r8, r9, r10, r11, r12, r13)
            if (r0 == 0) goto L22
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r0)
            goto L22
        L96:
            java.util.Map<java.lang.String, java.lang.String> r0 = r5.LJFF
            r5.LJJ(r4, r0)
            goto L6d
        L9c:
            r0 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewProfileInfoViewModel.fH(androidx.fragment.app.FragmentActivity):void");
    }

    @Override // X.InterfaceC953690aoe
    public final void jS0(DialogFragment fragment) throws JSONException {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "my_live");
        jSONObject.put("enter_from_merge", "my_live");
        jSONObject.put("previous_page", "my_live");
        String string = Uri.parse("sslocal://video_record?record_type=live").buildUpon().appendQueryParameter("source_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(fragment.getContext(), string);
        }
        String str = this.i;
        str.toString();
        MiddlewareLiveLogger.inst().sendLog("livesdk_my_live_page_live_take_click", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id ", str), TuplesKt.to("room_id", String.valueOf(this.k.getId())), TuplesKt.to("anchor_id", this.k.getOwnerUserIdStr())), new Object[0]);
        if (C953280anz.LIZ.getValue().booleanValue()) {
            dismiss();
        }
    }

    @Override // X.InterfaceC953690aoe
    public final void tS0(DialogFragment fragment) {
        String schema;
        String string;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        String toUserId = this.i;
        newProfileTrackUseCase.getClass();
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        MiddlewareLiveLogger.inst().sendLog("livesdk_profile_card_package_click", newProfileTrackUseCase.LIZIZ(toUserId), newProfileTrackUseCase.LIZIZ, newProfileTrackUseCase.LIZJ, IRoom.class);
        C956630atO c956630atO = this.f6040t;
        if (c956630atO != null) {
            DressSuitInfo dressSuitInfo = c956630atO.LIZ().getDressSuitInfo();
            if (dressSuitInfo != null) {
                schema = dressSuitInfo.getSchema();
            } else {
                schema = null;
            }
            if (!TextUtils.isEmpty(schema) && schema != null) {
                C07Y1 c07y1 = new C07Y1(schema);
                C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
                if (interfaceC1951207drLJI == null || (string = Integer.valueOf(interfaceC1951207drLJI.bW0()).toString()) == null) {
                    string = "0";
                }
                c07y1LIZLLL.LIZIZ("live_scene", string);
                String string2 = c07y1.toString();
                if (!C953280anz.LIZ.getValue().booleanValue()) {
                    c956630atO.LIZIZ.dismiss();
                }
                C956630atO.LJFF(fragment.getActivity(), string2);
            }
        }
    }

    @Override // X.InterfaceC953690aoe
    public final void w41(FragmentActivity fragmentActivity) {
        String fansGroupUrl;
        String str;
        String str2;
        if (!fl1()) {
            dl1(fragmentActivity);
            return;
        }
        IFansGroupInfo iFansGroupInfo = this.f.fansGroupInfo;
        if (iFansGroupInfo != null) {
            fansGroupUrl = iFansGroupInfo.getFansGroupUrl();
        } else {
            fansGroupUrl = null;
        }
        if (fansGroupUrl != null) {
            String fansGroupUrl2 = this.f.fansGroupInfo.getFansGroupUrl();
            if (fansGroupUrl2 == null) {
                fansGroupUrl2 = "";
            }
            String strLIZ = C936610aN6.LIZ(this.k.getId(), this.h, fansGroupUrl2);
            ALogger.i("profile_vs_fans_group_scheme", strLIZ);
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(fragmentActivity, strLIZ);
        } else {
            ALogger.i("profile_vs_fans_group_scheme", "no fans group url");
        }
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        String idStr = this.f.baseProfileInfo.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        ProfileRoomProxy mRoom = this.k;
        newProfileTrackUseCase.getClass();
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        HashMap map = new HashMap();
        idStr.toString();
        map.put("to_user_id", idStr);
        if (mRoom.LIZJ() == 1) {
            str = "media";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("room_layout", str);
        LiveMode streamType = mRoom.getStreamType();
        if (streamType == LiveMode.AUDIO) {
            str2 = "voice_live";
        } else if (streamType == LiveMode.THIRD_PARTY) {
            str2 = "third_party";
        } else {
            str2 = "video_live";
        }
        map.put("live_type", str2);
        map.put("request_page", "personal_profile");
        newProfileTrackUseCase.LJJ("livesdk_profile_card_fansgroup_click", map);
    }

    @Override // X.InterfaceC953690aoe, X.InterfaceC954850aqW
    public final void ai(FragmentActivity activity) {
        int i;
        String idString;
        IRoom value;
        Long lValueOf;
        String string;
        String str;
        InterfaceC1162204Zt<IRoom> room;
        String currentPlayModes;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        String string2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C956630atO c956630atO = this.f6040t;
        if (c956630atO != null) {
            C669090Q6e c669090Q6e = new SettingKey<Map<String, ? extends String>>() { // from class: X.0Q6e
                {
                    new LinkedHashMap();
                    new LinkedHashMap();
                }
            };
            String str2 = c669090Q6e.getValue().get("high_score_song_list_schema");
            if (str2 == null) {
                str2 = "sslocal://webcast_lynxview?type=popup&gravity=bottom&rate_height=484&hide_loading=0&show_error=1&radius=12/";
            }
            C07Y1 c07y1 = new C07Y1(str2);
            String str3 = c669090Q6e.getValue().get("high_score_song_list_url");
            if (str3 == null) {
                str3 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_ktv_lynx_douyin/pages/high_score_song_list/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D&business_type=linkmiccharge";
            }
            c07y1.LIZIZ("url", str3);
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
            c07y1LIZLLL.LIZIZ("query_user_name", c956630atO.LIZIZ.I().getDisplayName());
            c07y1LIZLLL.LIZIZ("query_user_id", c956630atO.LIZIZ.I().baseProfileInfo.getIdStr());
            c07y1LIZLLL.LIZIZ("self_user_id", currentUser.getIdString());
            boolean zIsInKtvState = C0BZY.LIZJ().getIKtvService().isInKtvState(1);
            boolean zIsInKtvState2 = C0BZY.LIZJ().getIKtvService().isInKtvState(8);
            if (zIsInKtvState) {
                i = 0;
            } else if (zIsInKtvState2) {
                i = 1;
            } else {
                i = 2;
            }
            c07y1LIZLLL.LIZIZ("ktv_midi_record_scene", String.valueOf(i));
            c07y1LIZLLL.LIZIZ("request_page", "user_card");
            InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
            if (interfaceC1591810rPsLIZ != null && (room2 = interfaceC1591810rPsLIZ.getRoom()) != null && (value2 = room2.getValue()) != null && (string2 = Long.valueOf(value2.getLiveRoomMode()).toString()) != null) {
                c07y1LIZLLL.LIZIZ("live_room_mode", string2);
            }
            IBaseUser owner = c956630atO.LIZLLL.getOwner();
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            c07y1LIZLLL.LIZIZ("anchor_id", idString);
            InterfaceC956570atI interactLogUtils = C0BZY.LIZJ().getInteractLogUtils();
            if (interactLogUtils != null && (currentPlayModes = interactLogUtils.getCurrentPlayModes()) != null) {
                c07y1LIZLLL.LIZIZ("play_mode", currentPlayModes);
            }
            InterfaceC1591810rPs interfaceC1591810rPsLIZ2 = C0BZY.LIZ();
            String ownerUserIdString = null;
            if (interfaceC1591810rPsLIZ2 != null && (room = interfaceC1591810rPsLIZ2.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (value != null) {
                lValueOf = Long.valueOf(value.getId());
            } else {
                lValueOf = null;
            }
            linkedHashMap.put("room_id", String.valueOf(lValueOf));
            if (value != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            linkedHashMap.put("anchor_id", String.valueOf(ownerUserIdString));
            C1458150nwI linkUserInfoCenter = C0BZY.LIZJ().getIInteractService().getLinkUserInfoCenter();
            if (linkUserInfoCenter == null || (string = Integer.valueOf(linkUserInfoCenter.LJIIJ()).toString()) == null) {
                string = "0";
            }
            linkedHashMap.put("user_cnt", string);
            linkedHashMap.put("action_from", "start");
            linkedHashMap.put("function_type", C0BZY.LIZJ().getIInteractService().getCurrentFunctionType());
            if (value != null && value.isLiveTypeAudio()) {
                str = "voice_live";
            } else {
                str = "video_live";
            }
            linkedHashMap.put("live_type", str);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
            }
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(activity, c07y1.LIZJ().toString());
        }
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        if (newProfileTrackUseCase != null) {
            newProfileTrackUseCase.LJJ("livesdk_ksong_mark_label_click", newProfileTrackUseCase.LIZJ());
        }
        if (!C953280anz.LIZ.getValue().booleanValue()) {
            dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gl1(X.C1430760nE7<com.bytedance.android.live.base.model.user.UserProfileDataResp, com.bytedance.android.live.base.model.user.UserProfileDataResp.UserProfileExtra> r16) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewProfileInfoViewModel.gl1(X.0nE7):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[PHI: r9
      0x001d: PHI (r9v3 java.lang.String) = (r9v0 java.lang.String), (r9v4 java.lang.String) binds: [B:12:0x001b, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0021 A[PHI: r9
      0x0021: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:12:0x001b, B:14:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    @Override // X.InterfaceC953690aoe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ug1(androidx.fragment.app.FragmentActivity r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewProfileInfoViewModel.ug1(androidx.fragment.app.FragmentActivity):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0431  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(androidx.fragment.app.FragmentActivity r19) {
        /*
            Method dump skipped, instructions count: 1413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewProfileInfoViewModel.Zk1(androidx.fragment.app.FragmentActivity):void");
    }

    @Override // X.InterfaceC954850aqW
    public final void bi(TrackArea area, String name) {
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(name, "name");
        this.y.bi(area, name);
    }

    public final void pl1(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.y.LJIJ(i, "livesdk_show_store_entrance", from);
    }

    @Override // X.InterfaceC954850aqW
    public final void jb1(String name, Map<? extends String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.G && new SettingKey<Boolean>() { // from class: X.07zh
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        this.y.LJIL(name, map);
    }

    @Override // X.InterfaceC953690aoe
    public final void PH0(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(str)) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, str);
        }
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        HashMap map = new HashMap();
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("is_jade_room", ProfileManager.VERSION);
        newProfileTrackUseCase.LJJ("livesdk_label_click", map);
    }

    @Override // X.InterfaceC953690aoe
    public final void lE(DialogFragment dialogFragment, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(user, "user");
        InterfaceC957230auM interfaceC957230auMLIZ = C946120acR.LIZ();
        if (interfaceC957230auMLIZ != null) {
            interfaceC957230auMLIZ.QG0();
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_personal_card_setting_entrance_click", C1952207e1.LIZ(this.c), new Object[0]);
        C957550aus c957550aus = ProfileEcomSetDialogFragment.Companion;
        DataCenter dataCenter = this.c;
        c957550aus.getClass();
        ProfileEcomSetDialogFragment profileEcomSetDialogFragment = new ProfileEcomSetDialogFragment();
        profileEcomSetDialogFragment.profileUser = user;
        profileEcomSetDialogFragment.datacenter = dataCenter;
        C1408090mdY.LIZ(dialogFragment.getContext(), profileEcomSetDialogFragment);
        dismiss();
    }

    @Override // X.InterfaceC954850aqW
    public final void wt(Context context, WhiteCategoryCert.SubCertInfo subCertInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        C957590auw c957590auw = WhiteCertSubDialogFragment.Companion;
        boolean z = this.s.LJFF;
        UserProfileEvent userProfileEvent = this.q;
        DataCenter dataCenter = this.c;
        NewProfileUser newProfileUser = this.f;
        c957590auw.getClass();
        C957590auw.LIZ(context, subCertInfo, z, userProfileEvent, dataCenter, newProfileUser);
        if (!C953280anz.LIZ.getValue().booleanValue()) {
            dismiss();
        }
    }

    @Override // X.InterfaceC953690aoe
    public final void EB0(Context context, WhiteCategoryCert.SubCertInfo subCertInfo) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (subCertInfo == null) {
            return;
        }
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        if (subCertInfo.certStatus == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tag_show_user_verify_status", str);
        newProfileTrackUseCase.LJJ("livesdk_profile_card_vertical_tag_click", linkedHashMap);
        C957590auw c957590auw = WhiteCertSubDialogFragment.Companion;
        boolean z = this.s.LJFF;
        UserProfileEvent userProfileEvent = this.q;
        DataCenter dataCenter = this.c;
        NewProfileUser newProfileUser = this.f;
        c957590auw.getClass();
        C957590auw.LIZ(context, subCertInfo, z, userProfileEvent, dataCenter, newProfileUser);
        if (!C953280anz.LIZ.getValue().booleanValue()) {
            dismiss();
        }
    }

    @Override // X.InterfaceC953690aoe
    public final void N31(NewProfileTrackUseCase.LogProfileType type, HashMap<String, String> ext) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.y.getClass();
        if (C955480arX.LIZ[type.ordinal()] == 1) {
            HashMap map = new HashMap();
            map.put("enter_method", "material_card");
            MiddlewareLiveLogger.inst().sendLogWithPrefixCheck("enter_poi_detail", false, true, map, C274780Aj3.class, IRoom.class);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.InterfaceC953690aoe, X.InterfaceC954850aqW
    public final void Xa(FragmentActivity activity, boolean z) {
        FansClubEntranceParams.Page page;
        InterfaceC957220auL interfaceC957220auLSD;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (z) {
            NewProfileTrackUseCase newProfileTrackUseCase = this.y;
            String str = this.i;
            String str2 = this.f6039m;
            newProfileTrackUseCase.getClass();
            NewProfileTrackUseCase.LJIIZILJ(str, str2);
        }
        if (!fl1()) {
            dl1(activity);
            return;
        }
        if (LiveConfigSettingKeysCollection$FANSCLUB_VIP_SPLIT_TAB_ENABLE.INSTANCE.getValue().booleanValue()) {
            page = FansClubEntranceParams.Page.VIP;
        } else {
            page = FansClubEntranceParams.Page.Default;
        }
        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(new FansClubEntranceParams(page, false, "personal_profile", (String) null, FansClubEntranceParams.Entrance.PersonalProfile, true, (String) null, 154))) != null) {
            interfaceC957220auLSD.show();
        }
        if (!C953280anz.LIZ.getValue().booleanValue()) {
            dismiss();
        }
    }

    @Override // X.InterfaceC953690aoe
    public final void YH0(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && str.length() != 0) {
            NewProfileTrackUseCase newProfileTrackUseCase = this.y;
            newProfileTrackUseCase.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(newProfileTrackUseCase.LJFF);
            if (newProfileTrackUseCase.LIZ.Qi().LJFF) {
                linkedHashMap.put("action_type", "click");
            }
            newProfileTrackUseCase.LJJ("livesdk_profile_card_honor_level_click", linkedHashMap);
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(context, str);
                return;
            }
            return;
        }
        ALogger.i("NewUserProfile", "showGradePage_with_scheme_null");
    }

    @Override // X.InterfaceC953690aoe
    public final void bh1(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(str)) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, str);
        }
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        HashMap map = new HashMap();
        map.put("click_area", "live_personal_card");
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        MiddlewareLiveLogger.inst().sendLog("livesdk_click_quality_anchor", map, newProfileTrackUseCase.LIZJ, IRoom.class);
    }

    @Override // X.InterfaceC953690aoe
    public final void x51(DialogFragment dialogFragment, NewProfileUser user) {
        String userSuitId;
        String userSuitId2;
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(user, "user");
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        HashMap map = new HashMap();
        NewProfileUser newProfileUserI = newProfileTrackUseCase.LIZ.I();
        DressSuitInfo dressSuitInfo = newProfileUserI.getDressSuitInfo();
        String schema = null;
        if (dressSuitInfo != null && (userSuitId2 = dressSuitInfo.getUserSuitId()) != null && userSuitId2.length() != 0) {
            DressSuitInfo dressSuitInfo2 = newProfileUserI.getDressSuitInfo();
            if (dressSuitInfo2 != null) {
                userSuitId = dressSuitInfo2.getUserSuitId();
            } else {
                userSuitId = null;
            }
            Intrinsics.checkNotNull(userSuitId);
        } else {
            userSuitId = "none";
        }
        map.put("package_id", userSuitId);
        newProfileTrackUseCase.LJJ("livesdk_profile_card_personal_center_click", map);
        C956630atO c956630atO = this.f6040t;
        if (c956630atO != null) {
            ConsumerCentreInfo consumerCentreInfo = c956630atO.LIZ().getConsumerCentreInfo();
            if (consumerCentreInfo != null) {
                schema = consumerCentreInfo.getSchema();
            }
            if (!TextUtils.isEmpty(schema)) {
                if (!C953280anz.LIZ.getValue().booleanValue()) {
                    c956630atO.LIZIZ.dismiss();
                }
                C956630atO.LJFF(dialogFragment.getActivity(), schema);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00de  */
    @Override // X.InterfaceC953690aoe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K30(android.content.Context r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.android.live.base.model.user.NewProfileUser r0 = r8.f
            com.bytedance.android.live.api.IAuthenticationInfo r0 = r0.mAuthenticationInfo
            if (r0 == 0) goto Lde
            com.bytedance.android.live.api.IImageModel r0 = r0.getAuthenticationBadge()
            if (r0 == 0) goto Lde
            int r0 = r0.getImageType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto Lde
            int r1 = r2.intValue()
            r0 = 46
            if (r1 != r0) goto Ld2
            java.lang.String r1 = "enterprise"
        L25:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L7e
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "&verified_type="
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = "&room_id="
            r4.append(r0)
            com.bytedance.android.live.profile.model.ProfileRoomProxy r0 = r8.k
            long r2 = r0.getId()
            r4.append(r2)
            java.lang.String r0 = "&anchor_id="
            r4.append(r0)
            com.bytedance.android.live.profile.model.ProfileRoomProxy r0 = r8.k
            java.lang.String r0 = r0.getOwnerUserIdStr()
            r4.append(r0)
            java.lang.String r0 = "&to_user_id="
            r4.append(r0)
            java.lang.String r0 = r8.i
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r10)
            java.lang.String r0 = android.net.Uri.encode(r0)
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.Class<com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler> r0 = com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler r0 = (com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler) r0
            r0.handle(r9, r2)
        L7e:
            com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase r5 = r8.y
            com.bytedance.android.live.profile.model.ProfileRoomProxy r0 = r8.k
            long r6 = r0.getId()
            com.bytedance.android.live.profile.model.ProfileRoomProxy r0 = r8.k
            java.lang.String r3 = r0.getOwnerUserIdStr()
            java.lang.String r2 = r8.i
            r5.getClass()
            java.lang.String r0 = "anchorId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "toUserId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r0 = "verified_type"
            r4.put(r0, r1)
            java.lang.String r1 = "room_id"
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r4.put(r1, r0)
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r3)
            java.lang.String r0 = "to_user_id"
            r2.toString()
            r4.put(r0, r2)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            X.0Aj3 r0 = r5.LIZJ
            r2[r1] = r0
            r1 = 1
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_profile_card_Vicon_click"
            r3.sendLog(r0, r4, r2)
            return
        Ld2:
            int r1 = r2.intValue()
            r0 = 47
            if (r1 != r0) goto Lde
            java.lang.String r1 = "personal"
            goto L25
        Lde:
            java.lang.String r1 = ""
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewProfileInfoViewModel.K30(android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014b A[PHI: r10
      0x014b: PHI (r10v1 boolean) = (r10v0 boolean), (r10v3 boolean), (r10v3 boolean), (r10v3 boolean) binds: [B:84:0x0147, B:26:0x0069, B:28:0x006f, B:30:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC953690aoe, X.InterfaceC954850aqW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Le(androidx.fragment.app.FragmentActivity r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewProfileInfoViewModel.Le(androidx.fragment.app.FragmentActivity, boolean):void");
    }

    public final void al1(Context context, String str) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String str2;
        String currentPlayModes;
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        newProfileTrackUseCase.getClass();
        HashMap map = new HashMap();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str3 = "";
        if (filter != null) {
            String str4 = filter.getMap().get("enter_from_merge");
            if (str4 == null) {
                str4 = "";
            }
            map.put("enter_from_merge", str4);
            String str5 = filter.getMap().get("enter_method");
            if (str5 == null) {
                str5 = "";
            }
            map.put("enter_method", str5);
            String str6 = filter.getMap().get("action_type");
            if (str6 == null) {
                str6 = "";
            }
            map.put("action_type", str6);
        }
        InterfaceC955840as7 room = newProfileTrackUseCase.LIZ.getRoom();
        map.put("room_id", String.valueOf(room.getId()));
        String requestId = room.getRequestId();
        if (requestId != null) {
            str3 = requestId;
        }
        map.put("request_id", str3);
        String ownerUserIdStr = room.getOwnerUserIdStr();
        ownerUserIdStr.toString();
        map.put("anchor_id", ownerUserIdStr);
        map.put("live_type", C0C7G.LIZ(room.getStreamType()));
        map.put("function_type", C0BZY.LIZJ().getIInteractService().getCurrentFunctionType());
        InterfaceC956570atI interactLogUtils = C0BZY.LIZJ().getInteractLogUtils();
        if (interactLogUtils != null && (currentPlayModes = interactLogUtils.getCurrentPlayModes()) != null) {
            map.put("play_mode", currentPlayModes);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        String str7 = "guest";
        if (interfaceC1591810rPsLIZ != null) {
            if (Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE)) {
                str2 = "anchor";
            } else if (C0BZY.LIZJ().getLinkPlayerState().getData() != 0) {
                str2 = "guest";
            } else {
                str2 = "audience";
            }
            map.put("user_type", str2);
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        InterfaceC957390auc interfaceC957390aucProvideDiggHandler = null;
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        map.put("user_id", String.valueOf(currentUserIdStr));
        String idStr = newProfileTrackUseCase.LIZ.I().baseProfileInfo.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        idStr.toString();
        map.put("to_user_id", idStr);
        if (Intrinsics.areEqual(idStr, room.getOwnerUserIdStr())) {
            str7 = "anchor";
        }
        map.put("to_user_type", str7);
        map.put("request_page", "profile_card");
        map.put("vr_type", C0BZY.LIZJ().getVrUtils().ab());
        map.put("is_vr_machine", C0BZY.LIZJ().getVrUtils().getVrMachineLogStr(null));
        map.put("like_amount", ProfileManager.VERSION);
        InterfaceC956570atI interactLogUtils2 = C0BZY.LIZJ().getInteractLogUtils();
        if (interactLogUtils2 != null) {
            interactLogUtils2.o5(map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_like", map, new Object[0]);
        if (this.K == null) {
            IBaseDiggService iBaseDiggService = (IBaseDiggService) ServiceManager.getService(IBaseDiggService.class);
            if (iBaseDiggService != null) {
                interfaceC957390aucProvideDiggHandler = iBaseDiggService.provideDiggHandler(this.k.getId(), this.i, str);
            }
            this.K = interfaceC957390aucProvideDiggHandler;
        }
        if (!fl1()) {
            if (!this.L) {
                InterfaceC957390auc interfaceC957390auc = this.K;
                if (interfaceC957390auc != null) {
                    interfaceC957390auc.LIZIZ(this.c);
                }
                this.L = true;
            }
            dl1(context);
            return;
        }
        InterfaceC957390auc interfaceC957390auc2 = this.K;
        if (interfaceC957390auc2 != null) {
            interfaceC957390auc2.LIZ();
        }
    }

    @Override // X.InterfaceC953690aoe
    public final void yU0(Context context, GiftExhibitionHomeStats giftExhibitionHomeStats) {
        String str;
        String str2;
        Uri uriBuild;
        IRoom value;
        String idStr;
        String ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room;
        Intrinsics.checkNotNullParameter(context, "context");
        if (giftExhibitionHomeStats != null) {
            str = giftExhibitionHomeStats.url;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            ALogger.i("NewUserProfile", "clickGiftExhibitionCard_with_null");
        }
        if (!C953280anz.LIZ.getValue().booleanValue()) {
            dismiss();
        }
        if (giftExhibitionHomeStats != null && (str2 = giftExhibitionHomeStats.url) != null) {
            PluginProperty<Boolean> pluginProperty = C0BCM.LIZJ;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
            Map params = MapsKt__MapsKt.emptyMap();
            List<String> urlList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "fallback_url"});
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(urlList, "urlList");
            Uri uri = Uri.parse(str2);
            Intrinsics.checkNotNull(uri);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames == null) {
                uriBuild = uri;
            } else {
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                ArrayList arrayList = new ArrayList();
                for (Object obj : queryParameterNames) {
                    if (!urlList.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                }
                uriBuild = builderClearQuery.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            }
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            for (String str4 : urlList) {
                String queryParameter = uri.getQueryParameter(str4);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                Uri.Builder builderBuildUpon2 = Uri.parse(queryParameter).buildUpon();
                InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
                if (interfaceC1591810rPsLIZ != null && (room = interfaceC1591810rPsLIZ.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                Pair[] pairArr = new Pair[3];
                if (value != null) {
                    idStr = value.getIdStr();
                } else {
                    idStr = null;
                }
                pairArr[0] = TuplesKt.to("room_id", String.valueOf(idStr));
                if (value != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                pairArr[1] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString));
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                currentUserIdStr.toString();
                pairArr[2] = TuplesKt.to("user_id", currentUserIdStr);
                for (Map.Entry entry : MapsKt__MapsKt.mapOf(pairArr).entrySet()) {
                    builderBuildUpon2.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                for (Map.Entry entry2 : params.entrySet()) {
                    builderBuildUpon2.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
                }
                String string = builderBuildUpon2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                builderBuildUpon.appendQueryParameter(str4, string);
            }
            String string2 = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            iBaseLiveActionHandler.handle(context, string2);
        }
    }

    public final void el1(Context context, String scheme) {
        IRoom iRoomMiddlewareRoom;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scheme - ");
        sb.append(scheme);
        ALogger.i("NewUserProfile", StringBuilderCache.release(sb));
        boolean z = false;
        int i = 2;
        String clickUserPosition = null;
        Integer num = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) scheme, (CharSequence) "send_gift", false, 2, (Object) null)) {
            DataCenter dataCenter = this.c;
            if (dataCenter != null) {
                num = (Integer) dataCenter.get("data_link_state", (String) 0);
            }
            NewProfileTrackUseCase newProfileTrackUseCase = this.y;
            boolean z2 = this.s.LJFF;
            String mUserId = this.i;
            ProfileRoomProxy room = this.k;
            newProfileTrackUseCase.getClass();
            Intrinsics.checkNotNullParameter(mUserId, "mUserId");
            Intrinsics.checkNotNullParameter(room, "room");
            HashMap map = new HashMap();
            mUserId.toString();
            map.put("to_user_id", mUserId);
            map.put("anchor_id", room.getOwnerUserIdStr());
            map.put("room_id", String.valueOf(room.getId()));
            if (Intrinsics.areEqual(mUserId, room.getOwnerUserIdStr())) {
                str2 = "anchor";
            } else {
                str2 = "guest";
            }
            map.put("to_user_type", str2);
            map.put("user_type", C956610atM.LIZ(room.getOwnerUserIdStr(), newProfileTrackUseCase.LIZ.I().baseProfileInfo.getIdStr()));
            InterfaceC956550atG iInteractService = C0BZY.LIZJ().getIInteractService();
            if (num != null) {
                map.put("send_gift_scene", iInteractService.changeMode2String(num.intValue()));
            }
            if (room.LIZ() && iInteractService.isMicRoomHost(mUserId)) {
                if (z2) {
                    str3 = "carousel_anchor_c_carousel_host";
                } else if (C0BZY.LIZJ().getIMicRoomService().isLoyalAudience()) {
                    str3 = "loyal_audience_c_carousel_host";
                } else {
                    str3 = "carousel_audience_c_carousel_host";
                }
                map.put("carousel_action_type", str3);
            }
            InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService();
            if (revLinkControlService != null) {
                map.put("connection_type", revLinkControlService.getConnectionType());
            }
            newProfileTrackUseCase.LJJ("live_user_send_gift", map);
            z = false;
            i = 2;
            clickUserPosition = null;
        } else {
            StringsKt__StringsKt.contains$default((CharSequence) scheme, (CharSequence) "invite_chat", false, 2, (Object) null);
        }
        if (StringsKt__StringsKt.contains$default(scheme, "send_gift", z, i, clickUserPosition)) {
            if (!(!UserIdCompat.Companion.isValidUid(this.f.baseProfileInfo.getIdStr())) && this.k.getId() != 0) {
                InterfaceC1636390sZm interfaceC1636390sZm = (InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class);
                IBaseUser iBaseUser = this.h;
                Bundle bundle = new Bundle();
                UserProfileEvent userProfileEvent = this.q;
                if (userProfileEvent != null) {
                    clickUserPosition = userProfileEvent.getClickUserPosition();
                }
                if (Intrinsics.areEqual(clickUserPosition, "group_live")) {
                    str = "group_member_personal_profile";
                } else {
                    str = "profile_card";
                }
                bundle.putString("gift_show_from", str);
                interfaceC1636390sZm.openGiftDialog(iBaseUser, bundle);
            } else {
                ALogger.i("NewUserProfile", "sendGift with id 0");
            }
        } else if (StringsKt__StringsKt.contains$default((CharSequence) scheme, (CharSequence) "prepare_invite_chat", false, i, (Object) clickUserPosition)) {
            C957370aua c957370aua = this.w;
            IBaseUser iBaseUserL5 = c957370aua.LIZ.L5();
            DataCenter dataCenterBc = c957370aua.LIZ.Bc();
            if (dataCenterBc != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenterBc)) != null) {
                C0BZY.LIZJ().getIInteractService().LJFF(iRoomMiddlewareRoom.getRoomId(), iBaseUserL5);
            }
        } else if (StringsKt__StringsKt.contains$default((CharSequence) scheme, (CharSequence) "invite_chat", false, 2, (Object) clickUserPosition)) {
            C957370aua c957370aua2 = this.w;
            IBaseUser iBaseUserL52 = c957370aua2.LIZ.L5();
            DataCenter dataCenterBc2 = c957370aua2.LIZ.Bc();
            if (dataCenterBc2 != null) {
                Integer num2 = (Integer) dataCenterBc2.get("data_link_state", (String) 0);
                Intrinsics.checkNotNull(num2);
                if (C270180Abd.LIZ(num2.intValue(), 32)) {
                    if (!c957370aua2.LIZIZ) {
                        ToastUtil.centerToast(R.string.__res_0x7f11ac09);
                    } else {
                        dataCenterBc2.lambda$put$1("cmd_video_talk_invite", iBaseUserL52);
                    }
                } else if (C270180Abd.LIZ(num2.intValue(), 8)) {
                    if (!c957370aua2.LIZIZ) {
                        ToastUtil.centerToast(R.string.__res_0x7f11ac09);
                    } else {
                        dataCenterBc2.lambda$put$1("cmd_audio_talk_invite", iBaseUserL52);
                    }
                } else if (C270180Abd.LIZ(num2.intValue(), 2)) {
                    dataCenterBc2.lambda$put$1("cmd_interact_audience_invite", iBaseUserL52);
                } else {
                    ALogger.i("NewUserProfile", "invite-none");
                }
            }
        } else if (StringsKt__StringsKt.contains$default((CharSequence) scheme, (CharSequence) "invite_wgame", false, 2, (Object) null)) {
            DataCenter dataCenter2 = this.c;
            if (dataCenter2 != null) {
                C957420auf c957420auf = new C957420auf(this);
                String userId = this.i;
                Intrinsics.checkNotNullParameter(userId, "userId");
                Disposable disposableLJ = C0BZY.LIZIZ(null, 3).LJ(dataCenter2, userId);
                if (disposableLJ != null) {
                    C957410aue c957410aueBq0 = c957420auf.LIZ.Bq0();
                    c957410aueBq0.getClass();
                    c957410aueBq0.LIZ.add(disposableLJ);
                }
            }
        } else if (StringsKt__StringsKt.contains$default((CharSequence) scheme, (CharSequence) "webcast_inroom_usercard_stop_connection", false, 2, (Object) null)) {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(context, scheme);
            }
        } else {
            IBaseLiveActionHandler iBaseLiveActionHandler2 = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
            if (iBaseLiveActionHandler2 != null) {
                iBaseLiveActionHandler2.handle(context, scheme);
            }
        }
        if (!C953280anz.LIZ.getValue().booleanValue()) {
            dismiss();
        }
    }

    @Override // X.InterfaceC954850aqW
    public final void sendLog(String eventName, Map<String, String> logMap, Object... args) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(args, "args");
        NewProfileTrackUseCase newProfileTrackUseCase = this.y;
        Object[] args2 = Arrays.copyOf(args, args.length);
        newProfileTrackUseCase.getClass();
        Intrinsics.checkNotNullParameter(args2, "args");
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        SpreadBuilder spreadBuilder = new SpreadBuilder(4);
        spreadBuilder.add(newProfileTrackUseCase.LIZIZ);
        spreadBuilder.add(newProfileTrackUseCase.LIZJ);
        spreadBuilder.add(IRoom.class);
        spreadBuilder.addSpread(args2);
        middlewareLiveLoggerInst.sendLog(eventName, logMap, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
    }

    @Override // X.InterfaceC953690aoe
    public final void uH0(FragmentActivity context, int i, Class clazz, String from) {
        String str;
        C956630atO c956630atO;
        EcomInfo ecomInfo;
        EcomInfo ecomInfo2;
        WindowHeaderInfo windowHeaderInfo;
        String windowUrl;
        EcomInfo ecomInfo3;
        ShopHeaderInfo shopHeaderInfo;
        ShopEntrance shopEntrance;
        String str2;
        ShopEntrance shopEntrance2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(from, "from");
        this.y.LJIJ(i, "livesdk_click_store_entrance", from);
        if (!UserIdCompat.Companion.isValidUid(this.f.baseProfileInfo.getIdStr())) {
            return;
        }
        if (!this.f.isVcdContentAuthorized()) {
            if (!this.s.LJFF) {
                ToastUtil.centerToast(C18349070m.LIZ.getValue().LJ);
                return;
            }
            return;
        }
        if (!Yk1()) {
            return;
        }
        if (ml1()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a202);
            return;
        }
        this.y.getClass();
        HashMap map = new HashMap();
        ProfileConstant$ProfileType profileConstant$ProfileType = ProfileConstant$ProfileType.SHOP;
        if (i == profileConstant$ProfileType.getType()) {
            str = "shop";
        } else {
            str = "window";
        }
        map.put("store_type", str);
        map.put("entrance_location", from);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str3 = "";
        if (filter != null) {
            String str4 = filter.getMap().get("enter_from_merge");
            if (str4 == null) {
                str4 = "";
            }
            String str5 = filter.getMap().get("enter_method");
            if (str5 == null) {
                str5 = "";
            }
            map.put("store_source_page", str4);
            map.put("store_source_method", str5);
        }
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        if (filter2 != null) {
            String str6 = filter2.getMap().get("anchor_id");
            if (str6 == null) {
                str6 = "";
            }
            map.put("author_id", str6);
        }
        map.put("store_group_type", "live");
        MiddlewareLiveLogger.inst().sendLog("livesdk_enter_store_page", map, new Object[0]);
        if (Intrinsics.areEqual(clazz, ProfileCommonComponent.class)) {
            C956630atO c956630atO2 = this.f6040t;
            if (c956630atO2 != null) {
                NewProfileUser user = c956630atO2.LIZ();
                Intrinsics.checkNotNullParameter(user, "user");
                if (i != 1 ? !((shopEntrance = user.shopEntrance) == null || (str2 = shopEntrance.windowUrl) == null) : !((shopEntrance2 = user.shopEntrance) == null || (str2 = shopEntrance2.shopUrl) == null)) {
                    str3 = str2;
                }
                c956630atO2.LIZLLL(context, str3, from);
            }
        } else if ((Intrinsics.areEqual(clazz, C953710aog.class) || Intrinsics.areEqual(clazz, C954580aq5.class)) && (c956630atO = this.f6040t) != null) {
            NewProfileUser user2 = c956630atO.LIZ();
            Intrinsics.checkNotNullParameter(user2, "user");
            EcomInfo ecomInfo4 = user2.ecomInfo;
            if (ecomInfo4 == null || ecomInfo4.getEcomType() != profileConstant$ProfileType.getType() ? !((ecomInfo = user2.ecomInfo) == null || ecomInfo.getEcomType() != ProfileConstant$ProfileType.WINDOW.getType() || (ecomInfo2 = user2.ecomInfo) == null || (windowHeaderInfo = ecomInfo2.getWindowHeaderInfo()) == null || (windowUrl = windowHeaderInfo.getWindowUrl()) == null) : !((ecomInfo3 = user2.ecomInfo) == null || (shopHeaderInfo = ecomInfo3.getShopHeaderInfo()) == null || (windowUrl = shopHeaderInfo.getStoreUrl()) == null)) {
                str3 = windowUrl;
            }
            c956630atO.LIZLLL(context, str3, from);
        }
        dismiss();
    }
}
