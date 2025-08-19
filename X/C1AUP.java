package X;

import Y.ACListenerS2S0301000_4;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AUP extends C1AUW<C1AUR<?>> {
    public final C08UD a;
    public final List<Object> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.getClass();
    }

    public C1AUP(C08UD onComposeAdapterListener) {
        Intrinsics.checkNotNullParameter(onComposeAdapterListener, "onComposeAdapterListener");
        this.a = onComposeAdapterListener;
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.10aI
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeChanged positionStart =");
                sb.append(i);
                sb.append(",itemCount=");
                sb.append(i2);
                C1783520wP5.LIZ("CloneXComposeAdapter", StringBuilderCache.release(sb));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeInserted positionStart =");
                sb.append(i);
                sb.append(",itemCount=");
                sb.append(i2);
                C1783520wP5.LIZ("CloneXComposeAdapter", StringBuilderCache.release(sb));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeRemoved positionStart =");
                sb.append(i);
                sb.append(",itemCount=");
                sb.append(i2);
                C1783520wP5.LIZ("CloneXComposeAdapter", StringBuilderCache.release(sb));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeMoved fromPosition =");
                sb.append(i);
                sb.append(",toPosition=");
                sb.append(i2);
                sb.append(",itemCount=");
                sb.append(i3);
                C1783520wP5.LIZ("CloneXComposeAdapter", StringBuilderCache.release(sb));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                super.onItemRangeChanged(i, i2, obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeChanged positionStart =");
                sb.append(i);
                sb.append(",itemCount=");
                sb.append(i2);
                C1783520wP5.LIZ("CloneXComposeAdapter", StringBuilderCache.release(sb));
            }
        });
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = ((ArrayList) this.b).get(i);
        if (obj instanceof ComposeUserModel) {
            ComposeUserModel composeUserModel = (ComposeUserModel) obj;
            if (composeUserModel.LIZJ && composeUserModel.LJFF) {
                return 4;
            }
            if (composeUserModel.LJFF()) {
                return 1;
            }
            return 2;
        }
        return 5;
    }

    @Override // X.C1AUW
    public final void LLLLIL(C1AUX c1aux, int i) {
        C1AUR holder = (C1AUR) c1aux;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2();
    }

    @Override // X.C1AUW
    public final void LLLLL(C1AUX c1aux, int i) {
        C1AUR holder = (C1AUR) c1aux;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.i2(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        final SmartCircleImageView smartCircleImageView = new SmartCircleImageView(parent.getContext());
                        int i2 = C1AUY.LIZJ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartCircleImageView, new RecyclerView.LayoutParams(i2, i2));
                        return new C1AUR<ComposeUserModel>(smartCircleImageView) { // from class: X.1AUU
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(smartCircleImageView);
                                Intrinsics.checkNotNullParameter(smartCircleImageView, "view");
                            }
                        };
                    }
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    final C047U c047u = new C047U(context, null);
                    int i3 = C1AUY.LIZJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c047u, new RecyclerView.LayoutParams(i3, i3));
                    return new C1AUR<C1902560zV5>(c047u) { // from class: X.1AUV
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c047u);
                            Intrinsics.checkNotNullParameter(c047u, "view");
                        }
                    };
                }
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C04FC c04fc = new C04FC(context2, null);
                float f = C1AUY.LIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04fc, new RecyclerView.LayoutParams((int) ((160.0f * f) / 124.0f), (int) ((f * 146.0f) / 124.0f)));
                return new C1AUT(c04fc);
            }
            final SmartCircleImageView smartCircleImageView2 = new SmartCircleImageView(parent.getContext());
            int i4 = C1AUY.LIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartCircleImageView2, new RecyclerView.LayoutParams(i4, i4));
            return new C1AUR<ComposeUserModel>(smartCircleImageView2) { // from class: X.1AUS
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(smartCircleImageView2);
                    Intrinsics.checkNotNullParameter(smartCircleImageView2, "view");
                }
            };
        }
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C04FB c04fb = new C04FB(context3, null);
        float f2 = C1AUY.LIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04fb, new RecyclerView.LayoutParams((int) ((160.0f * f2) / 124.0f), (int) ((f2 * 146.0f) / 124.0f)));
        return new C1AUQ(c04fb);
    }

    @Override // X.C1AUW
    public final void LLLLJI(C1AUX c1aux, int i) {
        File file;
        C047U c047u;
        C047U c047u2;
        C1AUR holder = (C1AUR) c1aux;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object composeUserModel = ((ArrayList) this.b).get(i);
        if (holder instanceof C1AUV) {
            Intrinsics.checkNotNull(composeUserModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.MyColorTestObj");
            C1902560zV5 myColorTestObj = (C1902560zV5) composeUserModel;
            Intrinsics.checkNotNullParameter(myColorTestObj, "myColorTestObj");
            View view = holder.itemView;
            if ((view instanceof C047U) && (c047u2 = (C047U) view) != null) {
                c047u2.setColor(myColorTestObj.LIZ);
            }
            View view2 = holder.itemView;
            if ((view2 instanceof C047U) && (c047u = (C047U) view2) != null) {
                c047u.setNumber(i);
            }
        } else if (holder instanceof C1AUQ) {
            C1AUQ c1auq = (C1AUQ) holder;
            Intrinsics.checkNotNull(composeUserModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel");
            ComposeUserModel composeUserModel2 = (ComposeUserModel) composeUserModel;
            Intrinsics.checkNotNullParameter(composeUserModel2, "composeUserModel");
            c1auq.itemView.setContentDescription(composeUserModel2.LIZJ());
            C1883240yzv.LIZ(c1auq.b, composeUserModel2.LIZ(), new Object(), new C1883960z15());
        } else if (holder instanceof C1AUU) {
            Intrinsics.checkNotNull(composeUserModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel");
            ComposeUserModel composeUserModel3 = (ComposeUserModel) composeUserModel;
            Intrinsics.checkNotNullParameter(composeUserModel3, "composeUserModel");
            holder.itemView.setContentDescription(composeUserModel3.LIZJ());
            UrlModel urlModel = composeUserModel3.LIZIZ();
            View view3 = holder.itemView;
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
            SmartImageView smartImageView = (SmartImageView) view3;
            Intrinsics.checkNotNullParameter(smartImageView, "smartImageView");
            Intrinsics.checkNotNullParameter(urlModel, "urlModel");
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(false);
            lightenImageRequestBuilderLoad.placeholder(R.color.BGInput);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display(null);
        } else if (holder instanceof C1AUT) {
            Intrinsics.checkNotNull(composeUserModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel");
            Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
            C04FC c04fc = ((C1AUT) holder).b;
            int[] iArrLIZ = C10K4.LIZ(102);
            c04fc.getClass();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f084253);
            lightenImageRequestBuilderLoad2.LIZLLL(iArrLIZ);
            lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad2.LJJIZ = false;
            lightenImageRequestBuilderLoad2.into(c04fc);
            lightenImageRequestBuilderLoad2.display();
        } else if (holder instanceof C1AUS) {
            Intrinsics.checkNotNull(composeUserModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel");
            ComposeUserModel composeUserModel4 = (ComposeUserModel) composeUserModel;
            Intrinsics.checkNotNullParameter(composeUserModel4, "composeUserModel");
            holder.itemView.setContentDescription(composeUserModel4.LIZJ());
            if (composeUserModel4.LIZJ && composeUserModel4.LJFF) {
                file = new File(C1AVY.b.LJIIIZ().LIZJ());
            } else {
                file = new File("");
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(file);
            View view4 = holder.itemView;
            Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
            lightenImageRequestBuilderLoad3.into((SmartImageView) view4);
            lightenImageRequestBuilderLoad3.display();
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS2S0301000_4(i, this, composeUserModel, itemView, 11));
    }
}
