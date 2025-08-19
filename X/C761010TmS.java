package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.PinchCanvasRememberLast;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackground;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackgroundData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761010TmS {
    public static final Keva LIZ;

    static {
        Keva repo = Keva.getRepo("canvas_background_remember_color");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }

    public static Integer LIZIZ() {
        if (PinchCanvasRememberLast.LIZ()) {
            int i = LIZ.getInt("color", 0);
            if (i != -16777216 && i != 0) {
                C761330Tmy c761330Tmy = C761330Tmy.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AutoChecker get ");
                sb.append(i);
                C1G59.LIZJ(c761330Tmy, StringBuilderCache.release(sb));
                return -1;
            }
            C1G59.LIZJ(C761330Tmy.LIZIZ, "AutoChecker get null or Black");
            return null;
        }
        C1G59.LIZJ(C761330Tmy.LIZIZ, "AutoChecker get skip settings");
        return null;
    }

    public static void LIZ(CreationData creationData, String from) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(from, "from");
        if (PinchCanvasRememberLast.LIZ()) {
            Iterator<InfiniPackData> it = creationData.getEditorData().getPackData().iterator();
            Integer numValueOf = null;
            long actionTime = 100;
            while (it.hasNext()) {
                InfiniCanvasBackgroundData canvasBgData = it.next().getCanvasBgData();
                if (canvasBgData != null && canvasBgData.getList() != null) {
                    Intrinsics.checkNotNull(canvasBgData.getList());
                    if ((!r0.isEmpty()) && canvasBgData.getCurIndex() >= 0) {
                        List<InfiniCanvasBackground> list = canvasBgData.getList();
                        Intrinsics.checkNotNull(list);
                        if (canvasBgData.getActionTime() > actionTime) {
                            int curIndex = canvasBgData.getCurIndex() % list.size();
                            if (curIndex == 1 && list.get(curIndex).getType() == 2) {
                                numValueOf = -1;
                                actionTime = canvasBgData.getActionTime();
                            } else if (list.get(curIndex).getType() == 0) {
                                numValueOf = Integer.valueOf(list.get(curIndex).getStartColor());
                                actionTime = canvasBgData.getActionTime();
                            }
                        }
                    }
                }
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                C761330Tmy c761330Tmy = C761330Tmy.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AutoChecker store ");
                sb.append(iIntValue);
                sb.append(" from ");
                sb.append(from);
                C1G59.LIZJ(c761330Tmy, StringBuilderCache.release(sb));
                LIZ.storeInt("color", iIntValue);
                return;
            }
            return;
        }
        C761330Tmy c761330Tmy2 = C761330Tmy.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AutoChecker store skip settings from ");
        sb2.append(from);
        C1G59.LIZJ(c761330Tmy2, StringBuilderCache.release(sb2));
    }
}
