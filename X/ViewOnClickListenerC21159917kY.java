package X;

import Y.ADListenerS723S0100000_43;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.ai.api.model.RechargeFeatureData;
import com.bytedance.android.live.recharge.CustomRechargeDialogFragment;
import com.bytedance.android.live.recharge.RechargeDialogFragmentV2;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.panel.aio.CustomPanelMode;
import com.bytedance.android.live.recharge.panel.aio.OneStepPayInfo;
import com.bytedance.android.live.recharge.panel.aio.PanelMode;
import com.bytedance.android.live.recharge.panel.aio.PanelProperties;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem;
import com.bytedance.android.live.recharge.platform.core.scope.RechargePanelScope;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class ViewOnClickListenerC21159917kY extends AbstractC21160417kd implements View.OnClickListener, InterfaceC21162917l2 {
    public ViewPager i;
    public C21162217kv j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4440m;
    public AbstractC21156117jw n;
    public int o;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40a2;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.k = false;
        this.l = false;
        this.f4440m = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uh() {
        boolean z;
        Object obj;
        String str;
        Object obj2;
        String strLIZLLL;
        InterfaceC1640640sgd interfaceC1640640sgd;
        if (this.k && this.l) {
            InterfaceC1605870rmY interfaceC1605870rmYLIZ = C1640490sgO.LIZ();
            if (interfaceC1605870rmYLIZ != null && (interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1640640sgd.class)) != null && interfaceC1640640sgd.wh()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C21155417jp.LJIILJJIL(interfaceC1605870rmYLIZ, "recharge_show", "", "official", "", Integer.valueOf(Ig()), null, this.h);
                return;
            }
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("is_first_recharge", String.valueOf(Ig()));
            Gson gson = new Gson();
            long jLongValue = ((Number) this.f.LJIILJJIL.c).longValue();
            Iterable iterable = (Iterable) this.f.LJIIJ.c;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((AbstractC21156117jw) it.next()).LJI()));
            }
            pairArr[1] = TuplesKt.to("recharge_feats", GsonProtectorUtils.toJson(gson, new RechargeFeatureData(jLongValue, arrayList)));
            boolean zLIZJ = this.f.LIZJ();
            String str2 = ProfileManager.VERSION;
            if (!zLIZJ) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[2] = TuplesKt.to("is_include_discount_package", obj);
            if (C21160317kc.LJ(C21163017l3.LIZIZ()).LJJIIJZLJL()) {
                str = "first_recharge";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            pairArr[3] = TuplesKt.to("panel_type", str);
            if (!((Boolean) this.a.f.LJIJJ.c).booleanValue()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[4] = TuplesKt.to("is_integration_recharge", obj2);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            HashMap map = new HashMap();
            C21155417jp.LIZIZ(map, this.a.n, C17QG.class, C1758290vkO.class);
            JsonObject jsonObject = new JsonObject();
            for (AbstractC21156117jw abstractC21156117jw : (Iterable) this.a.f.LJIIJ.c) {
                String strValueOf = String.valueOf(abstractC21156117jw.LJI());
                IPanelExtraInfo iPanelExtraInfoLIZJ = C21175917n8.LIZJ(abstractC21156117jw);
                if (iPanelExtraInfoLIZJ == null || (strLIZLLL = iPanelExtraInfoLIZJ.getDiamondDesc()) == null) {
                    strLIZLLL = abstractC21156117jw.LIZLLL();
                }
                jsonObject.addProperty(strValueOf, strLIZLLL);
            }
            mapMutableMapOf.put("badge_map", jsonObject.toString());
            mapMutableMapOf.putAll(map);
            mapMutableMapOf.putAll(this.a.fl1("livesdk_recharge_show"));
            if (!((Boolean) this.a.f.LJJII.c).booleanValue()) {
                str2 = "0";
            }
            mapMutableMapOf.put("is_diamond_cache", str2);
            C21155417jp.LJFF("livesdk_recharge_show", "", "official", "", mapMutableMapOf, this.h);
            C21066117Pc c21066117Pc = C21066017Pb.LIZ;
            C21066017Pb.LIZ(RechargeTraceStep.STEP_DEALS_LOADED, mapMutableMapOf);
        }
    }

    @Override // X.AbstractC21160417kd
    public final void Kg(long j) {
        this.l = true;
        uh();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC21159917kY(C21157217k7 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = -1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Lg(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC21159917kY.class.getName());
            Lg(this, view);
        }
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) throws Resources.NotFoundException {
        this.i = (ViewPager) findViewById(R.id.fp3);
        C21162217kv c21162217kv = new C21162217kv(this.a, this.i, this);
        this.j = c21162217kv;
        ViewPager viewPager = this.i;
        if (viewPager != null) {
            viewPager.setAdapter(c21162217kv);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC21160417kd
    public final void Jg(InterfaceC21156717k2 dealSet) {
        boolean z;
        long jLongValue;
        ViewGroup.LayoutParams layoutParams;
        AbstractC21156117jw abstractC21156117jw;
        Object next;
        List<? extends List<? extends RechargeItem>> listChunked;
        Long lValueOf;
        AbstractC21156117jw abstractC21156117jw2;
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) dealSet.LIZJ());
        if (mutableList != null && !mutableList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.a.f.LJJJJ.onNext(3);
            return;
        }
        this.f4440m = false;
        if (this.n != null && C21146617iP.LIZJ().enableCacheWithStrategy() && (abstractC21156117jw2 = this.n) != null) {
            jLongValue = abstractC21156117jw2.LIZIZ();
        } else {
            jLongValue = ((Number) this.f.LIZJ.c).longValue();
        }
        int size = mutableList.size();
        int i = 0;
        while (true) {
            layoutParams = null;
            if (i < size) {
                if (jLongValue == ((AbstractC21156117jw) mutableList.get(i)).LIZIZ()) {
                    C21157217k7 c21157217k7 = this.a;
                    ((AbstractC21156117jw) mutableList.get(i)).LJI();
                    c21157217k7.getClass();
                    break;
                }
                i++;
            } else if (C21146617iP.LIZJ().enableCacheWithStrategy() && C21146617iP.LIZJ().getEnableCacheDiamondReplace() && (abstractC21156117jw = this.n) != null && this.o >= 0 && mutableList.size() > this.o) {
                mutableList.set(this.o, abstractC21156117jw);
                C21157217k7 c21157217k72 = this.a;
                abstractC21156117jw.LJI();
                c21157217k72.getClass();
            } else {
                C21157217k7 c21157217k73 = this.a;
                ((AbstractC21156117jw) mutableList.get(0)).LJI();
                c21157217k73.getClass();
                jLongValue = ((AbstractC21156117jw) mutableList.get(0)).LIZIZ();
            }
        }
        C21162217kv c21162217kv = this.j;
        if (c21162217kv != null) {
            Iterator it = ((Iterable) c21162217kv.a.f.LJI.c).iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    long j = ((C21165317lQ) next).LJI;
                    do {
                        Object next2 = it.next();
                        long j2 = ((C21165317lQ) next2).LJI;
                        if (j > j2) {
                            next = next2;
                            j = j2;
                        }
                    } while (it.hasNext());
                }
            }
            C21165317lQ c21165317lQ = (C21165317lQ) next;
            if (c21165317lQ != null && (lValueOf = Long.valueOf(c21165317lQ.LJI)) != null) {
                RechargeItem.CustomItem customItem = new RechargeItem.CustomItem(0);
                c21162217kv.e = customItem;
                customItem.LIZIZ = lValueOf.longValue();
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
            Iterator it2 = mutableList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new C21161917ks((AbstractC21156117jw) it2.next()));
            }
            arrayList.addAll(arrayList2);
            RechargeItem.CustomItem customItem2 = c21162217kv.e;
            if (customItem2 != null) {
                arrayList.add(customItem2);
            }
            if (arrayList.size() > 9) {
                listChunked = CollectionsKt___CollectionsKt.chunked(arrayList, 6);
            } else {
                listChunked = CollectionsKt___CollectionsKt.chunked(arrayList, 9);
            }
            c21162217kv.d = listChunked;
            c21162217kv.f = jLongValue;
            List list = (List) CollectionsKt___CollectionsKt.firstOrNull((List) listChunked);
            if (list != null) {
                int size2 = ((list.size() + 3) - 1) / 3;
                RechargeDialogFragmentV2.Companion.getClass();
                int i2 = size2 * RechargeDialogFragmentV2.PER_LINE_HEIGHT;
                ViewPager viewPager = c21162217kv.b;
                if (viewPager == null || viewPager.getHeight() != i2) {
                    ViewPager viewPager2 = c21162217kv.b;
                    if (viewPager2 != null && (layoutParams = viewPager2.getLayoutParams()) != null) {
                        layoutParams.height = i2;
                    }
                    ViewPager viewPager3 = c21162217kv.b;
                    if (viewPager3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager3, layoutParams);
                    }
                }
            }
            c21162217kv.notifyDataSetChanged();
        }
        this.k = true;
        uh();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.17kb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.17ku] */
    @Override // X.InterfaceC21162917l2
    public final void m8(RechargeItem item) {
        Context context;
        boolean z;
        int type;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof C21161917ks) && (context = this.context) != null) {
            if (C21147817ib.LIZ && IsNotNullOrEmptyKt.isNotNullOrEmpty(C21147817ib.LIZIZ)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                C21157217k7 dialogContext = this.a;
                Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
                C21156417jz c21156417jz = dialogContext.f;
                ?? r3 = new Object() { // from class: X.17kb

                    @SerializedName("show_fast_pay")
                    public boolean LIZ;

                    @SerializedName("show_combined_pay")
                    public boolean LIZIZ;

                    @SerializedName("min_custom_price")
                    public long LIZLLL;

                    @SerializedName("max_custom_price")
                    public long LJ;

                    @SerializedName("panel_properties")
                    public PanelProperties LJFF;

                    @SerializedName("exchange_info")
                    public C21162117ku LJI;

                    @SerializedName("one_step_pay_info")
                    public OneStepPayInfo LJIIIIZZ;

                    @SerializedName("common_params")
                    public InterfaceC21153417jV LJIIIZ;

                    @SerializedName("panel_extra_info")
                    public String LJIIJ;

                    @SerializedName("need_manually_accept_agreement")
                    public boolean LJIIJJI;

                    @SerializedName("recommended_custom_prices")
                    public List<Long> LIZJ = CollectionsKt__CollectionsKt.emptyList();

                    @SerializedName("panel_mode")
                    public int LJII = CustomPanelMode.UNKNOWN.getMode();

                    public final void LIZ(InterfaceC21153417jV interfaceC21153417jV) {
                        this.LJIIIZ = interfaceC21153417jV;
                    }

                    public final void LIZIZ(C21162117ku c21162117ku) {
                        this.LJI = c21162117ku;
                    }

                    public final void LIZJ(long j) {
                        this.LJ = j;
                    }

                    public final void LIZLLL(long j) {
                        this.LIZLLL = j;
                    }

                    public final void LJ(boolean z2) {
                        this.LJIIJJI = z2;
                    }

                    public final void LJFF(OneStepPayInfo oneStepPayInfo) {
                        this.LJIIIIZZ = oneStepPayInfo;
                    }

                    public final void LJI(String str) {
                        this.LJIIJ = str;
                    }

                    public final void LJII(int i) {
                        this.LJII = i;
                    }

                    public final void LJIIIIZZ(PanelProperties panelProperties) {
                        this.LJFF = panelProperties;
                    }

                    public final void LJIIJ(boolean z2) {
                        this.LIZIZ = z2;
                    }

                    public final void LJIIJJI(boolean z2) {
                        this.LIZ = z2;
                    }

                    public final void LJIIIZ(List<Long> list) {
                        Intrinsics.checkNotNullParameter(list, "<set-?>");
                        this.LIZJ = list;
                    }
                };
                r3.LJIIJJI(((Boolean) c21156417jz.LJIILLIIL.c).booleanValue());
                r3.LJIIJ(((Boolean) c21156417jz.LJ.c).booleanValue());
                r3.LJIIIZ((List) c21156417jz.LJIIIIZZ.c);
                List list = (List) c21156417jz.LJI.c;
                r3.LIZLLL(C21176617nF.LIZJ(list));
                r3.LIZJ(C21176617nF.LIZIZ(list));
                PanelProperties panelProperties = new PanelProperties(null, null, null, null, null, PanelMode.NORMAL_MODE.getMode());
                C2401691ItI.LIZ(panelProperties, dialogContext.G);
                r3.LJIIIIZZ(panelProperties);
                ExchangeInfo exchangeInfo = (ExchangeInfo) c21156417jz.LJIIL.c;
                ?? r7 = new Object() { // from class: X.17ku

                    @SerializedName("exchange_balance")
                    public long LIZ;

                    @SerializedName("rebate_limit")
                    public long LIZIZ;

                    @SerializedName("gift_amount")
                    public long LIZJ;

                    public final void LIZ(long j) {
                        this.LIZ = j;
                    }

                    public final void LIZIZ(long j) {
                        this.LIZJ = j;
                    }

                    public final void LIZJ(long j) {
                        this.LIZIZ = j;
                    }
                };
                r7.LIZ(exchangeInfo.getExchangeBalance());
                r7.LIZJ(exchangeInfo.getRebateLimit());
                r7.LIZIZ(exchangeInfo.getGiftAmount());
                r3.LIZIZ(r7);
                boolean z2 = C21147817ib.LIZJ;
                r3.LJII(((Number) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z2), Integer.valueOf(CustomPanelMode.INPUT.getMode())), Integer.valueOf(CustomPanelMode.RECHARGE.getMode()))).intValue());
                OneStepPayInfo oneStepPayInfo = new OneStepPayInfo();
                oneStepPayInfo.LIZIZ(((Boolean) c21156417jz.LJIJJ.c).booleanValue());
                IPrePayCashierInfo iPrePayCashierInfoLJII = ((InterfaceC21156717k2) c21156417jz.LJJIIJ.c).LJII();
                if (iPrePayCashierInfoLJII != null) {
                    type = iPrePayCashierInfoLJII.getCustomOneStepPay();
                } else {
                    type = OneStepPayInfo.OneStepPayType.UNKNOWN.getType();
                }
                oneStepPayInfo.LIZ(type);
                r3.LJFF(oneStepPayInfo);
                r3.LIZ(C21153317jU.LIZ(dialogContext.n));
                r3.LJI(GsonProtectorUtils.toJson(GsonHelper.get(), c21156417jz.LJJIZ.c.get(0L)));
                r3.LJ(((Boolean) c21156417jz.LJJIJLIJ.c).booleanValue());
                C07Y1 c07y1 = new C07Y1(C21147817ib.LIZIZ);
                if (z2) {
                    c07y1.LIZIZ("show_mask", ProfileManager.VERSION);
                    c07y1.LIZIZ("mask_bg_color", "00000080");
                }
                c07y1.LIZLLL("url").LIZIZ("initial_data", GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r3));
                HybridDialog hybridDialogShowHybridDialog = ((InterfaceC21093917Zu) C658270Pl8.LIZ(InterfaceC21093917Zu.class)).showHybridDialog(context2, c07y1.LIZJ(), new CommonLifecycle(), null, null);
                if (hybridDialogShowHybridDialog != null) {
                    hybridDialogShowHybridDialog.registerActionListener(new C21160117ka(new WeakReference(dialogContext)));
                }
            } else {
                C21163117l4 c21163117l4 = CustomRechargeDialogFragment.Companion;
                C21157217k7 c21157217k7 = this.a;
                ADListenerS723S0100000_43 aDListenerS723S0100000_43 = new ADListenerS723S0100000_43(this, 8);
                boolean zBooleanValue = ((Boolean) c21157217k7.f.LJIILLIIL.c).booleanValue();
                int exchangeBalance = ((ExchangeInfo) this.f.LJIIL.c).getExchangeBalance();
                C21155217jn rechargeDialogEntranceParams = this.h;
                c21163117l4.getClass();
                Intrinsics.checkNotNullParameter(rechargeDialogEntranceParams, "rechargeDialogEntranceParams");
                CustomRechargeDialogFragment customRechargeDialogFragment = new CustomRechargeDialogFragment();
                customRechargeDialogFragment.mContext = context;
                customRechargeDialogFragment.mRechargeDialogContext = c21157217k7;
                customRechargeDialogFragment.mDismissListener = aDListenerS723S0100000_43;
                customRechargeDialogFragment.mShowFastPay = zBooleanValue;
                customRechargeDialogFragment.mExchangePrice = exchangeBalance;
                customRechargeDialogFragment.mRechargeEntranceParams = rechargeDialogEntranceParams;
                Context context3 = this.context;
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                if (((FragmentActivity) context3).getSupportFragmentManager().findFragmentByTag("CustomRechargeDialogFragment") == null) {
                    Context context4 = this.context;
                    Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentManager supportFragmentManager = ((FragmentActivity) context4).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    customRechargeDialogFragment.show(supportFragmentManager, "CustomRechargeDialogFragment");
                    this.a.g.onNext(Boolean.TRUE);
                }
            }
            th(null, false);
            RechargePanelScope value = this.a.el1().getValue();
            if (value != null) {
                ScopeManager.LIZ.getClass();
                C21179117ne c21179117ne = (C21179117ne) ScopeManager.LJFF(value, C21179117ne.class);
                if (c21179117ne != null) {
                    c21179117ne.d = System.currentTimeMillis();
                }
            }
            C21143417ht value2 = this.a.gl1().getValue();
            if (value2 != null) {
                value2.LIZJ(C21143817hx.LJIIIIZZ);
            }
        }
    }

    public static void Lg(ViewOnClickListenerC21159917kY viewOnClickListenerC21159917kY, View view) {
        String simpleName;
        viewOnClickListenerC21159917kY.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC21159917kY.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.w.RechargeDealsWidget", "com_bytedance_android_live_recharge_widget_RechargeDealsWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th(X.AbstractC21156117jw r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC21159917kY.th(X.17jw, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21162917l2
    public final void e2(RechargeItem item, boolean z, int i) {
        AbstractC21156117jw abstractC21156117jwLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z2 = item instanceof C21161917ks;
        if (z2) {
            abstractC21156117jwLIZ = ((C21161917ks) item).LIZ;
        } else if (item instanceof RechargeItem.CustomItem) {
            abstractC21156117jwLIZ = C21160617kf.LIZ((InterfaceC21156717k2) this.f.LJJIIJ.c, ((RechargeItem.CustomItem) item).LIZ, true, 4);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (abstractC21156117jwLIZ == null) {
            return;
        }
        if (this.a.s.c.booleanValue()) {
            this.a.f.LJJJJ.onNext(12);
            return;
        }
        if (!z && C21146617iP.LIZJ().enableCacheWithStrategy()) {
            this.n = abstractC21156117jwLIZ;
            this.o = i;
            if (!((Boolean) this.a.f.LJIJJ.c).booleanValue() && !C21146617iP.LIZJ().getEnableRechargeBtnClick()) {
                C21157217k7 c21157217k7 = this.a;
                c21157217k7.e = true;
                c21157217k7.d.LIZJ(Boolean.FALSE);
            }
        }
        C21157217k7 c21157217k72 = this.a;
        c21157217k72.f4438m = abstractC21156117jwLIZ;
        c21157217k72.i.onNext(Unit.INSTANCE);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC21155917ju interfaceC21155917ju = (InterfaceC21155917ju) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC21155917ju.class);
        if (interfaceC21155917ju != null) {
            final C21157017k5 c21157017k5 = new C21157017k5(abstractC21156117jwLIZ);
            interfaceC21155917ju.wI(C21157017k5.class, new C17QH(c21157017k5) { // from class: X.17k4
                public final C21157017k5 LIZ;

                {
                    Intrinsics.checkNotNullParameter(c21157017k5, "selectedDealLog");
                    this.LIZ = c21157017k5;
                }

                @Override // X.C17QH
                public final void LIZ(HashMap<String, String> extra, C21155217jn entranceParams) {
                    String str;
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                    String str2 = extra.get("is_discount_package");
                    if (str2 == null || str2.length() == 0) {
                        if (this.LIZ.LIZ.LJII() > 0) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        extra.put("is_discount_package", str);
                    }
                }
            });
        }
        if (z2) {
            th(abstractC21156117jwLIZ, z);
        }
    }
}
