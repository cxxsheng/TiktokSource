package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0szo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1652530szo extends InterfaceC21248317yo<InterfaceC1652530szo> {
    public static final C21206117s0 LLJJIJI = C21206117s0.LIZ;

    int getDownloadInterval();

    boolean getDownloadShowGiftEnable();

    Map<Integer, Integer> getDownloadSpecialRowConfig();

    int getDownloadSpecialRowDefaultSize();

    boolean getDownloadSpecialRowGiftEnable();
}
