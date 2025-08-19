package com.bytedance.android.live.effect.sticker.ui;

import X.C1621630sBy;
import X.C946770adU;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StickerIntroductionInfoAdapter extends RecyclerView.Adapter<C946770adU> {
    public final List<Sticker.EffectSubTipInfo> a = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes12.dex */
    public static final class StickerIntroductionInfoType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StickerIntroductionInfoType[] $VALUES;
        public static final StickerIntroductionInfoType Normal;
        public static final StickerIntroductionInfoType PlaceHolder;

        public static EnumEntries<StickerIntroductionInfoType> getEntries() {
            return $ENTRIES;
        }

        public static StickerIntroductionInfoType[] values() {
            return (StickerIntroductionInfoType[]) $VALUES.clone();
        }

        static {
            StickerIntroductionInfoType stickerIntroductionInfoType = new StickerIntroductionInfoType("Normal", 0);
            Normal = stickerIntroductionInfoType;
            StickerIntroductionInfoType stickerIntroductionInfoType2 = new StickerIntroductionInfoType("PlaceHolder", 1);
            PlaceHolder = stickerIntroductionInfoType2;
            StickerIntroductionInfoType[] stickerIntroductionInfoTypeArr = {stickerIntroductionInfoType, stickerIntroductionInfoType2};
            $VALUES = stickerIntroductionInfoTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stickerIntroductionInfoTypeArr);
        }

        public static StickerIntroductionInfoType valueOf(String str) {
            return (StickerIntroductionInfoType) Enum.valueOf(StickerIntroductionInfoType.class, str);
        }

        public StickerIntroductionInfoType(String str, int i) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        StickerIntroductionInfoType stickerIntroductionInfoType;
        if (((Sticker.EffectSubTipInfo) ((ArrayList) this.a).get(i)).getTipImageUrl().length() == 0) {
            stickerIntroductionInfoType = StickerIntroductionInfoType.PlaceHolder;
        } else {
            stickerIntroductionInfoType = StickerIntroductionInfoType.Normal;
        }
        return stickerIntroductionInfoType.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C946770adU holder = (C946770adU) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(((Sticker.EffectSubTipInfo) ((ArrayList) this.a).get(i)).getTipImageUrl());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        SimpleDraweeView simpleDraweeView = holder.a;
        if (simpleDraweeView != null) {
            simpleDraweeView.setController(abstractDraweeControllerBuild);
        }
        TextView textView = holder.b;
        if (textView != null) {
            textView.setText(((Sticker.EffectSubTipInfo) ((ArrayList) this.a).get(i)).getTip());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == StickerIntroductionInfoType.Normal.ordinal()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3b23, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C946770adU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View view = new View(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams(C1621630sBy.LIZJ(90.0f), C1621630sBy.LIZJ(90.0f)));
        return new C946770adU(view);
    }
}
