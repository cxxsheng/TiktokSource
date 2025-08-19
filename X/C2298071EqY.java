package X;

import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298071EqY extends AbstractC1218450hhg {
    public final CommentTextView.OnSpanClickListener b;
    public final TextExtraStruct c;
    public final int d;
    public final InterfaceC1041170d5k e;
    public final InterfaceC1041080d5b f;
    public final /* synthetic */ CommentTextView g;

    @Override // X.AbstractC1218450hhg, X.InterfaceC1218460hhh
    public final TextExtraStruct LIZ() {
        return this.c;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        CommentTextView.OnSpanClickListener onSpanClickListener;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (!NoDoubleClickUtils.isDoubleClick(widget) && !this.g.s && (onSpanClickListener = this.b) != null) {
            Intrinsics.checkNotNull(onSpanClickListener);
            onSpanClickListener.onClick(widget, this.c);
        }
    }

    public final void LIZJ(boolean z) {
        if (this.f == null) {
            return;
        }
        if (z) {
            CommentTextView commentTextView = this.g;
            if (commentTextView.f13673t == null) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "CommentTextView$ClickMentionSpan_handleLongClick_handler");
                commentTextView.f13673t = transmitHandler;
            }
            final CommentTextView commentTextView2 = this.g;
            TransmitHandler transmitHandler2 = commentTextView2.f13673t;
            if (transmitHandler2 != null) {
                transmitHandler2.postDelayed(new Runnable() { // from class: X.1Eqc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        commentTextView2.s = true;
                        C2298071EqY c2298071EqY = this;
                        InterfaceC1041080d5b interfaceC1041080d5b = c2298071EqY.f;
                        if (interfaceC1041080d5b != null) {
                            interfaceC1041080d5b.LIZ(c2298071EqY.c);
                        }
                    }
                }, ViewConfiguration.getLongPressTimeout());
                return;
            }
            return;
        }
        TransmitHandler transmitHandler3 = this.g.f13673t;
        if (transmitHandler3 == null) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(transmitHandler3, null);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        int outSetSpanColor;
        Intrinsics.checkNotNullParameter(ds, "ds");
        TextExtraStruct textExtraStruct = this.c;
        if (textExtraStruct != null && textExtraStruct.getType() == 100) {
            outSetSpanColor = this.g.getPrefixSpanColor();
        } else if (this.g.getTopicSpanColor() != 0) {
            outSetSpanColor = this.g.getTopicSpanColor();
        } else if (this.g.getOutSetSpanColor() != 0) {
            outSetSpanColor = this.g.getOutSetSpanColor();
        } else {
            outSetSpanColor = this.d;
            if (outSetSpanColor == 0) {
                outSetSpanColor = ds.linkColor;
            }
        }
        ds.setColor(outSetSpanColor);
        ds.setUnderlineText(this.g.b);
    }

    @Override // X.AbstractC1218450hhg
    public final void LIZIZ(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                LIZJ(false);
            }
        } else {
            this.g.s = false;
            LIZJ(true);
        }
        InterfaceC1041170d5k interfaceC1041170d5k = this.e;
        if (interfaceC1041170d5k != null) {
            interfaceC1041170d5k.onTouchEvent(view, event, this.c);
        }
        super.LIZIZ(view, event);
    }

    public C2298071EqY(CommentTextView commentTextView, CommentTextView.OnSpanClickListener onSpanClickListener, TextExtraStruct textExtraStruct, int i, InterfaceC1041170d5k interfaceC1041170d5k, InterfaceC1041080d5b interfaceC1041080d5b) {
        this.g = commentTextView;
        this.b = onSpanClickListener;
        this.c = textExtraStruct;
        this.d = i;
        this.e = interfaceC1041170d5k;
        this.f = interfaceC1041080d5b;
        if (textExtraStruct.getType() == 100) {
            commentTextView.getPaint().setColor(commentTextView.getPrefixSpanColor());
            return;
        }
        if (commentTextView.getTopicSpanColor() != 0) {
            commentTextView.getPaint().setColor(commentTextView.getTopicSpanColor());
        } else if (commentTextView.getOutSetSpanColor() != 0) {
            commentTextView.getPaint().setColor(commentTextView.getOutSetSpanColor());
        } else {
            commentTextView.getPaint().setColor(i == 0 ? commentTextView.getPaint().linkColor : i);
        }
    }
}
