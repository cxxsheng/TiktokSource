package X;

import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ActiveStatusV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusSceneSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0yFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1854450yFU implements InterfaceC1082820eAv {
    public final View LIZ;
    public IUserActiveViewModel LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public LifecycleOwner LJ;
    public UserActiveFetchScene LJFF;
    public InterfaceC781030Ude LJI;
    public final AObjectS173S0100000_36 LJII;

    public void LJ() {
        String str = this.LIZJ;
        if (str == null) {
            return;
        }
        Pair<Boolean, String> pairLIZJ = LIZJ(str, this.LIZLLL, this.LJFF);
        InterfaceC781030Ude interfaceC781030Ude = this.LJI;
        if (interfaceC781030Ude != null) {
            interfaceC781030Ude.LIZ(pairLIZJ);
        }
    }

    @Override // X.InterfaceC1082820eAv
    public final void onDetachedFromWindow() {
        C09B3<Integer> c09b3Xu;
        IUserActiveViewModel iUserActiveViewModel = this.LIZIZ;
        if (iUserActiveViewModel != null && (c09b3Xu = iUserActiveViewModel.xu()) != null) {
            c09b3Xu.removeObserver(this.LJII);
        }
        this.LIZIZ = null;
        EventBusWrapper.unregister(this);
    }

    public final void LIZLLL() {
        String value;
        LifecycleOwner lifecycleOwner;
        IUserActiveViewModel iUserActiveViewModel;
        C09B3<Integer> c09b3Xu;
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            IMLog.i("observeActiveStatusData: invoke on sub thread");
            return;
        }
        if (this.LIZIZ != null) {
            LJ();
            return;
        }
        if (this.LJFF != null && (lifecycleOwner = this.LJ) != null) {
            if (lifecycleOwner instanceof Fragment) {
                Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
                ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
                LifecycleOwner lifecycleOwner2 = this.LJ;
                Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                UserActiveFetchScene userActiveFetchScene = this.LJFF;
                imUserActiveServiceImplLIZ.getClass();
                this.LIZIZ = ImUserActiveServiceImpl.LJIILJJIL((Fragment) lifecycleOwner2, userActiveFetchScene, false, false);
            } else if (lifecycleOwner instanceof FragmentActivity) {
                Lazy<ImUserActiveServiceImpl> lazy2 = ImUserActiveServiceImpl.LIZ;
                ImUserActiveServiceImpl imUserActiveServiceImplLIZ2 = C396430FZm.LIZ();
                Object obj = this.LJ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                UserActiveFetchScene userActiveFetchScene2 = this.LJFF;
                imUserActiveServiceImplLIZ2.getClass();
                this.LIZIZ = ImUserActiveServiceImpl.LJIILIIL((Context) obj, userActiveFetchScene2, false, false);
            }
            LifecycleOwner lifecycleOwner3 = this.LJ;
            if (lifecycleOwner3 != null && (iUserActiveViewModel = this.LIZIZ) != null && (c09b3Xu = iUserActiveViewModel.xu()) != null) {
                c09b3Xu.observe(lifecycleOwner3, this.LJII);
            }
            LJ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeAndUpdate failed: ");
        UserActiveFetchScene userActiveFetchScene3 = this.LJFF;
        String string = null;
        if (userActiveFetchScene3 != null) {
            value = userActiveFetchScene3.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(" ,");
        LifecycleOwner lifecycleOwner4 = this.LJ;
        if (lifecycleOwner4 != null) {
            string = lifecycleOwner4.toString();
        }
        sb.append(string);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public C1854450yFU(View baseView) {
        Intrinsics.checkNotNullParameter(baseView, "baseView");
        this.LIZ = baseView;
        this.LJII = new AObjectS173S0100000_36(this, 55);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(FollowStatus event) {
        IUserActiveViewModel iUserActiveViewModel;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZLLL == 0) {
            if ((event.getSecUserId() == null || TextUtils.equals(this.LIZJ, event.getSecUserId())) && (iUserActiveViewModel = this.LIZIZ) != null) {
                iUserActiveViewModel.onFollowSuccess(event);
            }
        }
    }

    @Override // X.InterfaceC1082820eAv
    public final void LIZ(IMContact iMContact, InterfaceC781030Ude interfaceC781030Ude) {
        if (iMContact instanceof IMUser) {
            this.LIZJ = iMContact.getSecUid();
            this.LIZLLL = 0;
            this.LJI = interfaceC781030Ude;
            LIZLLL();
            return;
        }
        if (!(iMContact instanceof IMConversation)) {
            return;
        }
        this.LIZJ = ((IMConversation) iMContact).getConversationId();
        this.LIZLLL = 1;
        this.LJI = interfaceC781030Ude;
        LIZLLL();
    }

    @Override // X.InterfaceC1082820eAv
    public final void LIZIZ(String str, int i, InterfaceC781030Ude interfaceC781030Ude) {
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJI = interfaceC781030Ude;
        LIZLLL();
    }

    public static Pair LIZJ(String id, int i, UserActiveFetchScene userActiveFetchScene) {
        Intrinsics.checkNotNullParameter(id, "id");
        String toastContent = null;
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            return new Pair(Boolean.FALSE, null);
        }
        if (UserActiveStatusManager.LJIJJ()) {
            boolean online = false;
            if ((UserActiveStatusSceneSwitchSettings.LIZ(userActiveFetchScene) && ActiveStatusV2Experiment.LIZ(userActiveFetchScene)) || userActiveFetchScene == UserActiveFetchScene.SOCIAL_HEARTBEAT) {
                if (i == 1) {
                    if (C1838840xqJ.LIZIZ.LIZJ().LIZIZ(id)) {
                        return new Pair(Boolean.FALSE, null);
                    }
                    UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                    if (userActiveFetchScene == null) {
                        userActiveFetchScene = UserActiveFetchScene.SESSION_PULL;
                    }
                    GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(userActiveFetchScene, id);
                    if (groupActiveInfoLJIIIZ != null) {
                        online = groupActiveInfoLJIIIZ.getOnline();
                    }
                    Boolean boolValueOf = Boolean.valueOf(online);
                    if (groupActiveInfoLJIIIZ != null) {
                        toastContent = groupActiveInfoLJIIIZ.getToastContent();
                    }
                    return new Pair(boolValueOf, toastContent);
                }
                UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
                Long lLJIIJ = UserActiveStatusManager.LJIIJ(id);
                if (lLJIIJ == null) {
                    lLJIIJ = 0L;
                }
                return UserActiveStatusManager.LJJIFFI(lLJIIJ.longValue());
            }
        }
        return new Pair(Boolean.FALSE, null);
    }
}
