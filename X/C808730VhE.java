package X;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.ui.view.VcdBottomFloatHintView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0VhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C808730VhE extends ClickableSpan {
    public final /* synthetic */ VcdBottomFloatHintView a;

    public C808730VhE(VcdBottomFloatHintView vcdBottomFloatHintView) {
        this.a = vcdBottomFloatHintView;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f0601f2));
        textPaint.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        if (!TextUtils.isEmpty(this.a.e)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.a.e);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("vcd_relation_acquire_bar_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.view.VcdBottomFloatHintView", "com.ss.android.ugc.aweme.following.ui.view.VcdBottomFloatHintView$2", "onClick", "(Landroid/view/View;)V", "0");
        }
        Context context = this.a.getContext();
        InterfaceC808540Vgv interfaceC808540Vgv = new InterfaceC808540Vgv() { // from class: X.0VhF
            @Override // X.InterfaceC808540Vgv
            public final void onSuccess() {
                DmtToast.makePositiveToast(this.LIZ.a.getContext(), R.string.__res_0x7f11b64f).show();
                this.LIZ.a.setVisibility(8);
                this.LIZ.a.getClass();
                Function0<Unit> function0 = this.LIZ.a.f;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.InterfaceC808540Vgv
            public final void onFailed(int i, String str) {
                C808710VhC.LIZ(this.LIZ.a.getContext(), Integer.valueOf(i));
            }
        };
        C808510Vgs c808510Vgs = C808510Vgs.LIZ;
        C808510Vgs.LIZJ.LIZLLL(context, interfaceC808540Vgv);
    }
}
