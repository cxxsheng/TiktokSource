package X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902520zV1 extends ECApiData {

    @SerializedName("interaction")
    public final List<C0UY8> a;

    public final List<C292110BQg> LIZ() {
        int iLIZJ;
        if (this.a == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (C0UY8 c0uy8 : this.a) {
            List<C1902530zV2> listLIZ = c0uy8.LIZ();
            if (listLIZ != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList2 = new ArrayList();
                C292110BQg c292110BQg = new C292110BQg();
                Iterator<C1902530zV2> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C1902530zV2 next = it.next();
                    int iLIZJ2 = next.LIZJ();
                    if (iLIZJ2 != 1) {
                        if (iLIZJ2 != 2) {
                            if (iLIZJ2 == 3) {
                                int iLIZIZ = next.LIZIZ();
                                for (int i = 0; i < iLIZIZ; i++) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                }
                            }
                        } else {
                            String strLIZLLL = next.LIZLLL();
                            if (strLIZLLL != null) {
                                spannableStringBuilder.append((CharSequence) strLIZLLL);
                                if (AnchorV3ParamKt.isNotNullOrEmpty(next.LJ())) {
                                    ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                                    String strLJ = next.LJ();
                                    eCColorUtils.getClass();
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ECColorUtils.LIZ(strLJ, -1)), StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, strLIZLLL, 0, false, 6, (Object) null), spannableStringBuilder.length(), 0);
                                }
                            }
                        }
                    } else {
                        String strLIZ = next.LIZ();
                        if (AnchorV3ParamKt.isNotNullOrEmpty(strLIZ) && strLIZ != null) {
                            arrayList2.add(strLIZ);
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    if (arrayList2.size() > 1) {
                        iLIZJ = UtilityKotlinExtentionsKt.LIZJ(34);
                    } else {
                        iLIZJ = UtilityKotlinExtentionsKt.LIZJ(20);
                    }
                    spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(iLIZJ, 0), 0, spannableStringBuilder.length(), 0);
                }
                c292110BQg.LIZ = c0uy8.LIZIZ();
                c292110BQg.LIZIZ = spannableStringBuilder;
                c292110BQg.LIZJ = arrayList2;
                arrayList.add(c292110BQg);
            }
        }
        return arrayList;
    }
}
