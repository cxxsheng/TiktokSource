package com.bytedance.android.live.broadcast.dialog;

import X.C1442200nWZ;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridLayout;
import android.widget.TextView;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewLiveToolbarMoreDialog extends CommonStandardBottomDialog {
    public final Integer bgColor;
    public final List<C1442200nWZ> buttonList;
    public ViewGroup dialogContainer;
    public final Integer dialogLayoutId;
    public GridLayout interactGridLayout;
    public final Integer itemLayoutId;
    public final int itemNum;
    public final String title;
    public TextView titleView;

    public final Integer getBgColor() {
        return this.bgColor;
    }

    public final List<C1442200nWZ> getButtonList() {
        return this.buttonList;
    }

    public final Integer getDialogLayoutId() {
        return this.dialogLayoutId;
    }

    public final Integer getItemLayoutId() {
        return this.itemLayoutId;
    }

    public final int getItemNum() {
        return this.itemNum;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        Integer num = this.dialogLayoutId;
        if (num != null) {
            return num.intValue();
        }
        return R.layout.__res_0x7f0d4037;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() throws Throwable {
        super.onAttachedToWindow();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        List<C1442200nWZ> list = this.buttonList;
        if (list != null) {
            for (C1442200nWZ c1442200nWZ : list) {
                PreviewToolbarButton previewToolbarButton = c1442200nWZ.LIZ;
                GridLayout gridLayout = this.interactGridLayout;
                Intrinsics.checkNotNull(layoutInflaterFrom);
                loadPreviewToolbarButton(previewToolbarButton, gridLayout, layoutInflaterFrom, c1442200nWZ.LIZJ, c1442200nWZ.LIZLLL, c1442200nWZ.LIZIZ);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.dialogContainer = (ViewGroup) findViewById(R.id.container);
        Integer num = this.bgColor;
        if (num != null) {
            int iIntValue = num.intValue();
            ViewGroup viewGroup = this.dialogContainer;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(iIntValue);
            }
        }
        TextView textView = (TextView) findViewById(R.id.rjr);
        this.titleView = textView;
        if (textView != null) {
            textView.setText(this.title);
        }
        GridLayout gridLayout = (GridLayout) findViewById(R.id.j8y);
        this.interactGridLayout = gridLayout;
        if (gridLayout != null) {
            gridLayout.setColumnCount(this.itemNum);
        }
        GridLayout gridLayout2 = this.interactGridLayout;
        if (gridLayout2 != null) {
            gridLayout2.requestLayout();
        }
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void loadPreviewToolbarButton(com.bytedance.android.live.broadcast.dialog.PreviewToolbarButton r7, android.view.ViewGroup r8, android.view.LayoutInflater r9, kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r10, boolean r11, X.C1442210nWa r12) throws java.lang.Throwable {
        /*
            r6 = this;
            android.widget.GridLayout r0 = r6.interactGridLayout
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.Integer r0 = r6.itemLayoutId
            if (r0 == 0) goto Lb7
            int r1 = r0.intValue()
        Ld:
            r0 = 0
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r9, r1, r8, r0)
            r5 = 0
            if (r3 == 0) goto Lb4
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            if (r2 == 0) goto L24
            int r1 = X.C1621630sBy.LJJIFFI()
            int r0 = r6.itemNum
            int r1 = r1 / r0
            r2.width = r1
        L24:
            if (r3 == 0) goto Lb4
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
            r0 = 2131391530(0x7f0a742a, float:1.8403662E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            r0 = 2131391531(0x7f0a742b, float:1.8403664E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r0 = 2131391529(0x7f0a7429, float:1.840366E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L40:
            if (r5 == 0) goto L5c
            int r0 = r7.getIconDrawableId()
            r5.setBackgroundResource(r0)
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            if (r1 == 0) goto L57
            int r0 = r12.LIZ
            r1.width = r0
            int r0 = r12.LIZIZ
            r1.height = r0
        L57:
            if (r5 == 0) goto L5c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r1)
        L5c:
            if (r4 == 0) goto L6f
            int r0 = r7.getTextId()
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r4.setText(r0)
            int r0 = r12.LIZJ
            float r0 = (float) r0
            r4.setTextSize(r0)
        L6f:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r12.LIZLLL
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8a
            java.lang.Integer r0 = r12.LJ
            if (r0 == 0) goto L8a
            int r0 = r0.intValue()
            if (r2 == 0) goto L8a
            r2.setBackgroundResource(r0)
        L8a:
            if (r11 != 0) goto La7
            if (r3 == 0) goto L93
            r0 = 1056964608(0x3f000000, float:0.5)
            r3.setAlpha(r0)
        L93:
            if (r2 == 0) goto L9f
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 209(0xd1, float:2.93E-43)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L9f:
            if (r3 == 0) goto La6
            if (r8 == 0) goto La6
            r8.addView(r3)
        La6:
            return
        La7:
            if (r2 == 0) goto L9f
            Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
            r0 = 54
            r1.<init>(r10, r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            goto L9f
        Lb4:
            r4 = r5
            r2 = r5
            goto L40
        Lb7:
            r1 = 2131574844(0x7f0d403c, float:1.8775467E38)
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.PreviewLiveToolbarMoreDialog.loadPreviewToolbarButton(com.bytedance.android.live.broadcast.dialog.PreviewToolbarButton, android.view.ViewGroup, android.view.LayoutInflater, kotlin.jvm.functions.Function1, boolean, X.0nWa):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewLiveToolbarMoreDialog(Context context, Integer num, Integer num2, String str, Integer num3, List<C1442200nWZ> buttonList, boolean z, int i) {
        super(context, false, z, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        this.dialogLayoutId = num;
        this.itemLayoutId = num2;
        this.title = str;
        this.bgColor = num3;
        this.buttonList = buttonList;
        this.itemNum = i;
    }
}
