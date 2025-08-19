package com.bytedance.alligator.tools.now.camera.editor;

import X.C0LBC;
import X.C1770160w3X;
import X.C1771850w6G;
import X.C1771950w6Q;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.alligator.tools.now.camera.api.NowCameraCompileService;
import com.bytedance.alligator.tools.now.camera.enums.DualPosition;
import com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS37S1110000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NowCameraCompileServiceImpl implements NowCameraCompileService {
    public static final NowCameraCompileServiceImpl LIZ = new NowCameraCompileServiceImpl();

    @Override // com.bytedance.alligator.tools.now.camera.api.NowCameraCompileService
    public final void compileLocationAndSave(Context context, Bitmap bitmap, boolean z, final boolean z2, final Function0<Unit> function0, final Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            C1770160w3X c1770160w3X = new C1770160w3X();
            final String strLIZLLL = C0LBC.LIZLLL(bitmap, c1770160w3X.LIZ(), c1770160w3X.LIZIZ(), null, 56);
            SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
            CloseSaveLocalUtils.LJI(context, strLIZLLL, false, null, false, null, new Function2<Boolean, String, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.editor.NowCameraCompileServiceImpl.compileLocationAndSave.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                    boolean zBooleanValue = bool.booleanValue();
                    String str2 = str;
                    if (z2) {
                        FileUtils.LJIJI(strLIZLLL);
                    }
                    if (zBooleanValue) {
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        String str3 = C1771950w6Q.LIZ;
                        C1771950w6Q.LIZJ(System.currentTimeMillis(), str2, zBooleanValue);
                    } else {
                        Function1<String, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(str2);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 120);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ed.now1", "com4loc1andsa", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            C1771850w6G.LJFF(e);
        }
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.NowCameraCompileService
    public final void LIZ(Context context, Bitmap primaryBm, Bitmap secondaryBm, DualPosition position, boolean z, Function0 function0) {
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryBm, "primaryBm");
        Intrinsics.checkNotNullParameter(secondaryBm, "secondaryBm");
        Intrinsics.checkNotNullParameter(position, "position");
        String strLIZLLL = null;
        if (!primaryBm.isRecycled() && !secondaryBm.isRecycled()) {
            try {
                float floatValue = SettingsManager.getInstance().getFloatValue("now_small_image_scale", 0.4f);
                if (position == DualPosition.LeftTop) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Bitmap bitmapLIZ = C0LBC.LIZ(secondaryBm, primaryBm, floatValue, z2);
                C1770160w3X c1770160w3X = new C1770160w3X();
                strLIZLLL = C0LBC.LIZLLL(bitmapLIZ, c1770160w3X.LIZ(), c1770160w3X.LIZIZ(), null, 56);
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ed.now1", "com4", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                C1771850w6G.LJFF(e);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("primaryBitmap is recycled: ");
            sb.append(primaryBm.isRecycled() ? 1 : 0);
            sb.append(", and secondaryBitmap is recycled: ");
            sb.append(secondaryBm.isRecycled() ? 1 : 0);
            C1771850w6G.LIZIZ(StringBuilderCache.release(sb));
        }
        SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
        CloseSaveLocalUtils.LJI(context, strLIZLLL, false, null, false, null, new ALambdaS37S1110000_35(z, (boolean) strLIZLLL, (String) function0, (Function0<Unit>) 0), 120);
    }
}
