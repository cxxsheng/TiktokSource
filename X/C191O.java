package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.191O, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191O {
    @JvmStatic
    public static final void LIZJ(C146D c146d) {
        View rootView;
        Context context;
        Aweme aweme;
        AnonymousClass1939 anonymousClass1939LIZ;
        if (c146d == null || (rootView = c146d.getRootView()) == null || (context = rootView.getContext()) == null || (aweme = c146d.getAweme()) == null || (anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ()) == null) {
            return;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_auto", 0));
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "close";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LIZIZ(anonymousClass1939LIZ.LIZJ(aweme));
        anonymousClass1922.LJIIIIZZ = anonymousClass1939LIZ.LJIILIIL(aweme);
        anonymousClass1922.LIZ(mapMapOf);
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
    }

    @JvmStatic
    public static final boolean LIZ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ == null) {
            return false;
        }
        boolean zLJJIIJZLJL = anonymousClass1939LIZ.LJJIIJZLJL(aweme);
        boolean zIsInstalledApp = ToolUtils.isInstalledApp(context, anonymousClass1939LIZ.LJIILJJIL(aweme));
        if (zLJJIIJZLJL || zIsInstalledApp) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJ(C146D c146d, String failReason) {
        View rootView;
        Context context;
        Aweme aweme;
        AnonymousClass1939 anonymousClass1939LIZ;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (c146d == null || (rootView = c146d.getRootView()) == null || (context = rootView.getContext()) == null || (aweme = c146d.getAweme()) == null || (anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ()) == null) {
            return;
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "othershow_fail";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZLLL = failReason;
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LJI = false;
        anonymousClass1922.LIZIZ(anonymousClass1939LIZ.LIZJ(aweme));
        anonymousClass1922.LJIIIIZZ = anonymousClass1939LIZ.LJIILIIL(aweme);
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_scroll_back", Boolean.valueOf(MannorSlideBackExperiment.LIZ(c146d)))));
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_direct_show", Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(c146d, true)))));
        anonymousClass1922.LIZ(MapsKt__MapsJVMKt.mapOf(new Pair("is_mannor", Boolean.TRUE)));
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
    }

    @JvmStatic
    public static final void LIZLLL(Context context, Fragment fragment, Aweme aweme) {
        C195J c195j;
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ == null) {
            return;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null && (c195j = (C195J) viewModelProviderLIZ.get(C195J.class)) != null && (c1673830tYA = c195j.v) != null) {
            c1673830tYA.postValue(Boolean.TRUE);
        }
        String strLIZJ = anonymousClass1939LIZ.LIZJ(aweme);
        long jLJIILIIL = anonymousClass1939LIZ.LJIILIIL(aweme);
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_auto", 1));
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "close";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZ = aweme;
        anonymousClass1922.LIZIZ(strLIZJ);
        anonymousClass1922.LJIIIIZZ = jLJIILIIL;
        anonymousClass1922.LIZ(mapMapOf);
        anonymousClass1939LIZ.LIZLLL(context, anonymousClass1922.LIZLLL());
        anonymousClass1939LIZ.LJJIJIIJI();
    }

    @JvmStatic
    public static final void LIZIZ(Aweme aweme, Context context, JSONObject params, InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        JsMsg jsMsg = new JsMsg();
        jsMsg.func = "cardClick";
        jsMsg.params = params;
        AdCardServiceImpl.LIZ().setCardAweme(aweme);
        AdCardServiceImpl.LIZ().createAdCardMethod(new WeakReference<>(context)).call(jsMsg, jSONObject);
        iReturn.onRawSuccess(jSONObject);
    }
}
