package X;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.aweme.tools.infini.beauty.view.InfiniBeautyListItemViewHolder;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mBL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390600mBL extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C962200b2N a;
    public final InterfaceC1390530mBE b;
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
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1fba, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new InfiniBeautyListItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        InfiniBeautyListItemViewHolder infiniBeautyListItemViewHolder;
        int i2;
        Object next;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C1391640mD1 c1391640mD1 = (C1391640mD1) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (c1391640mD1 != null) {
            Object obj = null;
            if ((holder instanceof InfiniBeautyListItemViewHolder) && (infiniBeautyListItemViewHolder = (InfiniBeautyListItemViewHolder) holder) != null) {
                if (c1391640mD1.LJIILIIL()) {
                    if (EditPageAddBeauty.LIZJ()) {
                        infiniBeautyListItemViewHolder.k2().setText("更多");
                    } else {
                        Iterator<T> it = c1391640mD1.LIZJ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                C1391640mD1 c1391640mD12 = (C1391640mD1) next;
                                if (!c1391640mD12.LJIILLIIL() && c1391640mD12.LJ.LIZ) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1391640mD1 c1391640mD13 = (C1391640mD1) next;
                        if (c1391640mD13 != null) {
                            infiniBeautyListItemViewHolder.k2().setText(c1391640mD13.LIZ.getName());
                        } else {
                            infiniBeautyListItemViewHolder.k2().setText(c1391640mD1.LIZ.getName());
                        }
                    }
                } else {
                    infiniBeautyListItemViewHolder.k2().setText(c1391640mD1.LIZ.getName());
                }
                if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
                    infiniBeautyListItemViewHolder.k2().setTextSize(1, 14.0f);
                }
                if (c1391640mD1.LJ.LIZ && c1391640mD1.LIZ()) {
                    Object value = infiniBeautyListItemViewHolder.b.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((View) value).setVisibility(0);
                    infiniBeautyListItemViewHolder.k2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(infiniBeautyListItemViewHolder.k2().getContext(), R.color.__res_0x7f061b09));
                    infiniBeautyListItemViewHolder.k2().setFontType("medium");
                    infiniBeautyListItemViewHolder.k2().requestFocus();
                    infiniBeautyListItemViewHolder.h2().setBackground(ContextCompat.getDrawable(infiniBeautyListItemViewHolder.h2().getContext(), R.drawable.__res_0x7f08289f));
                    View view = infiniBeautyListItemViewHolder.a;
                    view.setContentDescription(view.getContext().getString(R.string.__res_0x7f110786, infiniBeautyListItemViewHolder.k2().getText()));
                } else {
                    Object value2 = infiniBeautyListItemViewHolder.b.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((View) value2).setVisibility(8);
                    infiniBeautyListItemViewHolder.k2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(infiniBeautyListItemViewHolder.k2().getContext(), R.color.__res_0x7f061b0b));
                    infiniBeautyListItemViewHolder.k2().setFontType("regular");
                    infiniBeautyListItemViewHolder.k2().clearFocus();
                    infiniBeautyListItemViewHolder.h2().setBackground(ContextCompat.getDrawable(infiniBeautyListItemViewHolder.h2().getContext(), R.drawable.__res_0x7f080a0f));
                    View view2 = infiniBeautyListItemViewHolder.a;
                    view2.setContentDescription(view2.getContext().getString(R.string.__res_0x7f110787, infiniBeautyListItemViewHolder.k2().getText()));
                }
                if (c1391640mD1.LJ.LJ && (!EditPageAddBeauty.LIZJ() || !c1391640mD1.LJIILIIL())) {
                    infiniBeautyListItemViewHolder.h2().setVisibility(0);
                } else {
                    infiniBeautyListItemViewHolder.h2().setVisibility(8);
                }
                Object value3 = infiniBeautyListItemViewHolder.e.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                View view3 = (View) value3;
                if ((!c1391640mD1.LIZJ.isEmpty()) && (!EditPageAddBeauty.LIZJ() || !c1391640mD1.LJIILIIL())) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view3.setVisibility(i2);
                if (c1391640mD1.LIZ()) {
                    infiniBeautyListItemViewHolder.a.setAlpha(1.0f);
                    infiniBeautyListItemViewHolder.a.setEnabled(true);
                } else {
                    infiniBeautyListItemViewHolder.a.setAlpha(0.5f);
                    infiniBeautyListItemViewHolder.a.setEnabled(false);
                }
                if (!c1391640mD1.LJIILL() && !c1391640mD1.LJIILLIIL() && !c1391640mD1.LJIILJJIL()) {
                    if (c1391640mD1.LJIILIIL()) {
                        if (EditPageAddBeauty.LIZJ()) {
                            infiniBeautyListItemViewHolder.j2().setActualImageResource(R.drawable.__res_0x7f0827af);
                        } else {
                            Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next2 = it2.next();
                                C1391640mD1 c1391640mD14 = (C1391640mD1) next2;
                                if (!c1391640mD14.LJIILLIIL() && c1391640mD14.LJ.LIZ) {
                                    obj = next2;
                                    break;
                                }
                            }
                            C1391640mD1 c1391640mD15 = (C1391640mD1) obj;
                            if (c1391640mD15 != null) {
                                SimpleDraweeView simpleDraweeViewJ2 = infiniBeautyListItemViewHolder.j2();
                                UrlModel urlModel = new UrlModel();
                                urlModel.setUri(c1391640mD15.LIZ.getIconUrl().getUri());
                                urlModel.setUrlList(c1391640mD15.LIZ.getIconUrl().getUrlList());
                                AbstractC1380720lvP abstractC1380720lvP = new AbstractC1380720lvP() { // from class: X.0lvQ
                                };
                                abstractC1380720lvP.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_fake_style", ProfileManager.VERSION));
                                AVFrescoHelper.bindImage(simpleDraweeViewJ2, urlModel, abstractC1380720lvP);
                            } else {
                                infiniBeautyListItemViewHolder.j2().setActualImageResource(R.drawable.__res_0x7f0827ae);
                            }
                        }
                    } else {
                        SimpleDraweeView simpleDraweeViewJ22 = infiniBeautyListItemViewHolder.j2();
                        UrlModel urlModel2 = new UrlModel();
                        urlModel2.setUri(c1391640mD1.LIZ.getIconUrl().getUri());
                        urlModel2.setUrlList(c1391640mD1.LIZ.getIconUrl().getUrlList());
                        AVFrescoHelper.bindImage(simpleDraweeViewJ22, urlModel2, new AbstractC1380720lvP() { // from class: X.0lvQ
                        });
                    }
                } else {
                    infiniBeautyListItemViewHolder.j2().setActualImageResource(R.drawable.__res_0x7f080a0c);
                }
                if (!C0G3X.LIZ(c1391640mD1.LIZ) && !c1391640mD1.LJIILIIL()) {
                    int i3 = C1390610mBM.LIZ[c1391640mD1.LJ.LJIIIIZZ.ordinal()];
                    if (i3 != 1 && i3 != 2) {
                        if (i3 == 3) {
                            InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CQCQ dealDownloadState: 222  ");
                            sb.append(c1391640mD1.LIZ.getName());
                            CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                            Object value4 = infiniBeautyListItemViewHolder.h.getValue();
                            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                            ((ValueAnimator) value4).cancel();
                            infiniBeautyListItemViewHolder.i2().setVisibility(8);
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
                        infiniBeautyListItemViewHolder.i2().setVisibility(0);
                        Object value5 = infiniBeautyListItemViewHolder.h.getValue();
                        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                        if (!((ValueAnimator) value5).isRunning()) {
                            Object value6 = infiniBeautyListItemViewHolder.h.getValue();
                            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                            ((ObjectAnimator) value6).start();
                        }
                    }
                } else {
                    infiniBeautyListItemViewHolder.i2().setVisibility(8);
                }
            }
            this.b.LIZIZ(c1391640mD1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mBF
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view4) {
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
    public C1390600mBL(C962200b2N config, InterfaceC1390530mBE beautyListAction, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(beautyListAction, "beautyListAction");
        this.a = config;
        this.b = beautyListAction;
        this.c = function1;
        this.d = new ArrayList();
    }
}
