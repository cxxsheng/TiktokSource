package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0nHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432650nHA extends RecyclerView.Adapter<C1432660nHB> {
    public final LiveEffectContextFactoryDelegate$Type a;
    public final LiveEffectScene b;
    public final String c;
    public final C1432210nGS d;
    public final InterfaceC1432800nHP e;
    public final Lazy f;
    public final Lazy g;
    public final List<Sticker> h;
    public final List<Long> i;
    public long j;
    public boolean k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.h).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        final C1432660nHB holder = (C1432660nHB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0nHC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.getOrNull(this.a.h, holder.getAdapterPosition());
                if (sticker != null) {
                    C1432650nHA c1432650nHA = this.a;
                    C1432660nHB c1432660nHB = holder;
                    c1432650nHA.e.LIZJ(c1432660nHB.getAdapterPosition(), sticker, c1432650nHA.c);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        final C1432660nHB holder = (C1432660nHB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0nHD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.getOrNull(this.a.h, holder.getAdapterPosition());
                if (sticker != null) {
                    C1432650nHA c1432650nHA = this.a;
                    c1432650nHA.e.LIZ(sticker, c1432650nHA.c);
                }
            }
        });
    }

    public final void LLLLJI(Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        int iIndexOf = ((ArrayList) this.i).indexOf(Long.valueOf(sticker.getId()));
        if (iIndexOf >= 0) {
            ((ArrayList) this.h).set(iIndexOf, sticker);
            notifyItemChanged(iIndexOf, "payload");
        }
    }

    public final void LLLLLILLIL(C10859046k c10859046k, boolean z) {
        TextUtils.TruncateAt truncateAt;
        int i;
        if (c10859046k != null) {
            c10859046k.setMarqueeEnable(z);
            c10859046k.setSelected(z);
            if (z) {
                truncateAt = TextUtils.TruncateAt.MARQUEE;
            } else {
                truncateAt = null;
            }
            c10859046k.setEllipsize(truncateAt);
            if (z) {
                i = 8388611;
            } else {
                i = 17;
            }
            c10859046k.setGravity(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC1432220nGT interfaceC1432220nGT = this.d.LIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1432660nHB(interfaceC1432220nGT.LIZ(context));
    }

    public static void LLLLLJLJLL(Sticker sticker, C1432660nHB c1432660nHB) {
        if (sticker.getTopTips().length() > 0) {
            TextView textView = c1432660nHB.h;
            if (textView != null) {
                textView.setVisibility(0);
                c1432660nHB.h.setText(sticker.getTopTips());
                return;
            }
            return;
        }
        TextView textView2 = c1432660nHB.h;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final void LLLLLIL(Sticker sticker, C1432660nHB c1432660nHB) {
        int i;
        int i2 = 0;
        if (sticker.isAigcSticker()) {
            Object value = this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (!((LiveEffectAigcTaskManager) value).LJIIJ) {
                sticker.setDownloaded(false);
            }
        }
        View view = c1432660nHB.e;
        if (view != null) {
            if (sticker.isDownloading()) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = c1432660nHB.d;
        if (view2 != null) {
            if (sticker.isDownloaded()) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r2 == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLL(com.bytedance.android.livesdkapi.depend.model.Sticker r6, X.C1432660nHB r7) {
        /*
            r5 = this;
            boolean r0 = r5.k
            r3 = 0
            if (r0 != 0) goto L46
            boolean r0 = r6.isAigcSticker()
            if (r0 == 0) goto L5e
            kotlin.Lazy r0 = r5.g
            java.lang.Object r2 = r0.getValue()
            java.lang.String r4 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager r2 = (com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager) r2
            long r0 = r6.getId()
            java.util.List r0 = r2.LJIIJ(r0)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5c
            kotlin.Lazy r0 = r5.g
            java.lang.Object r2 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager r2 = (com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager) r2
            long r0 = r6.getId()
            boolean r0 = r2.LJIIIIZZ(r0)
            if (r0 == 0) goto L5c
            r2 = 1
        L3e:
            com.bytedance.android.live.effect.api.LiveEffectScene r1 = r5.b
            com.bytedance.android.live.effect.api.LiveEffectScene r0 = com.bytedance.android.live.effect.api.LiveEffectScene.Live
            if (r1 != r0) goto L5e
            if (r2 != 0) goto L5e
        L46:
            android.view.View r0 = r7.a
            if (r0 == 0) goto L4d
            r0.setVisibility(r3)
        L4d:
            X.046k r1 = r7.g
            if (r1 == 0) goto L5b
            r0 = 2131107579(0x7f061efb, float:1.7827741E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r1.setTextColor(r0)
        L5b:
            return
        L5c:
            r2 = 0
            goto L3e
        L5e:
            android.view.View r1 = r7.a
            if (r1 == 0) goto L66
            r0 = 4
            r1.setVisibility(r0)
        L66:
            X.046k r1 = r7.g
            if (r1 == 0) goto L5b
            r0 = -1
            r1.setTextColor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1432650nHA.LLLLL(com.bytedance.android.livesdkapi.depend.model.Sticker, X.0nHB):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLJIL(com.bytedance.android.livesdkapi.depend.model.Sticker r7, X.C1432660nHB r8) {
        /*
            r6 = this;
            long r3 = r6.j
            long r1 = r7.getId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r4 = 0
            r2 = 1
            if (r0 != 0) goto L7b
            r5 = 1
        Ld:
            java.lang.String r3 = ""
            r1 = 4
            if (r5 == 0) goto L6e
            android.view.View r0 = r8.c
            if (r0 == 0) goto L19
            r0.setVisibility(r4)
        L19:
            r7.setDownloaded(r2)
            android.view.View r0 = r8.d
            if (r0 == 0) goto L23
            r0.setVisibility(r1)
        L23:
            java.lang.String r0 = r7.getName()
            if (r0 == 0) goto L68
            java.lang.String r0 = r7.getName()
            if (r0 != 0) goto L30
            r0 = r3
        L30:
            int r1 = r0.length()
            r0 = 5
            if (r1 <= r0) goto L68
            X.046k r0 = r8.g
            r6.LLLLLILLIL(r0, r2)
        L3c:
            android.view.View r0 = r8.itemView
            r0.setFocusable(r2)
            android.view.View r0 = r8.itemView
            r0.setImportantForAccessibility(r2)
            android.view.View r2 = r8.itemView
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getName()
            if (r0 == 0) goto L53
            r3 = r0
        L53:
            r1.append(r3)
            if (r5 == 0) goto L65
            java.lang.String r0 = " 已选中"
        L5a:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setContentDescription(r0)
            return
        L65:
            java.lang.String r0 = " 未选中"
            goto L5a
        L68:
            X.046k r0 = r8.g
            r6.LLLLLILLIL(r0, r4)
            goto L3c
        L6e:
            android.view.View r0 = r8.c
            if (r0 == 0) goto L75
            r0.setVisibility(r1)
        L75:
            X.046k r0 = r8.g
            r6.LLLLLILLIL(r0, r4)
            goto L3c
        L7b:
            r5 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1432650nHA.LLLLLJIL(com.bytedance.android.livesdkapi.depend.model.Sticker, X.0nHB):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final C1432660nHB holder, int i) {
        String str;
        List<String> listLIZIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Sticker sticker = (Sticker) ((ArrayList) this.h).get(i);
        if (holder.b instanceof SimpleDraweeView) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            C1484910odS icon = sticker.getIcon();
            if (icon != null && (listLIZIZ = icon.LIZIZ()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ);
            } else {
                str = null;
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            ((DraweeView) holder.b).setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        } else {
            C1484910odS icon2 = sticker.getIcon();
            if (icon2 != null) {
                ImageUtil.LJ(holder.b, icon2.LJ(), 0);
            }
        }
        C10859046k c10859046k = holder.g;
        if (c10859046k != null) {
            c10859046k.setText(sticker.getName());
        }
        LLLLL(sticker, holder);
        ((InterfaceC1433100nHt) this.f.getValue()).LIZIZ(sticker.getEffect(), true, new InterfaceC1434060nJR() { // from class: X.0nHI
            @Override // X.InterfaceC1434060nJR
            public final void LIZ(boolean z) {
                sticker.setDownloaded(z);
                this.LLLLLIL(sticker, holder);
            }
        });
        LLLLLJIL(sticker, holder);
        LLLLLJLJLL(sticker, holder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(this, sticker, 76));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1432660nHB holder = (C1432660nHB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Sticker sticker = (Sticker) ((ArrayList) this.h).get(i);
        LLLLL(sticker, holder);
        LLLLLIL(sticker, holder);
        LLLLLJIL(sticker, holder);
        LLLLLJLJLL(sticker, holder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(this, sticker, 76));
    }

    public C1432650nHA(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String tabKey, C1432210nGS styleConfig, C1431920nFz liveStickerListAdapterListener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
        Intrinsics.checkNotNullParameter(liveStickerListAdapterListener, "liveStickerListAdapterListener");
        this.a = type;
        this.b = scene;
        this.c = tabKey;
        this.d = styleConfig;
        this.e = liveStickerListAdapterListener;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 505));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, BuildConfig.VERSION_CODE));
        this.h = new ArrayList();
        this.i = new ArrayList();
    }
}
