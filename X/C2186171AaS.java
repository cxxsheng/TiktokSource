package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.favorites.adapter.MediaMixAndNewMixListAdapter;
import com.ss.android.ugc.aweme.favorites.adapter.MediaMixListAdapter;
import com.ss.android.ugc.aweme.favorites.viewholder.CollectListMixHeader;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixState;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixState;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.playlet.experiment.ProfileMixTabNewMixSetting;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;

/* renamed from: X.1AaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186171AaS extends C10HT implements JediView, ViewModelFactoryOwner<C0BMU> {
    public MediaMixListViewModel A;
    public MediaMixListAdapter B;
    public MediaMixAndNewMixListAdapter C;
    public MediaMixAndNewMixListViewModel D;
    public final C0BMU z = new C0BMU();

    @Override // X.C10HT
    public final void HV() {
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        return null;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/MediaMixListFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MediaMixListFragment";
    }

    @Override // X.C10HT
    public final void initAdapter() {
    }

    @Override // X.C10HT
    public final void initPresenter() {
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.z;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // X.C10HT
    public final void loadMore() {
        ListMiddleware<MediaMixAndNewMixState, Object, C2361071HNu> listMiddleware;
        ListMiddleware<MediaMixState, MixStruct, C2361021HNp> listMiddleware2;
        if (!ProfileMixTabNewMixSetting.LIZ()) {
            MediaMixListViewModel mediaMixListViewModel = this.A;
            if (mediaMixListViewModel != null && (listMiddleware2 = mediaMixListViewModel.l) != null) {
                listMiddleware2.loadMore();
                return;
            }
            return;
        }
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = this.D;
        if (mediaMixAndNewMixListViewModel == null || (listMiddleware = mediaMixAndNewMixListViewModel.f9764m) == null) {
            return;
        }
        listMiddleware.loadMore();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (!ProfileMixTabNewMixSetting.LIZ()) {
            MediaMixListViewModel mediaMixListViewModel = this.A;
            if (mediaMixListViewModel != null) {
                mediaMixListViewModel.Zk1();
                return;
            }
            return;
        }
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = this.D;
        if (mediaMixAndNewMixListViewModel == null) {
            return;
        }
        mediaMixAndNewMixListViewModel.cl1();
    }

    @Override // X.C10HT
    public final void refreshData() {
        ListMiddleware<MediaMixAndNewMixState, Object, C2361071HNu> listMiddleware;
        ListMiddleware<MediaMixState, MixStruct, C2361021HNp> listMiddleware2;
        if (!ProfileMixTabNewMixSetting.LIZ()) {
            MediaMixListViewModel mediaMixListViewModel = this.A;
            if (mediaMixListViewModel != null && (listMiddleware2 = mediaMixListViewModel.l) != null) {
                listMiddleware2.refresh();
                return;
            }
            return;
        }
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = this.D;
        if (mediaMixAndNewMixListViewModel == null || (listMiddleware = mediaMixAndNewMixListViewModel.f9764m) == null) {
            return;
        }
        listMiddleware.refresh();
    }

    @Override // X.C10HT
    public final boolean tryRefreshList() {
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            this.s = true;
            this.f3891m.showError(true);
            return false;
        }
        this.s = false;
        if (TextUtils.isEmpty(this.o)) {
            this.o = AccountProxyService.userService().getCurUserId();
        }
        this.f3891m.showLoading();
        if (!ProfileMixTabNewMixSetting.LIZ()) {
            MediaMixListViewModel mediaMixListViewModel = this.A;
            if (mediaMixListViewModel != null) {
                mediaMixListViewModel.updateState();
            }
        } else {
            MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = this.D;
            if (mediaMixAndNewMixListViewModel != null) {
                mediaMixAndNewMixListViewModel.updateState();
            }
        }
        refreshData();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            if (this.w) {
                if (!ProfileMixTabNewMixSetting.LIZ()) {
                    MediaMixListViewModel mediaMixListViewModel = this.A;
                    if (mediaMixListViewModel != null) {
                        mediaMixListViewModel.updateState();
                    }
                } else {
                    MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = this.D;
                    if (mediaMixAndNewMixListViewModel != null) {
                        mediaMixAndNewMixListViewModel.updateState();
                    }
                }
                refreshData();
                Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc4), "getString(...)");
                return;
            }
            return;
        }
        if (!ProfileMixTabNewMixSetting.LIZ()) {
            MediaMixListViewModel mediaMixListViewModel2 = this.A;
            if (mediaMixListViewModel2 == null) {
                return;
            }
            mediaMixListViewModel2.j.clear();
            return;
        }
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel2 = this.D;
        if (mediaMixAndNewMixListViewModel2 == null) {
            return;
        }
        mediaMixAndNewMixListViewModel2.k.clear();
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel;
        String string2;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel2;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel3;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel4;
        String string3;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel5;
        Serializable serializable;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel6;
        Serializable serializable2;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel7;
        String string4;
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel8;
        String string5;
        MediaMixListViewModel mediaMixListViewModel;
        String string6;
        MediaMixListViewModel mediaMixListViewModel2;
        MediaMixListViewModel mediaMixListViewModel3;
        MediaMixListViewModel mediaMixListViewModel4;
        String string7;
        MediaMixListViewModel mediaMixListViewModel5;
        Serializable serializable3;
        MediaMixListViewModel mediaMixListViewModel6;
        Serializable serializable4;
        MediaMixListViewModel mediaMixListViewModel7;
        String string8;
        MediaMixListViewModel mediaMixListViewModel8;
        super.onCreate(bundle);
        if (!ProfileMixTabNewMixSetting.LIZ()) {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MediaMixListViewModel.class);
            ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(this, 79);
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 196);
            this.A = (MediaMixListViewModel) new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS163S0400000_46(this, aLambdaS873S0100000_42, orCreateKotlinClass, aLambdaS982S0100000_46, 7)).getValue();
            Bundle arguments = getArguments();
            if (arguments != null && (string8 = arguments.getString("enter_from")) != null && (mediaMixListViewModel8 = this.A) != null) {
                mediaMixListViewModel8.h = string8;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.getString("enter_method");
            }
            Bundle arguments3 = getArguments();
            if (arguments3 != null && (serializable4 = arguments3.getSerializable("mix_ids")) != null && (mediaMixListViewModel7 = this.A) != null) {
                ArrayList<Long> mixIds = (ArrayList) serializable4;
                Intrinsics.checkNotNullParameter(mixIds, "mixIds");
                mediaMixListViewModel7.c = 1;
                mediaMixListViewModel7.a = mixIds;
            }
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (serializable3 = arguments4.getSerializable("mix_push_ids")) != null && (mediaMixListViewModel6 = this.A) != null) {
                ArrayList<String> pushMixIds = (ArrayList) serializable3;
                Intrinsics.checkNotNullParameter(pushMixIds, "pushMixIds");
                mediaMixListViewModel6.b = pushMixIds;
            }
            Bundle arguments5 = getArguments();
            if (arguments5 != null && (string7 = arguments5.getString("cur_mix_id")) != null && (mediaMixListViewModel5 = this.A) != null) {
                mediaMixListViewModel5.g = string7;
            }
            Bundle arguments6 = getArguments();
            if (arguments6 != null && arguments6.getBoolean("is_profile_collect_sub_tab")) {
                String str = this.p;
                if (str != null && (mediaMixListViewModel4 = this.A) != null) {
                    mediaMixListViewModel4.d = str;
                }
                String str2 = this.q;
                if (str2 != null && (mediaMixListViewModel3 = this.A) != null) {
                    mediaMixListViewModel3.e = str2;
                }
                MediaMixListViewModel mediaMixListViewModel9 = this.A;
                if (mediaMixListViewModel9 != null) {
                    mediaMixListViewModel9.f = this.r;
                }
            }
            Bundle arguments7 = getArguments();
            if (arguments7 != null && arguments7.getBoolean("is_from_profile_video_mix_list")) {
                MediaMixListViewModel mediaMixListViewModel10 = this.A;
                if (mediaMixListViewModel10 != null) {
                    mediaMixListViewModel10.c = 2;
                }
                Bundle arguments8 = getArguments();
                if (arguments8 != null && (string6 = arguments8.getString("user_id")) != null && (mediaMixListViewModel2 = this.A) != null) {
                    mediaMixListViewModel2.d = string6;
                }
                Bundle arguments9 = getArguments();
                if (arguments9 != null && (string5 = arguments9.getString("sec_user_id")) != null && (mediaMixListViewModel = this.A) != null) {
                    mediaMixListViewModel.e = string5;
                    return;
                }
                return;
            }
            return;
        }
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(MediaMixAndNewMixListViewModel.class);
        ALambdaS982S0100000_46 aLambdaS982S0100000_462 = new ALambdaS982S0100000_46(this, 78);
        ALambdaS873S0100000_42 aLambdaS873S0100000_422 = new ALambdaS873S0100000_42(orCreateKotlinClass2, 195);
        this.D = (MediaMixAndNewMixListViewModel) new lifecycleAwareLazy(this, aLambdaS873S0100000_422, new ALambdaS163S0400000_46(this, aLambdaS873S0100000_422, orCreateKotlinClass2, aLambdaS982S0100000_462, 6)).getValue();
        Bundle arguments10 = getArguments();
        if (arguments10 != null && (string4 = arguments10.getString("enter_from")) != null && (mediaMixAndNewMixListViewModel8 = this.D) != null) {
            mediaMixAndNewMixListViewModel8.i = string4;
        }
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            arguments11.getString("enter_method");
        }
        Bundle arguments12 = getArguments();
        if (arguments12 != null && (serializable2 = arguments12.getSerializable("mix_ids")) != null && (mediaMixAndNewMixListViewModel7 = this.D) != null) {
            ArrayList<Long> mixIds2 = (ArrayList) serializable2;
            Intrinsics.checkNotNullParameter(mixIds2, "mixIds");
            mediaMixAndNewMixListViewModel7.c = 1;
            mediaMixAndNewMixListViewModel7.a = mixIds2;
        }
        Bundle arguments13 = getArguments();
        if (arguments13 != null && (serializable = arguments13.getSerializable("mix_push_ids")) != null && (mediaMixAndNewMixListViewModel6 = this.D) != null) {
            ArrayList<String> pushMixIds2 = (ArrayList) serializable;
            Intrinsics.checkNotNullParameter(pushMixIds2, "pushMixIds");
            mediaMixAndNewMixListViewModel6.b = pushMixIds2;
        }
        Bundle arguments14 = getArguments();
        if (arguments14 != null && (string3 = arguments14.getString("cur_mix_id")) != null && (mediaMixAndNewMixListViewModel5 = this.D) != null) {
            mediaMixAndNewMixListViewModel5.h = string3;
        }
        Bundle arguments15 = getArguments();
        if (arguments15 != null && arguments15.getBoolean("is_profile_collect_sub_tab")) {
            String str3 = this.p;
            if (str3 != null && (mediaMixAndNewMixListViewModel4 = this.D) != null) {
                mediaMixAndNewMixListViewModel4.d = str3;
            }
            String str4 = this.q;
            if (str4 != null && (mediaMixAndNewMixListViewModel3 = this.D) != null) {
                mediaMixAndNewMixListViewModel3.e = str4;
            }
            MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel9 = this.D;
            if (mediaMixAndNewMixListViewModel9 != null) {
                mediaMixAndNewMixListViewModel9.f = this.r;
            }
        }
        Bundle arguments16 = getArguments();
        if (arguments16 != null && arguments16.getBoolean("is_from_profile_video_mix_list")) {
            MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel10 = this.D;
            if (mediaMixAndNewMixListViewModel10 != null) {
                mediaMixAndNewMixListViewModel10.c = 2;
            }
            Bundle arguments17 = getArguments();
            if (arguments17 != null && (string2 = arguments17.getString("user_id")) != null && (mediaMixAndNewMixListViewModel2 = this.D) != null) {
                mediaMixAndNewMixListViewModel2.d = string2;
            }
            Bundle arguments18 = getArguments();
            if (arguments18 != null && (string = arguments18.getString("sec_user_id")) != null && (mediaMixAndNewMixListViewModel = this.D) != null) {
                mediaMixAndNewMixListViewModel.e = string;
            }
        }
        Bundle arguments19 = getArguments();
        if (arguments19 == null) {
            return;
        }
        boolean z = arguments19.getBoolean("is_verify_series_user");
        MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel11 = this.D;
        if (mediaMixAndNewMixListViewModel11 == null) {
            return;
        }
        mediaMixAndNewMixListViewModel11.g = z;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ListMiddleware<MediaMixAndNewMixState, Object, C2361071HNu> listMiddleware;
        ListMiddleware<MediaMixState, MixStruct, C2361021HNp> listMiddleware2;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.r) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xw6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("enter_from")) == null) {
                string = "";
            }
            CollectListMixHeader.Companion.LIZ(viewStub, string);
        }
        boolean z = true;
        RecyclerView.Adapter adapter = null;
        if (!ProfileMixTabNewMixSetting.LIZ()) {
            this.B = new MediaMixListAdapter(this, this.A);
            Bundle arguments2 = getArguments();
            if (arguments2 == null || !arguments2.getBoolean("is_from_profile_video_mix_list")) {
                z = false;
            }
            if (z) {
                MediaMixListAdapter mediaMixListAdapter = this.B;
                if (mediaMixListAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
                    mediaMixListAdapter = null;
                }
                mediaMixListAdapter.B = 2;
            }
            RecyclerView recyclerView = this.l;
            MediaMixListAdapter mediaMixListAdapter2 = this.B;
            if (mediaMixListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAdapter");
            } else {
                adapter = mediaMixListAdapter2;
            }
            recyclerView.setAdapter(adapter);
            MediaMixListViewModel mediaMixListViewModel = this.A;
            if (mediaMixListViewModel != null && (listMiddleware2 = mediaMixListViewModel.l) != null) {
                RecyclerView.Adapter adapter2 = this.l.getAdapter();
                Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.favorites.adapter.MediaMixListAdapter");
                final ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 381);
                final ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(this, 66);
                final ALambdaS982S0100000_46 aLambdaS982S0100000_462 = new ALambdaS982S0100000_46(this, 67);
                ListListener<MixStruct, IdentitySubscriber> listListener = new ListListener<MixStruct, IdentitySubscriber>(aLambdaS930S0100000_46, aLambdaS982S0100000_46, aLambdaS982S0100000_462) { // from class: X.16Ke
                    public final Function1<IdentitySubscriber, Unit> LIZ;
                    public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
                    public final Function2<IdentitySubscriber, List<? extends MixStruct>, Unit> LIZJ;

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function2<IdentitySubscriber, List<? extends MixStruct>, Unit> getOnSuccess() {
                        return this.LIZJ;
                    }

                    {
                        this.LIZ = aLambdaS930S0100000_46;
                        this.LIZIZ = aLambdaS982S0100000_46;
                        this.LIZJ = aLambdaS982S0100000_462;
                    }
                };
                final ALambdaS930S0100000_46 aLambdaS930S0100000_462 = new ALambdaS930S0100000_46(this, 383);
                final ALambdaS982S0100000_46 aLambdaS982S0100000_463 = new ALambdaS982S0100000_46(this, 68);
                final ALambdaS982S0100000_46 aLambdaS982S0100000_464 = new ALambdaS982S0100000_46(this, 69);
                listMiddleware2.subscribe(this, (JediBaseSingleTypeAdapter) adapter2, false, getUniqueOnlyGlobal(), listListener, new ListListener<MixStruct, IdentitySubscriber>(aLambdaS930S0100000_462, aLambdaS982S0100000_463, aLambdaS982S0100000_464) { // from class: X.16Kf
                    public final Function1<IdentitySubscriber, Unit> LIZ;
                    public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
                    public final Function2<IdentitySubscriber, List<? extends MixStruct>, Unit> LIZJ;

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function2<IdentitySubscriber, List<? extends MixStruct>, Unit> getOnSuccess() {
                        return this.LIZJ;
                    }

                    {
                        this.LIZ = aLambdaS930S0100000_462;
                        this.LIZIZ = aLambdaS982S0100000_463;
                        this.LIZJ = aLambdaS982S0100000_464;
                    }
                }, new ALambdaS982S0100000_46(this, 70), new ALambdaS982S0100000_46(this, 71), null, null);
            }
        } else {
            this.C = new MediaMixAndNewMixListAdapter(this, this.D);
            Bundle arguments3 = getArguments();
            if (arguments3 == null || !arguments3.getBoolean("is_from_profile_video_mix_list")) {
                z = false;
            }
            if (z) {
                MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter = this.C;
                if (mediaMixAndNewMixListAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
                    mediaMixAndNewMixListAdapter = null;
                }
                mediaMixAndNewMixListAdapter.B = 2;
            }
            RecyclerView recyclerView2 = this.l;
            MediaMixAndNewMixListAdapter mediaMixAndNewMixListAdapter2 = this.C;
            if (mediaMixAndNewMixListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMixAndNewMixAdapter");
            } else {
                adapter = mediaMixAndNewMixListAdapter2;
            }
            recyclerView2.setAdapter(adapter);
            MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = this.D;
            if (mediaMixAndNewMixListViewModel != null && (listMiddleware = mediaMixAndNewMixListViewModel.f9764m) != null) {
                RecyclerView.Adapter adapter3 = this.l.getAdapter();
                Intrinsics.checkNotNull(adapter3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.favorites.adapter.MediaMixAndNewMixListAdapter");
                final ALambdaS930S0100000_46 aLambdaS930S0100000_463 = new ALambdaS930S0100000_46(this, 384);
                final ALambdaS982S0100000_46 aLambdaS982S0100000_465 = new ALambdaS982S0100000_46(this, 72);
                final ALambdaS982S0100000_46 aLambdaS982S0100000_466 = new ALambdaS982S0100000_46(this, 73);
                ListListener<Object, IdentitySubscriber> listListener2 = new ListListener<Object, IdentitySubscriber>(aLambdaS930S0100000_463, aLambdaS982S0100000_465, aLambdaS982S0100000_466) { // from class: X.0Dar
                    public final Function1<IdentitySubscriber, Unit> LIZ;
                    public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
                    public final Function2<IdentitySubscriber, List<? extends Object>, Unit> LIZJ;

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function2<IdentitySubscriber, List<? extends Object>, Unit> getOnSuccess() {
                        return this.LIZJ;
                    }

                    {
                        this.LIZ = aLambdaS930S0100000_463;
                        this.LIZIZ = aLambdaS982S0100000_465;
                        this.LIZJ = aLambdaS982S0100000_466;
                    }
                };
                final ALambdaS930S0100000_46 aLambdaS930S0100000_464 = new ALambdaS930S0100000_46(this, 386);
                final ALambdaS982S0100000_46 aLambdaS982S0100000_467 = new ALambdaS982S0100000_46(this, 74);
                final ALambdaS982S0100000_46 aLambdaS982S0100000_468 = new ALambdaS982S0100000_46(this, 75);
                listMiddleware.subscribe(this, (C0DXE) adapter3, false, getUniqueOnlyGlobal(), listListener2, new ListListener<Object, IdentitySubscriber>(aLambdaS930S0100000_464, aLambdaS982S0100000_467, aLambdaS982S0100000_468) { // from class: X.0Das
                    public final Function1<IdentitySubscriber, Unit> LIZ;
                    public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
                    public final Function2<IdentitySubscriber, List<? extends Object>, Unit> LIZJ;

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.ListListener
                    public final Function2<IdentitySubscriber, List<? extends Object>, Unit> getOnSuccess() {
                        return this.LIZJ;
                    }

                    {
                        this.LIZ = aLambdaS930S0100000_464;
                        this.LIZIZ = aLambdaS982S0100000_467;
                        this.LIZJ = aLambdaS982S0100000_468;
                    }
                }, new ALambdaS982S0100000_46(this, 76), new ALambdaS982S0100000_46(this, 77), null, null);
            }
        }
        if (this.w) {
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc4), "getString(...)");
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
