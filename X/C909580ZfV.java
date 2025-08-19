package X;

import com.bytedance.android.live.core.utils.StateMachine;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0ZfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909580ZfV<STATE, EVENT, SIDE_EFFECT> {
    public final List<Function2<STATE, EVENT, Unit>> LIZ = new ArrayList();
    public final List<Function2<STATE, EVENT, Unit>> LIZIZ = new ArrayList();
    public final LinkedHashMap<StateMachine.Matcher<EVENT, EVENT>, Function2<STATE, EVENT, C909520ZfP<STATE, SIDE_EFFECT>>> LIZJ = new LinkedHashMap<>();
}
