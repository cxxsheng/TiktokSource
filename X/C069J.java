package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* renamed from: X.069J, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069J implements C069L {
    public final LifecycleOwner LIZ;
    public final LayerContext LIZIZ;
    public final Context LIZJ;
    public final String LIZLLL;
    public final InterfaceC1634606Ll LJ;
    public final C069K LJFF;
    public final C069M LJI;
    public final Function1<Runnable, Unit> LJII;
    public final C1564605xh LJIIIIZZ;

    @Override // X.C069L
    public final C069M LIZ() {
        return this.LJI;
    }

    @Override // X.C069L
    public final C069K LIZIZ() {
        return this.LJFF;
    }

    @Override // X.C069L
    public final Function1<Runnable, Unit> LIZJ() {
        return this.LJII;
    }

    @Override // X.C069L
    public final LayerContext getComponentContext() {
        return this.LIZIZ;
    }

    @Override // X.C069L
    public final Context getContext() {
        return this.LIZJ;
    }

    @Override // X.C069L
    public final String getIdentifyId() {
        return this.LIZLLL;
    }

    @Override // X.C069L
    public final C1564605xh getLogger() {
        return this.LJIIIIZZ;
    }

    public C069J(Context context, LifecycleOwner lifecycleOwner, InterfaceC1634606Ll interfaceC1634606Ll, LayerConfig layerConfig, DataCenter dataCenter, String str, List list) {
        String strGenRoomIdentify;
        this.LIZ = lifecycleOwner;
        this.LIZIZ = layerConfig.LJ();
        this.LIZJ = context;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(':');
        sb.append((dataCenter == null || (strGenRoomIdentify = CMCIdentifyGen.genRoomIdentify(dataCenter)) == null) ? "null" : strGenRoomIdentify);
        this.LIZLLL = sb.toString();
        this.LJ = interfaceC1634606Ll;
        this.LJFF = new C069K(this, layerConfig);
        this.LJI = new C069M(list, layerConfig);
        this.LJII = new ALambdaS887S0100000_3(dataCenter, 69);
        this.LJIIIIZZ = new C1564605xh(str);
    }
}
