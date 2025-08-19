package com.bytedance.alligator.tools.now.camera.api;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.alligator.tools.now.camera.enums.DualPosition;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public interface NowCameraCompileService {
    void LIZ(Context context, Bitmap bitmap, Bitmap bitmap2, DualPosition dualPosition, boolean z, Function0 function0);

    void compileLocationAndSave(Context context, Bitmap bitmap, boolean z, boolean z2, Function0<Unit> function0, Function1<? super String, Unit> function1);
}
