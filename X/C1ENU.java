package X;

import Y.AObjectS184S0100000_49;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1ENU, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1ENU extends C1ENW {
    public final ViewGroup a;
    public final DouyinLoadingLayout b;

    @Override // X.C1ENW
    public final void unbind() {
    }

    @Override // X.C1ENW
    public final void h2(MutableLiveData mutableLiveData) {
        mutableLiveData.observeForever(new AObjectS184S0100000_49(this, 23));
    }

    public C1ENU(View view) {
        super(view);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mtc);
        this.a = viewGroup;
        DouyinLoadingLayout douyinLoadingLayout = new DouyinLoadingLayout(view.getContext());
        this.b = douyinLoadingLayout;
        viewGroup.addView(douyinLoadingLayout);
    }
}
