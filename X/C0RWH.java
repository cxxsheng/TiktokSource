package X;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RWH, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RWH extends BaseStickerViewHolder<Effect> {
    public final EffectResourceStickerView a;
    public final InterfaceC700130RRo b;
    public final int c;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void bindDataActual(Effect effect, int i) {
        final String strOptString;
        ViewGroup viewGroup;
        String strOptString2;
        Effect data = effect;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.setText(data.getName());
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) data.getIconUrl().getUrlList());
        if (str != null) {
            C1369740ldh.LIZJ(this.a, str);
        }
        this.itemView.setContentDescription(data.getName());
        TextView textView = new TextView(this.itemView.getContext());
        textView.setPadding((int) UIUtils.dip2Px(3.0f), 0, (int) UIUtils.dip2Px(3.0f), 0);
        textView.setTextSize(1, 9.0f);
        textView.setTextColor(-1);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) UIUtils.dip2Px(14.0f));
        layoutParams.setMargins((int) UIUtils.dip2Px(3.0f), (int) UIUtils.dip2Px(3.0f), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setGravity(17);
        textView.setText(this.itemView.getContext().getString(R.string.__res_0x7f1122ff));
        String extra = data.getExtra();
        if (extra != null && (strOptString2 = new JSONObject(extra).optString("template_des")) != null && strOptString2.length() > 0) {
            textView.setText(strOptString2);
        }
        float fDip2Px = UIUtils.dip2Px(7.0f);
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZLLL(0);
        c0qz3.LIZIZ(this.c);
        c0qz3.LJIIIIZZ = new float[]{fDip2Px, fDip2Px, 0.0f, 0.0f, fDip2Px, fDip2Px, 0.0f, 0.0f};
        textView.setBackground(c0qz3.LIZ());
        View imageViewContainer = this.a.getImageViewContainer();
        if ((imageViewContainer instanceof FrameLayout) && (viewGroup = (ViewGroup) imageViewContainer) != null) {
            viewGroup.addView(textView);
        }
        String extra2 = data.getExtra();
        if (extra2 == null || (strOptString = new JSONObject(extra2).optString("template_id")) == null) {
            strOptString = "";
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0RWI
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                if (-1 != this.d.getAdapterPosition() && strOptString.length() != 0) {
                    this.d.b.stickerChanges().LJII().getClickEvent().setValue(new Pair<>(strOptString, this.d.itemView));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(500L);
            }
        });
        this.b.stickerChanges().LJII().getShowEvent().setValue(strOptString);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void bindStateActual(Effect data, CommonDataState state, Integer num) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        this.a.LJIJJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RWH(View itemView, EffectResourceStickerView stickerImageView, InterfaceC700130RRo stickerDataManager, int i) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        this.a = stickerImageView;
        this.b = stickerDataManager;
        this.c = i;
    }
}
