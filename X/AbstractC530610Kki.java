package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import java.lang.ref.WeakReference;

/* renamed from: X.0Kki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC530610Kki implements ActivityResultListener, InterfaceC523420KXx {
    public final WeakReference<Context> a;
    public InterfaceC530590Kkg c;
    public short[] d;
    public ContextProviderFactory f;
    public boolean e = true;
    public final C530580Kkf b = new C530580Kkf();

    public final void LIZJ() {
        this.b.LIZ();
    }

    public AbstractC530610Kki(WeakReference<Context> weakReference) {
        this.a = weakReference;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final org.json.JSONObject r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC530610Kki.LIZLLL(org.json.JSONObject):void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        InterfaceC530590Kkg interfaceC530590Kkg;
        if ((i != 1 && i != 600 && i != 700 && i != 800 && i != 900 && i != 10003) || (interfaceC530590Kkg = this.c) == null) {
            onFailed(0, "uploadFailed");
            return true;
        }
        return interfaceC530590Kkg.onActivityResult(i, i2, intent);
    }
}
