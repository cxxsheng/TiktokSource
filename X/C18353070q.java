package X;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.070q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18353070q {
    public static boolean LJI;
    public static boolean LJII = true;
    public final Context LIZ;
    public final C04YA LIZIZ;
    public final C0H6P LIZJ = new C0H6P();
    public final TokenCert LIZLLL;
    public final TokenCert LJ;
    public final C18355070s LJFF;

    public final void LIZ() {
        C04YA c04ya = this.LIZIZ;
        if (c04ya != null && c04ya.isActive()) {
            VSScopeUtil vSScopeUtil = VSScopeUtil.INSTANCE;
            Object objProvideService = vSScopeUtil.provideService(C071A.class);
            Intrinsics.checkNotNull(objProvideService);
            if (((C071A) objProvideService).isFreeFlow()) {
                if (!LJI) {
                    Context contextLJI = this.LIZ;
                    if (contextLJI == null) {
                        contextLJI = C1621630sBy.LJI();
                    }
                    String string = contextLJI.getString(R.string.__res_0x7f11ada9);
                    if (!TextUtils.isEmpty(string) && !AnonymousClass0701.LJJ().LIZJ(contextLJI, string)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(contextLJI, string, 0));
                    }
                    LJI = true;
                    return;
                }
                return;
            }
            Object objProvideService2 = vSScopeUtil.provideService(C071A.class);
            Intrinsics.checkNotNull(objProvideService2);
            C071A c071a = (C071A) objProvideService2;
            Context context = this.LIZ;
            if (context != null && LJII) {
                c071a.LIZIZ(context);
                LJII = false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.070s] */
    public C18353070q(Context context, C04YA c04ya) {
        this.LIZ = context;
        this.LIZIZ = c04ya;
        TokenCert.Companion companion = TokenCert.Companion;
        this.LIZLLL = companion.with("bpea-vsfragment_get_network_type");
        this.LJ = companion.with("bpea-vs_enter_room_mobile_net_type");
        this.LJFF = new AnonymousClass0719() { // from class: X.070s
            @Override // X.AnonymousClass0719
            public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
                if (networkType == NetworkUtils.NetworkType.NONE) {
                    if (!C2308711FIk.LIZ) {
                        C1741306l6.LIZ(R.string.__res_0x7f11adde);
                    }
                    C1706506fU.LIZ().LJJIJIIJIL();
                }
                C18353070q c18353070q = this.LIZ;
                Context context2 = c18353070q.LIZ;
                if (context2 != null && C2308711FIk.LIZ) {
                    if (NetworkUtils.LIZJ(context2, c18353070q.LJ)) {
                        this.LIZ.LIZ();
                    } else {
                        if (!NetworkUtils.LJFF(this.LIZ.LIZ)) {
                            return;
                        }
                        C18353070q.LJII = true;
                        Intrinsics.checkNotNull(VSScopeUtil.INSTANCE.provideService(C071A.class));
                    }
                }
            }
        };
    }
}
