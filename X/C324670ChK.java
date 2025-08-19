package X;

import android.view.View;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateViewHolder;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ChK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324670ChK implements InterfaceC327120ClH {
    public final SlcBaseViewHolder<?> a;

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    static {
        new Object() { // from class: X.0CRK
        };
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.a.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        ISlcAdapterItem itemData;
        try {
            SlcAdapterHelper.Companion companion = SlcAdapterHelper.Companion;
            View itemView = this.a.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            itemData = companion.getItemData(itemView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.sli26", "osca", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SlcAdapterHelper getItemData exception:");
            sb.append(th);
            ECExceptionMonitor.ensureNotReachHere(th, StringBuilderCache.release(sb));
            itemData = null;
        }
        if (itemData instanceof ISlice) {
            Object tag = itemData.getTag(Boolean.class, "_tag_first_time_exposure_");
            Boolean bool = Boolean.FALSE;
            final boolean z = !Intrinsics.areEqual(tag, bool);
            if (z && this.a.hasBindSlice()) {
                itemData.setTag("_tag_first_time_exposure_", bool);
            }
            TimonTransmit.android_view_View_post(this.a.itemView, new Runnable() { // from class: X.0ChL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SlcTemplateViewHolder slcTemplateViewHolder;
                    SlcTemplateView slcView;
                    SlcTemplateContext templateContext;
                    if (this.a.a.itemView.getVisibility() != 8 && z) {
                        SlcBaseViewHolder<?> slcBaseViewHolder = this.a.a;
                        if ((slcBaseViewHolder instanceof SlcTemplateViewHolder) && (slcTemplateViewHolder = (SlcTemplateViewHolder) slcBaseViewHolder) != null && (slcView = slcTemplateViewHolder.getSlcView()) != null && (templateContext = slcView.getTemplateContext()) != null) {
                            C324670ChK c324670ChK = this.a;
                            Iterator<T> it = templateContext.getStorageWithKey("show_event").iterator();
                            while (it.hasNext()) {
                                IAction iActionAsSlcAction = IActionKt.asSlcAction(it.next());
                                if (iActionAsSlcAction != null) {
                                    View itemView2 = c324670ChK.a.itemView;
                                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                                    templateContext.dispatchAction(iActionAsSlcAction, itemView2, null, null);
                                }
                            }
                        }
                    }
                }
            });
            this.a.recordExposureLog(z, null);
        }
    }

    public C324670ChK(SlcBaseViewHolder<?> vh, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = vh;
    }
}
