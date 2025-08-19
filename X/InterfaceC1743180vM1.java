package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.List;

/* renamed from: X.0vM1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1743180vM1 {
    int getAllEmojiCount();

    String getEmojiResourceMd5();

    Drawable getRealDrawable(Context context, String str);

    Drawable getTabIcon(Context context);

    boolean isValidEmojiText(String str);

    List<C01PJ> loadBaseEmoji(int i, int i2);

    List<C01PJ> loadBaseEmojiAndEnsureSize(List<String> list, int i);
}
