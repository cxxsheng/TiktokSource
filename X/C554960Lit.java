package X;

import Y.ACListenerS50S0100000_13;
import Y.AObjectS151S0100000_13;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.experiment.CompilationTabLoadSettingKt;
import com.ss.android.ugc.aweme.mix.profile.CompilationTabCardAdapter;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554960Lit extends RecyclerView.ViewHolder implements C1B8C {
    public final Fragment a;
    public final View b;
    public final RecyclerView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final View f;
    public boolean g;
    public int h;
    public final Lazy i;
    public MixStruct j;
    public CompilationFlow k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS151S0100000_13 f1656m;
    public final CompilationTabCardAdapter n;
    public final AObjectS151S0100000_13 o;

    @Override // X.C1B8C
    public final void HG() {
    }

    @Override // X.C1B8C
    public final int E10() {
        return this.h;
    }

    @Override // X.C1B8C
    public final int HP0() {
        return this.h;
    }

    @Override // X.C1B8C
    public final boolean Sp() {
        BaseDataFlowViewModel<T, K>.a aVar;
        CompilationFlow compilationFlow = this.k;
        if (compilationFlow != null && (aVar = compilationFlow.f10126t) != null) {
            return BaseDataFlowViewModel.this.q;
        }
        return false;
    }

    @Override // X.C1B8C
    public final void Uk1() {
        CompilationFlow compilationFlow = this.k;
        if (compilationFlow != null) {
            compilationFlow.sl1(null);
        }
    }

    @Override // X.C1B8C
    public final void Wq0() {
        CompilationFlow compilationFlow = this.k;
        if (compilationFlow != null) {
            compilationFlow.rl1(null);
        }
    }

    public final C554990Liw h2() {
        return (C554990Liw) this.i.getValue();
    }

    @Override // X.C1B8C
    public final boolean z01() {
        BaseDataFlowViewModel<T, K>.a aVar;
        CompilationFlow compilationFlow = this.k;
        if (compilationFlow != null && (aVar = compilationFlow.f10126t) != null) {
            return BaseDataFlowViewModel.this.r;
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Jh1() {
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        CompilationFlow compilationFlow = this.k;
        if (compilationFlow != null && (aVar = compilationFlow.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.e) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Z60() {
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        CompilationFlow compilationFlow = this.k;
        if (compilationFlow != null && (aVar = compilationFlow.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.f) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C554960Lit(Fragment fragment, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        View viewLJ = C1214150hak.LJ(R.id.rdh, view);
        this.b = viewLJ;
        RecyclerView recyclerView = (RecyclerView) C1214150hak.LJ(R.id.rdi, view);
        this.c = recyclerView;
        this.d = (DuxTextView) C1214150hak.LJ(R.id.kl6, view);
        this.e = (DuxTextView) C1214150hak.LJ(R.id.klo, view);
        View viewLJ2 = C1214150hak.LJ(R.id.kl__res_0x7f0a4804, view);
        this.f = viewLJ2;
        this.h = ((Number) CompilationTabLoadSettingKt.LIZLLL.getValue()).intValue();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 620));
        this.f1656m = new AObjectS151S0100000_13(this, 96);
        CompilationTabCardAdapter compilationTabCardAdapter = new CompilationTabCardAdapter(fragment);
        this.n = compilationTabCardAdapter;
        this.o = new AObjectS151S0100000_13(this, 97);
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Lgm
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                MutableLiveData<Boolean> mutableLiveData = this.a.h2().f;
                C554960Lit c554960Lit = this.a;
                mutableLiveData.observe(c554960Lit.a, c554960Lit.o);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.h2().f.removeObserver(this.a.o);
            }
        });
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(compilationTabCardAdapter);
            C2203921B7j.LIZ(recyclerView, this);
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0Lis
                public int a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    String uid;
                    String str;
                    User user;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    if (i != 0) {
                        if (i == 1) {
                            this.a = 0;
                            return;
                        }
                        return;
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", this.b.h2().getEventType());
                    MixStruct mixStruct = this.b.j;
                    String str2 = null;
                    if (mixStruct != null && (user = mixStruct.author) != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    eventMapBuilder.appendParam("author_id", uid);
                    if (this.a > 0) {
                        str = "left_to_right";
                    } else {
                        str = "right_to_left";
                    }
                    eventMapBuilder.appendParam("slide_direction", str);
                    MixStruct mixStruct2 = this.b.j;
                    if (mixStruct2 != null) {
                        str2 = mixStruct2.mixId;
                    }
                    eventMapBuilder.appendParam("compilation_id", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_tab_slide", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mix.profile.CompilationTabCardVH", "com.ss.android.ugc.aweme.mix.profile.CompilationTabCardVH$2$1$2", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "0");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    this.a += i;
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJ, new ACListenerS50S0100000_13(this, 220));
        C564520LyJ.LIZ(viewLJ2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJ2, new ACListenerS50S0100000_13(this, 221));
    }
}
