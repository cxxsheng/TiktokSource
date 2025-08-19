package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574160qxP extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "registerAnchorsChanged";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(final LokiComponentContextHolder contextHolder, JSONObject params, final C1565520qjT iReturn) {
        String slotName;
        final ViewGroup viewGroupLIZ;
        View viewZ1;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("anchors");
        final InterfaceC1574150qxO interfaceC1574150qxOLJII = contextHolder.LJ.LJII();
        C1574240qxX c1574240qxXLJ = contextHolder.LJ.LJ();
        LokiLayoutParams layout = contextHolder.LJFF.getLayout();
        if (layout != null) {
            slotName = layout.getSlotName();
        } else {
            slotName = null;
        }
        C1574470qxu containerInfo = contextHolder.LJ.getContainerInfo();
        if (containerInfo != null) {
            viewGroupLIZ = containerInfo.LIZ(slotName);
        } else {
            viewGroupLIZ = null;
        }
        int i = 1;
        int i2 = 0;
        if (viewGroupLIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot find the container named as slotName[");
            sb.append(slotName);
            sb.append(']');
            LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", StringBuilderCache.release(sb))));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot find the container named as slotName[");
            sb2.append(slotName);
            sb2.append(']');
            iReturn.onFailed(0, StringBuilderCache.release(sb2));
            return;
        }
        if (jSONArrayOptJSONArray != null) {
            Iterator it = ((ArrayList) C403301am.LIZ(jSONArrayOptJSONArray)).iterator();
            while (it.hasNext()) {
                final String str = (String) it.next();
                if (interfaceC1574150qxOLJII != null && (viewZ1 = interfaceC1574150qxOLJII.z1(str)) != null) {
                    View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener(str, interfaceC1574150qxOLJII, contextHolder, iReturn, viewGroupLIZ) { // from class: X.0qxk
                        public Rect a;
                        public final /* synthetic */ String b;
                        public final /* synthetic */ LokiComponentContextHolder c;
                        public final /* synthetic */ InterfaceC1565110qio d;
                        public final /* synthetic */ ViewGroup e;

                        {
                            this.c = contextHolder;
                            this.d = iReturn;
                            this.e = viewGroupLIZ;
                        }

                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) throws JSONException {
                            if (view != null) {
                                Rect rectLIZIZ = C2334051GHw.LIZIZ(view);
                                Rect rectLIZIZ2 = C2334051GHw.LIZIZ(this.e);
                                if (rectLIZIZ.equals(this.a)) {
                                    return;
                                }
                                int i11 = rectLIZIZ.left;
                                int i12 = rectLIZIZ2.left;
                                int i13 = i11 - i12;
                                int i14 = rectLIZIZ.right - i12;
                                int i15 = rectLIZIZ.top;
                                int i16 = rectLIZIZ2.top;
                                int i17 = i15 - i16;
                                int i18 = rectLIZIZ.bottom - i16;
                                C1574750qyM c1574750qyMLJFF = this.c.LJ.LJFF();
                                if (c1574750qyMLJFF != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("anchor_name", this.b);
                                    jSONObject.put("left", UIUtils.px2dip(this.c.LJ.getContext(), i13));
                                    jSONObject.put("right", UIUtils.px2dip(this.c.LJ.getContext(), i14));
                                    jSONObject.put("top", UIUtils.px2dip(this.c.LJ.getContext(), i17));
                                    jSONObject.put("bottom", UIUtils.px2dip(this.c.LJ.getContext(), i18));
                                    c1574750qyMLJFF.LIZIZ(new C1574400qxn("anchor_change_event", (String) null, jSONObject, 12));
                                }
                                this.a = rectLIZIZ;
                            }
                        }
                    };
                    c1574240qxXLJ.getClass();
                    if (!c1574240qxXLJ.LIZ.containsKey(viewZ1)) {
                        c1574240qxXLJ.LIZ.put(viewZ1, new HashSet());
                    }
                    viewZ1.addOnLayoutChangeListener(onLayoutChangeListener);
                    Set set = (Set) ((LinkedHashMap) c1574240qxXLJ.LIZ).get(viewZ1);
                    if (set != null) {
                        set.add(onLayoutChangeListener);
                    }
                    i2 = 0;
                    i = 1;
                } else {
                    Pair[] pairArr = new Pair[i];
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("No anchor find in the host application as anchorName[");
                    sb3.append(str);
                    sb3.append(']');
                    pairArr[i2] = TuplesKt.to("msg", StringBuilderCache.release(sb3));
                    LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(pairArr));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("No anchor find in the host application as anchorName[");
                    sb4.append(str);
                    sb4.append(']');
                    iReturn.onFailed(i2, StringBuilderCache.release(sb4));
                }
            }
        }
    }
}
