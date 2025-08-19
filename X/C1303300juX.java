package X;

import android.view.KeyEvent;
import com.ss.android.ugc.aweme.main.MainActivity;

/* renamed from: X.0juX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1303300juX implements InterfaceC1303290juW {
    public final /* synthetic */ MainActivity a;

    public C1303300juX(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // X.InterfaceC1303290juW
    public final boolean LJJLIIIJJI(int i, KeyEvent keyEvent, C1303300juX c1303300juX) {
        return this.a.superOnKeyDown(i, keyEvent);
    }
}
