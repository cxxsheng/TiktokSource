package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ug4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782530Ug4 {
    public final Context LIZ;
    public final View LIZIZ;
    public final XrRoomInfo LIZJ;
    public final Map<Integer, View> LIZLLL;
    public final ViewGroup LJ;

    public C782530Ug4(Context context, View container, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = context;
        this.LIZIZ = container;
        this.LIZJ = xrRoomInfo;
        this.LIZLLL = new LinkedHashMap();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.itz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
