package X;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.refactor.view.RefactoredCKBeautyListItemViewHolder;
import com.ss.android.ugc.aweme.top.view.impl.CKBeautyListItemViewHolder;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390730mBY extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1391150mCE a;
    public final InterfaceC1390750mBa b;
    public final Function1<Integer, Unit> c;
    public final List<C1391640mD1> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public final void LLLLIL(List<C1391640mD1> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isEmpty()) {
            ((ArrayList) this.d).clear();
            ((ArrayList) this.d).addAll(data);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1391150mCE c1391150mCE = this.a;
        boolean z = c1391150mCE.LJII;
        if (z) {
            i2 = R.layout.__res_0x7f0d0313;
        } else if (!c1391150mCE.LIZ.LIZIZ && !c1391150mCE.LJI) {
            i2 = R.layout.__res_0x7f0d0298;
        } else {
            i2 = R.layout.__res_0x7f0d029a;
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RefactoredCKBeautyListItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new CKBeautyListItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        CKBeautyListItemViewHolder cKBeautyListItemViewHolder;
        int i2;
        RefactoredCKBeautyListItemViewHolder refactoredCKBeautyListItemViewHolder;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C1391640mD1 c1391640mD1 = (C1391640mD1) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (c1391640mD1 != null) {
            String name = "更多";
            if (this.a.LJII) {
                if ((holder instanceof RefactoredCKBeautyListItemViewHolder) && (refactoredCKBeautyListItemViewHolder = (RefactoredCKBeautyListItemViewHolder) holder) != null) {
                    if (c1391640mD1.LJ.LIZ && c1391640mD1.LIZ()) {
                        refactoredCKBeautyListItemViewHolder.h2().setVisibility(0);
                        refactoredCKBeautyListItemViewHolder.l2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(refactoredCKBeautyListItemViewHolder.l2().getContext(), R.color.__res_0x7f0604ff));
                        refactoredCKBeautyListItemViewHolder.l2().setTypeface(Typeface.DEFAULT_BOLD);
                        refactoredCKBeautyListItemViewHolder.l2().requestFocus();
                        refactoredCKBeautyListItemViewHolder.i2().setBackground(ContextCompat.getDrawable(refactoredCKBeautyListItemViewHolder.i2().getContext(), R.drawable.__res_0x7f080623));
                        refactoredCKBeautyListItemViewHolder.l2().setContentDescription(refactoredCKBeautyListItemViewHolder.a.getContext().getString(R.string.__res_0x7f110786, c1391640mD1.LIZ.getName()));
                    } else {
                        refactoredCKBeautyListItemViewHolder.h2().setVisibility(8);
                        refactoredCKBeautyListItemViewHolder.l2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(refactoredCKBeautyListItemViewHolder.l2().getContext(), R.color.__res_0x7f060501));
                        refactoredCKBeautyListItemViewHolder.l2().setTypeface(Typeface.DEFAULT);
                        refactoredCKBeautyListItemViewHolder.l2().clearFocus();
                        refactoredCKBeautyListItemViewHolder.i2().setBackground(ContextCompat.getDrawable(refactoredCKBeautyListItemViewHolder.i2().getContext(), R.drawable.__res_0x7f080a0f));
                        refactoredCKBeautyListItemViewHolder.l2().setContentDescription(refactoredCKBeautyListItemViewHolder.a.getContext().getString(R.string.__res_0x7f110787, c1391640mD1.LIZ.getName()));
                    }
                    if (c1391640mD1.LJ.LJ && !c1391640mD1.LJIILIIL()) {
                        refactoredCKBeautyListItemViewHolder.i2().setVisibility(0);
                    } else {
                        refactoredCKBeautyListItemViewHolder.i2().setVisibility(8);
                    }
                    TextView textViewL2 = refactoredCKBeautyListItemViewHolder.l2();
                    if (!c1391640mD1.LJIILIIL()) {
                        name = c1391640mD1.LIZ.getName();
                    }
                    textViewL2.setText(name);
                    Object value = refactoredCKBeautyListItemViewHolder.g.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    View view = (View) value;
                    if ((!c1391640mD1.LIZ.getChildEffects().isEmpty()) && !c1391640mD1.LJIILIIL()) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    view.setVisibility(i3);
                    refactoredCKBeautyListItemViewHolder.m2().setVisibility(8);
                    if (c1391640mD1.LIZ()) {
                        refactoredCKBeautyListItemViewHolder.a.setAlpha(1.0f);
                    } else {
                        refactoredCKBeautyListItemViewHolder.a.setAlpha(0.5f);
                    }
                    if (!c1391640mD1.LJIILL() && !c1391640mD1.LJIILLIIL()) {
                        if (c1391640mD1.LJIILIIL()) {
                            refactoredCKBeautyListItemViewHolder.k2().setActualImageResource(R.drawable.__res_0x7f0827af);
                        } else {
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(refactoredCKBeautyListItemViewHolder.a, R.id.r_4_res_0x7f0a78ca)).setVisibility(8);
                            refactoredCKBeautyListItemViewHolder.k2().setVisibility(0);
                            SimpleDraweeView simpleDraweeViewK2 = refactoredCKBeautyListItemViewHolder.k2();
                            UrlModel urlModel = new UrlModel();
                            urlModel.setUri(c1391640mD1.LIZ.getIconUrl().getUri());
                            urlModel.setUrlList(c1391640mD1.LIZ.getIconUrl().getUrlList());
                            AVFrescoHelper.bindImage(simpleDraweeViewK2, urlModel);
                        }
                    } else {
                        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(refactoredCKBeautyListItemViewHolder.a, R.id.r_4_res_0x7f0a78ca);
                        simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f080a0b);
                        simpleDraweeView.setVisibility(0);
                        refactoredCKBeautyListItemViewHolder.k2().setVisibility(8);
                    }
                    if (!C0G3X.LIZ(c1391640mD1.LIZ) && !c1391640mD1.LJIILIIL()) {
                        int i4 = C1390620mBN.LIZ[c1391640mD1.LJ.LJIIIIZZ.ordinal()];
                        if (i4 != 1 && i4 != 2) {
                            if (i4 == 3) {
                                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("CQCQ dealDownloadState: 222  ");
                                sb.append(c1391640mD1.LIZ.getName());
                                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                                Object value2 = refactoredCKBeautyListItemViewHolder.k.getValue();
                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                ((ValueAnimator) value2).cancel();
                                refactoredCKBeautyListItemViewHolder.j2().setVisibility(8);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            InterfaceC1392410mEG interfaceC1392410mEG2 = CKBeautyLog.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("dealDownloadState: ");
                            sb2.append(c1391640mD1.LIZ.getName());
                            sb2.append(' ');
                            sb2.append(c1391640mD1.LJ.LJIIIIZZ);
                            CKBeautyLog.LIZ(StringBuilderCache.release(sb2));
                            refactoredCKBeautyListItemViewHolder.j2().setVisibility(0);
                            Object value3 = refactoredCKBeautyListItemViewHolder.k.getValue();
                            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                            if (!((ValueAnimator) value3).isRunning()) {
                                Object value4 = refactoredCKBeautyListItemViewHolder.k.getValue();
                                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                ((ObjectAnimator) value4).start();
                            }
                        }
                    } else {
                        refactoredCKBeautyListItemViewHolder.j2().setVisibility(8);
                    }
                }
            } else if ((holder instanceof CKBeautyListItemViewHolder) && (cKBeautyListItemViewHolder = (CKBeautyListItemViewHolder) holder) != null) {
                if (cKBeautyListItemViewHolder.b.LJI) {
                    Object value5 = cKBeautyListItemViewHolder.j.getValue();
                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                    ViewGroup.LayoutParams layoutParams = ((View) value5).getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    Context context = cKBeautyListItemViewHolder.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    marginLayoutParams.topMargin = (int) UIUtils.dip2Px(context, 4.0f);
                    Object value6 = cKBeautyListItemViewHolder.j.getValue();
                    Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) value6, marginLayoutParams);
                }
                if (c1391640mD1.LJ.LIZ && c1391640mD1.LIZ()) {
                    cKBeautyListItemViewHolder.h2().setVisibility(0);
                    cKBeautyListItemViewHolder.l2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cKBeautyListItemViewHolder.l2().getContext(), R.color.__res_0x7f0604ff));
                    C1391150mCE c1391150mCE = cKBeautyListItemViewHolder.b;
                    if (c1391150mCE.LIZ.LIZIZ || c1391150mCE.LJI) {
                        cKBeautyListItemViewHolder.l2().setTypeface(Typeface.DEFAULT_BOLD);
                    }
                    cKBeautyListItemViewHolder.l2().setContentDescription(cKBeautyListItemViewHolder.a.getContext().getString(R.string.__res_0x7f110786, c1391640mD1.LIZ.getName()));
                } else {
                    cKBeautyListItemViewHolder.h2().setVisibility(8);
                    cKBeautyListItemViewHolder.l2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cKBeautyListItemViewHolder.l2().getContext(), R.color.__res_0x7f060501));
                    C1391150mCE c1391150mCE2 = cKBeautyListItemViewHolder.b;
                    if (c1391150mCE2.LIZ.LIZIZ || c1391150mCE2.LJI) {
                        cKBeautyListItemViewHolder.l2().setTypeface(Typeface.DEFAULT);
                    }
                    cKBeautyListItemViewHolder.l2().setContentDescription(cKBeautyListItemViewHolder.a.getContext().getString(R.string.__res_0x7f110787, c1391640mD1.LIZ.getName()));
                }
                if (c1391640mD1.LJ.LJ && !c1391640mD1.LJIILIIL()) {
                    cKBeautyListItemViewHolder.i2().setVisibility(0);
                } else {
                    cKBeautyListItemViewHolder.i2().setVisibility(8);
                }
                TextView textViewL22 = cKBeautyListItemViewHolder.l2();
                if (!c1391640mD1.LJIILIIL()) {
                    name = c1391640mD1.LIZ.getName();
                }
                textViewL22.setText(name);
                Object value7 = cKBeautyListItemViewHolder.g.getValue();
                Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                View view2 = (View) value7;
                if ((!c1391640mD1.LIZ.getChildEffects().isEmpty()) && !c1391640mD1.LJIILIIL()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view2.setVisibility(i2);
                cKBeautyListItemViewHolder.m2().setVisibility(8);
                if (c1391640mD1.LIZ()) {
                    cKBeautyListItemViewHolder.a.setAlpha(1.0f);
                } else {
                    cKBeautyListItemViewHolder.a.setAlpha(0.5f);
                }
                if (!Intrinsics.areEqual(c1391640mD1, C1390800mBf.LIZIZ) && !c1391640mD1.LJIILLIIL()) {
                    if (c1391640mD1.LJIILIIL()) {
                        cKBeautyListItemViewHolder.k2().setActualImageResource(R.drawable.__res_0x7f0827af);
                    } else {
                        C1391150mCE c1391150mCE3 = cKBeautyListItemViewHolder.b;
                        if (c1391150mCE3.LIZ.LIZIZ || c1391150mCE3.LJI) {
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cKBeautyListItemViewHolder.a, R.id.r_4_res_0x7f0a78ca)).setVisibility(8);
                            cKBeautyListItemViewHolder.k2().setVisibility(0);
                        }
                        SimpleDraweeView simpleDraweeViewK22 = cKBeautyListItemViewHolder.k2();
                        UrlModel urlModel2 = new UrlModel();
                        urlModel2.setUri(c1391640mD1.LIZ.getIconUrl().getUri());
                        urlModel2.setUrlList(c1391640mD1.LIZ.getIconUrl().getUrlList());
                        AVFrescoHelper.bindImage(simpleDraweeViewK22, urlModel2);
                    }
                } else {
                    C1391150mCE c1391150mCE4 = cKBeautyListItemViewHolder.b;
                    if (!c1391150mCE4.LIZ.LIZIZ && !c1391150mCE4.LJI) {
                        cKBeautyListItemViewHolder.k2().setActualImageResource(R.drawable.__res_0x7f080a0a);
                    } else {
                        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cKBeautyListItemViewHolder.a, R.id.r_4_res_0x7f0a78ca);
                        simpleDraweeView2.setActualImageResource(R.drawable.__res_0x7f080a0b);
                        simpleDraweeView2.setVisibility(0);
                        cKBeautyListItemViewHolder.k2().setVisibility(8);
                    }
                }
                if (!C0G3X.LIZ(c1391640mD1.LIZ) && !c1391640mD1.LJIILIIL()) {
                    int i5 = C1390630mBO.LIZ[c1391640mD1.LJ.LJIIIIZZ.ordinal()];
                    if (i5 != 1 && i5 != 2) {
                        if (i5 == 3) {
                            InterfaceC1392410mEG interfaceC1392410mEG3 = CKBeautyLog.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("CQCQ dealDownloadState: 222  ");
                            sb3.append(c1391640mD1.LIZ.getName());
                            CKBeautyLog.LIZ(StringBuilderCache.release(sb3));
                            Object value8 = cKBeautyListItemViewHolder.k.getValue();
                            Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                            ((ValueAnimator) value8).cancel();
                            cKBeautyListItemViewHolder.j2().setVisibility(8);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        InterfaceC1392410mEG interfaceC1392410mEG4 = CKBeautyLog.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("dealDownloadState: ");
                        sb4.append(c1391640mD1.LIZ.getName());
                        sb4.append(' ');
                        sb4.append(c1391640mD1.LJ.LJIIIIZZ);
                        CKBeautyLog.LIZ(StringBuilderCache.release(sb4));
                        cKBeautyListItemViewHolder.j2().setVisibility(0);
                        Object value9 = cKBeautyListItemViewHolder.k.getValue();
                        Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                        if (!((ValueAnimator) value9).isRunning()) {
                            Object value10 = cKBeautyListItemViewHolder.k.getValue();
                            Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                            ((ObjectAnimator) value10).start();
                        }
                    }
                } else {
                    cKBeautyListItemViewHolder.j2().setVisibility(8);
                }
            }
            this.b.LIZIZ(c1391640mD1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mBZ
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view3) {
                    Function1<Integer, Unit> function1;
                    this.d.b.LIZ(c1391640mD1);
                    if (c1391640mD1.LJ.LIZLLL && (function1 = this.d.c) != null) {
                        function1.invoke(Integer.valueOf(i));
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1390730mBY(C1391150mCE viewConfig, InterfaceC1390750mBa listViewAction, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(listViewAction, "listViewAction");
        this.a = viewConfig;
        this.b = listViewAction;
        this.c = function1;
        this.d = new ArrayList();
    }
}
