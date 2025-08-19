package X;

import Y.ACallableS410S0100000_23;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.manager.NearbyOrderManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988500bin extends C09CB implements InterfaceC1700700uFV, InterfaceC989220bjx {
    public final InterfaceC973680bKt d;
    public final View e;
    public final InterfaceC989530bkS f;
    public final NearbyC2DialogHelper g;
    public final InterfaceC990440blv h;
    public final InterfaceC982160bYZ i;
    public final double j;
    public boolean k;

    @Override // X.InterfaceC989220bjx
    public final void U10(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final String getDisplayItemKey(C2Model c2Model) {
        return "NearbyC2DiamondCard";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2675;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        if (C1002590c5W.LIZIZ(this.d.getPageType()).LIZIZ()) {
            return super.getVisiblePercentThrottle();
        }
        return (float) this.j;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C989300bk5;
    }

    @Override // X.InterfaceC989220bjx
    public final void er0(C993750brG requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        boolean z = AnonymousClass0185.LIZ;
        if (!AnonymousClass0185.LIZ) {
            Task.call(new ACallableS410S0100000_23(this, 30), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // X.InterfaceC989220bjx
    public final void Ls0(NearbySettingResponse response) {
        boolean zBooleanValue;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC987450bh6 interfaceC987450bh6LJ = this.d.LJ();
        if (interfaceC987450bh6LJ != null) {
            interfaceC987450bh6LJ.LIZIZ(Integer.valueOf(response.diamondTheme));
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.d.LJII();
        boolean zBooleanValue2 = false;
        if (nearbyContainerViewModelLJII != null) {
            InterfaceC987450bh6 interfaceC987450bh6LJ2 = this.d.LJ();
            if (interfaceC987450bh6LJ2 != null) {
                boolValueOf = Boolean.valueOf(interfaceC987450bh6LJ2.LJFF());
            } else {
                boolValueOf = null;
            }
            nearbyContainerViewModelLJII.setC2DiamondDarkMode(C547560LSt.LIZLLL(boolValueOf, false));
        }
        C999330c0G.LIZ.getClass();
        Boolean bool = response.canShowFeedGuide;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C999330c0G.LJII = zBooleanValue;
        Boolean bool2 = response.hasLifeServiceEntrance;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        C999330c0G.LJI = zBooleanValue2;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        C976240bP1.LIZ(this.d.getFragment()).Yk1(this);
        if (this.h != null) {
            if (C2401111IsM.LIZIZ.z7() && this.d.getPageType() == NearbyPageType.TAB_NEARBY) {
                return;
            }
            Lazy lazy = NearbyOrderManager.LIZ;
            NearbyOrderManager.LIZ(this.h);
        }
        InterfaceC982160bYZ interfaceC982160bYZ = this.i;
        if (interfaceC982160bYZ != null) {
            C982150bYY.LIZ.getClass();
            CopyOnWriteArrayList<InterfaceC982160bYZ> copyOnWriteArrayList = C982150bYY.LIZIZ;
            if (!copyOnWriteArrayList.contains(interfaceC982160bYZ)) {
                copyOnWriteArrayList.add(interfaceC982160bYZ);
            }
        }
    }

    @Override // X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(final View itemView, final AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new AbstractC988250biO(itemView, card) { // from class: X.0bk6
            public final IC2DisplayListener h;

            @Override // X.AbstractC988250biO
            public final void LJJIL() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView, card);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(card, "displayListener");
                this.h = card;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        int i;
        ViewGroup viewGroup;
        if (c2ItemViewHolder != null && !Intrinsics.areEqual(this.e.getParent(), c2ItemViewHolder.itemView)) {
            ViewParent parent = this.e.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.e);
            }
            View view = c2ItemViewHolder.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((ViewGroup) view).addView(this.e);
            ViewGroup.LayoutParams layoutParams = c2ItemViewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                C986050beq c986050beq = C982350bYs.LIZ;
                C986050beq c986050beq2 = C982350bYs.LIZ;
                int i2 = 8;
                if (c986050beq2 != null) {
                    i = c986050beq2.LIZJ().LJFF;
                } else {
                    i = 8;
                }
                int iLJ = ExtKt.LJ(i);
                if (c986050beq2 != null) {
                    i2 = c986050beq2.LIZJ().LJI;
                }
                int iLJ2 = ExtKt.LJ(i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(-iLJ);
                marginLayoutParams.setMarginEnd(-iLJ2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2ItemViewHolder.itemView, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardInvisiblePercent(float f, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2DiamondCard ; invisible : ");
        sb.append(f);
        sb.append(" ; isVisible : ");
        sb.append(this.k);
        CrashlyticsWrapper.log("NearbyC2", StringBuilderCache.release(sb));
        this.f.LIZ(f);
        if (this.k && f < this.j) {
            this.k = false;
            C979490bUG.LIZ(new C972400bIp(RefreshScene.DIAMOND_VISIBLE, false), this.d.getPageType());
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardVisiblePercent(float f, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2DiamondCard ; visible : ");
        sb.append(f);
        sb.append(" ; isVisible : ");
        sb.append(this.k);
        CrashlyticsWrapper.log("NearbyC2", StringBuilderCache.release(sb));
        this.f.LIZ(f);
        if (!this.k && f >= this.j) {
            this.k = true;
            C979490bUG.LIZ(new C972400bIp(RefreshScene.DIAMOND_VISIBLE, true), this.d.getPageType());
        }
    }

    public C988500bin(C981140bWv c2Context, View rootView, InterfaceC988390bic displayListener, NearbyC2DialogHelper halfDialogHelper, InterfaceC990440blv interfaceC990440blv, InterfaceC982160bYZ interfaceC982160bYZ) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        Intrinsics.checkNotNullParameter(halfDialogHelper, "halfDialogHelper");
        this.d = c2Context;
        this.e = rootView;
        this.f = displayListener;
        this.g = halfDialogHelper;
        this.h = interfaceC990440blv;
        this.i = interfaceC982160bYZ;
        this.j = 0.1d;
    }
}
