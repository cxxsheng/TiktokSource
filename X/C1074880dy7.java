package X;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dy7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074880dy7 implements IBaseEmojiView {
    public final InterfaceC1074890dy8 LIZ;
    public final EditText LIZIZ;
    public final InputConnection LIZJ;

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void inputEmojiClick(String str, String str2) {
        IBaseEmojiView.CC.$default$inputEmojiClick(this, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ boolean isEditInputEmpty() {
        return IBaseEmojiView.CC.$default$isEditInputEmpty(this);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onEmojiPanelShow(IEmojiType iEmojiType) {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onTabSelected(boolean z, int i) {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void searchGif() {
        this.LIZ.onEmojiSearchClick();
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void sendMsg() {
        this.LIZ.onSendMsg();
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final String getTextFromEditText() {
        return this.LIZIZ.getText().toString();
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onKeyCode(int i) {
        if (i == 67) {
            KeyEvent keyEvent = new KeyEvent(0, 67);
            InputConnection inputConnection = this.LIZJ;
            if (inputConnection != null) {
                inputConnection.sendKeyEvent(keyEvent);
            } else {
                this.LIZIZ.dispatchKeyEvent(keyEvent);
            }
        }
    }

    public C1074880dy7(EditText editText, InterfaceC1074890dy8 listener) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = editText;
        this.LIZJ = editText.onCreateInputConnection(new EditorInfo());
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void inputEmoji(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        EmojiServiceProxy.get().getSmallService().addEmojiUsage(emojiText);
        if (this.LIZ.interceptEmojiClick(emojiText, i)) {
            return;
        }
        if (i == 2) {
            this.LIZ.onEmojiClick(emojiText, i);
        }
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            return;
        }
        int selectionStart = this.LIZIZ.getSelectionStart();
        int selectionEnd = this.LIZIZ.getSelectionEnd();
        int iMax = Math.max(0, selectionStart);
        int iMax2 = Math.max(0, selectionEnd);
        if (iMax == iMax2) {
            this.LIZIZ.getText().insert(iMax, emojiText);
        } else {
            try {
                this.LIZIZ.getText().replace(iMax, iMax2, emojiText);
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.rep5.im.emo12", "inpem", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        int length = iMax + emojiText.length();
        if (length >= this.LIZIZ.length()) {
            EditText editText = this.LIZIZ;
            editText.setSelection(editText.length());
        } else {
            this.LIZIZ.setSelection(length);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void searchGifWithWord(String str, int i, String str2) {
        this.LIZ.searchGifWithWord(this, str, i, str2);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onBigEmojiShow(int i, BaseEmoji emoji, int i2, int i3) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Emoji detailEmoji = emoji.getDetailEmoji();
        if (detailEmoji != null) {
            this.LIZ.onBigEmojiShow(detailEmoji, i, i3);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void sendBigEmoji(View view, BaseEmoji emoji, int i, int i2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (view != null) {
            this.LIZ.onBigEmojiClick(view, emoji, i, i2, map);
        }
    }
}
