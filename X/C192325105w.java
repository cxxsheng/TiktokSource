package X;

import X.C106T;
import Y.ACListenerS36S0300000_38;
import Y.ACListenerS65S0100000_28;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorIcon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192325105w extends C106T<AnchorCell, C192323105u> {
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192325105w(C106W c106w, String fragmentType) {
        super(c106w);
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        this.d = fragmentType;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1da9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C106T<AnchorCell, C192323105u>.c(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.105u
            public final SmartImageView e;
            public final DmtTextView f;
            public final DmtTextView g;
            public final Button h;
            public final /* synthetic */ C192325105w i;

            @Override // X.C106T.c
            public final void h2(AnchorCell cell) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(cell, "cell");
                super.h2(cell);
                AnchorIcon anchorIconLIZ = cell.LIZ();
                if (anchorIconLIZ == null || (strLIZ = anchorIconLIZ.LIZ()) == null) {
                    strLIZ = "";
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ);
                lightenImageRequestBuilderLoad.into(this.e);
                lightenImageRequestBuilderLoad.display();
                this.f.setText(cell.LIZJ());
                this.g.setText(cell.LIZIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS36S0300000_38(this, cell, this.i, 15));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS65S0100000_28(cell, 98));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                this.i = this;
                this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kz__res_0x7f0a4a8b);
                this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3pa_res_0x7f0ac0c5);
                this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3pb_res_0x7f0ac0c6);
                this.h = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cen);
            }
        };
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
        C106T.c holder = (C106T.c) viewHolder;
        AnchorCell cell = (AnchorCell) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(cell, "cell");
        holder.h2(cell);
        if (Intrinsics.areEqual(this.d, "enter_page")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
            eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
            eventMapBuilderNewBuilder.appendParam("game_name", cell.LIZJ());
            eventMapBuilderNewBuilder.appendParam("game_id", cell.getId());
            eventMapBuilderNewBuilder.appendParam("position", this.d);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_label_game_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.anchor.binder.game.GameItemViewBinder", "com.ss.android.ugc.aweme.anchor.binder.game.GameItemViewBinder", "onBindViewHolder", "(Lcom/ss/android/ugc/aweme/anchor/binder/game/GameItemViewBinder$GameHolder;Lcom/ss/android/ugc/aweme/anchor/api/model/AnchorCell;)V", "0");
        }
    }
}
