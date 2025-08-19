package X;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.helper.SearchLiveAutoPlayConfigExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YcI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882110YcI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DynamicPatch dynamicPatch, String scene) {
        Intrinsics.checkNotNullParameter(dynamicPatch, "dynamicPatch");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (dynamicPatch.getStaticCardNotPlay() != null) {
            if (C883010Ydk.LIZ(dynamicPatch)) {
                Boolean staticCardNotPlay = dynamicPatch.getStaticCardNotPlay();
                Intrinsics.checkNotNull(staticCardNotPlay);
                if (!staticCardNotPlay.booleanValue()) {
                    return false;
                }
            }
            if (LIZIZ(dynamicPatch, scene)) {
                return true;
            }
            return false;
        }
        if (!C883010Ydk.LIZ(dynamicPatch) && LIZIZ(dynamicPatch, scene)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(DynamicPatch dynamicPatch, String scene) {
        String cardTypeName;
        boolean z;
        List arrayList;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (dynamicPatch != null) {
            cardTypeName = dynamicPatch.getCardTypeName();
        } else {
            cardTypeName = "";
        }
        if (Intrinsics.areEqual(scene, "live") && ((SearchAutoPlayConfig) SearchLiveAutoPlayConfigExperiment.LIZIZ.getValue()).getFilterStaticCard() == 1) {
            z = true;
        } else {
            z = false;
            if (Intrinsics.areEqual(scene, "live")) {
                arrayList = C015A.LIZIZ;
            } else {
                arrayList = new ArrayList();
            }
            if (arrayList.contains(cardTypeName)) {
                return false;
            }
        }
        return !z;
    }
}
