package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080830e7i extends OptionAction {
    public final IMContact h;
    public final LongPressPanelClickEvent i;
    public final Function2<LongPressPanelClickEvent, Bundle, Unit> j;
    public final Bundle k;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.i == LongPressPanelClickEvent.CLICK_IM_SHARE && Intrinsics.areEqual(((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.k47)).getText().toString(), v.getResources().getString(R.string.__res_0x7f11811f))) {
            this.a.LJJJJI();
        }
        LIZ(v);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        NextLiveData<Boolean> nextLiveData;
        String string;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        LongPressPanelClickEvent longPressPanelClickEvent = this.i;
        if (longPressPanelClickEvent == LongPressPanelClickEvent.CLICK_IM_SHARE) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.k47);
            if (Intrinsics.areEqual(textView.getText().toString(), v.getResources().getString(R.string.__res_0x7f11811f))) {
                if (this.h == null) {
                    UIUtils.displayToast(v.getContext(), R.string.__res_0x7f117386);
                    return;
                }
                IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
                IMContact iMContact = this.h;
                SharePackage sharePackage = this.a.n;
                sharePackage.getExtras().putString("im_share_enter_method", "click_postscript");
                Bundle extras = sharePackage.getExtras();
                Bundle bundle = this.k;
                if (bundle != null) {
                    string = bundle.getString("im_share_panel_type");
                } else {
                    string = null;
                }
                extras.putString("im_share_panel_type", string);
                sharePackage.getExtras().putBoolean("hideBottomTips", true);
                if (C0MZA.LIZ()) {
                    sharePackage.getExtras().putString("im_share_enter_from", "camera");
                    sharePackage.getExtras().putString("im_take_message_enter_method", "long_press");
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) currentActivity;
                } else {
                    fragmentActivity = null;
                }
                shareService.LJIJ(iMContact, sharePackage, fragmentActivity, null);
                return;
            }
            textView.setText(v.getResources().getString(R.string.__res_0x7f11811f));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f06103a));
            textView.setBackgroundResource(R.drawable.__res_0x7f0814f2);
            textView.setContentDescription(v.getResources().getString(R.string.__res_0x7f11811f));
            C1656390t62 c1656390t62LJJJJIZL = this.a.LJJJJIZL();
            if (c1656390t62LJJJJIZL != null && (nextLiveData = c1656390t62LJJJJIZL.d) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            Function2<LongPressPanelClickEvent, Bundle, Unit> function2 = this.j;
            if (function2 != null) {
                function2.invoke(this.i, this.k);
                return;
            }
            return;
        }
        Function2<LongPressPanelClickEvent, Bundle, Unit> function22 = this.j;
        if (function22 != null) {
            function22.invoke(longPressPanelClickEvent, this.k);
        }
        this.a.LJJJJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1080830e7i(ActionsManager actionsManager, IMContact iMContact, LongPressPanelClickEvent event, Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2, Bundle bundle) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(event, "event");
        this.h = iMContact;
        this.i = event;
        this.j = function2;
        this.k = bundle;
    }
}
