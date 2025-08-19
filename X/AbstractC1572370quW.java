package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0quW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1572370quW {
    public static final /* synthetic */ int LIZ = 0;

    public abstract String LIZIZ();

    public abstract int LIZJ();

    public abstract void LJ(ViewGroup viewGroup, JSONObject jSONObject, Aweme aweme, View.OnClickListener onClickListener);

    public void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public static boolean LIZLLL(Context context, Aweme aweme) {
        if (aweme == null || context == null) {
            return false;
        }
        AdRouterTaskFactoryServiceImpl adRouterTaskFactoryServiceImpl = (AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL();
        C1554520qRj c1554520qRjLJIIIIZZ = adRouterTaskFactoryServiceImpl.LJIIIIZZ(aweme, "draw_ad");
        c1554520qRjLJIIIIZZ.LIZIZ.LJIILJJIL = true;
        return adRouterTaskFactoryServiceImpl.LJ(c1554520qRjLJIIIIZZ, context).execute();
    }

    public final boolean LIZ(ViewGroup viewGroup, Aweme aweme, View.OnClickListener onClickListener) {
        if (viewGroup == null) {
            return false;
        }
        JSONObject jSONObjectLJI = CommonAdUtilsKt.LJI(aweme, LIZIZ());
        if (jSONObjectLJI == null) {
            viewGroup.setVisibility(8);
            return false;
        }
        viewGroup.setVisibility(0);
        if (viewGroup.getChildCount() == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), LIZJ(), viewGroup, true);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        try {
            LJ(viewGroup, jSONObjectLJI, aweme, onClickListener);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.c2.com3.abs51", "bid", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return true;
        }
    }
}
