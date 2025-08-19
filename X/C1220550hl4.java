package X;

import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.views.MentionTextView;

/* renamed from: X.0hl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1220550hl4 extends AbstractC1218450hhg {
    public final InterfaceC1220540hl3 b;
    public final TextExtraStruct c;
    public final int d;
    public final InterfaceC819010Vxo e;
    public final /* synthetic */ MentionTextView f;

    @Override // X.AbstractC1218450hhg, X.InterfaceC1218460hhh
    public final TextExtraStruct LIZ() {
        return this.c;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        InterfaceC1220540hl3 interfaceC1220540hl3;
        if (!NoDoubleClickUtils.isDoubleClick(view) && !this.f.l && (interfaceC1220540hl3 = this.b) != null) {
            interfaceC1220540hl3.onClick(view, this.c);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i = this.f.k;
        if (i == 0 && (i = this.d) == 0) {
            i = textPaint.linkColor;
        }
        textPaint.setColor(i);
        textPaint.setUnderlineText(this.f.b);
    }

    @Override // X.AbstractC1218450hhg
    public final void LIZIZ(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.f.getClass();
            }
        } else {
            MentionTextView mentionTextView = this.f;
            mentionTextView.l = false;
            mentionTextView.getClass();
        }
        InterfaceC819010Vxo interfaceC819010Vxo = this.e;
        if (interfaceC819010Vxo != null) {
            interfaceC819010Vxo.onTouchEvent(view, motionEvent, this.c);
        }
        super.LIZIZ(view, motionEvent);
    }

    public C1220550hl4(MentionTextView mentionTextView, InterfaceC1220540hl3 interfaceC1220540hl3, TextExtraStruct textExtraStruct, int i, InterfaceC819010Vxo interfaceC819010Vxo) {
        this.f = mentionTextView;
        this.b = interfaceC1220540hl3;
        mentionTextView.getClass();
        this.c = textExtraStruct;
        this.d = i;
        if (mentionTextView.k != 0) {
            mentionTextView.getPaint().setColor(mentionTextView.k);
        } else {
            mentionTextView.getPaint().setColor(i == 0 ? mentionTextView.getPaint().linkColor : i);
        }
        this.e = interfaceC819010Vxo;
    }
}
