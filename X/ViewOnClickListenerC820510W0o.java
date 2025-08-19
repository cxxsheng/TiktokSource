package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.serverpush.model.SmartBlockType;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerFragmentArguments;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS97S0400000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0W0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ViewOnClickListenerC820510W0o extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo {
    public PrivacySettingViewModel d;
    public PrivacyManagerFragmentArguments f;
    public Map<Integer, View> c = new LinkedHashMap();
    public final AnonymousClass0587 e = new AnonymousClass0587();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/ChatBlockCustomWordsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChatBlockCustomWordsFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        PrivacySettingViewModel privacySettingViewModel;
        T list;
        super.onDestroy();
        List list2 = CollectionsKt___CollectionsKt.toList(this.e.a);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ChatBlockSetting chatBlockSettingLJIIJ = IMProxy.get().getSpService().LJIIJ();
        if (chatBlockSettingLJIIJ != null) {
            ArrayList<String> arrayListLIZ = chatBlockSettingLJIIJ.LIZ();
            ArrayList arrayList = null;
            if (arrayListLIZ != null) {
                list = CollectionsKt___CollectionsKt.toList(arrayListLIZ);
            } else {
                list = 0;
            }
            objectRef.element = list;
            int i = 0;
            if (list2 != null && list2.size() > 0) {
                i = 1;
            }
            ArrayList<Long> arrayListLIZJ = chatBlockSettingLJIIJ.LIZJ();
            ArrayList<SmartBlockType> arrayListLIZLLL = chatBlockSettingLJIIJ.LIZLLL();
            ArrayList arrayList2 = new ArrayList();
            if (list2 != null) {
                arrayList = new ArrayList(list2);
            }
            objectRef2.element = new ChatBlockSetting(i, arrayListLIZJ, 2147483647L, arrayListLIZLLL, arrayList2, arrayList, chatBlockSettingLJIIJ.LJI());
        }
        if (!Intrinsics.areEqual(objectRef.element, list2) && (privacySettingViewModel = this.d) != null) {
            privacySettingViewModel.Zk1((ChatBlockSetting) objectRef2.element, new ALambdaS97S0400000_19(objectRef2, (Ref.ObjectRef<ChatBlockSetting>) this, (ViewOnClickListenerC820510W0o) objectRef, (Ref.ObjectRef<List<String>>) list2, (List<String>) 5));
        }
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            vV(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC820510W0o.class.getName());
            vV(this, view);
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

    public final void uV(boolean z) {
        if (!z) {
            this.e.setShowFooter(false);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.kn__res_0x7f0a4858);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
                return;
            }
            return;
        }
        this.e.setShowFooter(true);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.kn__res_0x7f0a4858);
        if (view_$_findCachedViewById2 == null) {
            return;
        }
        view_$_findCachedViewById2.setVisibility(8);
    }

    public static void vV(ViewOnClickListenerC820510W0o viewOnClickListenerC820510W0o, View view) {
        String simpleName;
        viewOnClickListenerC820510W0o.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC820510W0o.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.ChatBlockCustomWordsFragment", "com_ss_android_ugc_aweme_setting_ui_ChatBlockCustomWordsFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List list;
        MutableLiveData mutableLiveDataCl1;
        ChatBlockSetting chatBlockSetting;
        String previousPage;
        String enterFrom;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextTitleBar textTitleBar = (TextTitleBar) _$_findCachedViewById(R.id.fhm);
        if (textTitleBar != null) {
            textTitleBar.setOnTitleBarClickListener(this);
        }
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(fragmentActivityRequireActivity);
        this.d = privacySettingViewModelLIZ;
        boolean z = true;
        if (this.f != null) {
            if (privacySettingViewModelLIZ != null) {
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                privacySettingViewModelLIZ.Yk1(fragmentActivityRequireActivity2);
            }
            PrivacySettingViewModel privacySettingViewModel = this.d;
            if (privacySettingViewModel != null) {
                privacySettingViewModel.b = getArguments();
            }
            PrivacySettingViewModel privacySettingViewModel2 = this.d;
            String str = "";
            String str2 = "settings_page";
            if (privacySettingViewModel2 != null) {
                PrivacyManagerFragmentArguments privacyManagerFragmentArguments = this.f;
                if (privacyManagerFragmentArguments == null || (enterFrom = privacyManagerFragmentArguments.getEnterFrom()) == null || StringsKt__StringsKt.isBlank(enterFrom)) {
                    enterFrom = "settings_page";
                }
                privacySettingViewModel2.d = enterFrom;
            }
            PrivacySettingViewModel privacySettingViewModel3 = this.d;
            if (privacySettingViewModel3 != null) {
                PrivacyManagerFragmentArguments privacyManagerFragmentArguments2 = this.f;
                if (privacyManagerFragmentArguments2 == null || (previousPage = privacyManagerFragmentArguments2.getPreviousPage()) == null || StringsKt__StringsKt.isBlank(previousPage) || (str2 = previousPage) != null) {
                    str = str2;
                }
                privacySettingViewModel3.h = str;
            }
            ChatBlockSetting chatBlockSettingLJIIJ = IMProxy.get().getSpService().LJIIJ();
            if (chatBlockSettingLJIIJ != null) {
                if (this.d != null) {
                    PrivacySettingViewModel.il1(chatBlockSettingLJIIJ);
                }
            } else {
                Activity activity = getActivity();
                if (activity == null) {
                    activity = ActivityStack.getValidTopActivity();
                }
                if (activity != null) {
                    DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent("屏蔽设置获取失败"), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
                }
            }
        }
        this.e.b = new ALambdaS939S0100000_2(this, 67);
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getContext(), 1);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.e);
        }
        if (this.d == null || (mutableLiveDataCl1 = PrivacySettingViewModel.cl1()) == null || (chatBlockSetting = (ChatBlockSetting) mutableLiveDataCl1.getValue()) == null || (list = chatBlockSetting.LIZ()) == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        AnonymousClass0587 anonymousClass0587 = this.e;
        anonymousClass0587.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        anonymousClass0587.a = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        anonymousClass0587.notifyDataSetChanged();
        if (list.size() >= AnonymousClass0587.c) {
            z = false;
        }
        uV(z);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32bc, viewGroup, false);
    }
}
