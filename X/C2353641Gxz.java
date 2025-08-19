package X;

import Y.ACListenerS569S0100000_51;
import android.app.AlertDialog;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353641Gxz extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2353641Gxz(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showModal";
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.1Gy2] */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String strLIZIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (getContext() == null) {
            iReturn.onFailed(0, "context is null");
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        ?? r5 = new Object() { // from class: X.1Gy2
            public static final /* synthetic */ int LJFF = 0;

            @SerializedName(MiPushMessage.KEY_TITLE)
            public String LIZ;

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public String LIZIZ;

            @SerializedName("confirmText")
            public String LIZJ;

            @SerializedName("showCancel")
            public boolean LIZLLL;

            @SerializedName("cancelText")
            public String LJ;

            public final String LIZ() {
                return this.LJ;
            }

            public final String LIZIZ() {
                return this.LIZJ;
            }

            public final String LIZJ() {
                return this.LIZIZ;
            }

            public final boolean LIZLLL() {
                return this.LIZLLL;
            }

            public final String LJ() {
                return this.LIZ;
            }

            public final void LJFF(String str) {
                this.LJ = str;
            }

            public final void LJI(String str) {
                this.LIZJ = str;
            }

            public final void LJII(String str) {
                this.LIZIZ = str;
            }

            public final void LJIIIIZZ(boolean z) {
                this.LIZLLL = z;
            }

            public final void LJIIIZ(String str) {
                this.LIZ = str;
            }
        };
        r5.LJIIIZ(params.optString(MiPushMessage.KEY_TITLE));
        r5.LJII(params.optString(MiPushMessage.KEY_CONTENT));
        r5.LJI(params.optString("confirmText"));
        r5.LJIIIIZZ(params.optBoolean("showCancel"));
        r5.LJFF(params.optString("cancelText"));
        if (!TextUtils.isEmpty(r5.LIZJ())) {
            builder.setMessage(r5.LIZJ());
        }
        if (!TextUtils.isEmpty(r5.LJ())) {
            View viewInflate = LayoutInflater.from(builder.getContext()).inflate(R.layout.__res_0x7f0d0243, (ViewGroup) null);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ai4)).setText(r5.LJ());
            builder.setCustomTitle(viewInflate);
        }
        if (TextUtils.isEmpty(r5.LIZIZ())) {
            strLIZIZ = "确定";
        } else {
            strLIZIZ = r5.LIZIZ();
        }
        builder.setPositiveButton(strLIZIZ, new ACListenerS569S0100000_51(iReturn, 0));
        if (r5.LIZLLL()) {
            if (TextUtils.isEmpty(r5.LIZ())) {
                strLIZ = "取消";
            } else {
                strLIZ = r5.LIZ();
            }
            builder.setNegativeButton(strLIZ, new ACListenerS569S0100000_51(iReturn, 1));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.setCancelable(false).create());
    }
}
