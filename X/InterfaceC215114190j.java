package X;

import com.bytedance.ies.android.loki_api.event.ILokiBus;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.190j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC215114190j {
    void LIZ();

    void LIZJ();

    InterfaceC21506818zP LIZLLL(String str);

    @Deprecated(message = "Use sendGeneralEventToComponent instead.", replaceWith = @ReplaceWith(expression = "this.sendGeneralEventToComponent(event)", imports = {}))
    void LJ(String str, JSONObject jSONObject);

    ILokiBus LJFF();

    void LJI();

    void Wd();

    void Xd();

    C21502918ym Yd();

    void Zd(String str, Function2<? super Boolean, ? super String, Unit> function2);

    boolean ae(String str);

    void be();

    void ce(JSONObject jSONObject);

    List<InterfaceC21506818zP> getComponents();

    void onUnBind();

    void onVisible();

    void release();

    void render();
}
