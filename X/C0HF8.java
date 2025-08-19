package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.PersistableBundle;
import android.text.TextUtils;

/* renamed from: X.0HF8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HF8 {
    public Context LIZ;
    public String LIZIZ;
    public Intent[] LIZJ;
    public CharSequence LIZLLL;
    public C441300HCb LJ;
    public PersistableBundle LJFF;

    public final ShortcutInfo LIZ() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.LIZ, this.LIZIZ).setShortLabel(this.LIZLLL).setIntents(this.LIZJ);
        C441300HCb c441300HCb = this.LJ;
        if (c441300HCb != null) {
            intents.setIcon(Icon.createWithBitmap((Bitmap) c441300HCb.LIZ));
        }
        if (!TextUtils.isEmpty(null)) {
            intents.setLongLabel(null);
        }
        if (!TextUtils.isEmpty(null)) {
            intents.setDisabledMessage(null);
        }
        PersistableBundle persistableBundle = this.LJFF;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        return intents.build();
    }
}
