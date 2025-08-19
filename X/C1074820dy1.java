package X;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0dy1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074820dy1 implements IBaseEmojiView {
    public final EditText LIZ;
    public final InterfaceC1074830dy2 LIZIZ;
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
    public final /* synthetic */ void searchGifWithWord(String str, int i, String str2) {
        IBaseEmojiView.CC.$default$searchGifWithWord(this, str, i, str2);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void searchGif() {
        this.LIZIZ.onEmojiSearchClick();
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void sendMsg() {
        this.LIZIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final String getTextFromEditText() {
        return this.LIZ.getText().toString();
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onEmojiPanelShow(IEmojiType emojiType) {
        Intrinsics.checkNotNullParameter(emojiType, "emojiType");
        this.LIZIZ.onEmojiPanelShow(emojiType);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onKeyCode(int i) {
        if (i == 67) {
            this.LIZJ.sendKeyEvent(new KeyEvent(0, 67));
        }
    }

    public C1074820dy1(CommentMentionEditText editText, InterfaceC1074830dy2 listener) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = editText;
        this.LIZIZ = listener;
        InputConnection inputConnectionOnCreateInputConnection = editText.onCreateInputConnection(new EditorInfo());
        Intrinsics.checkNotNullExpressionValue(inputConnectionOnCreateInputConnection, "onCreateInputConnection(...)");
        this.LIZJ = inputConnectionOnCreateInputConnection;
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onTabSelected(boolean z, int i) {
        if (i == 6 && z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tab_name", "xmoji");
            eventMapBuilderNewBuilder.appendParam("is_generated", ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getEmojiService().LJIILJJIL() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("enter_from", UGCMonitor.EVENT_COMMENT);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_emoji_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "onTabSelected", "(ZI)V", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void inputEmoji(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        EmojiServiceProxy.get().getSmallService().addEmojiUsage(emojiText);
        if (this.LIZIZ.interceptEmojiClick(emojiText, i)) {
            return;
        }
        if (i == 2) {
            this.LIZIZ.onEmojiClick(emojiText, i);
        }
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        int selectionStart = this.LIZ.getSelectionStart();
        int selectionEnd = this.LIZ.getSelectionEnd();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, selectionStart);
        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(0, selectionEnd);
        if (iCoerceAtLeast == iCoerceAtLeast2) {
            this.LIZ.getText().insert(iCoerceAtLeast, emojiText);
        } else {
            try {
                this.LIZ.getText().replace(iCoerceAtLeast, iCoerceAtLeast2, emojiText);
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.emo12", "inpem", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            }
        }
        int length = iCoerceAtLeast + emojiText.length();
        if (length >= this.LIZ.length()) {
            EditText editText = this.LIZ;
            editText.setSelection(editText.length());
        } else {
            this.LIZ.setSelection(length);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onBigEmojiShow(int i, BaseEmoji emoji, int i2, int i3) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        InterfaceC1074830dy2 interfaceC1074830dy2 = this.LIZIZ;
        Emoji detailEmoji = emoji.getDetailEmoji();
        Intrinsics.checkNotNull(detailEmoji);
        interfaceC1074830dy2.onBigEmojiShow(detailEmoji, i, i3);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void sendBigEmoji(View view, BaseEmoji emoji, int i, int i2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        InterfaceC1074830dy2 interfaceC1074830dy2 = this.LIZIZ;
        Emoji detailEmoji = emoji.getDetailEmoji();
        Intrinsics.checkNotNull(detailEmoji);
        interfaceC1074830dy2.LIZLLL(view, i, i2, detailEmoji);
    }
}
