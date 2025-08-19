package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS167S0100000_30;
import Y.ASListenerS9S0200000_29;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.view.tab.TabSelectorView;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.LiveOpenFeaturePanelViewModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS1015S0100000_30;
import kotlin.jvm.internal.ALambdaS204S0101000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS80S0201000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o4Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463270o4Y extends AbstractC1462600o3T {
    public static final /* synthetic */ int E = 0;
    public final C1463350o4g A;
    public final HashMap<Integer, C1463350o4g> B;
    public int C;
    public AbsOpenFeaturePanelViewModel D;
    public int c;
    public C1463160o4N d;
    public ViewPager e;
    public LivePagerSlidingTabStrip f;
    public TabSelectorView g;
    public C849740XEz h;
    public RecyclerView j;
    public boolean k;
    public AppBarLayout l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f3376m;
    public LinearLayout n;
    public LivePagerSlidingTabStrip o;
    public RecyclerView p;
    public ViewPager q;
    public HSImageView r;
    public LiveDoubleColorBallAnimationView s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f3377t;
    public TextView u;
    public TextView v;
    public TextView w;
    public ImageView x;
    public ImageView y;
    public TextView z;

    @Override // X.AbstractC1462600o3T, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcastgame/openplatform/feature_panel/view/in_live/v3/LiveOpenFeatureChooseListFragmentV3";
    }

    @Override // X.AbstractC1462600o3T, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveOpenFeatureChooseListFragmentV3";
    }

    @Override // X.AbstractC1462600o3T
    public final void onPanelShow() {
        this.k = true;
    }

    public final void zV() {
        C849740XEz c849740XEz = this.h;
        if (c849740XEz != null) {
            c849740XEz.a = new ArrayList();
        }
        C849740XEz c849740XEz2 = this.h;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
    }

    public C1463270o4Y() {
        Intrinsics.checkNotNullExpressionValue(SharedPrefHelper.LIZIZ(C1621630sBy.LJI()), "from(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel_mount_miniapp_did_key:");
        sb.append(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("miniapp_auto_open_memory_uid_key:");
        sb2.append(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("miniapp_close_memory_did_key:");
        sb3.append(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId());
        StringBuilderCache.release(sb3);
        this.k = true;
        this.A = new C1463350o4g(-1, -1);
        this.B = new HashMap<>();
        this.C = -1;
    }

    public final void BV(boolean z) {
        int i;
        LinearLayout linearLayout = this.f3377t;
        int i2 = 0;
        if (linearLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.s;
        if (liveDoubleColorBallAnimationView != null) {
            if (!z) {
                i2 = 8;
            }
            liveDoubleColorBallAnimationView.setVisibility(i2);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.D = C1463100o4H.LIZ(this);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource("interaction_button");
        }
    }

    public final void AV(boolean z) {
        ViewParent parent;
        Object layoutParams;
        LinearLayout linearLayout = this.f3376m;
        AppBarLayout.LayoutParams layoutParams2 = null;
        if (linearLayout != null) {
            parent = linearLayout.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof AppBarLayout) {
            LinearLayout linearLayout2 = this.f3376m;
            if (linearLayout2 != null) {
                layoutParams = linearLayout2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof AppBarLayout.LayoutParams) {
                layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
            }
            if (z) {
                if (layoutParams2 != null) {
                    layoutParams2.setScrollFlags(1);
                }
            } else {
                if (layoutParams2 == null) {
                    return;
                }
                layoutParams2.setScrollFlags(0);
            }
        }
    }

    public final void wV(boolean z) {
        C1463160o4N c1463160o4N;
        ArrayList<C1463200o4R> arrayList;
        int currentItem;
        if (!z && (c1463160o4N = this.d) != null && (arrayList = c1463160o4N.f) != null) {
            ViewPager viewPager = this.e;
            if (viewPager != null) {
                currentItem = viewPager.getCurrentItem();
            } else {
                currentItem = 0;
            }
            C1463200o4R c1463200o4R = arrayList.get(currentItem);
            if (c1463200o4R != null) {
                C1462430o3C.LIZLLL(c1463200o4R.LIZIZ);
            }
        }
    }

    public final void FV(int i, View view) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(180);
        }
        if (i != 0) {
            if (layoutParams2 != null) {
                layoutParams2.height = (int) UtilityKotlinExtentionsKt.LJIIIZ(i);
            } else {
                return;
            }
        } else if (layoutParams2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0o4b] */
    public final void uV(final C1463200o4R c1463200o4R, final int i) {
        C261090A4y c261090A4y = c1463200o4R.LIZJ;
        if (c261090A4y != null) {
            TabSelectorView tabSelectorView = this.g;
            if (tabSelectorView != 0) {
                tabSelectorView.LIZ(c261090A4y, new InterfaceC1366420lYL() { // from class: X.0o4b
                    @Override // X.InterfaceC1366420lYL
                    public final void LIZ(String selectValue) {
                        Intrinsics.checkNotNullParameter(selectValue, "selectValue");
                        C1463160o4N c1463160o4N = this.LIZ.d;
                        if (c1463160o4N != null) {
                            c1463160o4N.LJJ(i);
                        }
                        String tabName = c1463200o4R.LIZIZ;
                        Intrinsics.checkNotNullParameter(tabName, "tabName");
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_select_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_name", tabName), TuplesKt.to("select_type", selectValue), TuplesKt.to("show_tab", tabName)), Room.class);
                    }
                });
            }
            TabSelectorView tabSelectorView2 = this.g;
            if (tabSelectorView2 != null) {
                UtilityKotlinExtentionsKt.LJIJJLI(tabSelectorView2, true);
            }
            C1463160o4N c1463160o4N = this.d;
            if (c1463160o4N != null) {
                c1463160o4N.LJJ(i);
                return;
            }
            return;
        }
        TabSelectorView tabSelectorView3 = this.g;
        if (tabSelectorView3 != null) {
            tabSelectorView3.LIZ(null, null);
        }
        TabSelectorView tabSelectorView4 = this.g;
        if (tabSelectorView4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJJLI(tabSelectorView4, false);
    }

    public final void xV(int i, LinearLayoutManager linearLayoutManager) {
        C1463350o4g c1463350o4g;
        ViewPager viewPager;
        if (this.B.size() != 0 && i < this.B.size() && i >= 0 && (c1463350o4g = this.B.get(Integer.valueOf(i))) != null && (viewPager = this.e) != null && viewPager.getCurrentItem() == i) {
            vV(linearLayoutManager, c1463350o4g, new ALambdaS80S0201000_30(c1463350o4g, this, i, 1), new ALambdaS204S0101000_30(this, i, 1));
            this.C = i;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        final InterfaceC1463240o4V interfaceC1463240o4VYk1;
        InterfaceC1463240o4V interfaceC1463240o4VYk12;
        InterfaceC1463120o4J interfaceC1463120o4JBl1;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<C1463150o4M> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData<List<Object>> nextLiveData5;
        NextLiveData<Boolean> nextLiveData6;
        NextLiveData<Boolean> nextLiveData7;
        final InterfaceC1463240o4V interfaceC1463240o4VYk13;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.C = -1;
        this.k = true;
        this.l = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a1s);
        this.f3376m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a1t);
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hvb);
        this.o = (LivePagerSlidingTabStrip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ib__res_0x7f0a39e2);
        this.p = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icb);
        this.q = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ich);
        this.r = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lm5);
        this.s = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pw5);
        this.f3377t = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.py2);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r3__res_0x7f0a775c);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v6n);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3pv_res_0x7f0ac0dc);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i6p);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.search_btn);
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.txt_title);
        ImageView imageView = this.x;
        if (imageView != null) {
            UtilityKotlinExtentionsKt.LJIJJLI(imageView, false);
        }
        ImageView imageView2 = this.y;
        if (imageView2 != null) {
            UtilityKotlinExtentionsKt.LJIJJLI(imageView2, true);
        }
        ImageView imageView3 = this.y;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS43S0100000_6(this, 95));
        }
        TextView textView = this.z;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11a8ac);
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icb);
        this.j = recyclerView;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
        }
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(getContext(), 5);
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(sSGridLayoutManager);
        }
        sSGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0o4C
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                Object obj;
                NextLiveData<List<Object>> nextLiveData8;
                List<Object> value;
                AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.LIZ.D;
                if (absOpenFeaturePanelViewModel != null && (nextLiveData8 = absOpenFeaturePanelViewModel.k) != null && (value = nextLiveData8.getValue()) != null) {
                    obj = value.get(i);
                } else {
                    obj = null;
                }
                if ((obj instanceof C1460360nzr) || (obj instanceof C1463030o4A)) {
                    return 5;
                }
                return 1;
            }
        });
        C849740XEz c849740XEz = new C849740XEz();
        this.h = c849740XEz;
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.D;
        InterfaceC1463240o4V interfaceC1463240o4V = null;
        if (absOpenFeaturePanelViewModel != null) {
            interfaceC1463240o4VYk1 = absOpenFeaturePanelViewModel.Yk1();
        } else {
            interfaceC1463240o4VYk1 = null;
        }
        if (!(interfaceC1463240o4VYk1 instanceof InterfaceC1462830o3q)) {
            interfaceC1463240o4VYk1 = null;
        }
        c849740XEz.LLLLJI(C1462500o3J.class, new C0XF0<C1462500o3J, C1462900o3x>(interfaceC1463240o4VYk1) { // from class: X.0o3t
            public final InterfaceC1462830o3q b;

            {
                this.b = interfaceC1463240o4VYk1;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fe1, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1462900o3x(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1462500o3J c1462500o3J) {
                C1462900o3x holder = (C1462900o3x) viewHolder;
                C1462500o3J item = c1462500o3J;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.c.setText(item.LJIIIIZZ(true));
                GenericDraweeHierarchy hierarchy = holder.b.getHierarchy();
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
                holder.b.setActualImageResource(item.f6380m);
                hierarchy.setPlaceholderImage(item.f6380m);
                hierarchy.setFailureImage(item.f6380m);
                holder.b.setHierarchy(hierarchy);
                if ((!item.i.isEmpty()) && item.i.get(0).length() > 0) {
                    HSImageView hSImageView = holder.b;
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    pipelineDraweeControllerBuilder.setUri(Uri.parse(item.i.get(0)));
                    hSImageView.setController(pipelineDraweeControllerBuilder.build());
                }
                float f = 1.0f;
                if (item.LJIIIZ()) {
                    holder.b.setAlpha(0.64f);
                    holder.c.setAlpha(0.64f);
                    holder.d.setAlpha(0.0f);
                } else {
                    holder.b.setAlpha(1.0f);
                    holder.c.setAlpha(1.0f);
                    holder.d.setAlpha(1.0f);
                }
                View view2 = holder.e;
                if (C1462910o3y.LIZ[item.b.ordinal()] == 1) {
                    f = 0.5f;
                }
                view2.setAlpha(f);
                if (item.LJIIJ()) {
                    UtilityKotlinExtentionsKt.LJIJJLI(holder.d, true);
                    String strLJII = item.LJII();
                    if (strLJII != null && strLJII.length() > 0) {
                        ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LJFF(strLJII);
                    }
                } else {
                    UtilityKotlinExtentionsKt.LJIJJLI(holder.d, false);
                }
                InterfaceC1462830o3q interfaceC1462830o3q = holder.a;
                if (interfaceC1462830o3q != null) {
                    View itemView = holder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    interfaceC1462830o3q.LIZJ(itemView, item, holder.getPosition());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.e, new ACListenerS18S0200000_4(holder, item, 354));
            }
        });
        C849740XEz c849740XEz2 = this.h;
        if (c849740XEz2 != null) {
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel2 = this.D;
            if (absOpenFeaturePanelViewModel2 != null) {
                interfaceC1463240o4VYk13 = absOpenFeaturePanelViewModel2.Yk1();
            } else {
                interfaceC1463240o4VYk13 = null;
            }
            if (!(interfaceC1463240o4VYk13 instanceof InterfaceC1462830o3q)) {
                interfaceC1463240o4VYk13 = null;
            }
            c849740XEz2.LLLLJI(C1463030o4A.class, new C0XF0<C1463030o4A, C1463020o49>(interfaceC1463240o4VYk13) { // from class: X.0o46
                public final InterfaceC1462830o3q b;

                {
                    this.b = interfaceC1463240o4VYk13;
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    final C1367705Gu c1367705Gu = new C1367705Gu(context, new C1462850o3s(CollectionsKt__CollectionsKt.emptyList(), this.b));
                    return new RecyclerView.ViewHolder(c1367705Gu) { // from class: X.0o49
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c1367705Gu);
                            Intrinsics.checkNotNullParameter(c1367705Gu, "itemView");
                        }
                    };
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder holder, C1463030o4A c1463030o4A) {
                    C1367705Gu c1367705Gu;
                    C1463030o4A recentUsedGroupList = c1463030o4A;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(recentUsedGroupList, "recentUsedGroupList");
                    View view2 = holder.itemView;
                    if ((view2 instanceof C1367705Gu) && (c1367705Gu = (C1367705Gu) view2) != null) {
                        List<C1462500o3J> list = recentUsedGroupList.LIZ;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (((C1462500o3J) obj).y) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list) {
                            if (!((C1462500o3J) obj2).y) {
                                arrayList2.add(obj2);
                            }
                        }
                        List<C1462500o3J> itemList = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
                        Intrinsics.checkNotNullParameter(itemList, "itemList");
                        C1462850o3s c1462850o3s = c1367705Gu.a;
                        c1462850o3s.getClass();
                        c1462850o3s.a = itemList;
                        RecyclerView.Adapter adapter = c1367705Gu.getAdapter();
                        if (adapter != null) {
                            adapter.notifyDataSetChanged();
                        }
                    }
                }
            });
        }
        C849740XEz c849740XEz3 = this.h;
        if (c849740XEz3 != null) {
            c849740XEz3.LLLLJI(C1460360nzr.class, new C1460350nzq());
        }
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.h);
        }
        RecyclerView recyclerView4 = this.j;
        if (recyclerView4 != null) {
            UtilityKotlinExtentionsKt.LJIJJLI(recyclerView4, true);
        }
        RecyclerView recyclerView5 = this.j;
        if (recyclerView5 != null) {
            recyclerView5.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0o45
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Object obj;
                    List<?> list;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view2, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    C849740XEz c849740XEz4 = this.a.h;
                    if (c849740XEz4 != null && (list = c849740XEz4.a) != null) {
                        obj = list.get(childAdapterPosition);
                    } else {
                        obj = null;
                    }
                    int iLIZJ = C1621630sBy.LIZJ(16.0f);
                    if (obj instanceof C1462500o3J) {
                        int i = ((C1462500o3J) obj).E;
                        if (i != 0) {
                            if (i == 4) {
                                outRect.right = iLIZJ;
                                return;
                            }
                            return;
                        }
                        outRect.left = iLIZJ;
                    }
                }
            });
            recyclerView5.addOnScrollListener(new ASListenerS9S0200000_29(AFLambdaS328S0000000_30.get$arr$(238), new ALambdaS555S0200000_30(this, sSGridLayoutManager, 53), 1));
        }
        this.e = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ich);
        this.f = (LivePagerSlidingTabStrip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ib__res_0x7f0a39e2);
        this.g = (TabSelectorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zvq);
        LivePagerSlidingTabStrip livePagerSlidingTabStrip = this.f;
        if (livePagerSlidingTabStrip != null) {
            livePagerSlidingTabStrip.setTextSelectedStyle(1);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip2 = this.f;
        if (livePagerSlidingTabStrip2 != null) {
            livePagerSlidingTabStrip2.setTypeface(null, 1);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip3 = this.f;
        if (livePagerSlidingTabStrip3 != null) {
            livePagerSlidingTabStrip3.setTextSize(C1621630sBy.LIZJ(15.0f));
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1428230nA2[]{new C1428210nA0(), new C1428240nA3()});
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel3 = this.D;
        if (absOpenFeaturePanelViewModel3 != null) {
            interfaceC1463240o4VYk12 = absOpenFeaturePanelViewModel3.Yk1();
        } else {
            interfaceC1463240o4VYk12 = null;
        }
        if (interfaceC1463240o4VYk12 instanceof InterfaceC1462830o3q) {
            interfaceC1463240o4V = interfaceC1463240o4VYk12;
        }
        C1463160o4N c1463160o4N = new C1463160o4N(interfaceC1463240o4V, this.f, this.e, listListOf);
        this.d = c1463160o4N;
        ViewPager viewPager = this.e;
        if (viewPager != null) {
            viewPager.setAdapter(c1463160o4N);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip4 = this.f;
        if (livePagerSlidingTabStrip4 != null) {
            livePagerSlidingTabStrip4.setTabClickListener(new LivePagerSlidingTabStrip.OnTabClickListener() { // from class: X.0o4k
                @Override // com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip.OnTabClickListener
                public final void onClick(int i) {
                    this.LIZ.k = false;
                }
            });
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip5 = this.f;
        if (livePagerSlidingTabStrip5 != null) {
            livePagerSlidingTabStrip5.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0o4Z
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    int currentItem;
                    LinearLayoutManager linearLayoutManager;
                    Map<Integer, WeakReference<RecyclerView>> map;
                    RecyclerView recyclerView6;
                    if (i == 0) {
                        Set<Map.Entry<Integer, C1463350o4g>> setEntrySet = this.a.B.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            ((C1463350o4g) entry.getValue()).LIZ = -1;
                            ((C1463350o4g) entry.getValue()).LIZIZ = -1;
                        }
                        ViewPager viewPager2 = this.a.e;
                        if (viewPager2 != null) {
                            currentItem = viewPager2.getCurrentItem();
                        } else {
                            currentItem = 0;
                        }
                        C1463160o4N c1463160o4N2 = this.a.d;
                        RecyclerView.LayoutManager layoutManager = null;
                        if (c1463160o4N2 != null && (map = c1463160o4N2.g) != null) {
                            Reference reference = (Reference) ((LinkedHashMap) map).get(Integer.valueOf(currentItem));
                            if (reference != null && (recyclerView6 = (RecyclerView) reference.get()) != null) {
                                layoutManager = recyclerView6.getLayoutManager();
                            }
                        }
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            this.a.xV(currentItem, linearLayoutManager);
                        }
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    NextLiveData<C1463150o4M> nextLiveData8;
                    C1463150o4M value;
                    LinearLayout tabsContainer;
                    int i2;
                    KeyEvent.Callback childAt;
                    ArrayList<C1463200o4R> arrayList;
                    C1463160o4N c1463160o4N2;
                    ArrayList<C1463200o4R> arrayList2;
                    C1463200o4R c1463200o4R;
                    AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel4;
                    C1424180n3V c1424180n3V = C1424180n3V.LIZ;
                    if (c1424180n3V.getValue().LIZIZ() && (absOpenFeaturePanelViewModel4 = this.a.D) != null) {
                        absOpenFeaturePanelViewModel4.n.setValue(Integer.valueOf(i));
                    }
                    C1463270o4Y c1463270o4Y = this.a;
                    C1463160o4N c1463160o4N3 = c1463270o4Y.d;
                    if (c1463160o4N3 != null && (arrayList = c1463160o4N3.f) != null) {
                        if (i >= 0 && i < arrayList.size()) {
                            C1462430o3C.LJ(arrayList.get(i).LIZIZ);
                            if (c1424180n3V.getValue().LIZIZ() && (c1463160o4N2 = c1463270o4Y.d) != null && (arrayList2 = c1463160o4N2.f) != null && (c1463200o4R = arrayList2.get(i)) != null && c1463200o4R.LIZ == 6) {
                                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_tabshow", new LinkedHashMap(), Room.class);
                            }
                        }
                        C1463200o4R c1463200o4R2 = arrayList.get(i);
                        Intrinsics.checkNotNullExpressionValue(c1463200o4R2, "get(...)");
                        c1463270o4Y.uV(c1463200o4R2, i);
                    }
                    LivePagerSlidingTabStrip livePagerSlidingTabStrip6 = this.a.o;
                    if (livePagerSlidingTabStrip6 != null && (tabsContainer = livePagerSlidingTabStrip6.getTabsContainer()) != null) {
                        int childCount = tabsContainer.getChildCount();
                        for (int i3 = 0; i3 < childCount; i3++) {
                            if (i3 == i) {
                                i2 = R.color.__res_0x7f062148;
                            } else {
                                i2 = R.color.__res_0x7f06214b;
                            }
                            int iLJ = C1621630sBy.LJ(i2);
                            if (tabsContainer != null) {
                                childAt = tabsContainer.getChildAt(i3);
                            } else {
                                childAt = null;
                            }
                            if (childAt instanceof InterfaceC1463250o4W) {
                                ((InterfaceC1463250o4W) childAt).setColor(iLJ);
                            }
                        }
                    }
                    AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel5 = this.a.D;
                    if (absOpenFeaturePanelViewModel5 != null && (nextLiveData8 = absOpenFeaturePanelViewModel5.l) != null && (value = nextLiveData8.getValue()) != null) {
                        this.a.wV(value.LJFF);
                    }
                }
            });
        }
        C1463160o4N c1463160o4N2 = this.d;
        if (c1463160o4N2 != null) {
            c1463160o4N2.h = new ALambdaS1015S0100000_30(this, 9);
        }
        AppBarLayout appBarLayout = this.l;
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0o4d
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    boolean z;
                    LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel;
                    LinearLayoutManager linearLayoutManager;
                    LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel2;
                    C1463270o4Y c1463270o4Y = this.a;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1463270o4Y.getClass();
                    RecyclerView.LayoutManager layoutManager = null;
                    if (i < c1463270o4Y.c) {
                        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel4 = c1463270o4Y.D;
                        if ((absOpenFeaturePanelViewModel4 instanceof LiveOpenFeaturePanelViewModel) && (liveOpenFeaturePanelViewModel2 = (LiveOpenFeaturePanelViewModel) absOpenFeaturePanelViewModel4) != null) {
                            liveOpenFeaturePanelViewModel2.E = true;
                        }
                    } else {
                        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel5 = c1463270o4Y.D;
                        if ((absOpenFeaturePanelViewModel5 instanceof LiveOpenFeaturePanelViewModel) && (liveOpenFeaturePanelViewModel = (LiveOpenFeaturePanelViewModel) absOpenFeaturePanelViewModel5) != null) {
                            liveOpenFeaturePanelViewModel.E = true ^ z;
                        }
                    }
                    RecyclerView recyclerView6 = c1463270o4Y.j;
                    if (recyclerView6 != null) {
                        layoutManager = recyclerView6.getLayoutManager();
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        C1463270o4Y c1463270o4Y2 = this.a;
                        if (Math.abs(i - c1463270o4Y2.c) >= 70) {
                            C1463270o4Y.vV(linearLayoutManager, c1463270o4Y2.A, new ALambdaS914S0100000_30(c1463270o4Y2, 693), new ALambdaS967S0100000_30(c1463270o4Y2, 68));
                        }
                    }
                    this.a.c = i;
                }
            });
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel4 = this.D;
        if (absOpenFeaturePanelViewModel4 != null && (nextLiveData7 = absOpenFeaturePanelViewModel4.o) != null) {
            nextLiveData7.observe(this, new AObjectS167S0100000_30(this, 41));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel5 = this.D;
        if (absOpenFeaturePanelViewModel5 != null && (nextLiveData6 = absOpenFeaturePanelViewModel5.p) != null) {
            nextLiveData6.observe(this, new AObjectS167S0100000_30(this, 42));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel6 = this.D;
        if (absOpenFeaturePanelViewModel6 != null && (nextLiveData5 = absOpenFeaturePanelViewModel6.k) != null) {
            nextLiveData5.observe(this, new AObjectS167S0100000_30(this, 43));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel7 = this.D;
        if (absOpenFeaturePanelViewModel7 != null && (nextLiveData4 = absOpenFeaturePanelViewModel7.j) != null) {
            nextLiveData4.observe(this, new AObjectS167S0100000_30(this, 44));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel8 = this.D;
        if (absOpenFeaturePanelViewModel8 != null && (nextLiveData3 = absOpenFeaturePanelViewModel8.l) != null) {
            nextLiveData3.observe(this, new AObjectS167S0100000_30(this, 45));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel9 = this.D;
        if (absOpenFeaturePanelViewModel9 != null && (nextLiveData2 = absOpenFeaturePanelViewModel9.q) != null) {
            nextLiveData2.observe(this, new AObjectS167S0100000_30(this, 46));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel10 = this.D;
        if (absOpenFeaturePanelViewModel10 != null && (nextLiveData = absOpenFeaturePanelViewModel10.r) != null) {
            nextLiveData.observe(this, new AObjectS167S0100000_30(this, 47));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel11 = this.D;
        if (absOpenFeaturePanelViewModel11 != null && (interfaceC1463120o4JBl1 = absOpenFeaturePanelViewModel11.bl1()) != null) {
            interfaceC1463120o4JBl1.LJII();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fda, viewGroup, false);
    }

    public static C1463350o4g CV(int i, int i2, LinearLayoutManager linearLayoutManager) {
        while (i < i2) {
            if (C0WTT.LIZ(linearLayoutManager.getOrientation(), linearLayoutManager.findViewByPosition(i))) {
                break;
            }
            i++;
        }
        while (i2 > i) {
            if (C0WTT.LIZ(linearLayoutManager.getOrientation(), linearLayoutManager.findViewByPosition(i2))) {
                break;
            }
            i2--;
        }
        return new C1463350o4g(i, i2);
    }

    public final void EV(int i, int i2, View view) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (view != null) {
            layoutParams3 = view.getLayoutParams();
        }
        if (!(layoutParams3 instanceof LinearLayout.LayoutParams)) {
            KtExtensionKt.LIZJ("OpenFeatureChooseListFragment中当前view不在LinearLayout中，会引起布局UI不对");
        }
        if (layoutParams2 != null) {
            layoutParams2.topMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(i);
        }
        if (i2 > 0) {
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(i2);
            } else {
                return;
            }
        } else if (layoutParams2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
    }

    public static void vV(LinearLayoutManager linearLayoutManager, C1463350o4g c1463350o4g, Function1 function1, Function2 function2) {
        Object obj;
        int iMax;
        int iMin;
        C1463350o4g c1463350o4gCV = CV(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition(), linearLayoutManager);
        int i = c1463350o4g.LIZ;
        if (i == -1 && c1463350o4g.LIZIZ == -1) {
            iMax = c1463350o4gCV.LIZ;
            iMin = c1463350o4gCV.LIZIZ;
        } else {
            int i2 = c1463350o4gCV.LIZ;
            int i3 = c1463350o4gCV.LIZIZ;
            int i4 = (i2 + i3) / 2;
            int i5 = c1463350o4g.LIZIZ;
            if (i4 > (i + i5) / 2) {
                obj = new AbstractC1463370o4i() { // from class: X.0o4q
                };
            } else if ((i2 + i3) / 2 < (i + i5) / 2) {
                obj = new AbstractC1463370o4i() { // from class: X.0o4o
                };
            } else {
                obj = new AbstractC1463370o4i() { // from class: X.0o4p
                };
            }
            if (Intrinsics.areEqual(obj, new AbstractC1463370o4i() { // from class: X.0o4o
            })) {
                iMax = c1463350o4gCV.LIZ;
                iMin = Math.min(c1463350o4gCV.LIZIZ, c1463350o4g.LIZ - 1);
            } else if (Intrinsics.areEqual(obj, new AbstractC1463370o4i() { // from class: X.0o4q
            })) {
                iMax = Math.max(c1463350o4g.LIZIZ + 1, c1463350o4gCV.LIZ);
                iMin = c1463350o4gCV.LIZIZ;
            } else if (Intrinsics.areEqual(obj, new AbstractC1463370o4i() { // from class: X.0o4p
            })) {
                iMax = c1463350o4gCV.LIZ;
                iMin = c1463350o4gCV.LIZIZ;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (iMax >= 0 && iMin >= 0 && iMax <= iMin) {
            C1463350o4g c1463350o4gCV2 = CV(iMax, iMin, linearLayoutManager);
            function2.invoke(Integer.valueOf(c1463350o4gCV2.LIZ), Integer.valueOf(c1463350o4gCV2.LIZIZ));
        }
        function1.invoke(c1463350o4gCV);
    }
}
