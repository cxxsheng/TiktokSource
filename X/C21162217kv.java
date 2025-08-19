package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.RechargeDialogFragmentV2;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem;
import com.bytedance.android.live.recharge.platform.core.ui.DiamondFitTextView;
import com.bytedance.android.live.recharge.platform.core.ui.StrikeThroughText;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21162217kv extends PagerAdapter {
    public static final int h = C1641050shI.LIZIZ(12);
    public final C21157217k7 a;
    public final ViewPager b;
    public final InterfaceC21162917l2 c;
    public List<? extends List<? extends RechargeItem>> d;
    public RechargeItem.CustomItem e;
    public long f;
    public AbstractC21162617kz<?> g;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object o) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(o, "o");
        return Intrinsics.areEqual(view, o);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, final int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        RecyclerView recyclerView = new RecyclerView(container.getContext());
        recyclerView.setLayoutManager(new GridLayoutManager(container.getContext(), 3));
        int i2 = h;
        recyclerView.setPadding(i2, 0, i2, 0);
        recyclerView.setAdapter(new RecyclerView.Adapter<AbstractC21162617kz<?>>(i) { // from class: X.17kw
            public final int a;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.b.d.get(this.a).size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i3) {
                RechargeItem rechargeItem = this.b.d.get(this.a).get(i3);
                if (rechargeItem instanceof RechargeItem.CustomItem) {
                    return 1;
                }
                if (rechargeItem instanceof C21161917ks) {
                    return 0;
                }
                throw new NoWhenBranchMatchedException();
            }

            {
                this.a = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i3 == 1) {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d1c, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new AbstractC21162617kz<RechargeItem.CustomItem>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.17kx
                        public final TextView b;
                        public final DiamondFitTextView c;
                        public final TextView d;
                        public final ViewGroup e;
                        public final TextView f;
                        public final TextView g;
                        public final ViewGroup h;

                        @Override // X.AbstractC21162617kz
                        public final void i2() {
                            this.itemView.setSelected(true);
                        }

                        @Override // X.AbstractC21162617kz
                        public final void j2() {
                            this.itemView.setSelected(false);
                            RechargeItem.CustomItem customItem = (RechargeItem.CustomItem) this.a;
                            if (customItem != null) {
                                customItem.LIZ = 0L;
                                customItem.LIZJ = "";
                                customItem.LIZLLL = RechargeItem.CustomItem.Mode.INPUT;
                                k2(customItem);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.desc);
                            this.c = (DiamondFitTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f43);
                            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qgn);
                            this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f5i);
                            this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fhu);
                            this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fhw);
                            this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fhv);
                        }

                        public final void k2(RechargeItem.CustomItem customItem) {
                            ViewGroup viewGroup = this.h;
                            if (viewGroup != null) {
                                C1638160scd.LJ(viewGroup);
                            }
                            ViewGroup viewGroup2 = this.e;
                            if (viewGroup2 != null) {
                                C1638160scd.LIZLLL(viewGroup2);
                            }
                            String str = customItem.LIZJ;
                            if (!TextUtils.isEmpty(str)) {
                                TextView textView = this.b;
                                if (textView != null) {
                                    C1638160scd.LJ(textView);
                                }
                                TextView textView2 = this.b;
                                if (textView2 != null) {
                                    textView2.setText(str);
                                }
                            } else {
                                TextView textView3 = this.b;
                                if (textView3 != null) {
                                    C1638160scd.LIZLLL(textView3);
                                }
                            }
                            TextView textView4 = this.f;
                            if (textView4 != null) {
                                textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119a84));
                            }
                            long j = customItem.LIZIZ;
                            if (j > 0) {
                                TextView textView5 = this.g;
                                if (textView5 != null) {
                                    C1638160scd.LJ(textView5);
                                }
                                TextView textView6 = this.g;
                                if (textView6 != null) {
                                    textView6.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a0a7, Integer.valueOf((int) (j / 100.0f))));
                                    return;
                                }
                                return;
                            }
                            TextView textView7 = this.g;
                            if (textView7 == null) {
                                return;
                            }
                            C1638160scd.LIZLLL(textView7);
                        }

                        @Override // X.AbstractC21162617kz
                        public final void h2(RechargeItem rechargeItem) {
                            RechargeItem.CustomItem item = (RechargeItem.CustomItem) rechargeItem;
                            Intrinsics.checkNotNullParameter(item, "item");
                            super.h2(item);
                            if (item.LIZLLL == RechargeItem.CustomItem.Mode.DIAMOND) {
                                ViewGroup viewGroup = this.e;
                                if (viewGroup != null) {
                                    C1638160scd.LJ(viewGroup);
                                }
                                ViewGroup viewGroup2 = this.h;
                                if (viewGroup2 != null) {
                                    C1638160scd.LIZLLL(viewGroup2);
                                }
                                String str = item.LIZJ;
                                if (!TextUtils.isEmpty(str)) {
                                    TextView textView = this.b;
                                    if (textView != null) {
                                        C1638160scd.LJ(textView);
                                    }
                                    TextView textView2 = this.b;
                                    if (textView2 != null) {
                                        textView2.setText(str);
                                    }
                                } else {
                                    TextView textView3 = this.b;
                                    if (textView3 != null) {
                                        C1638160scd.LIZLLL(textView3);
                                    }
                                }
                                String currency = LiveCoinConfigUtils.INSTANCE.getCurrency();
                                DiamondFitTextView diamondFitTextView = this.c;
                                if (diamondFitTextView != null) {
                                    String strValueOf = String.valueOf(item.LIZ / 10);
                                    diamondFitTextView.f = strValueOf;
                                    diamondFitTextView.g = currency;
                                    diamondFitTextView.e = R.color.__res_0x7f0621ee;
                                    diamondFitTextView.LJIL(strValueOf, diamondFitTextView.d, true);
                                }
                                DiamondFitTextView diamondFitTextView2 = this.c;
                                if (diamondFitTextView2 != null) {
                                    diamondFitTextView2.setTextAlignment(4);
                                }
                                TextView textView4 = this.d;
                                if (textView4 != null) {
                                    textView4.setTextSize(1, 12.0f);
                                }
                                String strLIZ = C791650Uum.LIZ(item.LIZ);
                                TextView textView5 = this.d;
                                if (textView5 != null) {
                                    textView5.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acd6, strLIZ));
                                    return;
                                }
                                return;
                            }
                            k2(item);
                        }
                    };
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d1b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new AbstractC21162617kz<C21161917ks>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.17ky
                    public final TextView b;
                    public final DiamondFitTextView c;
                    public final TextView d;
                    public final StrikeThroughText e;
                    public final View f;

                    @Override // X.AbstractC21162617kz
                    public final void i2() {
                        this.itemView.setSelected(true);
                    }

                    @Override // X.AbstractC21162617kz
                    public final void j2() {
                        this.itemView.setSelected(false);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.desc);
                        this.c = (DiamondFitTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.f43);
                        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.f7t);
                        this.e = (StrikeThroughText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.sq1);
                        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.f5i);
                    }

                    @Override // X.AbstractC21162617kz
                    public final void h2(RechargeItem rechargeItem) {
                        String strLIZLLL;
                        C21156817k3 c21156817k3;
                        C21161917ks item = (C21161917ks) rechargeItem;
                        Intrinsics.checkNotNullParameter(item, "item");
                        super.h2(item);
                        AbstractC21156117jw abstractC21156117jw = item.LIZ;
                        IPanelExtraInfo iPanelExtraInfoLIZJ = C21175917n8.LIZJ(abstractC21156117jw);
                        if (iPanelExtraInfoLIZJ == null || (strLIZLLL = iPanelExtraInfoLIZJ.getDiamondDesc()) == null) {
                            strLIZLLL = abstractC21156117jw.LIZLLL();
                        }
                        if (!TextUtils.isEmpty(strLIZLLL)) {
                            TextView textView = this.b;
                            if (textView != null) {
                                C1638160scd.LJ(textView);
                            }
                            TextView textView2 = this.b;
                            if (textView2 != null) {
                                textView2.setText(strLIZLLL);
                            }
                        } else {
                            TextView textView3 = this.b;
                            if (textView3 != null) {
                                C1638160scd.LIZLLL(textView3);
                            }
                        }
                        String currency = LiveCoinConfigUtils.INSTANCE.getCurrency();
                        DiamondFitTextView diamondFitTextView = this.c;
                        if (diamondFitTextView != null) {
                            String strValueOf = String.valueOf(abstractC21156117jw.LJ());
                            diamondFitTextView.f = strValueOf;
                            diamondFitTextView.g = currency;
                            diamondFitTextView.e = R.color.__res_0x7f0621ee;
                            diamondFitTextView.LJIL(strValueOf, diamondFitTextView.d, true);
                        }
                        DiamondFitTextView diamondFitTextView2 = this.c;
                        if (diamondFitTextView2 != null) {
                            diamondFitTextView2.setTextAlignment(4);
                        }
                        if ((abstractC21156117jw instanceof C21156817k3) && (c21156817k3 = (C21156817k3) abstractC21156117jw) != null) {
                            int i4 = c21156817k3.LJIIIIZZ;
                            int i5 = c21156817k3.LJIIIZ;
                            if (i4 > 0 && i4 != i5) {
                                TextView textView4 = this.d;
                                if (textView4 != null) {
                                    C1638160scd.LJ(textView4);
                                }
                                TextView textView5 = this.d;
                                if (textView5 != null) {
                                    textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0621f2));
                                }
                                TextView textView6 = this.d;
                                if (textView6 != null) {
                                    textView6.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acd6, C791650Uum.LIZIZ(i4)));
                                }
                                StrikeThroughText strikeThroughText = this.e;
                                if (strikeThroughText != null) {
                                    strikeThroughText.setDrawLineEnable(true);
                                }
                                StrikeThroughText strikeThroughText2 = this.e;
                                if (strikeThroughText2 != null) {
                                    C1621630sBy.LIZJ(0.8f);
                                    int iLJ = C1621630sBy.LJ(R.color.__res_0x7f0621f3);
                                    Paint.Cap cap = Paint.Cap.ROUND;
                                    Intrinsics.checkNotNullParameter(cap, "cap");
                                    strikeThroughText2.b = iLJ;
                                    Paint paint = strikeThroughText2.a;
                                    paint.setColor(iLJ);
                                    paint.setStrokeCap(paint.getStrokeCap());
                                    paint.setStrokeWidth(paint.getStrokeWidth());
                                }
                                StrikeThroughText strikeThroughText3 = this.e;
                                if (strikeThroughText3 != null) {
                                    strikeThroughText3.setTextSize(1, 11.0f);
                                }
                            } else {
                                TextView textView7 = this.d;
                                if (textView7 != null) {
                                    C1638160scd.LIZLLL(textView7);
                                }
                                StrikeThroughText strikeThroughText4 = this.e;
                                if (strikeThroughText4 != null) {
                                    strikeThroughText4.setDrawLineEnable(false);
                                }
                                StrikeThroughText strikeThroughText5 = this.e;
                                if (strikeThroughText5 != null) {
                                    strikeThroughText5.setTextSize(1, 12.0f);
                                }
                            }
                            String strLIZ = C791650Uum.LIZ(i5);
                            StrikeThroughText strikeThroughText6 = this.e;
                            if (strikeThroughText6 != null) {
                                strikeThroughText6.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acd6, strLIZ));
                            }
                        }
                    }
                };
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x004a  */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r13, int r14) {
                /*
                    r12 = this;
                    r9 = r13
                    X.17kz r9 = (X.AbstractC21162617kz) r9
                    java.lang.String r0 = "viewHolder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    X.17kv r0 = r12.b
                    java.util.List<? extends java.util.List<? extends com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem>> r1 = r0.d
                    int r0 = r12.a
                    java.lang.Object r0 = r1.get(r0)
                    java.util.List r0 = (java.util.List) r0
                    r10 = r14
                    java.lang.Object r7 = r0.get(r10)
                    java.lang.String r0 = "null cannot be cast to non-null type T of com.bytedance.android.live.recharge.adapter.RechargePagerAdapter.RechargeItemAdapter.bind"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
                    com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem r7 = (com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem) r7
                    r9.h2(r7)
                    boolean r0 = r7 instanceof X.C21161917ks
                    r6 = 1
                    if (r0 == 0) goto L4a
                    r0 = r7
                    X.17ks r0 = (X.C21161917ks) r0
                    X.17jw r0 = r0.LIZ
                    long r4 = r0.LIZIZ()
                    X.17kv r3 = r12.b
                    long r1 = r3.f
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 != 0) goto L4a
                    r3.LJJ(r9, r6, r10)
                L3c:
                    android.view.View r0 = r9.itemView
                    X.17kv r8 = r12.b
                    Y.ACListenerS14S0301000_43 r6 = new Y.ACListenerS14S0301000_43
                    r11 = 1
                    r6.<init>(r7, r8, r9, r10, r11)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r6)
                    return
                L4a:
                    boolean r0 = r7 instanceof com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem.CustomItem
                    if (r0 == 0) goto L3c
                    r0 = r7
                    com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem$CustomItem r0 = (com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem.CustomItem) r0
                    com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem$CustomItem$Mode r1 = r0.LIZLLL
                    com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem$CustomItem$Mode r0 = com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem.CustomItem.Mode.DIAMOND
                    if (r1 != r0) goto L3c
                    X.17kv r0 = r12.b
                    r0.LJJ(r9, r6, r10)
                    goto L3c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21162317kw.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        });
        recyclerView.setOverScrollMode(2);
        recyclerView.setTag(Integer.valueOf(i));
        container.addView(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        return recyclerView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) obj);
    }

    public final void LJJ(AbstractC21162617kz<?> abstractC21162617kz, boolean z, int i) {
        Object obj;
        AbstractC21162617kz<?> abstractC21162617kz2 = this.g;
        if (abstractC21162617kz2 != null) {
            abstractC21162617kz2.j2();
        }
        AbstractC21162617kz<?> abstractC21162617kz3 = this.g;
        if (abstractC21162617kz3 != null) {
            obj = abstractC21162617kz3.a;
        } else {
            obj = null;
        }
        if (obj instanceof RechargeItem.CustomItem) {
            this.a.E.LIZJ(0L);
        }
        abstractC21162617kz.i2();
        this.g = abstractC21162617kz;
        RechargeItem rechargeItem = abstractC21162617kz.a;
        if (rechargeItem != null) {
            this.c.e2(rechargeItem, z, i);
        }
    }

    public C21162217kv(C21157217k7 dialogContext, ViewPager viewPager, InterfaceC21162917l2 listener) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = dialogContext;
        this.b = viewPager;
        this.c = listener;
        this.d = CollectionsKt__CollectionsKt.emptyList();
        if (viewPager != null) {
            layoutParams = viewPager.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (C21146617iP.LIZJ().getPanelHeightAdjust() && layoutParams != null) {
            RechargeDialogFragmentV2.Companion.getClass();
            layoutParams.height = RechargeDialogFragmentV2.PER_LINE_HEIGHT * 2;
        }
        RxUtilKt.LIZIZ(RxUtilKt.LJ(dialogContext.h).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 398), OpenOptimizeTakePhotoMaxW.OPTION_W)), dialogContext.b);
    }
}
