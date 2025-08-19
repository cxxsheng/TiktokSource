package X;

import Y.AConsumerS100S0100000_13;
import Y.AObjectS144S0100000_4;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.following.reminder.FollowSetUpdateApi;
import com.ss.android.ugc.aweme.following.reminder.bean.FollowBellPushListResp;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel;
import com.ss.android.ugc.aweme.following.reminder.setting.FollowVideoUpdateSettingCacheManager;
import com.ss.android.ugc.aweme.following.reminder.setting.FollowVideoUpdateSettingPanelFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558700Lov extends AmeBaseFragment {
    public C558690Lou d;
    public FollowSetUpdateReminderViewModel e;
    public C556300Ll3 f;
    public int h;
    public int j;
    public Map<Integer, View> c = new LinkedHashMap();
    public final String g = "FollowVideoUpdateSettingPanel";

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/reminder/setting/FollowVideoUpdateSettingFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FollowVideoUpdateSettingFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = this.e;
        if (followSetUpdateReminderViewModel != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            followSetUpdateReminderViewModel.dl1(context);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void uV(User user, String str) {
        Fragment followVideoUpdateSettingPanelFragment;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null || (followVideoUpdateSettingPanelFragment = fragmentManager.findFragmentByTag(this.g)) == null) {
            followVideoUpdateSettingPanelFragment = new FollowVideoUpdateSettingPanelFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("user", user);
        bundle.putString("status", str);
        bundle.putString("enterFrom", "setting");
        bundle.putString("enterMethod", "notification_setting");
        followVideoUpdateSettingPanelFragment.setArguments(bundle);
        FragmentManager fragmentManager2 = getFragmentManager();
        if (fragmentManager2 != null && (fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.add(followVideoUpdateSettingPanelFragment, this.g);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        List<User> users;
        NextLiveData<C556320Ll5> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData<Boolean> nextLiveData5;
        NextLiveData<List<C556320Ll5>> nextLiveData6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        int i2 = 0;
        if (arguments != null) {
            i = arguments.getInt("whenToPush");
        } else {
            i = 0;
        }
        this.h = i;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i2 = arguments2.getInt("videoPush");
        }
        this.j = i2;
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) _$_findCachedViewById(R.id._3w3_res_0x7f0ac1ff);
        if (buttonTitleBar != null) {
            buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Loy
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view2) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view2) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
        }
        C556300Ll3 c556300Ll3 = new C556300Ll3();
        this.f = c556300Ll3;
        c556300Ll3.o = new InterfaceC1512505pI() { // from class: X.0Low
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                C558690Lou c558690Lou = this.a.d;
                if (c558690Lou != null) {
                    Disposable disposable = c558690Lou.e;
                    if (disposable != null && !disposable.isDisposed()) {
                        return;
                    }
                    c558690Lou.c.setValue(Boolean.TRUE);
                    FollowSetUpdateApi.LIZ.getClass();
                    c558690Lou.e = RxExtKt.LIZ(C1104720ekF.LIZ().getBellPushList(c558690Lou.h, "3", 2, 30)).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(c558690Lou, 169), 32), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(c558690Lou, 170), 32));
                }
            }
        };
        ((RecyclerView) _$_findCachedViewById(R.id._3xi_res_0x7f0ac212)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id._3xi_res_0x7f0ac212)).setAdapter(this.f);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C558690Lou c558690Lou = (C558690Lou) ViewModelProviders.of(activity).get(C558690Lou.class);
        this.d = c558690Lou;
        if (c558690Lou != null && (nextLiveData6 = c558690Lou.a) != null) {
            nextLiveData6.observe(this, new AObjectS151S0100000_13(this, 42));
        }
        C558690Lou c558690Lou2 = this.d;
        if (c558690Lou2 != null && (nextLiveData5 = c558690Lou2.b) != null) {
            nextLiveData5.observe(this, new AObjectS151S0100000_13(this, 43));
        }
        C558690Lou c558690Lou3 = this.d;
        if (c558690Lou3 != null && (nextLiveData4 = c558690Lou3.c) != null) {
            nextLiveData4.observe(this, new AObjectS151S0100000_13(this, 44));
        }
        C558690Lou c558690Lou4 = this.d;
        if (c558690Lou4 != null && (nextLiveData3 = c558690Lou4.d) != null) {
            nextLiveData3.observe(this, new AObjectS151S0100000_13(this, 45));
        }
        C558690Lou c558690Lou5 = this.d;
        if (c558690Lou5 != null) {
            FollowBellPushListResp followBellPushListResp = FollowVideoUpdateSettingCacheManager.LIZ;
            if (followBellPushListResp != null && (users = followBellPushListResp.getUsers()) != null) {
                ((ArrayList) c558690Lou5.f).addAll(users);
            }
            FollowBellPushListResp followBellPushListResp2 = FollowVideoUpdateSettingCacheManager.LIZIZ;
            if (followBellPushListResp2 != null) {
                List<User> users2 = followBellPushListResp2.getUsers();
                if (users2 != null) {
                    ((ArrayList) c558690Lou5.g).addAll(users2);
                }
                c558690Lou5.b.setValue(Boolean.valueOf(followBellPushListResp2.getHasMore()));
                c558690Lou5.h = followBellPushListResp2.LJJLIIIJLJLI();
            }
            c558690Lou5.Yk1();
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = (FollowSetUpdateReminderViewModel) ViewModelProviders.of(this).get(FollowSetUpdateReminderViewModel.class);
        this.e = followSetUpdateReminderViewModel;
        if (followSetUpdateReminderViewModel != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            followSetUpdateReminderViewModel.kl1(context, this.h, this.j, 1);
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel2 = this.e;
        if (followSetUpdateReminderViewModel2 != null && (nextLiveData2 = followSetUpdateReminderViewModel2.f) != null) {
            nextLiveData2.observe(this, new AObjectS144S0100000_4(this, 76));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel3 = this.e;
        if (followSetUpdateReminderViewModel3 != null && (nextLiveData = followSetUpdateReminderViewModel3.g) != null) {
            nextLiveData.observe(this, new AObjectS144S0100000_4(this, 77));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d11f4, viewGroup, false);
    }
}
