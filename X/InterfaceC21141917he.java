package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17he, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21141917he extends InterfaceC21248317yo<InterfaceC21141917he> {
    public static final C21142117hg LLJJJJ = C21142117hg.LIZ;

    long getAssetExpireDuration();

    List<String> getAssetPoolNotAddBlackList();

    InterfaceC21127517fK getCleanWhiteConfig();

    boolean getDiffCleanEnable();

    InterfaceC21127517fK getDownloadBlackConfig();

    InterfaceC21142417hj getEffectApiAddParam();

    boolean getEnable();

    Map<String, InterfaceC21142017hf> getPoolConfig();

    long getRelatedPoolCheckInterval();
}
