package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.ToolFixNitaViewGetFailed;
import com.ss.android.ugc.aweme.property.ToolNitaPreLoadPublishView;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386500m4j {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(int i, String str) {
        boolean z;
        if (ToolNitaPreLoadPublishView.LIZ() && Nita.INSTANCE.hasNitaView("PublishNitaViewTag") && Nita.LJIIJJI(i, null, "PublishNitaViewTag")) {
            z = true;
        } else {
            z = false;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(str);
        sb.append(", vieID=");
        sb.append(i);
        sb.append(", ab=");
        sb.append(ToolNitaPreLoadPublishView.LIZ());
        sb.append(", hasLoadPublishNitaView=");
        sb.append(z);
        ToolsLogUtil.i(c0ghi, "PublishNitaViewInflater", StringBuilderCache.release(sb));
        return z;
    }

    @JvmStatic
    public static final View LIZIZ(int i, Activity context, String str, Function0 defaultInflate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultInflate, "defaultInflate");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(str);
        sb.append(", inflate=");
        sb.append(i);
        ToolsLogUtil.i(c0ghi, "PublishNitaViewInflater", StringBuilderCache.release(sb));
        if (((Boolean) ToolFixNitaViewGetFailed.LIZ.getValue()).booleanValue()) {
            try {
                return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("PublishNitaViewTag"), i, context, false, 4, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.ut.PublishNitaViewInflater", "inf", "java/lang/Exception", ProfileManager.VERSION);
                return (View) defaultInflate.invoke();
            }
        }
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("PublishNitaViewTag"), i, context, false, 4, null);
    }
}
