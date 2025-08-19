package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0AKR, reason: invalid class name */
/* loaded from: classes51.dex */
public interface C0AKR extends InterfaceC21248317yo<C0AKR> {
    public static final C0AKQ LJJJ = C0AKQ.LIZ;

    C0AKP getAudioGraph();

    long getDuration();

    String getGiftType();

    String getModelNames();

    List<String> getRequirements();

    boolean getShouldMultiFrame();
}
