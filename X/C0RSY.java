package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.editframe.InfiniRecordPreloadEditPageViewsNew;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSY {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(int i, String str) {
        boolean z;
        Lazy lazy = InfiniRecordPreloadEditPageViewsNew.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue() && Nita.INSTANCE.hasNitaView("EditNitaViewTag") && Nita.LJIIJJI(i, null, "EditNitaViewTag")) {
            z = true;
        } else {
            z = false;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(str);
        sb.append(", vieID=");
        sb.append(i);
        sb.append(", ab=");
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        sb.append(", hasLoadEditNitaView=");
        sb.append(z);
        ToolsLogUtil.i(c1776250wDM, "EditNitaViewInflater", StringBuilderCache.release(sb));
        return z;
    }

    @JvmStatic
    public static final View LIZIZ(Activity context, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(str);
        sb.append(", inflate=");
        sb.append(i);
        ToolsLogUtil.i(c1776250wDM, "EditNitaViewInflater", StringBuilderCache.release(sb));
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("EditNitaViewTag"), i, context, false, 4, null);
    }
}
