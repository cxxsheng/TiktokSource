package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.view;

import X.AnonymousClass0701;
import X.C07TC;
import X.C0W7F;
import X.C0XNL;
import X.C1322490kPU;
import X.C1621630sBy;
import X.C2225208gx;
import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.regex.Pattern;

/* loaded from: classes27.dex */
public class StablePrefixGradientEditText extends C1322490kPU implements View.OnFocusChangeListener {
    public static final TokenCert d = TokenCert.with("bpea-vs_replay_emoji_paste");
    public String b;
    public int c;

    public int getTextEmojiSize() {
        return this.c;
    }

    public String getPrefixStr() {
        if (TextUtils.isEmpty(this.b)) {
            return "";
        }
        return this.b;
    }

    public final boolean LIZ() {
        int length;
        String str = this.b;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        if (getSelectionStart() == getSelectionEnd()) {
            if (getSelectionStart() <= length) {
                return false;
            }
            return true;
        }
        if (getSelectionStart() < length) {
            return false;
        }
        return true;
    }

    public void setTextEmojiSize(int i) {
        this.c = i;
    }

    @Override // X.C1322490kPU, android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67 && !LIZ()) {
            return !LIZ();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    private void setEdtTxtColor(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(0);
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, str.length(), 17);
        setText(spannableStringBuilder);
        setSelection(str.length());
    }

    @Override // X.C1322490kPU, X.C1322480kPT, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.sen4.v.sta21", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_send_view_StablePrefixGradientEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setFixText(String str) {
        String string;
        if (getText() != null) {
            string = getText().toString();
        } else {
            string = "";
        }
        String strReplaceFirst = string.replaceFirst(this.b, str);
        this.b = str;
        setText(strReplaceFirst);
        try {
            setSelection(strReplaceFirst.length());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.sen4.v.sta21", "sefixte", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            try {
                ClipData clipDataLIZ = C0W7F.LIZ(d);
                if (clipDataLIZ != null && clipDataLIZ.getItemAt(0) != null && clipDataLIZ.getItemAt(0).getText() != null) {
                    String string = clipDataLIZ.getItemAt(0).getText().toString();
                    int selectionStart = getSelectionStart();
                    Editable text = getText();
                    if (text != null) {
                        text.insert(selectionStart, AnonymousClass0701.LJ().LIZIZ(string, this.c));
                        return true;
                    }
                    return true;
                }
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.sen4.v.sta21", "otecon5men1it", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                ALogger.i("EmojiEditView", "getClipData error");
            }
        }
        return super.onTextContextMenuItem(i);
    }

    public StablePrefixGradientEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = "";
        this.c = C1621630sBy.LIZJ(16.0f);
        setImeOptions(268435456);
        setOnFocusChangeListener(this);
        setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: X.0zcY
            @Override // android.view.ActionMode.Callback
            public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }
        });
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z && getText().toString().length() <= this.b.length()) {
            setText(this.b);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        SpannableString spannableStringValueOf;
        CharSequence charSequenceLIZIZ = AnonymousClass0701.LJ().LIZIZ(charSequence, this.c);
        C1621630sBy.LJI();
        Pattern pattern = C07TC.LIZ;
        if (charSequenceLIZIZ == null) {
            spannableStringValueOf = null;
        } else {
            if (charSequenceLIZIZ instanceof Spannable) {
                Spannable spannable = (Spannable) charSequenceLIZIZ;
                C2225208gx[] c2225208gxArr = (C2225208gx[]) spannable.getSpans(0, charSequenceLIZIZ.length(), C2225208gx.class);
                if (c2225208gxArr != null && c2225208gxArr.length > 0) {
                    for (C2225208gx c2225208gx : c2225208gxArr) {
                        spannable.removeSpan(c2225208gx);
                    }
                }
            }
            spannableStringValueOf = SpannableString.valueOf(charSequenceLIZIZ);
        }
        super.setText(spannableStringValueOf, bufferType);
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        int length;
        String str = this.b;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        if (i < length) {
            if (i < this.b.length()) {
                i = this.b.length();
            }
            if (getText().toString().length() >= i) {
                try {
                    setSelection(i, i);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.sen4.v.sta21", "osel3cha1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            i2 = i;
        }
        super.onSelectionChanged(i, i2);
    }
}
