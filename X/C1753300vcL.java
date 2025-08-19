package X;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogicNew;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.widget.ShadowLinearLayout;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* renamed from: X.0vcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753300vcL {
    public final LinearLayout LIZ;
    public final AnnounceLogicNew LIZIZ;
    public final C0BDN LIZJ;
    public final Lazy LIZLLL;
    public AnnouncementInfo LJ;

    public final TextView LIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public C1753300vcL(ShadowLinearLayout itemView, AnnounceLogicNew logic, C0BDN clickInterceptor) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(clickInterceptor, "clickInterceptor");
        this.LIZ = itemView;
        this.LIZIZ = logic;
        this.LIZJ = clickInterceptor;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 299));
    }
}
