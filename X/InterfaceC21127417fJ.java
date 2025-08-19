package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17fJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21127417fJ extends InterfaceC21248317yo<InterfaceC21127417fJ> {
    public static final C21127717fM LLLFFI = C21127717fM.LIZ;

    long getAssetId();

    long getKeepALiveTime();

    long getLastUsedTime();

    String getMd5();

    long getSize();

    void setAssetId(long j);

    void setKeepALiveTime(long j);

    void setLastUsedTime(long j);

    void setMd5(String str);

    void setSize(long j);
}
