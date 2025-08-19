package X;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.repository.vo.TextFontType;
import com.bytedance.android.ec.store.repository.vo.TextOverLengthStrategy;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0O22, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O22 {
    public static final void LIZ(TextView textView, C0O23 c0o23, boolean z) {
        Typeface douyinTextFont$default;
        int iLIZIZ;
        int iLIZJ;
        int iLIZLLL;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int iLIZ = 0;
        marginLayoutParams.setMargins(ExtensionsKt.LIZ(Double.valueOf(c0o23.LJFF())), 0, ExtensionsKt.LIZ(Double.valueOf(c0o23.LJI())), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        if (z) {
            textView.setText(c0o23.LJIIJJI().LJI());
        }
        Integer numLJIIIIZZ = c0o23.LJIIJJI().LJIIIIZZ();
        int type = TextOverLengthStrategy.END_ELLIPSIS.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type) {
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String strLJII = c0o23.LJIIJJI().LJII();
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(strLJII);
        if (numLIZIZ != null) {
            textView.setTextColor(numLIZIZ.intValue());
        }
        textView.setTextSize(2, c0o23.LJIIJJI().LIZIZ());
        if (c0o23.LJIIJJI().LIZJ() == TextFontType.DOUYIN_NUMBER.getType()) {
            ECFontHelper.LIZ.getClass();
            textView.setTypeface(ECFontHelper.LIZIZ("DouyinNumberABC", 400, false));
        } else if (c0o23.LJIIJJI().LIZJ() == TextFontType.DOUYIN_TEXT.getType()) {
            IECHostService iECHostService = (IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class);
            if (iECHostService == null || (douyinTextFont$default = IECHostService.DefaultImpls.getDouyinTextFont$default(iECHostService, textView.getContext(), null, 2, null)) == null) {
                douyinTextFont$default = Typeface.DEFAULT;
            }
            textView.setTypeface(douyinTextFont$default);
        } else {
            textView.setTypeface(Typeface.DEFAULT);
        }
        C048J.LIZJ(textView, Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(c0o23.LJIIJJI().LIZLLL(), 400)));
        Integer numLIZIZ2 = ECColorUtils.LIZIZ(c0o23.LJIIJJI().LIZ());
        if (numLIZIZ2 != null) {
            textView.setBackgroundColor(numLIZIZ2.intValue());
        }
        C0O26 c0o26LJII = c0o23.LJII();
        if (c0o26LJII != null) {
            iLIZIZ = (int) c0o26LJII.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        int iLIZ2 = ExtensionsKt.LIZ(Integer.valueOf(iLIZIZ));
        C0O26 c0o26LJII2 = c0o23.LJII();
        if (c0o26LJII2 != null) {
            iLIZJ = (int) c0o26LJII2.LIZJ();
        } else {
            iLIZJ = 0;
        }
        int iLIZ3 = ExtensionsKt.LIZ(Integer.valueOf(iLIZJ));
        C0O26 c0o26LJII3 = c0o23.LJII();
        if (c0o26LJII3 != null) {
            iLIZLLL = (int) c0o26LJII3.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        int iLIZ4 = ExtensionsKt.LIZ(Integer.valueOf(iLIZLLL));
        C0O26 c0o26LJII4 = c0o23.LJII();
        if (c0o26LJII4 != null) {
            iLIZ = (int) c0o26LJII4.LIZ();
        }
        int iLIZ5 = ExtensionsKt.LIZ(Integer.valueOf(iLIZ));
        textView.setPadding(iLIZ2, iLIZ4, iLIZ3, iLIZ5);
        if (iLIZ4 == 0 && iLIZ5 == 0) {
            textView.setGravity(16);
        }
    }
}
