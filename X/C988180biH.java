package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.util.Range;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988180biH extends AbstractC988200biJ {
    public final C985910bec d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d268a;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
    }

    public C988180biH(C985910bec vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.d = vhContext;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof NearbyC2CardData) && C986890bgC.LIZ((NearbyC2CardData) c2Model) == NearbyC2CardType.FULL_VIDEO_CARD) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC988210biK
    public final C2ItemViewHolder LIZLLL(final View itemView, final AbsCard mDisplayListener) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        final C985910bec c985910bec = this.d;
        return new AbstractC991990boQ(itemView, c985910bec, mDisplayListener) { // from class: X.0boM
            public final C992210bom r;

            @Override // X.AbstractC988070bi6, X.InterfaceC997190bwo
            public final InterfaceC997150bwk LLJILJILJ() {
                return this.r;
            }

            @Override // X.AbstractC988070bi6, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
            public final void bind() {
                super.bind();
            }

            @Override // X.AbstractC988070bi6, X.InterfaceC997190bwo
            public final int T() {
                return getLayoutPosition();
            }

            @Override // X.AbstractC988070bi6, X.InterfaceC997190bwo
            public final NearbyPageType getPageType() {
                return this.h.LIZ.getPageType();
            }

            @Override // X.AbstractC988070bi6, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
            public final void i2() {
                INearbyC2PlayStateListener iNearbyC2PlayStateListener;
                super.i2();
                C992210bom c992210bom = this.r;
                if (c992210bom != null && (iNearbyC2PlayStateListener = this.h.LIZLLL) != null) {
                    iNearbyC2PlayStateListener.LIZ(c992210bom, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
                }
            }

            @Override // X.AbstractC991990boQ, X.AbstractC988070bi6
            public final void o2(C988080bi7 group) {
                Intrinsics.checkNotNullParameter(group, "group");
                super.o2(group);
                group.LIZLLL(new C997860bxt(this));
                group.LIZLLL(new NearbyC2DiggPresenter(this) { // from class: X.0bxw
                    public DuxImageView s;

                    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "nearbyC2VideoContext");
                    }

                    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter, X.AbstractC992160boh
                    public final void LJIIJJI(View itemView2) {
                        Intrinsics.checkNotNullParameter(itemView2, "itemView");
                        super.LJIIJJI(itemView2);
                        this.s = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.r0n);
                    }

                    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter
                    public final void LJJIFFI(boolean z) {
                        this.p = z;
                        DuxTextView duxTextView = this.n;
                        if (duxTextView != null) {
                            duxTextView.setText(LJIJJ(z));
                        }
                        DuxImageView duxImageView = this.s;
                        if (duxImageView != null) {
                            duxImageView.setSelected(z);
                        }
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [X.0bfv, X.0bom] */
            {
                super(itemView, c985910bec, mDisplayListener);
                Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(c985910bec, "vhContext");
                ?? r0 = new C997520bxL(this, c985910bec) { // from class: X.0bom
                    public final C985910bec u;

                    @Override // X.C997520bxL, X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    }

                    @Override // X.C997520bxL
                    public final int LJIJJ() {
                        return this.r;
                    }

                    @Override // X.C997520bxL
                    public final int LJJ() {
                        Context contextRequireContext;
                        Fragment fragment;
                        C988120biB c988120biB = this.e;
                        if (c988120biB != null && (fragment = c988120biB.a) != null) {
                            contextRequireContext = fragment.requireContext();
                        } else {
                            contextRequireContext = null;
                        }
                        return (int) Math.ceil(UIUtils.getScreenWidth(contextRequireContext) - ExtKt.LJ(this.u.LJ.LJIIIIZZ));
                    }

                    @Override // X.C997520bxL, X.InterfaceC990540bm5
                    public final Range<Float> LJIJJLI(Range<Float> curRange) {
                        Intrinsics.checkNotNullParameter(curRange, "curRange");
                        Float fValueOf = Float.valueOf(1.0f);
                        boolean zContains = curRange.contains((Range<Float>) fValueOf);
                        Float fValueOf2 = Float.valueOf(0.5f);
                        if (zContains) {
                            Range<Float> range = new Range<>(fValueOf2, fValueOf);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("needPlayRange : ");
                            sb.append(range);
                            sb.append(" ; position: ");
                            sb.append(LJ());
                            CrashlyticsWrapper.log("NearbyC2Video", StringBuilderCache.release(sb));
                            return range;
                        }
                        Range<Float> range2 = new Range<>(Float.valueOf(0.0f), fValueOf2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("needPlayRange : ");
                        sb2.append(range2);
                        sb2.append(" ; position: ");
                        sb2.append(LJ());
                        CrashlyticsWrapper.log("NearbyC2Video", StringBuilderCache.release(sb2));
                        return range2;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this, c985910bec);
                        Intrinsics.checkNotNullParameter(this, "nearbyC2VideoContext");
                        Intrinsics.checkNotNullParameter(c985910bec, "vhContext");
                        this.u = c985910bec;
                    }
                };
                this.r = r0;
                C988080bi7 c988080bi7 = this.o;
                c988080bi7.LIZLLL(r0);
                c988080bi7.LIZLLL(new AbstractC992160boh(this, c985910bec) { // from class: X.0bwK
                    public final C985910bec n;
                    public SmartImageView o;
                    public int p;
                    public final C985670beE q;

                    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    }

                    @Override // X.AbstractC992160boh
                    public final void LJIJ() {
                        super.LJIJ();
                    }

                    @Override // X.AbstractC992160boh
                    public final void LJIIJJI(View itemView2) {
                        Context contextRequireContext;
                        Fragment fragment;
                        Intrinsics.checkNotNullParameter(itemView2, "itemView");
                        this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.r02);
                        C988120biB c988120biB = this.e;
                        if (c988120biB != null && (fragment = c988120biB.a) != null) {
                            contextRequireContext = fragment.requireContext();
                        } else {
                            contextRequireContext = null;
                        }
                        this.p = (int) Math.ceil(UIUtils.getScreenWidth(contextRequireContext) - ExtKt.LJ(this.q.LJIIIIZZ));
                    }

                    @Override // X.AbstractC992160boh
                    public final void LJII(C988120biB model) throws Resources.NotFoundException {
                        Aweme aweme;
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                        Resources resources;
                        Intrinsics.checkNotNullParameter(model, "model");
                        NearbyC2CardData nearbyC2CardData = this.f;
                        if (nearbyC2CardData != null) {
                            aweme = nearbyC2CardData.getAweme();
                        } else {
                            aweme = null;
                        }
                        C1006900cCT c1006900cCTLIZIZ = C996940bwP.LIZIZ(aweme);
                        SmartImageView smartImageView = this.o;
                        if (smartImageView != null) {
                            int i = this.p;
                            C1044620dBJ.LJJJLZIJ(i, i, smartImageView);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c1006900cCTLIZIZ.LIZ));
                            Context context = this.d;
                            if (context != null && (resources = context.getResources()) != null) {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.BGInputReverse);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
                            }
                            lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            int i2 = this.p;
                            lightenImageRequestBuilderLoad.resize(i2, i2);
                            lightenImageRequestBuilderLoad.callerId("nearby_c2");
                            lightenImageRequestBuilderLoad.into(this.o);
                            NearbyC2CardData nearbyC2CardData2 = this.f;
                            if (nearbyC2CardData2 != null && nearbyC2CardData2.isNearbyDisplayReport()) {
                                lightenImageRequestBuilderLoad.display();
                            } else {
                                lightenImageRequestBuilderLoad.display(new C997200bwp(this.n.LIZ.getPageType(), this.j, this.f));
                                NearbyC2CardData nearbyC2CardData3 = this.f;
                                if (nearbyC2CardData3 != null) {
                                    nearbyC2CardData3.setNearbyDisplayReport(true);
                                }
                            }
                            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.n.LIZ.getPageType());
                            if (nearbyC2FmpManagerLIZIZ != null) {
                                nearbyC2FmpManagerLIZIZ.LJJIII();
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "nearbyC2Context");
                        Intrinsics.checkNotNullParameter(c985910bec, "vhContext");
                        this.n = c985910bec;
                        this.q = c985910bec.LJ;
                    }
                });
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplayRange(Range<Float> range, C2ItemViewHolder holder) {
        InterfaceC997150bwk interfaceC997150bwkLLJILJILJ;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardDisplayRange : ");
        sb.append(range);
        sb.append(" ; position: ");
        sb.append(holder.getAdapterPosition());
        CrashlyticsWrapper.log("FullNearbyC2Card", StringBuilderCache.release(sb));
        if ((holder instanceof AbstractC988070bi6) && (interfaceC997150bwkLLJILJILJ = ((AbstractC988070bi6) holder).LLJILJILJ()) != null) {
            this.d.LIZJ.LIZJ(interfaceC997150bwkLLJILJILJ, range);
        }
    }
}
