package X;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewResult;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.model.Payload;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324011FrI extends AbstractC2324261Frh<C2301701EwP> implements ISlcActionHandler {
    public final SlcRenderContext d;
    public final ShoppingGuideViewModel e;
    public final FrameLayout f;
    public SlcTemplateViewInfo g;
    public final List<Object> h;
    public final C2323991FrG i;
    public final /* synthetic */ C2324061FrN j;

    @Override // X.AbstractC2324271Fri
    public final View i2() {
        return this.f;
    }

    @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public final void onBind(Object obj) {
        C2301701EwP data = (C2301701EwP) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        h2(data, this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
    public final void handleAction(IAction action, View targetView) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        C1B7M.LIZJ(this.e, new C2324221Frd(action.getType(), (C2301701EwP) this.b, action.getParams(), targetView));
    }

    @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public final void h2(C2301701EwP data, List<Object> payloads) {
        int iLIZ;
        C2324911Fsk c2324911Fsk;
        String str;
        C2324911Fsk c2324911Fsk2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        String str2 = null;
        if (payloads.size() == 1) {
            String strLIZ = this.j.LIZJ.LIZ();
            C2324921Fsl c2324921Fsl = data.LJFF;
            if (c2324921Fsl != null && (c2324911Fsk2 = c2324921Fsl.LIZ) != null) {
                str = c2324911Fsk2.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(strLIZ, str);
            if (payloads.contains(Payload.UPDATE_LAST_NEW_MSG) && Intrinsics.areEqual(data.LJII, Boolean.valueOf(zAreEqual))) {
                return;
            }
        }
        super.onBind(data);
        Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(data.LJIIIZ);
        String strLIZ2 = this.j.LIZJ.LIZ();
        C2324921Fsl c2324921Fsl2 = data.LJFF;
        if (c2324921Fsl2 != null && (c2324911Fsk = c2324921Fsl2.LIZ) != null) {
            str2 = c2324911Fsk.LIZIZ;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(strLIZ2, str2);
        data.LJII = Boolean.valueOf(zAreEqual2);
        Lazy lazy = DataUtil.LIZ;
        mutableMap.put("ui_data", DataUtil.LJFF(data.LIZIZ, data.LIZJ, zAreEqual2));
        if (this.g == null) {
            int i = data.LJIIJJI;
            if (i > 0) {
                iLIZ = C047S.LIZ(Integer.valueOf(i));
            } else {
                iLIZ = -2;
            }
            SlcRenderContext slcRenderContext = this.d;
            SlcCreateViewInfo createInfo = data.LJIIIIZZ;
            C2323991FrG c2323991FrG = this.i;
            Intrinsics.checkNotNullParameter(slcRenderContext, "<this>");
            Intrinsics.checkNotNullParameter(createInfo, "createInfo");
            SlcTemplateViewInfo slcTemplateViewInfoCreateView = slcRenderContext.createView(createInfo, c2323991FrG);
            slcTemplateViewInfoCreateView.setActionHandler(this);
            this.f.addView(slcTemplateViewInfoCreateView.getView(), new FrameLayout.LayoutParams(-1, iLIZ));
            this.g = slcTemplateViewInfoCreateView;
            slcTemplateViewInfoCreateView.bindData(JsonTemplate.Companion.buildDataCtx(mutableMap, "data"), String.valueOf(data.hashCode()));
            return;
        }
        SlcTemplateViewInfo slcTemplateViewInfo = this.g;
        if (slcTemplateViewInfo != null) {
            slcTemplateViewInfo.bindData(JsonTemplate.Companion.buildDataCtx(mutableMap, "data"), String.valueOf(data.hashCode()));
        }
        C2325451Ftc.LIZJ.getClass();
        C2325451Ftc.LJIJI(data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FrG] */
    public C2324011FrI(final C2324061FrN c2324061FrN, View itemView, SlcRenderContext sliceRenderContext, ShoppingGuideViewModel viewModel) {
        super(itemView, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(sliceRenderContext, "sliceRenderContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.j = c2324061FrN;
        this.d = sliceRenderContext;
        this.e = viewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gm_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = new ArrayList();
        this.i = new ISlcCreateViewNotify() { // from class: X.1FrG
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify
            public final void notifyCreateView(SlcCreateViewResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C2324011FrI c2324011FrI = this.LIZ;
                result.getSuccess();
                c2324011FrI.getClass();
                if (result.getSuccess()) {
                    c2324061FrN.LIZJ.LIZJ();
                    C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                    T t2 = this.LIZ.b;
                    c2325451Ftc.getClass();
                    C2325451Ftc.LJIJI(t2);
                }
            }
        };
    }
}
