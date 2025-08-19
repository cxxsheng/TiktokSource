package com.bytedance.android.ec.core.utils.font;

import android.graphics.Typeface;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECFontService implements IECFontService {
    @Override // com.bytedance.android.ec.hybrid.service.IECFontService
    public Typeface getFontSync(String fontFamily, int i, boolean z) {
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        return ECFontHelper.LIZIZ(fontFamily, i, z);
    }
}
