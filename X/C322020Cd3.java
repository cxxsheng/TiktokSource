package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4PathEffectFlowLayout;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4ProcessFlowBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4ProcessFlowDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4ProcessFlowMeta;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Cd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322020Cd3 extends C0D60<C0CWJ> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4VM e;
    public C0CWJ f;

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return 0;
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        ViewGroup viewGroup;
        View view = this.itemView;
        if ((view instanceof C322490Cdo) && (viewGroup = (ViewGroup) view) != null) {
            ExtensionsKt.LIZIZ(viewGroup, this);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        Boolean boolValueOf;
        LongContentLabelComponent processTitle;
        C0CWJ item = (C0CWJ) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        this.f = item;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4ProcessFlowView");
        C322490Cdo c322490Cdo = (C322490Cdo) view;
        AnchorV4ProcessFlowDisplay anchorV4ProcessFlowDisplay = item.b;
        CommonMeta commonMetaBl1 = this.e.bl1();
        List<TextWithOneIconElement> processItems = null;
        if (commonMetaBl1 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            c322490Cdo.b.LJFF(new Radius(12, 12, 12, 12));
        }
        LongContentLabelComponentView longContentLabelComponentView = (LongContentLabelComponentView) c322490Cdo.LIZ(R.id.uro);
        if (anchorV4ProcessFlowDisplay != null) {
            processTitle = anchorV4ProcessFlowDisplay.getProcessTitle();
        } else {
            processTitle = null;
        }
        longContentLabelComponentView.bind(processTitle);
        AnchorV4PathEffectFlowLayout anchorV4PathEffectFlowLayout = (AnchorV4PathEffectFlowLayout) c322490Cdo.LIZ(R.id.urk);
        if (anchorV4ProcessFlowDisplay != null) {
            processItems = anchorV4ProcessFlowDisplay.getProcessItems();
        }
        anchorV4PathEffectFlowLayout.D1(processItems);
        VisibleLogManager.LIZ(this.c, this, item);
        View view2 = this.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LJ((ViewGroup) view2, this);
    }

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
        String id;
        if (action != null) {
            id = action.getId();
        } else {
            id = null;
        }
        if (Intrinsics.areEqual(id, "action_group_buy_rules")) {
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.e;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZ("groupbuying_rule_show", false, "", false, null);
            }
        }
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) throws JSONException {
        AnchorV4ProcessFlowMeta anchorV4ProcessFlowMeta;
        AnchorV4ProcessFlowBusinessMeta businessMeta;
        String linkUrl;
        AnchorV4ProcessFlowMeta anchorV4ProcessFlowMeta2;
        AnchorV4ProcessFlowBusinessMeta businessMeta2;
        String linkUrl2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        String id = action.getId();
        String str = "";
        if (Intrinsics.areEqual(id, "auction_rules_click")) {
            Context context = this.d;
            C0CWJ c0cwj = this.f;
            if (c0cwj != null && (anchorV4ProcessFlowMeta2 = c0cwj.c) != null && (businessMeta2 = anchorV4ProcessFlowMeta2.getBusinessMeta()) != null && (linkUrl2 = businessMeta2.getLinkUrl()) != null) {
                str = linkUrl2;
            }
            ECLiveHybridUtil.LIZLLL(context, str, null, false, false);
            return;
        }
        if (!Intrinsics.areEqual(id, "action_group_buy_rules")) {
            return;
        }
        Context context2 = this.d;
        C0CWJ c0cwj2 = this.f;
        if (c0cwj2 != null && (anchorV4ProcessFlowMeta = c0cwj2.c) != null && (businessMeta = anchorV4ProcessFlowMeta.getBusinessMeta()) != null && (linkUrl = businessMeta.getLinkUrl()) != null) {
            str = linkUrl;
        }
        ECLiveHybridUtil.LIZLLL(context2, str, null, false, false);
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.e;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ == null) {
            return;
        }
        anchorV4TrackerImplLIZIZ.LIZ("groupbuying_rule_click", true, "", false, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C322020Cd3(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super(new C322490Cdo(context2), true);
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = viewModel;
    }
}
