package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21142417hj extends InterfaceC21248317yo<InterfaceC21142417hj> {
    public static final C21142317hi LLJJJJJIL = C21142317hi.LIZ;

    boolean getEnable();

    List<Long> getRankArray();

    long getRefreshInterval();
}
