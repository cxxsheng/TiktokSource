package X;

import android.view.View;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* renamed from: X.0MsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC586400MsV {
    boolean LIZ();

    boolean LIZJ();

    void LIZLLL(Function1<? super Continuation<? super C587130Mtg>, ? extends Object> function1, Function3<? super C587130Mtg, ? super Integer, ? super JSONObject, Unit> function3);

    void LJ(View view, String str, boolean z);

    void LJFF(int i, View view);

    void LJI(String str);

    void LJII(ECHybridListVO eCHybridListVO, Map<String, ? extends Object> map);

    void LJIIIIZZ(String str, String str2);

    void onSearchEvent();
}
