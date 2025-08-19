package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;

/* renamed from: X.0hJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203750hJy extends ViewModel {
    public static final /* synthetic */ int j = 0;
    public Long a;
    public Long b;
    public boolean d;
    public String f;
    public String h;
    public int i;
    public final NextLiveData<C899440ZAd> c = new NextLiveData<>();
    public boolean e = true;
    public final NextLiveData<String> g = new NextLiveData<>();

    public static void Zk1(C1203750hJy c1203750hJy, C898510Z6o c898510Z6o, Exception exc, boolean z, int i) {
        LoadState loadState;
        boolean z2 = z;
        C898510Z6o c898510Z6o2 = c898510Z6o;
        Exception exc2 = null;
        if ((i & 1) != 0) {
            c898510Z6o2 = null;
        }
        if ((i & 2) == 0) {
            exc2 = exc;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if (exc2 == null) {
            loadState = LoadState.SUCCESS;
        } else {
            loadState = LoadState.ERROR;
        }
        C899440ZAd c899440ZAd = new C899440ZAd(loadState, c898510Z6o2, exc2, z2, c1203750hJy.d);
        c1203750hJy.d = true;
        c1203750hJy.c.setValue(c899440ZAd);
    }

    public final void Yk1(C1202580hI5 c1202580hI5, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = true;
        if (z && c1202580hI5 == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.e = z3;
        String strLIZ = null;
        this.a = null;
        this.b = Long.valueOf(C1210650hV6.LIZ());
        this.g.setValue(str);
        this.f = str2;
        if (c1202580hI5 != null) {
            strLIZ = c1202580hI5.LIZ();
        }
        this.h = strLIZ;
        if (!z && !z2) {
            z4 = false;
        }
        this.d = z4;
        this.i = 0;
    }
}
