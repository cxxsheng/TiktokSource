package X;

import android.view.KeyEvent;
import com.ss.android.ugc.aweme.main.MainActivity;

/* renamed from: X.0jub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1303340jub implements InterfaceC1303360jud {
    public final /* synthetic */ MainActivity a;

    public C1303340jub(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // X.InterfaceC1303360jud
    public final boolean LJZI(int i, KeyEvent keyEvent, C1303340jub c1303340jub) {
        return this.a.superOnKeyUp(i, keyEvent);
    }
}
