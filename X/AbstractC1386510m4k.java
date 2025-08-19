package X;

import com.bytedance.als.AttachOption;
import com.bytedance.als.LiveValue;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.monitor.ComponentLifecycle;
import com.bytedance.als.ui.Visibility;
import com.bytedance.objectcontainer.ObjectContainer;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0m4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1386510m4k {
    public abstract AbstractC1386510m4k LIZ(String str, AttachOption attachOption, LiveValue liveValue, Class cls, Class cls2, Function1 function1);

    public abstract AbstractC1386510m4k LIZIZ(String str, AttachOption attachOption, LiveValue liveValue, Class cls, Class cls2, Class cls3, int i, Visibility visibility, Function1 function1);

    public abstract AbstractC1386510m4k LIZJ(String str, AttachOption attachOption, LiveValue liveValue, Class cls, Class cls2, int i, Visibility visibility, Function1 function1);

    public abstract List<LogicComponent<?>> LIZLLL();

    public abstract C2274301DtJ LJ();

    public abstract ObjectContainer LJFF();

    public abstract void LJI(Function1<? super Map<Class<?>, ? extends Map<ComponentLifecycle, Long>>, Unit> function1);

    public abstract void LJII();
}
