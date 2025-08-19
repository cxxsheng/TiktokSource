package X;

import Y.ACListenerS44S0100000_7;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPageConfigStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.IAnchorV3ShareBtn;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D9A, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9A implements IAnchorV3ShareBtn {
    public final AnchorV3Param LIZ;
    public final PromotionProductStruct LIZIZ;
    public final View LIZJ;
    public final IDisposableScope LIZLLL;
    public final Function0<Boolean> LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public HashMap<String, String> LJIIIZ;
    public long LJIIJ;

    public C0D9A() {
        throw null;
    }

    @Override // com.bytedance.android.shopping.api.IAnchorV3ShareBtn
    public final void setEventParams(HashMap<String, String> map) {
        this.LJIIIZ = map;
    }

    @Override // com.bytedance.android.shopping.api.IAnchorV3ShareBtn
    public final void setInflowProductCardMode(String str) {
        this.LJIIIIZZ = str;
    }

    @Override // com.bytedance.android.shopping.api.IAnchorV3ShareBtn
    public final void setIsFromInflowFeed(boolean z) {
        this.LJI = z;
    }

    @Override // com.bytedance.android.shopping.api.IAnchorV3ShareBtn
    public final void setIsFromInflowFeedGuessULike(boolean z) {
        this.LJII = z;
    }

    public static String LIZ(String str) {
        if (str != null) {
            Uri uri = Uri.parse(str);
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(uri.getQueryParameter("entrance_info"));
            if (jSONObjectLJIJI != null) {
                jSONObjectLJIJI.remove("ecom_scene_id");
            }
            Intrinsics.checkNotNull(uri);
            return C5804027z.LIZJ(uri, "entrance_info", String.valueOf(jSONObjectLJIJI)).toString();
        }
        return null;
    }

    public C0D9A(AnchorV3Param mParam, PromotionProductStruct mPromotion, View mShareBtn) {
        boolean showShareIcon;
        Intrinsics.checkNotNullParameter(mParam, "mParam");
        Intrinsics.checkNotNullParameter(mPromotion, "mPromotion");
        Intrinsics.checkNotNullParameter(mShareBtn, "mShareBtn");
        this.LIZ = mParam;
        this.LIZIZ = mPromotion;
        this.LIZJ = mShareBtn;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(272));
        PromotionProductPageConfigStruct pageComsConfig = mPromotion.getPageComsConfig();
        if (pageComsConfig != null) {
            showShareIcon = pageComsConfig.getShowShareIcon();
        } else {
            showShareIcon = false;
        }
        this.LJIIIIZZ = "";
        if (showShareIcon) {
            mShareBtn.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mShareBtn, new ACListenerS44S0100000_7(this, 15));
        } else {
            mShareBtn.setVisibility(8);
        }
    }
}
