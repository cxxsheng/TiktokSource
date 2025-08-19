package X;

import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081560e8t implements SheetAction {
    public final Function2<LongPressPanelClickEvent, Bundle, Unit> a;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f082aac;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f1180f9;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f082aac;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.editPageImChat.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1081560e8t(Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2) {
        this.a = function2;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        InterfaceC1840010xsC interfaceC1840010xsC;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (this.a != null) {
            interfaceC1840010xsC = new InterfaceC1840010xsC() { // from class: X.0e8u
                @Override // X.InterfaceC1840010xsC
                public final void onDialogDismiss() {
                    Function2<LongPressPanelClickEvent, Bundle, Unit> function2 = this.LIZ.a;
                    if (function2 != null) {
                        function2.invoke(LongPressPanelClickEvent.DISMISS_DIALOG, null);
                    }
                }

                @Override // X.InterfaceC1840010xsC
                public final void onDialogShow() {
                    Function2<LongPressPanelClickEvent, Bundle, Unit> function2 = this.LIZ.a;
                    if (function2 != null) {
                        function2.invoke(LongPressPanelClickEvent.ON_DIALOG_SHOW, null);
                    }
                }

                @Override // X.InterfaceC1840010xsC
                public final void LIZJ(Bundle data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Function2<LongPressPanelClickEvent, Bundle, Unit> function2 = this.LIZ.a;
                    if (function2 != null) {
                        function2.invoke(LongPressPanelClickEvent.CLICK_IM_SHARE, data);
                    }
                }
            };
        } else {
            interfaceC1840010xsC = null;
        }
        IExternalContactSelectPanelService contactSelectPanelService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService();
        ChatEnterParams chatEnterParams = new ChatEnterParams();
        chatEnterParams.setEnterChatWithFloatMode(true);
        contactSelectPanelService.enterChooseContactForFeedMore(context, sharePackage, null, null, null, null, null, null, new ChooseMode.Button("分享"), false, false, null, null, null, true, true, chatEnterParams, false, interfaceC1840010xsC, true, false);
    }
}
