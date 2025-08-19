package X;

import android.content.res.Configuration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gQ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1169130gQ8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final ViewTreeObserver a;
    public final Configuration b;
    public final /* synthetic */ SearchIntermediateBulletDelegate c;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws JSONException {
        int i;
        int iLJJIIZI = this.c.LJJIIZI();
        SearchIntermediateBulletDelegate searchIntermediateBulletDelegate = this.c;
        if (searchIntermediateBulletDelegate.x1 == iLJJIIZI) {
            return;
        }
        searchIntermediateBulletDelegate.x1 = iLJJIIZI;
        ViewGroup.LayoutParams layoutParams = searchIntermediateBulletDelegate.a.getLayoutParams();
        layoutParams.height = iLJJIIZI;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c.a, layoutParams);
        JSONObject jSONObject = new JSONObject();
        SearchIntermediateBulletDelegate searchIntermediateBulletDelegate2 = this.c;
        if (this.b.orientation == 2) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("isLandscape", i);
        jSONObject.put("pageSafeHeight", UIUtils.px2dip(searchIntermediateBulletDelegate2.h, iLJJIIZI));
        this.c.LJJZZI("onOrientationChanged", jSONObject);
        ViewTreeObserver viewTreeObserver = this.a;
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
        }
        this.c.v1 = null;
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1169130gQ8(SearchIntermediateBulletDelegate searchIntermediateBulletDelegate, ViewTreeObserver viewTreeObserver, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.c = searchIntermediateBulletDelegate;
        this.a = viewTreeObserver;
        this.b = newConfig;
    }
}
