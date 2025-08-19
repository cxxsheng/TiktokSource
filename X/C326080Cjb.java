package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateMeta;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cjb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326080Cjb {
    public final InterfaceC330420Cqb LIZ;
    public final Map<String, Object> LIZIZ;
    public SlcContext LIZJ;
    public final C326090Cjc LIZLLL;

    public final Map<String, Object> LIZ() {
        Pair[] pairArr = new Pair[4];
        boolean zLJII = false;
        pairArr[0] = TuplesKt.to("index", Integer.valueOf(this.LIZ.getCurrentPosition()));
        pairArr[1] = TuplesKt.to("full_mode", Boolean.valueOf(this.LIZ.isExpanded()));
        Device.LIZ.getClass();
        pairArr[2] = TuplesKt.to("big_screen_device", Boolean.valueOf(!Device.LIZ()));
        if (!C335350CyY.LIZ()) {
            zLJII = this.LIZ.LJII();
        }
        pairArr[3] = TuplesKt.to("special_size", Boolean.valueOf(zLJII));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Cjc] */
    public C326080Cjb(InterfaceC330420Cqb headAbility) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.LIZ = headAbility;
        this.LIZIZ = new LinkedHashMap();
        this.LIZLLL = new ISlcActionHandler() { // from class: X.0Cjc
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
            public final void handleAction(IAction action, View targetView) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                this.a.LIZLLL(action, targetView, null);
            }
        };
    }

    public final SlcTemplateViewInfo LIZJ(String key, SlcElement slcElement) {
        SlcTemplateViewInfo slcTemplateViewInfo;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if (obj instanceof SlcTemplateViewInfo) {
            slcTemplateViewInfo = (SlcTemplateViewInfo) obj;
            if (slcTemplateViewInfo != null) {
                return slcTemplateViewInfo;
            }
        } else {
            slcTemplateViewInfo = null;
        }
        SlcContext slcContext = this.LIZJ;
        if (slcContext != null && slcElement != null) {
            SliceRender sliceRender = SliceRender.INSTANCE;
            SlcTemplateMeta slcTemplateMeta = new SlcTemplateMeta("pdp_header_component", null, null);
            sliceRender.getClass();
            C1896200zKp c1896200zKp = SlcTemplateViewInfo.Companion;
            c1896200zKp.getClass();
            SlcTemplateViewInfo slcTemplateViewInfoLIZ = c1896200zKp.LIZ(slcContext, slcElement, slcTemplateMeta.transformToTemplateInfo());
            this.LIZIZ.put(key, slcTemplateViewInfoLIZ);
            return slcTemplateViewInfoLIZ;
        }
        return slcTemplateViewInfo;
    }

    public final C326100Cjd LIZIZ(String key, ISlice iSlice) {
        SlcTemplateViewHelper slcTemplateViewHelper;
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if ((obj instanceof SlcTemplateViewHelper) && (slcTemplateViewHelper = (SlcTemplateViewHelper) obj) != null) {
            z = true;
            if (slcTemplateViewHelper == null) {
                return null;
            }
        } else {
            SlcContext slcContext = this.LIZJ;
            if (slcContext == null || iSlice == null) {
                return null;
            }
            slcTemplateViewHelper = new SlcTemplateViewHelper(null);
            slcTemplateViewHelper.LIZLLL(slcContext);
            slcTemplateViewHelper.LIZIZ(iSlice, LIZ(), null);
            SlcTemplateView slcTemplateView = slcTemplateViewHelper.LIZJ;
            if (slcTemplateView != null) {
                slcTemplateView.setActionHandler(this.LIZLLL);
            }
            this.LIZIZ.put(key, slcTemplateViewHelper);
            z = false;
        }
        return new C326100Cjd(slcTemplateViewHelper, z);
    }

    public final void LIZLLL(IAction action, View targetView, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        SlcContext slcContext = this.LIZJ;
        if (slcContext != null) {
            SlcBaseViewHolderKt.handleAction(slcContext, null, action, targetView, map);
        }
    }
}
