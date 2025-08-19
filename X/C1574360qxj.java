package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574360qxj extends AbstractC1519350pX0 {
    public final String LIZ = "getSelfPosition";

    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return this.LIZ;
    }

    public static Rect LJ(View view, View view2) {
        Rect rectLIZIZ = C2334051GHw.LIZIZ(view2);
        Rect rectLIZIZ2 = C2334051GHw.LIZIZ(view);
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rectOfHybrid left = ");
        sb.append(rectLIZIZ2.left);
        sb.append(", ");
        sb.append("right = ");
        sb.append(rectLIZIZ2.right);
        sb.append(", ");
        sb.append("bottom = ");
        sb.append(rectLIZIZ2.bottom);
        sb.append(", ");
        sb.append("top = ");
        sb.append(rectLIZIZ2.top);
        sb.append(", \n");
        sb.append("rectOfParent left = ");
        sb.append(rectLIZIZ.left);
        sb.append(", ");
        sb.append("right = ");
        sb.append(rectLIZIZ.right);
        sb.append(", ");
        sb.append("bottom = ");
        sb.append(rectLIZIZ.bottom);
        sb.append(", ");
        sb.append("top = ");
        sb.append(rectLIZIZ.top);
        sb.append(" \n");
        sb.append("hybrid width = ");
        sb.append(rectLIZIZ2.width());
        sb.append(", parent width = ");
        sb.append(rectLIZIZ.width());
        sb.append("hybrid height = ");
        sb.append(rectLIZIZ2.height());
        sb.append(", parent height = ");
        sb.append(rectLIZIZ.height());
        LokiLogger.LIZ("getSelfPosition", StringBuilderCache.release(sb));
        int i = rectLIZIZ2.left;
        int i2 = rectLIZIZ.left;
        int i3 = rectLIZIZ2.top;
        int i4 = rectLIZIZ.top;
        return new Rect(i - i2, i3 - i4, rectLIZIZ2.right - i2, rectLIZIZ2.bottom - i4);
    }

    public final void LJFF(Rect rect, LokiComponentContextHolder lokiComponentContextHolder, InterfaceC1565110qio interfaceC1565110qio) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("left", UIUtils.px2dip(lokiComponentContextHolder.LJ.getContext(), rect.left));
        jSONObject.put("top", UIUtils.px2dip(lokiComponentContextHolder.LJ.getContext(), rect.top));
        jSONObject.put("right", UIUtils.px2dip(lokiComponentContextHolder.LJ.getContext(), rect.right));
        jSONObject.put("bottom", UIUtils.px2dip(lokiComponentContextHolder.LJ.getContext(), rect.bottom));
        LIZJ(lokiComponentContextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
        interfaceC1565110qio.onSuccess(jSONObject);
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(final LokiComponentContextHolder contextHolder, JSONObject params, final C1565520qjT iReturn) throws JSONException {
        Object objLJIIJ;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) AbstractC1519350pX0.LIZLLL(contextHolder, InterfaceC21510018zv.class);
        Object obj = null;
        if (interfaceC21510018zv != null) {
            objLJIIJ = interfaceC21510018zv.LJIIJ();
        } else {
            objLJIIJ = null;
        }
        if (objLJIIJ == null) {
            LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "ComponentView is null")));
            iReturn.onFailed(0, "ComponentView is null");
            return;
        }
        boolean zOptBoolean = params.optBoolean("async_callback", false);
        final View view = (View) objLJIIJ;
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            obj = parent;
        }
        final View view2 = (View) obj;
        if (view2 == null) {
            LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "ComponentView's parent is null")));
            iReturn.onFailed(0, "ComponentView's parent is null");
            return;
        }
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hybridView isShown = ");
        sb.append(view.isShown());
        sb.append(", ");
        sb.append("isAttach = ");
        sb.append(view.isAttachedToWindow());
        sb.append(", ");
        sb.append("width = ");
        sb.append(view.getWidth());
        sb.append(", ");
        sb.append("height = ");
        sb.append(view.getHeight());
        sb.append(", ");
        sb.append("lp height = ");
        sb.append(view.getLayoutParams().height);
        sb.append(", ");
        sb.append("lp width = ");
        sb.append(view.getLayoutParams().width);
        LokiLogger.LIZ("getSelfPosition", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parentView isShown = ");
        sb2.append(view2.isShown());
        sb2.append(", ");
        sb2.append("isAttach = ");
        sb2.append(view2.isAttachedToWindow());
        sb2.append(", ");
        sb2.append("width = ");
        sb2.append(view2.getWidth());
        sb2.append(", ");
        sb2.append("height = ");
        sb2.append(view2.getHeight());
        sb2.append(", ");
        sb2.append("lp height = ");
        sb2.append(view2.getLayoutParams().height);
        sb2.append(", ");
        sb2.append("lp width = ");
        sb2.append(view2.getLayoutParams().width);
        LokiLogger.LIZ("getSelfPosition", StringBuilderCache.release(sb2));
        Rect rectLJ = LJ(view, view2);
        if (rectLJ.isEmpty() && zOptBoolean) {
            LokiLogger.LIZ("getSelfPosition", "注册监听异步回调");
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0qxl
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws JSONException {
                    C1574360qxj c1574360qxj = this.a;
                    View view4 = view;
                    View view5 = view2;
                    c1574360qxj.getClass();
                    Rect rectLJ2 = C1574360qxj.LJ(view4, view5);
                    Lazy lazy2 = LokiLogger.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("异步回调结果：");
                    sb3.append(rectLJ2);
                    LokiLogger.LIZ("getSelfPosition", StringBuilderCache.release(sb3));
                    if (!rectLJ2.isEmpty()) {
                        this.a.LJFF(rectLJ2, contextHolder, iReturn);
                        view.removeOnLayoutChangeListener(this);
                    }
                }
            });
        } else {
            LJFF(rectLJ, contextHolder, iReturn);
        }
    }
}
