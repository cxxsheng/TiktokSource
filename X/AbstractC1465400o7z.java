package X;

import android.content.Context;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1465400o7z implements InterfaceC1465010o7M, InterfaceC1466590o9u {
    public final /* synthetic */ C1428370nAG a;
    public final Context b;
    public final DataCenter c;
    public final long d;
    public final boolean e;
    public final InterfaceC1465150o7a f;
    public PluginContext g;
    public C1464590o6g h;
    public InterfaceC1465410o80 i;
    public C1463530o4y j;
    public InterfaceC1465420o81 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3381m;

    public abstract PluginContext LJIILIIL(Map<String, ? extends Object> map);

    @Override // X.InterfaceC1465010o7M
    public void LJIIL() {
        InterfaceC1465420o81 interfaceC1465420o81 = this.k;
        if (interfaceC1465420o81 != null) {
            interfaceC1465420o81.LJFF();
        }
    }

    @Override // X.InterfaceC1465010o7M
    public final PluginContext getContext() {
        return LJIIZILJ();
    }

    @Override // X.InterfaceC1465010o7M
    public final C1464590o6g getPluginInfo() {
        return LJIILJJIL();
    }

    @Override // X.InterfaceC1465010o7M
    public final Long LIZLLL() {
        return LJIILLIIL().LIZLLL();
    }

    public final C1464590o6g LJIILJJIL() {
        C1464590o6g c1464590o6g = this.h;
        if (c1464590o6g != null) {
            return c1464590o6g;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentPluginInfo");
        return null;
    }

    public final C1463530o4y LJIILL() {
        C1463530o4y c1463530o4y = this.j;
        if (c1463530o4y != null) {
            return c1463530o4y;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gameItem");
        return null;
    }

    public final InterfaceC1465410o80 LJIILLIIL() {
        InterfaceC1465410o80 interfaceC1465410o80 = this.i;
        if (interfaceC1465410o80 != null) {
            return interfaceC1465410o80;
        }
        Intrinsics.throwUninitializedPropertyAccessException("plugin");
        return null;
    }

    public final PluginContext LJIIZILJ() {
        PluginContext pluginContext = this.g;
        if (pluginContext != null) {
            return pluginContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pluginContext");
        return null;
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
        C1465310o7q.LJFF("LiveBasePluginRuntime", "on lifecycle: hide");
        LJIILLIIL().onHide();
    }

    @Override // X.InterfaceC1466590o9u
    public void start() {
        C1465310o7q.LJFF("LiveBasePluginRuntime", "on lifecycle: start, hasFail: ", Boolean.valueOf(this.f3381m), ", isAutoShow: ", Boolean.valueOf(this.l));
        LJIILLIIL().onStart();
        if (this.f3381m) {
            this.f3381m = false;
        }
        if (this.l) {
            LJIIIZ(null);
        }
    }

    @Override // X.InterfaceC1465010o7M
    public void passMessage(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIIZILJ().passMessage(data);
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
        C1465310o7q.LJFF("LiveBasePluginRuntime", "on lifecycle: show");
        LJIILLIIL().onShow(map);
    }

    @Override // X.InterfaceC1466590o9u
    public void fail(String error) {
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl1;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on lifecycle: fail, error: ");
        sb.append(error);
        C1465310o7q.LJFF("LiveBasePluginRuntime", StringBuilderCache.release(sb));
        this.f3381m = true;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyEl1 = interactGameContextLIZJ.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(new C1465080o7T(null));
        }
        LJIILLIIL().onFail(error);
    }

    public AbstractC1465400o7z(Context context, DataCenter dataCenter, long j, boolean z, InterfaceC1465150o7a interfaceC1465150o7a) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C1428370nAG();
        this.b = context;
        this.c = dataCenter;
        this.d = j;
        this.e = z;
        this.f = interfaceC1465150o7a;
        this.l = true;
    }
}
