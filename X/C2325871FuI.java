package X;

import android.app.Activity;
import android.content.Context;
import android.text.Selection;
import android.text.Spannable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.expend.DetailTextDialog;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325871FuI implements InterfaceC2326631FvW {
    public final ShoppingGuideViewModel LIZ;
    public final C2324911Fsk LIZIZ;

    public C2325871FuI(ShoppingGuideViewModel shoppingGuideViewModel, C2324911Fsk c2324911Fsk) {
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = c2324911Fsk;
    }

    @Override // X.InterfaceC2326631FvW
    public final void LIZ(int i, long j, View view, String data) {
        CharSequence text;
        Spannable spannable;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if (activityLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DetailTextDialog(this.LIZ, activityLIZ, data, i, j, this.LIZIZ));
            if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                text = textView.getText();
            } else {
                text = null;
            }
            if ((text instanceof Spannable) && (spannable = (Spannable) text) != null) {
                Selection.removeSelection(spannable);
            }
        }
        C2324911Fsk c2324911Fsk = this.LIZIZ;
        view.getContext();
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        ecomModuleClickEvent.LJIIL = c2324911Fsk;
        ecomModuleClickEvent.LJFF = "watch_all";
        ecomModuleClickEvent.LJ = "button";
        ecomModuleClickEvent.LIZJ(this.LIZ, null, null);
    }
}
