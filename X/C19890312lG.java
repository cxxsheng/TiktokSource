package X;

import bolts.Task;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19890312lG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final int i2, final String str) {
        PlayerJatoExpKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.experiment.PlayerExtAppLogUtil$updateAppLog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final int i3;
                final int i4 = i;
                if (i4 > 0 && (i3 = i2) > 0) {
                    final String str2 = str;
                    Task.call(new Callable() { // from class: X.0H5D
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            for (int i5 = 0; i5 < i4; i5++) {
                                String str3 = str2;
                                int i6 = i3;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (int i7 = 0; i7 < i6; i7++) {
                                    String string = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append(UUID.randomUUID());
                                    stringBuffer.append(UUID.randomUUID());
                                    stringBuffer.append(UUID.randomUUID());
                                    stringBuffer.append(UUID.randomUUID());
                                    String string2 = stringBuffer.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    linkedHashMap.put(string, string2);
                                    String string3 = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                    linkedHashMap.put(string3, String.valueOf(new Random().nextInt(100000)));
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, linkedHashMap, "com.ss.android.ugc.aweme.video.experiment.PlayerExtAppLogUtil", "com.ss.android.ugc.aweme.video.experiment.PlayerExtAppLogUtil$updateAppLog$1$1", "call", "()V", "0");
                            }
                            return Unit.INSTANCE;
                        }
                    }, MobClickHelper.getExecutorService());
                }
                return Unit.INSTANCE;
            }
        });
    }
}
