package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.LiveAnchorContractAVRecordResultModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.internal.ImmutableList;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457230nuo extends AbstractC1411710mjO<C1457250nuq, LiveAnchorContractAVRecordResultModel> {
    public static final TokenCert b = TokenCert.Companion.with("bpea-live_upload_jsb_encrypted_upload_method");
    public final Fragment a;

    public C1457230nuo(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) throws IOException {
        String canonicalPath;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir;
        final C1457250nuq params = (C1457250nuq) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C1457290nuu c1457290nuu = C1457290nuu.LIZIZ;
            Context context2 = this.a.getContext();
            if (context2 != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context2)) != null) {
                canonicalPath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getCanonicalPath();
            } else {
                canonicalPath = null;
            }
            c1457290nuu.LIZIZ(canonicalPath);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.ba.LiveAnchorContractAvRecordMethod", "inv1", "java/io/IOException", ProfileManager.VERSION);
        }
        ImmutableList immutableListOf = ImmutableList.of((Object[]) new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"});
        Context context3 = context.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8((Activity) context3).LIZ(new InterfaceC1774330wAG() { // from class: X.0nup
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                UIUtils.displayToastWithIcon(context.getContext(), R.drawable.__res_0x7f08667c, R.string.__res_0x7f119482);
                this.finishWithFailure();
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Intent intent = new Intent(context.getContext(), (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(39));
                intent.putExtra("commonRecordTips", params.LIZ());
                intent.putExtra("customRecordTips", params.LIZIZ());
                intent.putExtra("url", params.LIZLLL());
                intent.putExtra("params", GsonProtectorUtils.toJson(GsonHelper.get(), params.LIZJ()));
                this.a.startActivityForResult(intent, 10000);
            }
        }, b, immutableListOf);
    }
}
