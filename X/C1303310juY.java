package X;

import android.view.KeyEvent;
import com.ss.android.ugc.aweme.main.MainActivity;

/* renamed from: X.0juY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1303310juY implements InterfaceC1303330jua {
    public final /* synthetic */ MainActivity a;

    public C1303310juY(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // X.InterfaceC1303330jua
    public final boolean LL(int i, KeyEvent keyEvent, C1303310juY c1303310juY) {
        return this.a.superOnKeyLongPress(i, keyEvent);
    }
}
