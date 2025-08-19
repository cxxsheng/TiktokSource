package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326000CjT {
    public static final /* synthetic */ int LJFF = 0;
    public final ViewGroup LIZ;
    public final SlcContext LIZIZ;
    public final InterfaceC326020CjV LIZJ;
    public final Map<String, C326010CjU<SlcTemplateViewHelper>> LIZLLL;
    public Map<String, ? extends Object> LJ;

    public final void LIZJ(ISlice iSlice) {
        if (iSlice.getSliceId() != null) {
            if (((LinkedHashMap) this.LIZLLL).get(iSlice.getSliceId()) == null) {
                return;
            }
            LIZIZ(iSlice, null);
        }
    }

    public final void LIZ(List<? extends ISlice> list, Map<String, ? extends Object> map) {
        C326010CjU<?> c326010CjULIZIZ;
        View view;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this.LIZ);
        if (list != null) {
            for (ISlice iSlice : list) {
                if (Intrinsics.areEqual(iSlice.getSliceType(), "Template") && (c326010CjULIZIZ = LIZIZ(iSlice, map)) != null && (view = c326010CjULIZIZ.LIZIZ) != null) {
                    this.LIZ.addView(view);
                    linkedHashSet.add(iSlice.getSliceId());
                }
            }
        }
        Iterator it = ((LinkedHashMap) this.LIZLLL).entrySet().iterator();
        while (it.hasNext()) {
            if (!linkedHashSet.contains(((Map.Entry) it.next()).getKey())) {
                it.remove();
            }
        }
    }

    public final C326010CjU<?> LIZIZ(ISlice iSlice, Map<String, ? extends Object> map) {
        boolean z;
        SlcTemplateView slcTemplateView;
        ViewGroup.LayoutParams layoutParams;
        String sliceId = iSlice.getSliceId();
        if (sliceId == null) {
            return null;
        }
        InterfaceC326020CjV interfaceC326020CjV = this.LIZJ;
        if (interfaceC326020CjV != null) {
            interfaceC326020CjV.LIZ(iSlice);
        }
        C326010CjU<SlcTemplateViewHelper> c326010CjU = (C326010CjU) ((LinkedHashMap) this.LIZLLL).get(sliceId);
        if (c326010CjU == null) {
            SlcTemplateViewHelper slcTemplateViewHelper = new SlcTemplateViewHelper(null);
            slcTemplateViewHelper.LIZLLL(this.LIZIZ);
            c326010CjU = new C326010CjU<>(slcTemplateViewHelper, slcTemplateViewHelper.LIZJ);
            this.LIZLLL.put(sliceId, c326010CjU);
            z = true;
        } else {
            z = false;
        }
        SlcTemplateViewHelper slcTemplateViewHelper2 = c326010CjU.LIZ;
        if (map == null) {
            map = this.LJ;
        } else {
            this.LJ = map;
        }
        Map<String, ? extends Object> mapMapOf = c326010CjU.LIZJ;
        if (mapMapOf != null) {
            if (map != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(mapMapOf);
                linkedHashMap.put("native", map);
                mapMapOf = linkedHashMap;
            }
        } else if (map != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native", map));
        }
        slcTemplateViewHelper2.LIZIZ(iSlice, mapMapOf, null);
        if (z && (slcTemplateView = c326010CjU.LIZ.LIZJ) != null) {
            InterfaceC326020CjV interfaceC326020CjV2 = this.LIZJ;
            if (interfaceC326020CjV2 != null) {
                interfaceC326020CjV2.LIZIZ(iSlice, slcTemplateView);
            }
            ViewGroup viewGroup = this.LIZ;
            if (viewGroup instanceof LinearLayout) {
                if (((LinearLayout) viewGroup).getOrientation() == 1) {
                    layoutParams = new ViewGroup.LayoutParams(-1, -2);
                } else {
                    layoutParams = new ViewGroup.LayoutParams(-2, -1);
                }
            } else if (viewGroup instanceof FrameLayout) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams = new ViewGroup.LayoutParams(-2, -2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(slcTemplateView, layoutParams);
            IAction showAction = iSlice.getShowAction();
            if (showAction != null) {
                SlcBaseViewHolderKt.handleAction(this.LIZIZ, iSlice, showAction, slcTemplateView, null);
            }
        }
        return c326010CjU;
    }

    public C326000CjT(ViewGroup container, SlcContext slcContext, InterfaceC326020CjV interfaceC326020CjV) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(slcContext, "slcContext");
        this.LIZ = container;
        this.LIZIZ = slcContext;
        this.LIZJ = interfaceC326020CjV;
        this.LIZLLL = new LinkedHashMap();
    }
}
