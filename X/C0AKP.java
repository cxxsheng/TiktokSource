package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0AKP, reason: invalid class name */
/* loaded from: classes51.dex */
public interface C0AKP extends InterfaceC21248317yo<C0AKP> {
    public static final C0AKO LJJIL = C0AKO.LIZ;

    float getDbValue();

    float getGain();

    List<String> getSources();

    boolean getUseOutput();
}
