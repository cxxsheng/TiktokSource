package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.lynx.view.CardView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS164S0400000_47;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ByT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226541ByT {
    public static final /* synthetic */ int LJ = 0;
    public final Context LIZ;
    public final C2226501ByP LIZIZ;
    public final String LIZJ;
    public CardView LIZLLL;

    public final void LIZ(C2226551ByU lifeCycle) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        try {
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            Uri uri = Uri.parse(this.LIZIZ.LJFF);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(bdpBulletContext.schema)");
            Bundle bundle = new Bundle();
            bundle.putString("__x_session_id", this.LIZIZ.LIZ);
            BulletContext orCreateContext = companion.getOrCreateContext("miniapp", uri, bundle, false, null);
            BulletContainerContext containerContext = orCreateContext.getContainerContext();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (orCreateContext.getContainerContext().getGlobalProps() != null) {
                Map<String, Object> globalProps = orCreateContext.getContainerContext().getGlobalProps();
                Intrinsics.checkNotNull(globalProps);
                linkedHashMap.putAll(globalProps);
            }
            linkedHashMap.putAll(this.LIZIZ.LJIIIZ);
            containerContext.setGlobalProps(linkedHashMap);
            CardView cardView = new CardView(this.LIZ, this.LIZIZ.LIZIZ);
            cardView.setLifeCycle(lifeCycle);
            this.LIZLLL = cardView;
            this.LIZIZ.LJIIL = cardView;
            BdpPool.runOnMain(new ALambdaS164S0400000_47(cardView, this, orCreateContext, lifeCycle, 1));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ly.v.car50", "lo", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.LIZJ, e);
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            lifeCycle.onLoadFail(EMPTY, e);
        }
    }

    public C2226541ByT(Context context, C2226501ByP bdpBulletContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bdpBulletContext, "bdpBulletContext");
        this.LIZ = context;
        this.LIZIZ = bdpBulletContext;
        this.LIZJ = "CardViewWrapper";
    }
}
