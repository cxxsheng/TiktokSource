package com.bytedance.android.live.liveinteract.interact.audience.dialog;

import X.C0C07;
import X.C1621630sBy;
import X.C289910BHu;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkPadCommonBottomDialog;
import com.bytedance.android.livesdk.chatroom.model.ButtonInfo;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InteractAudienceGuestApplyDialog extends LinkPadCommonBottomDialog {
    public DataCenter dataCenter;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39b8;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    private final void resizeBubbleText() {
        int iLIZJ = C1621630sBy.LIZJ(13.0f);
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.osx).getLayoutParams();
        layoutParams.width = iLIZJ * ((TextView) findViewById(R.id.osx)).getText().length();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.osx), layoutParams);
    }

    public final void jumpToNextRadioEffectEntry() {
        boolean zBooleanValue;
        PluginProperty<List<ButtonInfo>> pluginProperty = C0C07.LLIFFJFJJ;
        List<ButtonInfo> listLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNull(listLIZ);
        if (!listLIZ.isEmpty()) {
            Boolean clickToNext = listLIZ.get(0).getClickToNext();
            if (clickToNext != null) {
                zBooleanValue = clickToNext.booleanValue();
            } else {
                zBooleanValue = false;
            }
            int size = listLIZ.size();
            if (zBooleanValue && size > 1) {
                listLIZ.remove(0);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, listLIZ);
            }
        }
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0270  */
    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestApplyDialog.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractAudienceGuestApplyDialog(Context context, DataCenter dataCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataCenter = dataCenter;
    }
}
