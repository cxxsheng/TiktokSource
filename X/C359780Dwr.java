package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Dwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359780Dwr {
    public final Function0<YaTaInstance> LIZ;
    public final List<InterfaceC361020Dyr> LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public PageFinder LJ;
    public final boolean LJFF;
    public final C360120DxP LJI;
    public final String LJII;
    public boolean LJIIIIZZ;
    public final Map<String, IECJsEventSubscriber> LJIIIZ;
    public final boolean LJIIJ;
    public int LJIIJJI;
    public CartParams LJIIL;

    public final Map<String, ?> LIZ() {
        Object obj;
        Map<String, Object> mapLJIIIZ = this.LIZ.invoke().LJIIIZ();
        if (mapLJIIIZ != null) {
            obj = mapLJIIIZ.get("feature_conf");
        } else {
            obj = null;
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        return (Map) obj;
    }

    public final void LIZIZ(CartParams cartParams) {
        List listSplit$default;
        List listSplit$default2;
        if (cartParams == null) {
            return;
        }
        this.LJIIL = cartParams;
        this.LIZJ.clear();
        this.LIZLLL.clear();
        String shopIds = cartParams.getShopIds();
        if (shopIds != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) shopIds, new char[]{','}, false, 0, 6, (Object) null)) != null) {
            this.LIZLLL.addAll(listSplit$default2);
        }
        String cartIds = cartParams.getCartIds();
        if (cartIds != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) cartIds, new char[]{','}, false, 0, 6, (Object) null)) != null) {
            this.LIZJ.addAll(listSplit$default);
        }
    }

    public C359780Dwr(Function0 yataInstance, String sessionId, boolean z, int i) {
        ArrayList containerCallbacks;
        ArrayList selectedCartIds;
        ArrayList selectedShopIds;
        boolean z2;
        C360120DxP cartRenderState;
        LinkedHashMap subscribeBridgeEvents;
        int i2;
        if ((i & 2) != 0) {
            containerCallbacks = new ArrayList();
        } else {
            containerCallbacks = null;
        }
        if ((i & 4) != 0) {
            selectedCartIds = new ArrayList();
        } else {
            selectedCartIds = null;
        }
        if ((i & 8) != 0) {
            selectedShopIds = new ArrayList();
        } else {
            selectedShopIds = null;
        }
        if ((i & 32) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 64) != 0) {
            cartRenderState = new C360120DxP();
        } else {
            cartRenderState = null;
        }
        sessionId = (i & 128) != 0 ? "none" : sessionId;
        if ((i & 512) != 0) {
            subscribeBridgeEvents = new LinkedHashMap();
        } else {
            subscribeBridgeEvents = null;
        }
        z = (i & 1024) != 0 ? false : z;
        if ((i & 2048) != 0) {
            i2 = 100;
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        Intrinsics.checkNotNullParameter(containerCallbacks, "containerCallbacks");
        Intrinsics.checkNotNullParameter(selectedCartIds, "selectedCartIds");
        Intrinsics.checkNotNullParameter(selectedShopIds, "selectedShopIds");
        Intrinsics.checkNotNullParameter(cartRenderState, "cartRenderState");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(subscribeBridgeEvents, "subscribeBridgeEvents");
        this.LIZ = yataInstance;
        this.LIZIZ = containerCallbacks;
        this.LIZJ = selectedCartIds;
        this.LIZLLL = selectedShopIds;
        this.LJ = null;
        this.LJFF = z2;
        this.LJI = cartRenderState;
        this.LJII = sessionId;
        this.LJIIIIZZ = false;
        this.LJIIIZ = subscribeBridgeEvents;
        this.LJIIJ = z;
        this.LJIIJJI = i2;
    }
}
