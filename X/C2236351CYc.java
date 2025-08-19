package X;

import android.text.TextUtils;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencySaveKeva;
import com.bytedance.keva.Keva;
import com.example.ug.explore.api.DialogKey;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236351CYc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DialogKey dialogKey) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        if (!TextUtils.isEmpty(DialogFrequencySaveKeva.LIZ(dialogKey))) {
            return;
        }
        String json = GsonUtil.toJson(new C405700Foj(System.currentTimeMillis(), new LinkedHashSet(), 0));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Object value = DialogFrequencySaveKeva.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeString(dialogKey.getValue(), json);
    }
}
