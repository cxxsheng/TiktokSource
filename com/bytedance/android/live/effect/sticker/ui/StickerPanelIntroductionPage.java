package com.bytedance.android.live.effect.sticker.ui;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class StickerPanelIntroductionPage extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    private final StickerIntroductionInfoAdapter getAdapter() {
        return (StickerIntroductionInfoAdapter) this.g.getValue();
    }

    private final ImageView getBackButton() {
        return (ImageView) this.a.getValue();
    }

    private final SimpleDraweeView getSingeIntroductionImageView() {
        return (SimpleDraweeView) this.e.getValue();
    }

    private final TextView getSingeIntroductionTextView() {
        return (TextView) this.f.getValue();
    }

    private final TextView getTitleTextView() {
        return (TextView) this.b.getValue();
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.c.getValue();
    }

    public final ConstraintLayout getSingeIntroductionItem() {
        return (ConstraintLayout) this.d.getValue();
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView titleTextView = getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setText(title);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.StickerPanelIntroductionPage", "com_bytedance_android_live_effect_sticker_ui_StickerPanelIntroductionPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIntroductionInfoList(List<Sticker.EffectSubTipInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return;
        }
        if (list.size() == 1) {
            Sticker.EffectSubTipInfo effectSubTipInfo = (Sticker.EffectSubTipInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            RecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            if (effectSubTipInfo != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(effectSubTipInfo.getTipImageUrl());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                SimpleDraweeView singeIntroductionImageView = getSingeIntroductionImageView();
                if (singeIntroductionImageView != null) {
                    singeIntroductionImageView.setController(abstractDraweeControllerBuild);
                }
                TextView singeIntroductionTextView = getSingeIntroductionTextView();
                if (singeIntroductionTextView != null) {
                    singeIntroductionTextView.setText(effectSubTipInfo.getTip());
                }
            }
            ConstraintLayout singeIntroductionItem = getSingeIntroductionItem();
            if (singeIntroductionItem != null) {
                singeIntroductionItem.setVisibility(0);
                return;
            }
            return;
        }
        ConstraintLayout singeIntroductionItem2 = getSingeIntroductionItem();
        if (singeIntroductionItem2 != null) {
            singeIntroductionItem2.setVisibility(4);
        }
        StickerIntroductionInfoAdapter adapter = getAdapter();
        adapter.getClass();
        ((ArrayList) adapter.a).clear();
        ((ArrayList) adapter.a).addAll(list);
        ((ArrayList) adapter.a).add(0, new Sticker.EffectSubTipInfo("", ""));
        ((ArrayList) adapter.a).add(new Sticker.EffectSubTipInfo("", ""));
        adapter.notifyDataSetChanged();
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.04vK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView3 = this.a.getRecyclerView();
                if (recyclerView3 != null) {
                    recyclerView3.setVisibility(0);
                }
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerPanelIntroductionPage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerPanelIntroductionPage(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 274));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 279));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 275));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 277));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 276));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 278));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(324));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3b36, this);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        new LinearSnapHelper().attachToRecyclerView(getRecyclerView());
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getAdapter());
        }
        ImageView backButton = getBackButton();
        if (backButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backButton, new ACListenerS40S0100000_2(this, 330));
        }
    }
}
