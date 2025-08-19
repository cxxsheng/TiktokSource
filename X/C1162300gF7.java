package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0gF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162300gF7 {
    public static final /* synthetic */ int LIZJ = 0;
    public final Context LIZ;
    public final Map<ViewGroup, View> LIZIZ = new LinkedHashMap();

    public C1162300gF7(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
    }

    public final void LIZ(ViewGroup viewGroup) {
        View view = (View) ((LinkedHashMap) this.LIZIZ).get(viewGroup);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            this.LIZIZ.remove(viewGroup);
        }
    }
}
