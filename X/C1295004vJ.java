package X;

import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.comment.highlight.HighlightData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.04vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1295004vJ extends RecyclerView.Adapter<C1264304qM> {
    public int a;
    public final List<HighlightData> b = new ArrayList();
    public final /* synthetic */ C1585050rEy c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C1295004vJ(C1585050rEy c1585050rEy) {
        this.c = c1585050rEy;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4261, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1585050rEy c1585050rEy = this.c;
        return new C1264304qM(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1585050rEy.p, new ALambdaS833S0100000_2(c1585050rEy, 113), new ALambdaS916S0100000_32(this.c, 696));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int width;
        int height;
        float f;
        ILivePlayerClient iLivePlayerClientCurrentClient;
        IRenderView renderView;
        ILivePlayerClient iLivePlayerClientCurrentClient2;
        IRenderView renderView2;
        final C1264304qM vh = (C1264304qM) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        HighlightData data = (HighlightData) ((ArrayList) this.b).get(i);
        if (i == this.a) {
            z = true;
        } else {
            z = false;
        }
        vh.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = vh.f;
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null && (iLivePlayerClientCurrentClient2 = iInteractivityInjectService.currentClient()) != null && (renderView2 = iLivePlayerClientCurrentClient2.getRenderView()) != null) {
            width = renderView2.getWidth();
        } else {
            width = 0;
        }
        IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService2 != null && (iLivePlayerClientCurrentClient = iInteractivityInjectService2.currentClient()) != null && (renderView = iLivePlayerClientCurrentClient.getRenderView()) != null) {
            height = renderView.getHeight();
        } else {
            height = 0;
        }
        if (width > 0 && height > 0) {
            if (width >= height) {
                f = vh.e;
            } else {
                f = vh.f;
            }
            floatRef.element = f;
        }
        TimonTransmit.android_view_View_post(vh.a, new Runnable() { // from class: X.04qN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int height2 = vh.itemView.getHeight();
                int i2 = (int) (height2 * floatRef.element);
                vh.d.getLayoutParams().width = i2;
                ViewGroup.LayoutParams layoutParams = vh.a.getLayoutParams();
                layoutParams.width = i2;
                layoutParams.height = height2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vh.a, layoutParams);
            }
        });
        ImageUtil.LJ(vh.a, data.e, 0);
        vh.b.setText(data.f);
        if (z) {
            vh.c.setBackgroundResource(R.drawable.__res_0x7f086edb);
        } else {
            vh.c.setBackgroundResource(R.drawable.__res_0x7f086ede);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1264304qM holder = (C1264304qM) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        Object obj = payloads.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
        BaseBundle baseBundle = (BaseBundle) obj;
        Set<String> setKeySet = baseBundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            if (Intrinsics.areEqual(str, "SELECTED")) {
                if (baseBundle.getBoolean(str)) {
                    holder.c.setBackgroundResource(R.drawable.__res_0x7f086edb);
                } else {
                    holder.c.setBackgroundResource(R.drawable.__res_0x7f086ede);
                }
            }
        }
    }
}
