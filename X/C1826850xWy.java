package X;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFresco;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1826850xWy extends C0RWV implements InterfaceC700690RTs {
    public C1827240xXb f;

    @Override // X.InterfaceC700690RTs
    public final void LJJJZ() {
        this.a.LJIJ(true);
    }

    @Override // X.InterfaceC700690RTs
    public final void LLLLL() {
        this.a.LJIJ(false);
    }

    public void onClick(View view) {
        int adapterPosition;
        ViewEventTracker.onViewClick(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Effect data = getData();
        if (data == null || -1 == (adapterPosition = getAdapterPosition())) {
            return;
        }
        this.c.requestSelectSticker(o2(adapterPosition, data));
    }

    public C709000Rkl o2(int i, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        int categoryPosition = getCategoryPosition();
        Bundle bundle = new Bundle();
        bundle.putString("tab_type", "main_panel");
        return new C709000Rkl(effect, i, categoryPosition, false, false, true, bundle, this, null, new ALambdaS847S0100000_16(this, 838), 280);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    /* renamed from: m2, reason: merged with bridge method [inline-methods] */
    public void bindDataActual(int i, Effect data) {
        boolean z;
        Function0<AbstractC1390720mBX> function0;
        Function0<AbstractC1390720mBX> function02;
        Function0<AbstractC1390720mBX> function03;
        StickerIconOptiConfig stickerIconOptiConfig;
        StickerIconOptiConfig stickerIconOptiConfig2;
        StickerIconOptiConfig stickerIconOptiConfig3;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.setText(data.getName());
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) data.getIconUrl().getUrlList());
        if (str != null) {
            C1827240xXb c1827240xXb = this.f;
            if (c1827240xXb != null && (stickerIconOptiConfig3 = c1827240xXb.LJJJJIZL) != null && stickerIconOptiConfig3.getEnable()) {
                z = true;
            } else {
                z = false;
            }
            AbstractC1390720mBX abstractC1390720mBXInvoke = null;
            if (z) {
                AVFresco.FrescoConfig frescoConfig = new AVFresco.FrescoConfig(this.a.getImageView());
                frescoConfig.url(str);
                if (this.b.getEffectIconClickTime() != -1 || this.b.LJIILL() != -1) {
                    StickerIconLoadListener.LIZ.getClass();
                    frescoConfig.requestListener(new C779970Ubw());
                    frescoConfig.controllerListener(new C1826750xWo(this.b, getLoadIconCallback()));
                }
                C1827240xXb c1827240xXb2 = this.f;
                if (c1827240xXb2 != null && (stickerIconOptiConfig2 = c1827240xXb2.LJJJJIZL) != null && stickerIconOptiConfig2.LIZIZ()) {
                    frescoConfig.config(Bitmap.Config.RGB_565);
                }
                C1827240xXb c1827240xXb3 = this.f;
                if (c1827240xXb3 != null && (stickerIconOptiConfig = c1827240xXb3.LJJJJIZL) != null && stickerIconOptiConfig.LIZ()) {
                    frescoConfig.autoPlay(true);
                }
                AVFresco aVFresco = AVFresco.INSTANCE;
                C1827240xXb c1827240xXb4 = this.f;
                if (c1827240xXb4 != null && (function03 = c1827240xXb4.LJJJJJL) != null) {
                    abstractC1390720mBXInvoke = function03.invoke();
                }
                aVFresco.getClass();
                AVFresco.LIZ(frescoConfig, abstractC1390720mBXInvoke);
            } else if (this.b.getEffectIconClickTime() == -1 && this.b.LJIILL() == -1) {
                EffectResourceStickerView effectResourceStickerView = this.a;
                C1827240xXb c1827240xXb5 = this.f;
                if (c1827240xXb5 != null && (function02 = c1827240xXb5.LJJJJJL) != null) {
                    abstractC1390720mBXInvoke = function02.invoke();
                }
                C1369740ldh.LJ(effectResourceStickerView, str, abstractC1390720mBXInvoke);
            } else {
                EffectResourceStickerView effectResourceStickerView2 = this.a;
                StickerIconLoadListener.LIZ.getClass();
                C779970Ubw c779970Ubw = new C779970Ubw();
                C1826750xWo c1826750xWo = new C1826750xWo(this.b, getLoadIconCallback());
                C1827240xXb c1827240xXb6 = this.f;
                if (c1827240xXb6 != null && (function0 = c1827240xXb6.LJJJJJL) != null) {
                    abstractC1390720mBXInvoke = function0.invoke();
                }
                C1369740ldh.LIZLLL(effectResourceStickerView2, str, c779970Ubw, c1826750xWo, abstractC1390720mBXInvoke);
            }
        }
        this.itemView.setContentDescription(data.getName());
        if (C0RQX.LJIJI(data)) {
            this.a.getImageView().setPadding((int) UIUtils.dip2Px(3.0f), (int) UIUtils.dip2Px(3.0f), (int) UIUtils.dip2Px(3.0f), (int) UIUtils.dip2Px(3.0f));
        } else {
            this.a.getImageView().setPadding(0, 0, 0, 0);
        }
        l2(getCategoryPosition(), i, data);
    }

    public void l2(int i, int i2, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        InterfaceC696770REq interfaceC696770REq = this.d;
        if (interfaceC696770REq != null && interfaceC696770REq.LLJLIL(i, i2, effect)) {
            if (C0RQX.LJJIIJZLJL(effect) && i2 == 1) {
                this.b.LJIIZILJ();
                if (this.b.LJIIJ() || this.b.LJII()) {
                    return;
                }
            }
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0xU3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.itemView.getParent() != null) {
                        this.a.itemView.performClick();
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1826850xWy(View itemView, EffectResourceStickerView stickerImageView, InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC1825220xUL<Effect> viewModel) {
        super(itemView, stickerImageView, stickerDataManager, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }
}
