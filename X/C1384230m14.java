package X;

import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0m14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384230m14 implements InterfaceC1384300m1B, Observer<Boolean> {
    public static final /* synthetic */ int q = 0;
    public final VideoViewHolderProducerParams a;
    public final InterfaceC1384240m15 b;
    public final View c;
    public final Context d;
    public final View e;
    public Aweme f;
    public final String g;
    public Fragment h;
    public FeedItemFragmentVM i;
    public C1655810t56 j;
    public final QUIManager k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f3297m;
    public Boolean n;
    public View o;
    public final AObjectS166S0100000_29 p;

    @Override // X.InterfaceC1384300m1B
    public final void init() {
    }

    @Override // X.InterfaceC1384300m1B
    public final boolean LIZLLL() {
        if (C19452010wl.LIZIZ.LIZLLL().LJ()) {
            return this.a.LJIIJJI.LIZ;
        }
        return true;
    }

    @Override // X.InterfaceC1384300m1B
    public final void LJ() {
        LJFF(this.e, false);
        this.e.animate().alpha(1.0f).setDuration(300L).start();
    }

    @Override // X.InterfaceC1384300m1B
    public final void LIZ() {
        C1384210m12.LJIIJ("BarrageComponent bindWidget");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.iex);
        QUIManager qUIManager = this.k;
        BarrageModule barrageModule = new BarrageModule();
        Context mContext = this.d;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        qUIManager.init(barrageModule, mContext);
        viewGroup.addView(this.k.rootView());
        this.o = this.k.rootView();
    }

    @Override // X.InterfaceC1384300m1B
    public final void onDestroyView() throws JSONException {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageComponent onDestroyView aid=");
        Aweme aweme = this.f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb));
        this.k.unbind(BarrageModule.class);
    }

    @Override // X.InterfaceC1384300m1B
    public final void unBind() throws JSONException {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageComponent unBind aid=");
        Aweme aweme = this.f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb));
        this.k.unbind(BarrageModule.class);
    }

    @Override // X.InterfaceC1384300m1B
    public final void LIZIZ(VideoItemParams videoItemParams) {
        this.k.bind(BarrageModule.class, videoItemParams);
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        LJI(((Boolean) obj).booleanValue());
    }

    @Override // X.InterfaceC1384300m1B
    public final void enterDislikeMode(boolean z) {
        if (z) {
            this.e.animate().alpha(0.0f).setDuration(200L).start();
        } else {
            this.e.animate().alpha(1.0f).setDuration(200L).start();
        }
    }

    @Override // X.InterfaceC1384300m1B
    public final void openCleanMode(boolean z) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageComponent openCleanMode clean=");
        sb.append(z);
        sb.append(" aid=");
        Aweme aweme = this.f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb));
        LJFF(this.e, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1384300m1B
    public final void LIZJ(Fragment fragment) {
        QLiveData<User> qLiveData;
        QLiveData<Object> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = fragment;
        if (fragment.isAdded()) {
            QViewModelOwner qViewModelOwner = (QViewModelOwner) fragment;
            this.i = (FeedItemFragmentVM) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(FeedItemFragmentVM.class);
            C1655810t56 c1655810t56 = (C1655810t56) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(C1655810t56.class);
            this.j = c1655810t56;
            if (!this.l) {
                this.l = true;
                if (c1655810t56 != null && (qLiveData2 = c1655810t56.l) != null) {
                    qLiveData2.observe(fragment, new AObjectS166S0100000_29(this, 163));
                }
                C1655810t56 c1655810t562 = this.j;
                if (c1655810t562 != null && (qLiveData = c1655810t562.d) != null) {
                    qLiveData.observe(fragment, new AObjectS166S0100000_29(this, 164));
                }
            }
        }
    }

    public final void LJI(boolean z) {
        String aid;
        if (Intrinsics.areEqual(Boolean.valueOf(z), this.n)) {
            return;
        }
        this.n = Boolean.valueOf(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageComponent onChanged it=");
        sb.append(z);
        sb.append(" aid=");
        Aweme aweme = this.f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb));
        View view = this.o;
        if (view != null) {
            if (z) {
                this.f3297m = Integer.valueOf(view.getVisibility());
                view.setVisibility(8);
            } else {
                Integer num = this.f3297m;
                if (num == null) {
                    return;
                }
                view.setVisibility(num.intValue());
            }
        }
    }

    @Override // X.InterfaceC1384300m1B
    public final void onViewHolderSelected(int i) {
        String aid;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
        Aweme aweme = this.f;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.f;
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_danmu_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageComponent", "com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageComponent", "mobVideoViewHolderShow", "()V", "0");
    }

    @Override // X.InterfaceC1384300m1B
    public final void bind(Aweme aweme) {
        String aid;
        QLiveData<Boolean> qLiveData;
        QLiveData<Pair<Boolean, Integer>> qLiveData2;
        ViewGroup viewGroup;
        View view;
        this.f = aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageComponent bind aid=");
        Aweme aweme2 = this.f;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb));
        if (this.o != null) {
            IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(ObjectExtKt.tryAsFragmentActivity(this.d), this.g);
            if (pinchViewModel != null) {
                pinchViewModel.ft0();
            }
            Aweme aweme3 = this.f;
            View view2 = this.o;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.iy__res_0x7f0a3d7a);
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.iex);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewGroup2 != null && view2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BarrageComponent switchBarrageContainerForCleanMode aid=");
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                }
                sb2.append(aid2);
                C1384210m12.LJIIJ(StringBuilderCache.release(sb2));
                Object parent = view2.getParent();
                if (!(parent instanceof ViewGroup) || (view = (View) parent) == null || view.getId() != viewGroup2.getId()) {
                    ViewParent parent2 = view2.getParent();
                    if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
                    }
                    viewGroup2.addView(view2);
                }
            }
        }
        if (this.h != null) {
            FeedItemFragmentVM feedItemFragmentVM = this.i;
            if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.Q4) != null) {
                qLiveData2.removeObserver(this.p);
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.i;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.R4) != null) {
                qLiveData.removeObserver(this);
            }
        }
    }

    public C1384230m14(VideoViewHolderProducerParams params, InterfaceC1384240m15 interfaceC1384240m15) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = interfaceC1384240m15;
        View view = params.LIZ;
        this.c = view;
        this.d = view.getContext();
        this.g = params.LJIIIIZZ;
        this.k = new QUIManager();
        this.p = new AObjectS166S0100000_29(this, 162);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ik5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJFF(View view, boolean z) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageComponent isCleanMode open=");
        sb.append(z);
        sb.append(" aid=");
        Aweme aweme = this.f;
        String canonicalName = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" class=");
        InterfaceC1384240m15 interfaceC1384240m15 = this.b;
        if (interfaceC1384240m15 != null) {
            canonicalName = interfaceC1384240m15.getClass().getCanonicalName();
        }
        sb.append(canonicalName);
        C1384210m12.LJIIJ(StringBuilderCache.release(sb));
        InterfaceC1384240m15 interfaceC1384240m152 = this.b;
        if (interfaceC1384240m152 != null) {
            interfaceC1384240m152.LJI(new C967200bAR("is_clean_mode", new C1384260m17(view, z)));
        }
    }
}
