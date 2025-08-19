package X;

import Y.AConsumerS31S0110000_6;
import Y.AConsumerS4S0010000_3;
import android.widget.CompoundButton;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.scene.Scene;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;

/* renamed from: X.0B3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C286320B3z implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ C0BSU a;

    public C286320B3z(C0BSU c0bsu) {
        this.a = c0bsu;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        C295190Bas.LJII("connection_apply", z);
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, 2);
        PluginProperty<Boolean> pluginProperty = C0C07.LLJILJIL;
        map.put(pluginProperty.getName(), pluginProperty.LIZ());
        map.put(C0C07.LLFF.getName(), Boolean.valueOf(z));
        PluginProperty<Boolean> pluginProperty2 = C0C07.LJLJJLL;
        map.put(pluginProperty2.getName(), pluginProperty2.LIZ());
        C0BSU c0bsu = this.a;
        if (c0bsu.f != null) {
            CompositeDisposable compositeDisposable = c0bsu.f1394J;
            Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.a.f.getId(), map);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            compositeDisposable.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS4S0010000_3(z, 1), new AConsumerS31S0110000_6(this, z, 1)));
        }
    }
}
