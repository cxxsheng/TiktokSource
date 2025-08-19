package X;

import Y.ACListenerS11S0301000_30;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462850o3s extends RecyclerView.Adapter<C1462890o3w> {
    public List<C1462500o3J> a;
    public final InterfaceC1462830o3q b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1462850o3s(List<C1462500o3J> itemList, InterfaceC1462830o3q interfaceC1462830o3q) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.a = itemList;
        this.b = interfaceC1462830o3q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3fe2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1462890o3w(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLIZIZ;
        C1462890o3w holder = (C1462890o3w) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1462500o3J item = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = holder.c;
        HSImageView hSImageView = holder.b;
        TextView textView2 = holder.e;
        View view = holder.f;
        View view2 = holder.g;
        View view3 = holder.d;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        InterfaceC1462830o3q interfaceC1462830o3q = holder.a;
        int adapterPosition = holder.getAdapterPosition();
        textView.setText(item.LJIIIIZZ(true));
        GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
        hSImageView.setActualImageResource(item.f6380m);
        hierarchy.setPlaceholderImage(item.f6380m);
        hierarchy.setFailureImage(item.f6380m);
        hSImageView.setHierarchy(hierarchy);
        if ((!item.i.isEmpty()) && item.i.get(0).length() > 0) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(item.i.get(0)));
            hSImageView.setController(pipelineDraweeControllerBuilder.build());
        }
        float f = 1.0f;
        if (item.LJIIIZ()) {
            hSImageView.setAlpha(0.64f);
            textView.setAlpha(0.64f);
        } else {
            hSImageView.setAlpha(1.0f);
            textView.setAlpha(1.0f);
        }
        if (C1462920o3z.LIZ[item.b.ordinal()] == 1) {
            f = 0.5f;
        }
        view3.setAlpha(f);
        if (item.y) {
            UtilityKotlinExtentionsKt.LJIJJLI(view, true);
            UtilityKotlinExtentionsKt.LJIJJLI(view2, false);
            UtilityKotlinExtentionsKt.LJIJJLI(textView2, false);
        } else if (item.z) {
            UtilityKotlinExtentionsKt.LJIJJLI(view2, true);
            UtilityKotlinExtentionsKt.LJIJJLI(view, false);
            UtilityKotlinExtentionsKt.LJIJJLI(textView2, false);
        } else {
            UtilityKotlinExtentionsKt.LJIJJLI(view, false);
            UtilityKotlinExtentionsKt.LJIJJLI(view2, false);
            UtilityKotlinExtentionsKt.LJIJJLI(textView2, true);
        }
        if (textView2.getVisibility() == 0) {
            String str = item.u.l;
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                textView2.setText(str);
            } else {
                UtilityKotlinExtentionsKt.LJIJJLI(textView2, false);
            }
        }
        if (interfaceC1462830o3q != null) {
            interfaceC1462830o3q.LIZJ(itemView, item, adapterPosition);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS11S0301000_30(adapterPosition, itemView, item, interfaceC1462830o3q, 4));
        C1464280o6B c1464280o6BLJ = item.u.LJ();
        if (c1464280o6BLJ == null || (strLIZIZ = c1464280o6BLJ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        InteractEntranceCell interactEntranceCell = item.u;
        String str2 = interactEntranceCell.b;
        C1461020o0v c1461020o0v = InteractID.Companion;
        int i2 = interactEntranceCell.a;
        c1461020o0v.getClass();
        InteractID interactIDLIZIZ = C1461020o0v.LIZIZ(i2);
        InteractEntranceCell interactEntranceCell2 = item.u;
        C1462430o3C.LIZJ(strLIZIZ, str2, interactIDLIZIZ, "use_recently", interactEntranceCell2.e, interactEntranceCell2.f5711t, interactEntranceCell2);
    }
}
