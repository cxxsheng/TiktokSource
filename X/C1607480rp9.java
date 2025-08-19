package X;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardPortraitInputDialog;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607480rp9 implements InterfaceC1607360rox {
    public AbstractC1607590rpK LIZIZ;
    public boolean LIZLLL;
    public View LJ;
    public final VSInputSectionType LIZ = VSInputSectionType.EMOJI;
    public final C1597460rYz LIZJ = new InterfaceC1607670rpS() { // from class: X.0rYz
        @Override // X.InterfaceC1607670rpS
        public final void LIZ(EditText editText) {
            KeyEvent keyEvent = new KeyEvent(0, 67);
            if (editText != null) {
                editText.dispatchKeyEvent(keyEvent);
            }
        }

        @Override // X.InterfaceC1607670rpS
        public final void LIZIZ(BaseEmoji baseEmoji, String str, EditText editText) {
            if (editText == null || baseEmoji == null) {
                return;
            }
            AbstractC1607590rpK abstractC1607590rpK = this.LIZ.LIZIZ;
            if (abstractC1607590rpK != null && abstractC1607590rpK.LJ() > 200) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119a83, Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)), 1);
                return;
            }
            if (TextUtils.isEmpty(baseEmoji.getDescription())) {
                return;
            }
            int selectionStart = editText.getSelectionStart();
            Editable text = editText.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            InterfaceC1584750rEU interfaceC1584750rEULJI = AnonymousClass0701.LJI();
            String description = baseEmoji.getDescription();
            VSMsgBoardPortraitInputDialog.Companion.getClass();
            text.insert(selectionStart, interfaceC1584750rEULJI.LIZIZ(description, VSMsgBoardPortraitInputDialog.textEmojiSizeInPx));
        }
    };

    @Override // X.InterfaceC1607360rox
    public final void LIZ() {
    }

    @Override // X.InterfaceC1607360rox
    public final AbstractC1607460rp7 LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1607360rox
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1607360rox
    public final VSInputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1607360rox
    public final void LJ() {
        AbstractC1607590rpK abstractC1607590rpK = this.LIZIZ;
        if (abstractC1607590rpK == null) {
            return;
        }
        int i = VSInputPanelSectionContainer.k;
        int iLJIJ = VSInputPanelSectionContainer.k;
        if (abstractC1607590rpK.LJIJ() != 0) {
            iLJIJ = abstractC1607590rpK.LJIJ();
        }
        View view = this.LJ;
        if (view != null) {
            LayoutParamExtensionsKt.LJIIJ(view, iLJIJ);
        }
    }

    @Override // X.InterfaceC1607360rox
    public final View LJIIIZ(AbstractC1607590rpK panelBridge) {
        boolean z;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        this.LIZIZ = panelBridge;
        if (!this.LIZLLL) {
            InterfaceC1584750rEU interfaceC1584750rEULJI = AnonymousClass0701.LJI();
            int i = VSInputPanelSectionContainer.k;
            VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ = panelBridge.LJIIZILJ();
            boolean z2 = false;
            if (vSInputPanelAttrsLJIIZILJ != null && vSInputPanelAttrsLJIIZILJ.isPad()) {
                z = true;
            } else {
                z = false;
            }
            VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2 = panelBridge.LJIIZILJ();
            if (vSInputPanelAttrsLJIIZILJ2 != null && vSInputPanelAttrsLJIIZILJ2.isPortrait()) {
                z2 = true;
            }
            this.LJ = interfaceC1584750rEULJI.LIZLLL(z, z2, new ALambdaS969S0100000_32(panelBridge, 85), new ALambdaS863S0100000_32(panelBridge, 274), new ALambdaS863S0100000_32(panelBridge, 275));
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, i);
            View view = this.LJ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            this.LIZLLL = true;
        }
        return this.LJ;
    }

    @Override // X.InterfaceC1607360rox
    public final void LJI(VSInputSectionType vSInputSectionType, View view) {
        C1607450rp6.LIZ(vSInputSectionType, view);
    }
}
