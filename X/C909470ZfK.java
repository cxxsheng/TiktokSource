package X;

import com.bytedance.android.livesdk.player.PlayerStateMachine;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0ZfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909470ZfK<STATE, EVENT, SIDE_EFFECT> {
    public final List<Function2<STATE, EVENT, Unit>> LIZ = new ArrayList();
    public final List<Function2<STATE, EVENT, Unit>> LIZIZ = new ArrayList();
    public final LinkedHashMap<PlayerStateMachine.Matcher<EVENT, EVENT>, Function2<STATE, EVENT, C909480ZfL<STATE, SIDE_EFFECT>>> LIZJ = new LinkedHashMap<>();
}
