package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16hR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20885816hR extends InterfaceC21248317yo<InterfaceC20885816hR> {
    public static final C17TE LLD = C17TE.LIZ;

    boolean getEnablePk();

    boolean getEnablePkReset();

    List<Long> getPkTimeToEnd();
}
