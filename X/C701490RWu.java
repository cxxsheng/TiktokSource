package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701490RWu {
    public static final String LIZIZ(ArrayList<TimeSpeedModelExtension> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        ArrayList arrayList = new ArrayList(models.size());
        Iterator<TimeSpeedModelExtension> it = models.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList.add(next.toJson(CukaieManifest.LJ()));
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.serializeNulls();
        return GsonProtectorUtils.toJson(gsonBuilder.create(), arrayList);
    }

    public static final boolean LIZ(ShortVideoSegments shortVideoSegments, Function1<? super TimeSpeedModelExtension, Boolean> action) {
        Intrinsics.checkNotNullParameter(shortVideoSegments, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (shortVideoSegments) {
                try {
                    Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        TimeSpeedModelExtension next = it.next();
                        Intrinsics.checkNotNull(next);
                        if (action.invoke(next).booleanValue()) {
                            InlineMarker.finallyStart(3);
                            InlineMarker.finallyEnd(3);
                            return true;
                        }
                    }
                    InlineMarker.finallyStart(2);
                    InlineMarker.finallyEnd(2);
                    return false;
                } catch (Throwable th) {
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                    throw th;
                }
            }
        }
        Iterator<TimeSpeedModelExtension> it2 = shortVideoSegments.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            TimeSpeedModelExtension next2 = it2.next();
            Intrinsics.checkNotNull(next2);
            if (action.invoke(next2).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
