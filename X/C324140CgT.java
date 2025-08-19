package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324140CgT extends C0D60<C0CZX> implements InterfaceC327120ClH {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final AnchorV4VM d;

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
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
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        C324130CgS c324130CgS;
        ECLynxCard eCLynxCard;
        super.onDestroy();
        View view = this.itemView;
        if ((view instanceof C324130CgS) && (c324130CgS = (C324130CgS) view) != null && (eCLynxCard = c324130CgS.b) != null) {
            eCLynxCard.release();
            c324130CgS.b = null;
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) throws JSONException {
        C0CZX item = (C0CZX) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.lynx.air.AnchorV4LynxAirNodeView");
        C324130CgS c324130CgS = (C324130CgS) view;
        c324130CgS.getClass();
        String str = item.b;
        String TAG = C324130CgS.d;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (str == null) {
            ECLogService eCLogService = ECLogService.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ILogger.DefaultImpls.e$default(eCLogService.tag(TAG), "bindUI: lynxAddress is null", null, 2, null);
        } else if (StringsKt__StringsKt.isBlank(str)) {
            ECLogService eCLogService2 = ECLogService.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ILogger.DefaultImpls.e$default(eCLogService2.tag(TAG), "bindUI: lynxAddress is empty", null, 2, null);
        } else {
            if (c324130CgS.b == null) {
                c324130CgS.b = new ECLynxCard();
            }
            Context context = c324130CgS.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, str, c324130CgS);
            builder.timeoutThreshold(2000L);
            builder.initData(item.c);
            builder.lifecycle(c324130CgS.c);
            JSONObject jSONObject = item.d;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("track_context", jSONObject);
            AnchorV4DataManager.LIZ.getClass();
            jSONObject2.put("identifier", AnchorV4DataManager.LJ);
            builder.ecGlobalProps(C396401Zf.LIZIZ(jSONObject2));
            ECLynxLoadParam eCLynxLoadParamBuild = builder.build();
            ECLynxCard eCLynxCard = c324130CgS.b;
            if (eCLynxCard != null) {
                eCLynxCard.load(eCLynxLoadParamBuild);
            }
            ECLogService eCLogService3 = ECLogService.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ECLogService.ECLogger eCLoggerTag = eCLogService3.tag(TAG);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createLynxCardAndLoad schema: ");
            sb.append(str);
            sb.append(", meta: ");
            sb.append(item.c);
            sb.append(", logParams:");
            JSONObject jSONObject3 = item.d;
            if (jSONObject3 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            eCLoggerTag.d(StringBuilderCache.release(sb));
        }
        VisibleLogManager.LIZ(this.c, this, item);
        this.d.bm1(new ALambdaS891S0100000_7(this, 268));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C324140CgT(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        super(new C324130CgS(viewGroup.getContext()), true);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = viewGroup;
        this.c = logManager;
        this.d = viewModel;
    }
}
