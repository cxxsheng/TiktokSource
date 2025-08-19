package X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347120DcR {
    public static final /* synthetic */ int LJJIII = 0;
    public final TextView LIZ;
    public float LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public float LJ;
    public boolean LJFF;
    public boolean LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public float LJIIL;
    public String LJIILIIL;
    public final boolean LJIILJJIL;
    public float LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public String LJIJ;
    public final boolean LJIJI;
    public float LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public Long LJJ;
    public boolean LJJI;
    public int LJJIFFI;
    public final Typeface LJJII;

    public C347120DcR(TextView textView) {
        float fSp2px = UIUtils.sp2px(textView.getContext(), 13.0f);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDp2Px = DimensUtilKt.dp2Px(context, 2.0f);
        Context context2 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        float fDp2Px = DimensUtilKt.dp2Px(context2, 1.0f);
        Context context3 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iDp2Px2 = DimensUtilKt.dp2Px(context3, 4.0f);
        Context context4 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iDp2Px3 = DimensUtilKt.dp2Px(context4, 2.0f);
        this.LIZ = textView;
        this.LIZIZ = fSp2px;
        this.LIZJ = 0L;
        this.LIZLLL = -119723;
        this.LJ = 0.6666667f;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = 0.6666667f;
        this.LJIIIIZZ = false;
        this.LJIIIZ = iDp2Px;
        this.LJIIJ = false;
        this.LJIIJJI = 0;
        this.LJIIL = fDp2Px;
        this.LJIILIIL = "";
        this.LJIILJJIL = false;
        this.LJIILL = 1.0f;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = iDp2Px2;
        this.LJIJ = "";
        this.LJIJI = false;
        this.LJIJJ = 1.0f;
        this.LJIJJLI = iDp2Px3;
        this.LJIL = 0;
        this.LJJ = null;
        this.LJJI = false;
        this.LJJIFFI = UserPublishActiveness.INVALID_VALUE;
        this.LJJII = null;
    }
}
