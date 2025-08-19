package X;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerSafeLinearLayoutManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0yKY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857590yKY extends C1857580yKX {
    public final LinearLayoutManager A;
    public final List<AbstractC1859050yMu> B;
    public boolean C;
    public String D;
    public final RecyclerView z;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.mShowFooter) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    @Override // X.C1857580yKX, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (this.mItems.get(i) instanceof C0K8M) {
            return 1;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        String str;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        if (!this.C && (str = this.D) != null) {
            this.C = true;
            RecyclerView recyclerView = this.z;
            Intrinsics.checkNotNull(str);
            LLLLLLZ(recyclerView, false, str);
            this.D = null;
        }
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.C1857580yKX, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        AbstractC1859050yMu abstractC1859050yMu;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C1859020yMr) && (abstractC1859050yMu = ((C1859020yMr) holder).y) != null) {
            if (((ArrayList) this.B).contains(abstractC1859050yMu)) {
                abstractC1859050yMu.i = true;
            } else {
                ((ArrayList) this.B).add(abstractC1859050yMu);
            }
        }
        super.onViewAttachedToWindow(holder);
    }

    @Override // X.C1857580yKX, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            int i2 = R.layout.__res_0x7f0d1a56;
            if (i != 200) {
                if (!IMMsgTabUIOptExp.LIZ()) {
                    i2 = R.layout.__res_0x7f0d1a55;
                }
                return new C1859030yMs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.z.getContext()), i2, viewGroup, false), this, "stranger");
            }
            if (!IMMsgTabUIOptExp.LIZ()) {
                i2 = R.layout.__res_0x7f0d1a55;
            }
            return new C1859030yMs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.z.getContext()), i2, viewGroup, false), this, "stranger");
        }
        return new C1857600yKZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.z.getContext()), R.layout.__res_0x7f0d1a54, viewGroup, false));
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLZ(RecyclerView recyclerView, boolean z, String str) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.LLLLLLZ(recyclerView, z, str);
        if (!this.C) {
            this.D = str;
        }
    }

    @Override // X.C1857580yKX, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        TimonTransmit.android_view_View_post(this.z, new Runnable() { // from class: X.14uI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int iFindLastVisibleItemPosition;
                if (C20456014uJ.LIZ() && i == (iFindLastVisibleItemPosition = this.a.A.findLastVisibleItemPosition()) && iFindLastVisibleItemPosition != 0) {
                    if (C20456014uJ.LIZ() && C20456014uJ.LIZIZ > 0) {
                        C20456014uJ.LIZLLL = System.currentTimeMillis() - C20456014uJ.LIZIZ;
                    }
                    if (C20456014uJ.LIZ()) {
                        if (C20456014uJ.LIZJ == 0) {
                            IMLog.LIZIZ("im_strangerlist_refresh_event", "collectAndReport params check is not pass!!!");
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("load_strategy", "local");
                            jSONObject.put("fetch_duration", C20456014uJ.LIZJ);
                            jSONObject.put("fetch_and_draw_duration", C20456014uJ.LIZLLL);
                            jSONObject.put("is_hint_same_as_conv", C20456014uJ.LJFF ? 1 : 0);
                            jSONObject.put("hint_or_conv_null", C20456014uJ.LJ);
                            C1866710yZG.LJI("im_strangerlist_refresh_event", jSONObject);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(next);
                                sb.append(": ");
                                sb.append(jSONObject.get(next));
                                IMLog.LIZIZ("im_strangerlist_refresh_event", StringBuilderCache.release(sb));
                            }
                        }
                    }
                    C20456014uJ.LIZIZ = 0L;
                    C20456014uJ.LIZJ = 0;
                    C20456014uJ.LIZ = 0L;
                    C20456014uJ.LIZLLL = 0L;
                    C20456014uJ.LJFF = false;
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1857590yKY(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, StrangerSafeLinearLayoutManager layoutManager) throws Resources.NotFoundException {
        super(lifecycleOwner, recyclerView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        this.z = recyclerView;
        this.A = layoutManager;
        this.B = new ArrayList();
        setData(new ArrayList());
        recyclerView.getContext().getResources().getDimension(R.dimen.__res_0x7f0706e3);
    }
}
