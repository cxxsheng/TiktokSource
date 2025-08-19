package X;

import bolts.Task;
import com.bytedance.scene.Scene;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kbu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525150Kbu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final String scene, final String str, final Throwable th) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Task.callInBackground(new Callable() { // from class: X.0Bg6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String message;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
                c1849320y7D.LJJIFFI("msg", str);
                Throwable th2 = th;
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = null;
                }
                c1849320y7D.LJJIFFI(BgAudioManagerClient.API_CALLBACK_ERRMSG, message);
                C1866710yZG.LJFF("im_petai_error_report", c1849320y7D.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(final String scene, final Integer num, final long j, final String source, final String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(source, "source");
        Task.callInBackground(new Callable() { // from class: X.0Kbt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
                c1849320y7D.LJJIFFI("source", source);
                c1849320y7D.LJIJJLI(j, "duration");
                Integer num2 = num;
                if (num2 != null && num2.intValue() == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                c1849320y7D.LJIL(i, "isSuccess");
                Integer num3 = num;
                String str2 = str;
                if (num3 == null || num3.intValue() != 0) {
                    c1849320y7D.LJI(num3, "errorCode");
                    if (str2 != null) {
                        c1849320y7D.LJJIFFI("errorMsg", str2);
                    }
                }
                C1866710yZG.LJFF("im_petai_api_report", c1849320y7D.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
