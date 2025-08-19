package X;

import com.ss.android.ugc.aweme.closefriends.experiment.MomentAudioConsumeExperiment;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788920wXn implements InterfaceC972670bJG {
    public static final C1788920wXn LIZ = new C1788920wXn();
    public static final ConcurrentMap<MomentVersionScene, Integer> LIZIZ = new ConcurrentHashMap();

    @Override // X.InterfaceC972670bJG
    public final int LIZ(MomentVersionScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Object objValueOf = concurrentHashMap.get(scene);
        if (objValueOf == null) {
            int i = C1788910wXm.LIZ[scene.ordinal()];
            int i2 = 0;
            if (i != 1 && i != 2 && i != 3) {
                if (i == 4) {
                    int i3 = (((Boolean) MomentAudioConsumeExperiment.LIZ.getValue()).booleanValue() ? 1 : 0) << 5;
                    FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                    int i4 = (familiarFeedService.getFamiliar24StoryService().LIZIZ() ? 1 : 0) << 6;
                    i2 = i3 + 26 + i4 + ((familiarFeedService.getFamiliar24StoryService().LJIIIIZZ() ? 1 : 0) << 7);
                }
            } else {
                boolean zLIZ = C8284035j.LIZ();
                int i5 = (((Boolean) MomentAudioConsumeExperiment.LIZ.getValue()).booleanValue() ? 1 : 0) << 5;
                FamiliarFeedService familiarFeedService2 = FamiliarFeedService.INSTANCE;
                int i6 = (familiarFeedService2.getFamiliar24StoryService().LIZIZ() ? 1 : 0) << 6;
                i2 = (zLIZ ? 1 : 0) + 2 + 8 + 16 + i5 + i6 + ((familiarFeedService2.getFamiliar24StoryService().LJIIIIZZ() ? 1 : 0) << 7);
            }
            objValueOf = Integer.valueOf(i2);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(scene, objValueOf);
            if (objPutIfAbsent != null) {
                objValueOf = objPutIfAbsent;
            }
        }
        return ((Number) objValueOf).intValue();
    }
}
