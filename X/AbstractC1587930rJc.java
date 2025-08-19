package X;

import android.text.Spannable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.IMemberMessage;

/* renamed from: X.0rJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1587930rJc<T extends IBaseLiveMessage> extends AbstractC1587520rIx<T> {
    public C1588290rKC LJJIJ;

    @Override // X.AbstractC1587520rIx
    public String LJIIIZ() {
        return "#ff4e33";
    }

    @Override // X.AbstractC1587520rIx
    public IBaseUser LJJIFFI() {
        return null;
    }

    public void LJJIZ() {
    }

    public abstract void LJJJ();

    public abstract void LJJJI();

    public abstract void LJJJJ();

    public final Spannable LJJJIL() {
        IText displayText;
        Spannable spannable = this.LJJIJ.LIZ;
        if (spannable == null || TextUtils.isEmpty(spannable.toString())) {
            if (this.LIZIZ.supportDisplayText()) {
                if (this.LIZIZ.getBaseMessage() != null && this.LIZIZ.getBaseMessage().getDisplayText() != null) {
                    T t2 = this.LIZIZ;
                    if (t2 instanceof IMemberMessage) {
                        displayText = ((IMemberMessage) t2).getMemberText();
                    } else {
                        displayText = t2.getBaseMessage().getDisplayText();
                    }
                    String defaultPattern = displayText.getDefaultPattern();
                    if (defaultPattern != null) {
                        this.LJJIJ = C1596160rWt.LJI(defaultPattern, displayText, LJIIJJI());
                    }
                }
            } else {
                this.LJJIJ.LIZ = LJFF();
            }
        }
        return this.LJJIJ.LIZ;
    }

    public AbstractC1587930rJc(T t2) {
        super(t2, 1);
        this.LJJIJ = new C1588290rKC();
    }
}
