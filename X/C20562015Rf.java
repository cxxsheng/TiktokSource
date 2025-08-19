package X;

import X.C15SV;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.commentv3.action.handler.SliceUpdateHandler;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentTemplate;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20562015Rf<SliceCardView extends C15SV> extends RecyclerView.ViewHolder {
    public final C20559515Qg a;
    public final SliceCardView b;
    public final SlcRenderContext c;
    public final C15RP d;
    public CommentSliceComponent e;
    public Function0<Integer> f;
    public int g;
    public CommentTemplate h;
    public final String i;

    public Map<String, Object> h2() {
        return null;
    }

    public Map<String, C15SU> i2(IAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return null;
    }

    public final String j2() {
        String sliceId;
        CommentSliceComponent commentSliceComponent = this.e;
        if (commentSliceComponent == null || (sliceId = commentSliceComponent.getSliceId()) == null) {
            return "default_id";
        }
        return sliceId;
    }

    public final int m2(int i) {
        SliceCardView slicecardview = this.b;
        if (slicecardview != null) {
            return slicecardview.LIZJ(i);
        }
        return C357840Dtj.LIZIZ(Integer.valueOf(i));
    }

    public final void k2(CommentTemplate commentTemplate) {
        C20562315Ri c20562315Ri;
        if (commentTemplate != null) {
            String url = commentTemplate.getUrl();
            String name = commentTemplate.getName();
            if (url != null && name != null && this.c != null && !Intrinsics.areEqual(this.h, commentTemplate)) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initSlcTemplate, sliceId: ");
                sb.append(j2());
                eCLoggerTag.i(StringBuilderCache.release(sb));
                C15RP c15rp = this.d;
                if (c15rp != null) {
                    c20562315Ri = c15rp.LIZIZ;
                } else {
                    c20562315Ri = null;
                }
                String event = EventName.STATE.getEvent();
                String type = EntranceType.SLICE_BIND_DATA.getType();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("class: ");
                sb2.append(this.i);
                sb2.append(", method: initSlcTemplate, sliceId: ");
                sb2.append(j2());
                C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", StringBuilderCache.release(sb2))), null, null, ReportExperiment.MASK_REPORT);
                this.h = commentTemplate;
                SliceCardView slicecardview = this.b;
                if (slicecardview != null) {
                    ISlcActionHandler iSlcActionHandler = new ISlcActionHandler(this) { // from class: X.15Rg
                        public final /* synthetic */ C20562015Rf<C15SV> a;

                        {
                            this.a = this;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
                        public final void handleAction(IAction action, View targetView) {
                            C20562315Ri c20562315Ri2;
                            C20562315Ri c20562315Ri3;
                            Intrinsics.checkNotNullParameter(action, "action");
                            Intrinsics.checkNotNullParameter(targetView, "targetView");
                            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("bjt_test");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("action: ");
                            sb3.append(ECHybridGsonUtilKt.toJSONString(action));
                            eCLoggerTag2.i(StringBuilderCache.release(sb3));
                            C15RP c15rp2 = this.a.d;
                            if (c15rp2 != null) {
                                c20562315Ri2 = c15rp2.LIZIZ;
                            } else {
                                c20562315Ri2 = null;
                            }
                            String event2 = EventName.STATE.getEvent();
                            String type2 = EntranceType.SLICE_ACTION_HANDLE.getType();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("class: ");
                            sb4.append(this.a.i);
                            sb4.append(", method: handleAction, sliceId: ");
                            sb4.append(this.a.j2());
                            sb4.append(", action: ");
                            sb4.append(ECHybridGsonUtilKt.toJSONString(action));
                            C15S3.LIZ(c20562315Ri2, event2, type2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", StringBuilderCache.release(sb4))), null, null, ReportExperiment.MASK_REPORT);
                            C20562215Rh c20562215Rh = new C20562215Rh(action, targetView, this.a.i2(action), this.a.e);
                            C20559515Qg c20559515Qg = this.a.a;
                            if (c20559515Qg != null && (c20562315Ri3 = c20559515Qg.LIZLLL) != null) {
                                c20562315Ri3.LIZ(c20562215Rh);
                            }
                        }
                    };
                    SlcRenderContext slcRenderContext = this.c;
                    Intrinsics.checkNotNullParameter(slcRenderContext, "slcRenderContext");
                    SlcTemplateViewInfo slcTemplateViewInfoCreateView$default = SlcRenderContext.createView$default(slcRenderContext, new SlcCreateViewInfo(url, name, ""), null, 2, null);
                    slcTemplateViewInfoCreateView$default.setActionHandler(iSlcActionHandler);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(slicecardview);
                    slicecardview.addView(slcTemplateViewInfoCreateView$default.getView(), new ViewGroup.LayoutParams(-1, -1));
                    slicecardview.f = slcTemplateViewInfoCreateView$default;
                }
            }
        }
    }

    public final void l2(CommentSliceComponent commentSliceComponent) {
        Map<String, Object> data;
        Map<String, Object> style;
        int iIntValue;
        if (commentSliceComponent != null) {
            this.e = commentSliceComponent;
        }
        SliceCardView slicecardview = this.b;
        C20562315Ri c20562315Ri = null;
        if (slicecardview != null) {
            if (commentSliceComponent != null) {
                style = commentSliceComponent.getStyle();
            } else {
                style = null;
            }
            Function0<Integer> function0 = this.f;
            if (function0 != null) {
                iIntValue = function0.invoke().intValue();
            } else {
                iIntValue = 0;
            }
            slicecardview.LIZIZ(iIntValue, this.g, style);
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerBindData, sliceId: ");
        sb.append(j2());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        C15RP c15rp = this.d;
        if (c15rp != null) {
            c20562315Ri = c15rp.LIZIZ;
        }
        String event = EventName.STATE.getEvent();
        String type = EntranceType.SLICE_BIND_DATA.getType();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("class: ");
        sb2.append(this.i);
        sb2.append(", method: innerBindData, sliceId: ");
        sb2.append(j2());
        C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", StringBuilderCache.release(sb2))), null, null, ReportExperiment.MASK_REPORT);
        SliceCardView slicecardview2 = this.b;
        if (slicecardview2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CommentSliceComponent commentSliceComponent2 = this.e;
            if (commentSliceComponent2 != null && (data = commentSliceComponent2.getData()) != null) {
                linkedHashMap.putAll(data);
            }
            Map<String, Object> mapH2 = h2();
            if (mapH2 != null) {
                linkedHashMap.putAll(mapH2);
            }
            Map<String, ? extends Object> data2 = SliceRender.LIZ(linkedHashMap);
            String uniqueNodeId = j2();
            Intrinsics.checkNotNullParameter(data2, "data");
            Intrinsics.checkNotNullParameter(uniqueNodeId, "uniqueNodeId");
            SlcTemplateViewInfo slcTemplateViewInfo = slicecardview2.f;
            if (slcTemplateViewInfo != null) {
                slcTemplateViewInfo.bindData(data2, uniqueNodeId);
            }
            SlcTemplateViewInfo slcTemplateViewInfo2 = slicecardview2.f;
            if (slcTemplateViewInfo2 != null) {
                SliceUpdateHandler.Companion.LIZIZ(uniqueNodeId, slcTemplateViewInfo2);
            }
        }
        SliceCardView slicecardview3 = this.b;
        if (slicecardview3 != null) {
            ExtensionsKt.visible(slicecardview3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C20562015Rf(C15SV itemView, C20559515Qg c20559515Qg) {
        SlcRenderContext slcRenderContext;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c20559515Qg;
        this.b = itemView;
        if (c20559515Qg != null) {
            slcRenderContext = c20559515Qg.LIZJ;
        } else {
            slcRenderContext = null;
        }
        this.c = slcRenderContext;
        this.d = c20559515Qg != null ? c20559515Qg.LJ : null;
        this.i = "BaseSliceViewHolder";
    }
}
