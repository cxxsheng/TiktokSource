package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerExtraLabel;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerExtraTouchGes;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerGesture;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerGestureOptimizeListConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706180RgD {
    public static final boolean LIZ(Effect effect) {
        if (effect == null) {
            return false;
        }
        String[] strArr = StickerGestureOptimizeListConfig.LIZ;
        String stickerId = effect.getEffectId();
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        if (stickerId.length() > 0 && ArraysKt___ArraysKt.contains((String[]) StickerGestureOptimizeListConfig.LIZIZ.getValue(), stickerId)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(List<StickerGesture> list) {
        if (list.isEmpty()) {
            return true;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (StickerGesture stickerGesture : list) {
                if (Intrinsics.areEqual(stickerGesture.getType(), "double_tap") || Intrinsics.areEqual(stickerGesture.getType(), "tap") || Intrinsics.areEqual(stickerGesture.getType(), "all")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZJ(List<StickerGesture> list) {
        if (list.isEmpty()) {
            return true;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (StickerGesture stickerGesture : list) {
                if (Intrinsics.areEqual(stickerGesture.getType(), "drag") || Intrinsics.areEqual(stickerGesture.getType(), "all")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZLLL(List<StickerGesture> list) {
        if (list.isEmpty()) {
            return true;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (StickerGesture stickerGesture : list) {
                if (Intrinsics.areEqual(stickerGesture.getType(), "rotate") || Intrinsics.areEqual(stickerGesture.getType(), "all")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJ(List<StickerGesture> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return true;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (StickerGesture stickerGesture : list) {
                if (Intrinsics.areEqual(stickerGesture.getType(), "tap") || Intrinsics.areEqual(stickerGesture.getType(), "all")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final List<StickerGesture> LJI(Effect effect) {
        StickerExtraTouchGes label;
        List<StickerGesture> ges;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            StickerExtraLabel stickerExtraLabel = (StickerExtraLabel) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(effect.getSdkExtra(), new TypeToken<StickerExtraLabel>() { // from class: X.0RgJ
            }.getType());
            if (stickerExtraLabel != null && (label = stickerExtraLabel.getLabel()) != null && (ges = label.getGes()) != null) {
                return ges;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ar.ges.sti36", "paefgesty", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public static final int LJFF(String type, List list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((StickerGesture) next).getType(), type)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        StickerGesture stickerGesture = (StickerGesture) next;
        if (stickerGesture != null) {
            return stickerGesture.getPriority();
        }
        return 3000;
    }
}
