package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLivePromotionCardApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveSystemMessage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E19, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E19 extends C1E16 {
    public final LifecycleOwner a;
    public final View b;
    public final TextView c;

    @Override // X.C1E16
    public final void unbind() {
    }

    @Override // X.C1E16
    public final void h2(FormatLiveBaseMessage message) {
        LiveData<C19900912my> promotionCardStatus;
        Intrinsics.checkNotNullParameter(message, "message");
        Context context = this.b.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IFormatLivePromotionCardApi iFormatLivePromotionCardApi = (IFormatLivePromotionCardApi) RipsDslKt.getRipsService(context, IFormatLivePromotionCardApi.class, RipsScene.FamiliarList);
        if (iFormatLivePromotionCardApi != null && (promotionCardStatus = iFormatLivePromotionCardApi.getPromotionCardStatus()) != null) {
            promotionCardStatus.observe(this.a, new C03IL(new ALambdaS933S0100000_49(this, 42)));
        }
        FormatLiveSystemMessage formatLiveSystemMessage = (FormatLiveSystemMessage) message;
        if (formatLiveSystemMessage.LIZJ == FormatLiveSystemMessage.SubType.ENTER_TIP.getType()) {
            this.c.setText(new SpannableString(String.valueOf(formatLiveSystemMessage.LIZIZ)));
            this.c.setMovementMethod(LinkMovementMethod.getInstance());
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getContext().getResources(), R.color.__res_0x7f060c48));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1E19(View msgView, LifecycleOwner lifecycleOwner) {
        super(msgView);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(msgView, "msgView");
        this.a = lifecycleOwner;
        this.b = msgView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
