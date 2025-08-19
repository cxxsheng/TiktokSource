package X;

import com.ss.android.ugc.aweme.aigc.AIGCErrorType;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationSlotState;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GKS {
    public static final C0GKS LIZ = new C0GKS();
    public static final CopyOnWriteArrayList<SlipEffect.SlipAIResult> LIZIZ = new CopyOnWriteArrayList<>();
    public static final HashMap<Integer, AICreationSlotState> LIZJ = new HashMap<>();
    public static final HashMap<Integer, Integer> LIZLLL = new HashMap<>();
    public static final HashMap<Integer, String> LJ = new HashMap<>();
    public static final HashMap<Integer, Boolean> LJFF = new HashMap<>();
    public static final HashMap<Integer, Integer> LJI = new HashMap<>();
    public static final HashMap<Integer, AIGCErrorType> LJII = new HashMap<>();

    public final void LIZJ() {
        LIZJ.clear();
        LIZLLL.clear();
        LJFF.clear();
        LJII.clear();
        int size = LIZIZ.size();
        for (int i = 0; i < size; i++) {
            CopyOnWriteArrayList<SlipEffect.SlipAIResult> copyOnWriteArrayList = LIZIZ;
            if (copyOnWriteArrayList.get(i).getType() != SlipAIResultType.ORIGINAL && copyOnWriteArrayList.get(i).getType() != SlipAIResultType.PLUS) {
                AICreationSlotState aICreationSlotState = AICreationSlotState.LOADING;
                getClass();
                LIZ(i, aICreationSlotState, null, null, null, null);
            } else {
                AICreationSlotState aICreationSlotState2 = AICreationSlotState.SUCCESS;
                getClass();
                LIZ(i, aICreationSlotState2, null, null, null, null);
            }
        }
    }

    public static void LIZ(int i, AICreationSlotState newState, Integer num, String str, Boolean bool, AIGCErrorType aIGCErrorType) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        HashMap<Integer, AICreationSlotState> map = LIZJ;
        map.get(Integer.valueOf(i));
        map.put(Integer.valueOf(i), newState);
        if (newState == AICreationSlotState.SUCCESS) {
            LIZLLL.remove(Integer.valueOf(i));
        } else if (num != null) {
            LIZLLL.put(Integer.valueOf(i), num);
        }
        if (bool != null) {
            LJFF.put(Integer.valueOf(i), bool);
        }
        if (str != null && str.length() != 0) {
            LJ.put(Integer.valueOf(i), str);
        }
        if (aIGCErrorType != null) {
            LJII.put(Integer.valueOf(i), aIGCErrorType);
        }
    }
}
