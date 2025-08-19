package X;

import android.text.Editable;
import android.widget.EditText;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759580Tk9 {
    public final EditText LIZ;

    public final String LIZ() {
        String string;
        Editable text = this.LIZ.getText();
        if (text == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    public C759580Tk9(TouchWatcherDmtEditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.LIZ = editText;
    }

    public final boolean LIZIZ(int i, int i2, String originText) {
        Editable text;
        int i3;
        Intrinsics.checkNotNullParameter(originText, "originText");
        if (originText.length() != i2 - i || (text = this.LIZ.getText()) == null) {
            return false;
        }
        for (int i4 = i; i4 < i2; i4++) {
            if (i4 < 0 || i4 >= text.length() || (i3 = i4 - i) < 0 || i3 >= originText.length() || text.charAt(i4) != originText.charAt(i3)) {
                return false;
            }
        }
        return true;
    }
}
