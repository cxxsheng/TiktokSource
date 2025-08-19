package X;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dy3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074840dy3 implements IBaseEmojiView {
    public final EditText LIZ;
    public final C0X9C LIZIZ;
    public final Function1<CharSequence, Unit> LIZJ;
    public final Lazy LIZLLL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ String getTextFromEditText() {
        return IBaseEmojiView.CC.$default$getTextFromEditText(this);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void inputEmojiClick(String str, String str2) {
        IBaseEmojiView.CC.$default$inputEmojiClick(this, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ boolean isEditInputEmpty() {
        return IBaseEmojiView.CC.$default$isEditInputEmpty(this);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onBigEmojiShow(int i, BaseEmoji baseEmoji, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void onEmojiPanelShow(IEmojiType iEmojiType) {
        IBaseEmojiView.CC.$default$onEmojiPanelShow(this, iEmojiType);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void onTabSelected(boolean z, int i) {
        IBaseEmojiView.CC.$default$onTabSelected(this, z, i);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void searchGif() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final /* synthetic */ void searchGifWithWord(String str, int i, String str2) {
        IBaseEmojiView.CC.$default$searchGifWithWord(this, str, i, str2);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void sendMsg() {
        Function1<CharSequence, Unit> function1 = this.LIZJ;
        Editable text = this.LIZ.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        function1.invoke(text);
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void onKeyCode(int i) {
        if (i == 67) {
            KeyEvent keyEvent = new KeyEvent(0, 67);
            Object value = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((InputConnection) value).sendKeyEvent(keyEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView
    public final void inputEmoji(String str, int i) {
        String aid;
        if (str == null) {
            return;
        }
        int selectionStart = this.LIZ.getSelectionStart();
        int selectionEnd = this.LIZ.getSelectionEnd();
        boolean z = false;
        int iMax = Math.max(0, selectionStart);
        int iMax2 = Math.max(0, selectionEnd);
        if (iMax == iMax2) {
            this.LIZ.getText().insert(iMax, str);
        } else {
            try {
                this.LIZ.getText().replace(iMax, iMax2, str);
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.v.emo12", "inpem", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            }
        }
        int length = iMax + str.length();
        if (length >= this.LIZ.length()) {
            EditText editText = this.LIZ;
            editText.setSelection(editText.length());
        } else {
            this.LIZ.setSelection(length);
        }
        C0X9C c0x9c = this.LIZIZ;
        Aweme aweme = c0x9c.LIZ;
        String str2 = c0x9c.LJIILL;
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.LIZIZ.LIZ;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        if (this.LIZIZ.LIZJ != 1) {
            z = true;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("tab_name", "system");
        eventMapBuilderNewBuilder.appendParam("aweme_id", aid);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "danmaku");
        eventMapBuilderNewBuilder.appendParam("danmaku_to_user_id", authorUid);
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, z);
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("general_emoji_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportEmojiClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public C1074840dy3(DanAuthorEditText editText, C0X9C params, Function1 sendListener) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(sendListener, "sendListener");
        this.LIZ = editText;
        this.LIZIZ = params;
        this.LIZJ = sendListener;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 461));
    }
}
