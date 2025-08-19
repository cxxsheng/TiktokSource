package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.state.StateMachine;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Zg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909900Zg1<STATE, EVENT, SIDE_EFFECT> {
    public final List<Function2<STATE, EVENT, Unit>> LIZ = new ArrayList();
    public final List<Function2<STATE, EVENT, Unit>> LIZIZ = new ArrayList();
    public final LinkedHashMap<StateMachine.Matcher<EVENT, EVENT>, Function2<STATE, EVENT, C909920Zg3<STATE, SIDE_EFFECT>>> LIZJ = new LinkedHashMap<>();
}
