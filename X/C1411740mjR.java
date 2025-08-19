package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.ui.TicketPriceInputDialogFragment;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411740mjR extends AbstractC1411730mjQ<C1776306qk, C1411750mjS> implements InterfaceC1290304uY {
    public static boolean a;

    @Override // X.InterfaceC1290304uY
    public final void LIZ() {
        a = false;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0mjT] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0mjS, java.lang.Object] */
    @Override // X.InterfaceC1290304uY
    public final void LJ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on input finish: input ");
        sb.append(str);
        sb.append(", is recommend price ");
        sb.append(z);
        ALogger.i("OpenTicketPriceInputPanelMethod", StringBuilderCache.release(sb));
        ?? r2 = new IResultModel() { // from class: X.0mjS

            @SerializedName("code")
            public Number LIZ;

            @SerializedName("data")
            public C1411760mjT LIZIZ;

            @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
            public final String empty() {
                return IResultModel.DefaultImpls.empty(this);
            }

            public final void LIZ(Number number) {
                this.LIZ = number;
            }

            public final void LIZIZ(C1411760mjT c1411760mjT) {
                this.LIZIZ = c1411760mjT;
            }
        };
        r2.LIZ(1);
        ?? r1 = new Object() { // from class: X.0mjT

            @SerializedName("amount")
            public String LIZ;

            @SerializedName("is_selection")
            public Boolean LIZIZ;

            public final void LIZ(String str2) {
                this.LIZ = str2;
            }

            public final void LIZIZ(Boolean bool) {
                this.LIZIZ = bool;
            }
        };
        r1.LIZ(str);
        r1.LIZIZ(Boolean.valueOf(z));
        r2.LIZIZ(r1);
        finishWithResult(r2);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke: is input panel already open ");
        sb.append(a);
        ALogger.i("OpenTicketPriceInputPanelMethod", StringBuilderCache.release(sb));
        if (!a) {
            TicketPriceInputDialogFragment ticketPriceInputDialogFragment = new TicketPriceInputDialogFragment();
            ticketPriceInputDialogFragment.setData(GsonProtectorUtils.toJson(GsonHelper.get(), params), this);
            ticketPriceInputDialogFragment.showDialog(context.getContext());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invoke: show input price dialog fragment ");
            sb2.append(ticketPriceInputDialogFragment.hashCode());
            ALogger.i("OpenTicketPriceInputPanelMethod", StringBuilderCache.release(sb2));
            a = true;
        }
    }
}
