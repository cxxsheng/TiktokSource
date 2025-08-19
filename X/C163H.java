package X;

import Y.ACListenerS54S0200000_42;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.location.LocationResult;

/* renamed from: X.163H, reason: invalid class name */
/* loaded from: classes38.dex */
public class C163H extends RecyclerView.ViewHolder {
    public final ImageView a;
    public final C163G b;
    public SimplePoiInfoStruct c;

    public C163H(View view, InterfaceC1321840kOR interfaceC1321840kOR, LocationResult locationResult) {
        super(view);
        view.getContext();
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t8f);
        this.b = new C163G(view, locationResult);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS54S0200000_42(this, interfaceC1321840kOR, 43));
    }
}
