package X;

import android.app.Application;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.apm.logging.Logger;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.videoprocess.watercompose.WaterMarkPositionConfig;
import com.ss.android.vesdk.VEWaterMarkPosition;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395920mJv implements InterfaceC1395990mK2 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Map<String, String[]> LIZLLL = new HashMap();

    @Override // X.InterfaceC1395990mK2
    public final void reset() {
        ((HashMap) this.LIZLLL).clear();
    }

    @Override // X.InterfaceC1395990mK2
    public final WaterMarkPositionConfig LIZIZ() {
        int i = (int) ((this.LIZIZ / 1080.0f) * 24.0f);
        WaterMarkPositionConfig waterMarkPositionConfig = new WaterMarkPositionConfig();
        waterMarkPositionConfig.xOffset = i;
        waterMarkPositionConfig.yOffset = i;
        waterMarkPositionConfig.position = VEWaterMarkPosition.TL_BR;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaterMarkPositionConfig xOffset:");
        sb.append(i);
        sb.append(" yOffset:");
        sb.append(i);
        sb.append(" videoWidth:");
        sb.append(this.LIZIZ);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        return waterMarkPositionConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1395990mK2
    public final String[] LIZ(boolean z, C0TIK c0tik) throws Resources.NotFoundException {
        String uniqueId;
        boolean z2;
        String string;
        String str;
        String shortId;
        String str2 = "";
        if (c0tik == null) {
            uniqueId = "";
        } else {
            if (TextUtils.isEmpty(c0tik.getUniqueId())) {
                uniqueId = c0tik.getShortId();
            } else {
                uniqueId = c0tik.getUniqueId();
            }
            if (uniqueId == null) {
                uniqueId = "";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uniqueId);
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        String[] strArr = (String[]) ((HashMap) this.LIZLLL).get(strRelease);
        if (strArr != null && strArr.length > 0) {
            return strArr;
        }
        String filePrefix = DigestUtils.md5Hex(this.LIZ);
        if (TextUtils.isEmpty(filePrefix)) {
            C1G59.LJIIIZ(C530450KkS.LIZIZ, new IllegalArgumentException("filePrefix is empty"));
            return null;
        }
        if (TextUtils.isEmpty(uniqueId)) {
            C1G59.LJIIIZ(C530450KkS.LIZIZ, new IllegalArgumentException("userId is empty"));
            return null;
        }
        String str3 = C1FEY.LJIIJJI;
        File file = new File(str3);
        if (!file.exists() && !file.mkdirs()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.LIZIZ != 0 && this.LIZJ != 0) {
            if (!z2) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("provide error ");
                sb2.append(z2);
                sb2.append(" ");
                sb2.append(this.LIZIZ);
                sb2.append(" ");
                sb2.append(this.LIZJ);
                C1G59.LJIIIZ(c530450KkS, new IllegalStateException(StringBuilderCache.release(sb2)));
                return null;
            }
            Intrinsics.checkNotNullParameter(filePrefix, "filePrefix");
            if (c0tik != null) {
                String uniqueId2 = c0tik.getUniqueId();
                if (uniqueId2 != null && uniqueId2.length() != 0) {
                    shortId = c0tik.getUniqueId();
                } else {
                    shortId = c0tik.getShortId();
                }
                if (shortId != null) {
                    str2 = shortId;
                }
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            if (c0tik != null && TextUtils.equals(C2317371Fga.LJIJI.getCurrentUserID(), c0tik.getUid()) && !zBooleanValue) {
                string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f117ab7, str2);
            } else {
                StringBuilder sb3 = new StringBuilder();
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = Integer.valueOf(R.string.__res_0x7f110ac5);
                }
                sb3.append(applicationLIZIZ.getString(((Number) callScope2.getCallResult().value).intValue()));
                sb3.append(str2);
                string = sb3.toString();
            }
            C1392740mEn[] c1392740mEnArrLIZIZ = C1395900mJt.LIZIZ(string, z);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(filePrefix);
            if (z) {
                str = "_leftalign";
            } else {
                str = "_rightalign";
            }
            sb4.append(str);
            String[] strArrLIZJ = C1395900mJt.LIZJ(c1392740mEnArrLIZIZ, str3, StringBuilderCache.release(sb4));
            Intrinsics.checkNotNullExpressionValue(strArrLIZJ, "saveAll(...)");
            ((HashMap) this.LIZLLL).put(strRelease, strArrLIZJ);
            return strArrLIZJ;
        }
        Logger.e("wht", "please init videoWidth and videoHeight");
        return null;
    }

    public C1395920mJv(String str, int i, int i2, int i3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
