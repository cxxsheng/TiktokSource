package X;

import Y.ACListenerS44S0200000_32;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import Y.ASListenerS3S0101000_32;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.GiftTabTextView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0ssp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnClickListenerC1648200ssp extends LiveRecyclableWidget implements View.OnClickListener {
    public final C1647940ssP a;
    public RecyclerView b;
    public C1648210ssq c;
    public TextView d;
    public HSImageView e;
    public View f;
    public View g;
    public View h;
    public TextView i;
    public TextView j;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3535m;
    public boolean n;
    public InterfaceC1648280ssx p;
    public InterfaceC1647810ssC q;
    public boolean r;
    public boolean s;
    public final List<C1648240sst> k = new ArrayList();
    public final CompositeDisposable o = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1644670sn8.LJ(this);
        InterfaceC1648280ssx interfaceC1648280ssx = this.p;
        if (interfaceC1648280ssx != null) {
            interfaceC1648280ssx.onUnload();
        }
        this.o.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("gift_panel");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig() {
        /*
            r5 = this;
            android.widget.TextView r0 = r5.d
            r4 = 0
            if (r0 == 0) goto L41
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
        L9:
            boolean r0 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L3f
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
        Lf:
            X.0ssP r0 = r5.a
            r2 = 0
            if (r0 == 0) goto L3d
            boolean r1 = r0.c
            r0 = 1
            if (r1 != r0) goto L3d
        L19:
            boolean r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIILIIL(r0, r4)
            if (r0 == 0) goto L3a
            r2 = 8
            r0 = 1090519040(0x41000000, float:8.0)
        L23:
            int r1 = X.C1621630sBy.LIZJ(r0)
            android.view.View r0 = r5.g
            if (r0 == 0) goto L2e
            r0.setVisibility(r2)
        L2e:
            if (r3 == 0) goto L32
            r3.rightMargin = r1
        L32:
            android.widget.TextView r0 = r5.d
            if (r0 == 0) goto L39
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
        L39:
            return
        L3a:
            r0 = 1101004800(0x41a00000, float:20.0)
            goto L23
        L3d:
            r0 = 0
            goto L19
        L3f:
            r3 = r4
            goto Lf
        L41:
            r3 = r4
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1648200ssp.Ig():void");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        GiftContext giftContextLIZIZ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (((InterfaceC1647860ssH) C1644670sn8.LIZ().LIZLLL(InterfaceC1647860ssH.class)).LIZIZ() == 1 && ((InterfaceC1647860ssH) C1644670sn8.LIZ().LIZLLL(InterfaceC1647860ssH.class)).LJIIIZ() == 1) {
            return R.layout.__res_0x7f0d3809;
        }
        if ((this.dataCenter != null && GiftUtilsKt.LJIJI() && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.N.LIZ(giftContextLIZIZ, GiftContext.p2[46])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) || C1648180ssn.LIZ()) {
            return R.layout.__res_0x7f0d3809;
        }
        return R.layout.__res_0x7f0d3808;
    }

    public final void Lg() {
        long availableDiamonds;
        boolean z;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        } else {
            availableDiamonds = 0;
        }
        boolean zIsLogin = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin();
        if (((Boolean) C1646450sq0.LJIILJJIL.getValue(null, C1646450sq0.LIZ[13])).booleanValue() && !GiftUtilsKt.LJIILLIIL()) {
            z = true;
        } else {
            z = false;
        }
        if (availableDiamonds > 0 && zIsLogin && !z) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(C439460H4z.LIZ(availableDiamonds));
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.__res_0x7f061f91));
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setTextSize(1, 16.0f);
            }
            HSImageView hSImageView = this.e;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            Ig();
            C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
            GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
            Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
            ImageUtil.LJ(this.e, ((DiamondConfig) c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ())).LIZ, 0);
            return;
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            textView4.setText(C633220Olp.LIZ());
        }
        int iIntValue = ((Number) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_BOTTOM_RECHARGE_COLOR, Integer.valueOf(R.color.__res_0x7f061f92))).intValue();
        TextView textView5 = this.d;
        if (textView5 != null) {
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), iIntValue));
        }
        TextView textView6 = this.d;
        if (textView6 != null) {
            textView6.setTextSize(1, 14.0f);
        }
        HSImageView hSImageView2 = this.e;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(8);
        }
        Ig();
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0228, code lost:
    
        if (r7 != false) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0299 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTabSelected() {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1648200ssp.onTabSelected():void");
    }

    public ViewOnClickListenerC1648200ssp(C1647940ssP c1647940ssP) {
        this.a = c1647940ssP;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Jg(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1648200ssp.class.getName());
            Jg(this, view);
        }
    }

    public final boolean Kg(C1640920sh5 c1640920sh5) {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        View view = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        C1647940ssP c1647940ssP = this.a;
        boolean z2 = true;
        if (c1647940ssP != null && c1647940ssP.c) {
            z = true;
        } else {
            z = false;
        }
        if (GiftUtilsKt.LJIILIIL(z, c1640920sh5)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.i);
            arrayList.add(this.j);
            this.p = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).getCashExchangeDelegate(this.i, arrayList, this.j, new ALambdaS916S0100000_32(this, 452), 2, this.context);
            TextView textView = this.i;
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(12.0f);
            }
            z2 = false;
        } else {
            TextView textView2 = this.i;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.j;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(16.0f);
            }
        }
        View view2 = this.f;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        Ig();
        return z2;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (RecyclerView) findViewById(R.id.zu6);
        this.d = (TextView) findViewById(R.id.vkm);
        this.e = (HSImageView) findViewById(R.id.d3u);
        this.f = findViewById(R.id.deq);
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setHorizontalFadingEdgeEnabled(true);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setFadingEdgeLength(C1621630sBy.LIZJ(40.0f));
        }
        View viewFindViewById = findViewById(R.id.yyb);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.hp0);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.g = findViewById(R.id.vj1);
        this.h = findViewById(R.id.b5m);
        TextView textView = (TextView) findViewById(R.id.lp5);
        this.i = textView;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119959, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        }
        this.j = (TextView) findViewById(R.id.lp6);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ssq] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        View view;
        View view2;
        this.c = new RecyclerView.Adapter<C1648230sss>() { // from class: X.0ssq
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return ((ArrayList) this.a.k).size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                if (i == 0) {
                    return 0;
                }
                if (i == getItemCount() - 1) {
                    return 2;
                }
                return 1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws JSONException {
                Object second;
                int i2;
                C1648230sss liveGiftTabViewHolder = (C1648230sss) viewHolder;
                Intrinsics.checkNotNullParameter(liveGiftTabViewHolder, "liveGiftTabViewHolder");
                C1648240sst c1648240sst = (C1648240sst) ((ArrayList) this.a.k).get(i);
                if (c1648240sst == null) {
                    liveGiftTabViewHolder.getClass();
                    return;
                }
                liveGiftTabViewHolder.a.setGravity(48);
                liveGiftTabViewHolder.a.setText(c1648240sst.LIZ);
                Pair pair = (Pair) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_TAB_TEXT_COLOR, new Pair(Integer.valueOf(R.color.__res_0x7f061f94), Integer.valueOf(R.color.__res_0x7f061f93)));
                GiftTabTextView giftTabTextView = liveGiftTabViewHolder.a;
                Resources resources = liveGiftTabViewHolder.b.context.getResources();
                if (c1648240sst.LIZLLL) {
                    second = pair.getFirst();
                } else {
                    second = pair.getSecond();
                }
                giftTabTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, ((Number) second).intValue()));
                GiftTabTextView giftTabTextView2 = liveGiftTabViewHolder.a;
                boolean z = c1648240sst.LIZJ;
                View view3 = giftTabTextView2.c;
                int iLJIILL = 0;
                if (view3 != null) {
                    if (z) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view3.setVisibility(i2);
                }
                liveGiftTabViewHolder.a.setTextSize(14.0f);
                GiftTabTextView giftTabTextView3 = liveGiftTabViewHolder.a;
                Map<Integer, Integer> map = C1646480sq3.LIZ;
                giftTabTextView3.setIsNeedSort(Boolean.valueOf(C1646480sq3.LIZLLL(c1648240sst.LIZIZ)));
                GiftTabTextView giftTabTextView4 = liveGiftTabViewHolder.a;
                if (c1648240sst.LIZLLL) {
                    iLJIILL = C1648290ssy.LJIILL(c1648240sst.LIZIZ);
                }
                giftTabTextView4.setStatus(iLJIILL);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveGiftTabViewHolder.itemView, new ACListenerS44S0200000_32(c1648240sst, liveGiftTabViewHolder.b, 4));
                if (c1648240sst.LIZJ) {
                    C1640740sgn.LJI(c1648240sst.LIZIZ);
                }
                LiveAccessibilityHelper.LIZJ(liveGiftTabViewHolder.itemView, c1648240sst.LIZ, c1648240sst.LIZLLL, true);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
                ViewGroup.LayoutParams layoutParams;
                ConstraintLayout.LayoutParams layoutParams2;
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewInflate = LayoutInflater.from(this.a.context).inflate(R.layout.__res_0x7f0d3c23, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j19);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                } else {
                    layoutParams2 = null;
                }
                int i2 = 0;
                if (layoutParams2 != null) {
                    boolean z = true;
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                LLLLIL(layoutParams2, C1621630sBy.LIZJ(50.0f), C1621630sBy.LIZJ(25.0f));
                            }
                        } else {
                            LLLLIL(layoutParams2, C1621630sBy.LIZJ(18.0f), C1621630sBy.LIZJ(16.0f));
                        }
                    } else {
                        int iLIZJ = C1621630sBy.LIZJ(16.0f);
                        int iLIZJ2 = C1621630sBy.LIZJ(12.0f);
                        C1647940ssP c1647940ssP = this.a.a;
                        if (c1647940ssP == null || !c1647940ssP.c) {
                            z = false;
                        }
                        if (GiftUtilsKt.LJIILIIL(z, null)) {
                            iLIZJ = iLIZJ2;
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iLIZJ;
                        layoutParams2.setMarginStart(iLIZJ);
                        LLLLIL(layoutParams2, C1621630sBy.LIZJ(18.0f), C1621630sBy.LIZJ(16.0f));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                }
                ViewOnClickListenerC1648200ssp viewOnClickListenerC1648200ssp = this.a;
                if (viewOnClickListenerC1648200ssp.r && !viewOnClickListenerC1648200ssp.s) {
                    i2 = 8;
                }
                viewInflate.setVisibility(i2);
                ViewOnClickListenerC1648200ssp viewOnClickListenerC1648200ssp2 = this.a;
                Intrinsics.checkNotNull(viewInflate);
                return new C1648230sss(viewOnClickListenerC1648200ssp2, viewInflate);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LLLLIL(androidx.constraintlayout.widget.ConstraintLayout.LayoutParams r3, int r4, int r5) {
                /*
                    r2 = this;
                    X.0ssp r0 = r2.a
                    X.0ssP r0 = r0.a
                    if (r0 == 0) goto L19
                    boolean r0 = r0.c
                    r1 = 1
                    if (r0 != r1) goto L19
                Lb:
                    r0 = 0
                    boolean r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIILIIL(r1, r0)
                    if (r0 == 0) goto L13
                    r4 = r5
                L13:
                    r3.rightMargin = r4
                    r3.setMarginEnd(r4)
                    return
                L19:
                    r1 = 0
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1648210ssq.LLLLIL(androidx.constraintlayout.widget.ConstraintLayout$LayoutParams, int, int):void");
            }
        };
        RecyclerView recyclerView = this.b;
        boolean z = false;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(16);
            recyclerView.setAdapter(this.c);
            recyclerView.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        }
        View view3 = this.contentView;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: X.04eu
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1193304eu.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1193304eu viewOnClickListenerC1193304eu, View view4) {
                    String simpleName;
                    viewOnClickListenerC1193304eu.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1193304eu.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.pa.v.v2.LiveGiftBottomWidgetKt$onLoad$2", "com_bytedance_android_livesdk_gift_vs_panel_view_v2_LiveGiftBottomWidgetKt$onLoad$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (!((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue() && (view2 = this.h) != null) {
            view2.setVisibility(8);
        }
        Lg();
        C1644670sn8.LIZLLL("GiftListViewModel", this, new AObjectS169S0100000_32(this, 48), true);
        C1644670sn8.LIZLLL("GiftTabViewModel", this, new AObjectS169S0100000_32(this, 48), true);
        C1644670sn8.LIZLLL("GiftDialogViewModel", this, new AObjectS169S0100000_32(this, 48), true);
        CompositeDisposable compositeDisposable = this.o;
        Observable<Long> observableObserveWallet = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().observeWallet();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableObserveWallet.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 454), 249), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(150), 249)));
        View view4 = this.f;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, this);
        }
        isScreenPortrait();
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS3S0101000_32(this, 1));
        }
        if (C1649330sue.LJJ()) {
            this.f3535m = true;
        }
        if (GiftUtilsKt.LJIILLIIL() && (view = this.h) != null) {
            view.setVisibility(8);
        }
        if (this.i != null && this.j != null) {
            C1647940ssP c1647940ssP = this.a;
            if (c1647940ssP != null && c1647940ssP.c) {
                z = true;
            }
            if (GiftUtilsKt.LJIIL(z) == 2 && Kg(null)) {
                this.o.add(((C17PT) C658270Pl8.LIZ(C17PT.class)).cb1().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 453), 249), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(149), 249)));
            }
        }
    }

    public static void Jg(ViewOnClickListenerC1648200ssp viewOnClickListenerC1648200ssp, View v) {
        viewOnClickListenerC1648200ssp.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R.id.deq) {
            C1644670sn8.LJFF(new C1648410stA(null, true));
            C1645650soi.LJJJJL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1648200ssp.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.pa.v.v2.LiveGiftBottomWidgetKt", "com_bytedance_android_livesdk_gift_vs_panel_view_v2_LiveGiftBottomWidgetKt_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
