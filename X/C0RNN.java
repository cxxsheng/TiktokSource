package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0RNN, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RNN {
    void onEvent(String str, Map<String, String> map);

    void onEvent(String str, Function1<? super EventMapBuilder, Unit> function1);
}
