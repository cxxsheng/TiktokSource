package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEvent;
import com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEventKt;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.13Rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20054013Rv implements InterfaceC469970IOi {
    public final /* synthetic */ EnginePreloader LIZ;

    @Override // X.InterfaceC469970IOi
    public /* bridge */ /* synthetic */ void onCustomEvent(String str, String str2, JSONObject jSONObject) {
        C20054313Ry.LIZ(this, str, str2, jSONObject);
    }

    public C20054013Rv(EnginePreloader enginePreloader) {
        this.LIZ = enginePreloader;
    }

    @Override // X.InterfaceC469970IOi
    public final void LIZ(int i, Object obj) {
        IStrategyCenterEvent.Companion.getClass();
        IStrategyCenterEvent iStrategyCenterEvent = (IStrategyCenterEvent) InjectedConfigManager.getConfig(IStrategyCenterEvent.class);
        if (iStrategyCenterEvent == null) {
            iStrategyCenterEvent = (IStrategyCenterEvent) IStrategyCenterEventKt.LIZ.getValue();
        }
        iStrategyCenterEvent.onDaspStrategy(i, obj);
    }

    @Override // X.InterfaceC469970IOi
    public void onEvent(final String str, final int i, final int i2, final String str2) {
        IStrategyCenterEvent.Companion.getClass();
        IStrategyCenterEvent iStrategyCenterEvent = (IStrategyCenterEvent) InjectedConfigManager.getConfig(IStrategyCenterEvent.class);
        if (iStrategyCenterEvent == null) {
            iStrategyCenterEvent = (IStrategyCenterEvent) IStrategyCenterEventKt.LIZ.getValue();
        }
        iStrategyCenterEvent.onEvent(str, i, i2, str2);
        C20059413Tx.LJ.post(new Runnable() { // from class: X.13Rt
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC20053613Rr interfaceC20053613Rr;
                int i3;
                C20054013Rv c20054013Rv = this.a;
                String str3 = str;
                int i4 = i;
                int i5 = i2;
                String str4 = str2;
                Iterator it = ((CopyOnWriteArrayList) c20054013Rv.LIZ.LJ).iterator();
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    if (reference.get() != null && (interfaceC20053613Rr = (InterfaceC20053613Rr) reference.get()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mediaId = ");
                        sb.append(str3);
                        sb.append(", eventKey = ");
                        sb.append(i4);
                        sb.append(", value = ");
                        sb.append(i5);
                        sb.append("， info = ");
                        sb.append(str4);
                        StringBuilderCache.release(sb);
                        EnginePreloader.LJLJLJ();
                        if (2500 == i4) {
                            C20053913Ru c20053913Ru = C20053913Ru.LJFF;
                            c20053913Ru.getClass();
                            if (!TextUtils.isEmpty(str3)) {
                                c20053913Ru.LJ.put(str3, Integer.valueOf(i5));
                            }
                            c20053913Ru.LIZIZ.set(i5);
                            i3 = 2;
                            if (i5 != 2) {
                                i3 = 1;
                            }
                        } else {
                            i3 = i5;
                        }
                        interfaceC20053613Rr.onStrategyEvent(str3, i4, i3, str4);
                    }
                }
            }
        });
    }
}
