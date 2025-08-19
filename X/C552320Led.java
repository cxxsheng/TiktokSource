package X;

import Y.ACListenerS50S0100000_13;
import Y.AConsumerS100S0100000_13;
import Y.AObjectS151S0100000_13;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditInfoResponse;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.widget.MultiColorGradientView;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S2100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0Led, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552320Led extends IMBaseFragment {
    public Map<Integer, View> g;
    public int h;
    public String j;
    public String k;
    public WidgetEditListViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f1655m;
    public ImageView n;
    public FrameLayout o;
    public MultiColorGradientView p;
    public RemoteImageView q;
    public final CoroutineScope r;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "IMWidgetEditFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1d01;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/desktopfriendpage/edit/IMWidgetEditFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IMWidgetEditFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void onBackPressed() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setFlags(268435456);
        intent.addCategory("android.intent.category.HOME");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        if (fragmentActivityRequireActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivityRequireActivity, intent);
        }
        super.onBackPressed();
    }

    public C552320Led() {
        super(null, null);
        this.g = new LinkedHashMap();
        this.r = CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C0FX9(CoroutineExceptionHandler.Key)));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        String string;
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments != null) {
            i = arguments.getInt("widget_id", 0);
        }
        this.h = i;
        Bundle arguments2 = getArguments();
        String string2 = null;
        if (arguments2 != null) {
            string = arguments2.getString("sec_uid");
        } else {
            string = null;
        }
        this.j = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("enter_from_widget");
        }
        this.k = string2;
    }

    public final void showEmptyView() {
        if (Intrinsics.areEqual(this.k, "streak_pet_elf_widget_22")) {
            FrameLayout frameLayout = this.f1655m;
            if (frameLayout != null) {
                C1707880uR5.LJFF(frameLayout);
            }
            FrameLayout frameLayout2 = this.o;
            if (frameLayout2 != null) {
                C1707880uR5.LIZLLL(frameLayout2);
            }
            C1707880uR5.LJFF(_$_findCachedViewById(R.id._4_0_res_0x7f0acaa9));
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.tv_desc);
        if (view_$_findCachedViewById != null) {
            C1707880uR5.LIZLLL(view_$_findCachedViewById);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.jlf);
        if (view_$_findCachedViewById2 != null) {
            C1707880uR5.LJFF(view_$_findCachedViewById2);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.iv_avatar);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageResource(R.drawable.im_widget_avatar_default);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.tv_name);
        if (view_$_findCachedViewById3 != null) {
            C1707880uR5.LIZLLL(view_$_findCachedViewById3);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.gad);
        if (view_$_findCachedViewById4 != null) {
            C1707880uR5.LJFF(view_$_findCachedViewById4);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id._4_1_res_0x7f0acaaa);
        if (view_$_findCachedViewById5 != null) {
            C1707880uR5.LJFF(view_$_findCachedViewById5);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id._2qy_res_0x7f0abab6);
        if (view_$_findCachedViewById6 == null) {
            return;
        }
        C1707880uR5.LJFF(view_$_findCachedViewById6);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        NextLiveData<C550860LcH> nextLiveDataKl1;
        this.f1655m = (FrameLayout) _$_findCachedViewById(R.id.lv);
        this.o = (FrameLayout) _$_findCachedViewById(R.id.avatar_container);
        this.n = (ImageView) ViewExtentionKt.LIZ(R.id.ld3, this);
        this.p = (MultiColorGradientView) ViewExtentionKt.LIZ(R.id.ld2, this);
        this.q = (RemoteImageView) ViewExtentionKt.LIZ(R.id.ld4, this);
        if (Intrinsics.areEqual(this.k, "streak_pet_elf_widget_22")) {
            FrameLayout frameLayout = this.f1655m;
            if (frameLayout != null) {
                C1707880uR5.LJFF(frameLayout);
            }
            FrameLayout frameLayout2 = this.o;
            if (frameLayout2 != null) {
                C1707880uR5.LIZLLL(frameLayout2);
            }
        } else {
            FrameLayout frameLayout3 = this.f1655m;
            if (frameLayout3 != null) {
                C1707880uR5.LIZLLL(frameLayout3);
            }
            FrameLayout frameLayout4 = this.o;
            if (frameLayout4 != null) {
                C1707880uR5.LJFF(frameLayout4);
            }
        }
        ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0Lee
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                this.LIZ.onBackPressed();
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                String string;
                C550860LcH value;
                Long lLIZLLL;
                C550860LcH value2;
                String strLIZIZ;
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                this.LIZ.onBackPressed();
                C552320Led c552320Led = this.LIZ;
                WidgetEditListViewModel widgetEditListViewModel = c552320Led.l;
                if (widgetEditListViewModel != null && (value2 = widgetEditListViewModel.kl1().getValue()) != null && (strLIZIZ = value2.LIZIZ()) != null) {
                    if (Intrinsics.areEqual(c552320Led.k, "streak_pet_elf_widget_22")) {
                        C20553215Nv.LIZIZ.LJJIII().LJI(c552320Led.h, strLIZIZ);
                    } else {
                        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
                        IMWidgetManager.LIZLLL().LJIILIIL(c552320Led.h, strLIZIZ);
                    }
                }
                WidgetEditListViewModel widgetEditListViewModel2 = c552320Led.l;
                if (widgetEditListViewModel2 != null && (value = widgetEditListViewModel2.kl1().getValue()) != null && (lLIZLLL = value.LIZLLL()) != null) {
                    string = lLIZLLL.toString();
                } else {
                    string = null;
                }
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                if (string == null) {
                    string = "";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("to_user_id", string);
                C1866710yZG.LJFF("confirm_desktop_im_widget_friends", c1849320y7D.builder());
            }
        });
        WidgetEditListViewModel widgetEditListViewModel = (WidgetEditListViewModel) ViewModelProviders.of(requireActivity()).get(WidgetEditListViewModel.class);
        this.l = widgetEditListViewModel;
        if (widgetEditListViewModel != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            widgetEditListViewModel.cl1(fragmentActivityRequireActivity, new C1AZ9<C550860LcH>() { // from class: X.0Lef
                @Override // X.C1AZ9
                public final void onLoading() {
                }

                @Override // X.C1AZ9
                public final void onError(Throwable th) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch widget friend error, ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    this.LIZ.showEmptyView();
                }

                @Override // X.C1AZ9
                public final void LIZ(List<C550860LcH> list, boolean z) {
                    if (list != null && !list.isEmpty()) {
                        C552320Led c552320Led = this.LIZ;
                        TextView textView = (TextView) c552320Led._$_findCachedViewById(R.id.tv_desc);
                        if (textView != null) {
                            textView.setText(R.string.__res_0x7f114d23);
                        }
                        View view_$_findCachedViewById = c552320Led._$_findCachedViewById(R.id._4_1_res_0x7f0acaaa);
                        if (view_$_findCachedViewById != null) {
                            C1707880uR5.LIZLLL(view_$_findCachedViewById);
                        }
                        View view_$_findCachedViewById2 = c552320Led._$_findCachedViewById(R.id._2qy_res_0x7f0abab6);
                        if (view_$_findCachedViewById2 != null) {
                            C1707880uR5.LIZLLL(view_$_findCachedViewById2);
                        }
                        View view_$_findCachedViewById3 = c552320Led._$_findCachedViewById(R.id.gad);
                        if (view_$_findCachedViewById3 != null) {
                            C1707880uR5.LIZLLL(view_$_findCachedViewById3);
                        }
                        View view_$_findCachedViewById4 = c552320Led._$_findCachedViewById(R.id.tv_name);
                        if (view_$_findCachedViewById4 != null) {
                            C1707880uR5.LJFF(view_$_findCachedViewById4);
                            return;
                        }
                        return;
                    }
                    this.LIZ.showEmptyView();
                }
            }, null, null);
        }
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        final WidgetEditListViewModel widgetEditListViewModel2 = this.l;
        recyclerView.setAdapter(new BaseAdapter<C550860LcH>(widgetEditListViewModel2, this) { // from class: X.0Lag
            public final Fragment x;

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                NextLiveData<C550860LcH> nextLiveDataKl12;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                if (holder instanceof C549860Laf) {
                    C549860Laf c549860Laf = (C549860Laf) holder;
                    WidgetEditListViewModel widgetEditListViewModel3 = (WidgetEditListViewModel) c549860Laf.c.getValue();
                    if (widgetEditListViewModel3 != null && (nextLiveDataKl12 = widgetEditListViewModel3.kl1()) != null) {
                        nextLiveDataKl12.removeObserver(c549860Laf.d);
                    }
                }
            }

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                C550860LcH value;
                NextLiveData<C550860LcH> nextLiveDataKl12;
                NextLiveData<C550860LcH> nextLiveDataKl13;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                if (holder instanceof C549860Laf) {
                    C549860Laf c549860Laf = (C549860Laf) holder;
                    WidgetEditListViewModel widgetEditListViewModel3 = (WidgetEditListViewModel) c549860Laf.c.getValue();
                    if (widgetEditListViewModel3 != null && (nextLiveDataKl13 = widgetEditListViewModel3.kl1()) != null) {
                        nextLiveDataKl13.observe(c549860Laf.b, c549860Laf.d);
                    }
                    C550860LcH c550860LcH = c549860Laf.h;
                    WidgetEditListViewModel widgetEditListViewModel4 = (WidgetEditListViewModel) c549860Laf.c.getValue();
                    if (widgetEditListViewModel4 != null && (nextLiveDataKl12 = widgetEditListViewModel4.kl1()) != null) {
                        value = nextLiveDataKl12.getValue();
                    } else {
                        value = null;
                    }
                    c549860Laf.h2(c550860LcH, value);
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.x = this;
                if (widgetEditListViewModel2 != null) {
                    FragmentActivity fragmentActivityRequireActivity2 = this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    widgetEditListViewModel2.cl1(fragmentActivityRequireActivity2, new C1AZ9<C550860LcH>() { // from class: X.0Lah
                        @Override // X.C1AZ9
                        public final void onError(Throwable th) {
                        }

                        @Override // X.C1AZ9
                        public final void onLoading() {
                        }

                        @Override // X.C1AZ9
                        public final void LIZ(List<C550860LcH> list, boolean z) {
                            setData(list);
                        }
                    }, null, null);
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C549860Laf.i;
                Fragment fragment = this.x;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d02, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C549860Laf(fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C550860LcH value;
                NextLiveData<C550860LcH> nextLiveDataKl12;
                if (viewHolder instanceof C549860Laf) {
                    C549860Laf c549860Laf = (C549860Laf) viewHolder;
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    C550860LcH item = (C550860LcH) obj;
                    c549860Laf.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    c549860Laf.h = item;
                    ImFrescoHelper.LIZIZ(c549860Laf.e, item.LIZJ(), "WidgetFriendEditViewHolder");
                    c549860Laf.f.setText(item.LIZ());
                    WidgetEditListViewModel widgetEditListViewModel3 = (WidgetEditListViewModel) c549860Laf.c.getValue();
                    if (widgetEditListViewModel3 != null && (nextLiveDataKl12 = widgetEditListViewModel3.kl1()) != null) {
                        value = nextLiveDataKl12.getValue();
                    } else {
                        value = null;
                    }
                    c549860Laf.h2(item, value);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c549860Laf.a, new ACListenerS50S0100000_13(c549860Laf, 167));
                }
            }
        });
        WidgetEditListViewModel widgetEditListViewModel3 = this.l;
        if (widgetEditListViewModel3 != null && (nextLiveDataKl1 = widgetEditListViewModel3.kl1()) != null) {
            nextLiveDataKl1.observe(this, new AObjectS151S0100000_13(this, 78));
        }
        WidgetEditListViewModel widgetEditListViewModel4 = this.l;
        if (widgetEditListViewModel4 != null) {
            String str = this.k;
            String str2 = this.j;
            Observable<WidgetEditInfoResponse> imWidgetSettingInfo = ChatRoomApiUtil.LIZ.getImWidgetSettingInfo(C568800MCl.LIZJ());
            Intrinsics.checkNotNullExpressionValue(imWidgetSettingInfo, "getImWidgetSettingInfo(...)");
            C03WD.LIZ(imWidgetSettingInfo).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS35S2100000_13(widgetEditListViewModel4, str, str2, 5), 55), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(widgetEditListViewModel4, 425), 55));
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
