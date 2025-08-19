package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21142017hf extends InterfaceC21248317yo<InterfaceC21142017hf> {
    public static final C21142217hh LLJJIJIL = C21142217hh.LIZ;

    long getOnceRemoveSize();

    long getPoolExpireTime();

    int getPoolSize();

    int getRedLinePoolSize();
}
