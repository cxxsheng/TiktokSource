package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.livereplay.adapter.module.ECProductCardItemUIModule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0OHB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OHB extends AbstractC598900NUf<C620830OGo, C0OEN> {
    public static final C0OHD f = new DiffUtil.ItemCallback<C620830OGo>() { // from class: X.0OHD
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(C620830OGo oldItem, C620830OGo newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(newItem, oldItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(C620830OGo c620830OGo, C620830OGo c620830OGo2) {
            C620830OGo oldItem = c620830OGo;
            C620830OGo newItem = c620830OGo2;
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (newItem.b == oldItem.b) {
                return true;
            }
            return false;
        }
    };
    public final C0OHC c;
    public final RecyclerView d;
    public C0OHG e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) throws JSONException {
        C0OEN holder = (C0OEN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.a.unbind(ECProductCardItemUIModule.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OHB(C0OHC params, RecyclerView recyclerView) {
        super(f);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.c = params;
        this.d = recyclerView;
        this.e = new C0OHG(0);
    }

    public final void LLLLLJIL(final int i, final Object obj) {
        if (this.d.isComputingLayout()) {
            TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.0OHE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLLJIL(i, obj);
                }
            });
        } else {
            notifyItemChanged(i, obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C0OEQ.LIZIZ(this.c.LJII)) {
            int i2 = C0OEN.c;
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C0OHC c0ohc = this.c;
            JSONObject queryEntranceInfo = C280700Asb.LIZ(c0ohc.LJI);
            int i3 = c0ohc.LIZ;
            ILiveRoomInfo liveInfo = c0ohc.LIZIZ;
            ECEventHistoryMap eventMap = c0ohc.LIZJ;
            IBTMInfo btmInfo = c0ohc.LIZLLL;
            String ecomSceneId = c0ohc.LJ;
            String replayId = c0ohc.LJFF;
            String enterFrom = c0ohc.LJII;
            IECLiveReplayParams replayParams = c0ohc.LJIIIIZZ;
            ViewModelProvider.Factory factory = c0ohc.LJIIIZ;
            Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
            Intrinsics.checkNotNullParameter(eventMap, "eventMap");
            Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
            Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
            Intrinsics.checkNotNullParameter(replayId, "replayId");
            Intrinsics.checkNotNullParameter(queryEntranceInfo, "queryEntranceInfo");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(replayParams, "replayParams");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return C0OEM.LIZ(context, new C0OHC(i3, liveInfo, eventMap, btmInfo, ecomSceneId, replayId, queryEntranceInfo, enterFrom, replayParams, factory));
        }
        int i4 = C0OEN.c;
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return C0OEM.LIZ(context2, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws JSONException {
        boolean z;
        ECUIPromotion eCUIPromotion;
        JSONObject extraTransmissibleLogParams;
        ECUIPromotion eCUIPromotion2;
        String productId;
        String fragmentId;
        String promotionId;
        C0OEN holder = (C0OEN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C620830OGo item = getItem(i);
        Object objCreateFailure = null;
        if (item != null) {
            try {
                ECUIPromotion eCUIPromotion3 = item.a;
                if (eCUIPromotion3 != null && (extraTransmissibleLogParams = eCUIPromotion3.getExtraTransmissibleLogParams()) != null) {
                    objCreateFailure = extraTransmissibleLogParams.put("is_from_explain", item.f);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.liv101.ada.ecs84", "obivhol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
            if (!C0OEQ.LIZIZ(this.c.LJII) && (eCUIPromotion = item.a) != null) {
                eCUIPromotion.setIronIndex(i + 1);
            }
            C0OHG c0ohg = this.e;
            if (c0ohg.LIZJ && i == c0ohg.LIZ) {
                z = true;
                item.f = true;
            } else {
                z = false;
            }
            item.e = z;
            item.g = i;
        } else {
            item = null;
        }
        holder.a.unbind(ECProductCardItemUIModule.class);
        if (C0OEQ.LIZIZ(holder.b.LJII) && item != null && item.e) {
            Integer num = item.k;
            if (num != null) {
                holder.b.LJI.put("is_replay_default_product", num.intValue());
            }
            ECUIPromotion eCUIPromotion4 = item.a;
            if (eCUIPromotion4 != null && (promotionId = eCUIPromotion4.getPromotionId()) != null) {
                holder.b.LJI.put("promotion_id", promotionId);
            }
            ExplainPlaybackVideoInfo explainPlaybackVideoInfo = item.h;
            if (explainPlaybackVideoInfo != null && (fragmentId = explainPlaybackVideoInfo.getFragmentId()) != null) {
                holder.b.LJI.put("fragment_id", fragmentId);
            }
            if (holder.b.LJI.has("product_id") && (eCUIPromotion2 = item.a) != null && (productId = eCUIPromotion2.getProductId()) != null) {
                holder.b.LJI.put("product_id", productId);
            }
        }
        holder.a.bind(ECProductCardItemUIModule.class, item);
    }
}
