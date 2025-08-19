package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ps6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662590Ps6 {
    public static void LIZIZ(InterfaceC662600Ps7 interfaceC662600Ps7, Paint paint, float f, float f2, String logTag) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        if (paint.getShader() == null) {
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) interfaceC662600Ps7.getInputColors(), new char[]{','}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
                }
                int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) interfaceC662600Ps7.getInputPositions(), new char[]{','}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
                Iterator it2 = listSplit$default2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Float.valueOf(Float.parseFloat((String) it2.next())));
                }
                paint.setShader(new LinearGradient(0.0f, f, f2, f, intArray, CollectionsKt___CollectionsKt.toFloatArray(arrayList2), Shader.TileMode.CLAMP));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.mat15.ima58", "insha9", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse error for ");
                sb.append(interfaceC662600Ps7.getInputColors());
                sb.append('-');
                sb.append(interfaceC662600Ps7.getInputPositions());
                ALogger.e(logTag, StringBuilderCache.release(sb));
                interfaceC662600Ps7.setInputColors("#00000000,#26000000,#4D000000,#73000000,#99000000,#B2000000,#C7000000,#D9000000,#E5000000");
                interfaceC662600Ps7.setInputPositions("0.0,0.11,0.21,0.32,0.45,0.58,0.7,0.84,1.0");
            }
        }
    }

    public static void LIZ(InterfaceC662600Ps7 interfaceC662600Ps7, Canvas canvas, Paint paint, float f, float f2, String logTag) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        if (interfaceC662600Ps7.getEnableShader()) {
            interfaceC662600Ps7.LLILZLL(logTag, f, f2, paint);
            if (canvas != null) {
                canvas.drawRect(0.0f, 0.0f, f2, f, paint);
            }
        }
    }
}
