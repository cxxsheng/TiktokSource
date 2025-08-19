package X;

import android.view.View;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0uuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1726040uuN {
    boolean LIZ(String str);

    boolean LIZIZ(String str);

    boolean LIZJ(String str, boolean z);

    JSONObject LIZLLL(Conversation conversation, Message message, String str, String str2);

    Class<? extends RipsServiceLogic> LJ();

    String LJFF(String str, Conversation conversation);

    List<String> LJI(String str);

    String LJII(String str);

    List<Class<? extends IDLXBridgeMethod>> LJIIIIZZ();

    void LJIIIZ(String str);

    View LJIIJ(InjectionAware injectionAware, String str);

    boolean LJIIJJI(Conversation conversation);

    void LJIIL(String str, Function1<? super JSONObject, Unit> function1);

    Map<String, String> LJIILIIL(String str);

    void LJIILJJIL(long j, Function1<? super JsonObject, Unit> function1);
}
