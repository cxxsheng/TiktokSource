package X;

import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Vq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814230Vq6 extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C814230Vq6(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openPromptDialog";
        this.b = IBridgeMethod.Access.PUBLIC;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("disclaimer_description");
        if (strOptString == null) {
            strOptString = C817760Vvn.LJFF(R.string.__res_0x7f117951);
        }
        String strOptString2 = params.optString("valid_period");
        String strOptString3 = params.optString("close_dialog");
        if (strOptString3 == null) {
            strOptString3 = C817760Vvn.LJFF(R.string.__res_0x7f117950);
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strOptString);
        sb.append('\n');
        sb.append(strOptString2);
        builder.setMessage(StringBuilderCache.release(sb));
        builder.setPositiveButton(strOptString3, new DialogInterface.OnClickListener() { // from class: X.0Vq7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        builder.create().showDmtDialog();
        iReturn.onSuccess(null);
    }
}
