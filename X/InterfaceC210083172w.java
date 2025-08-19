package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.172w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210083172w extends InterfaceC21248317yo<InterfaceC210083172w> {
    public static final C17U4 LL = C17U4.LIZ;

    int getCount();

    boolean getEnable();

    boolean getEnableOnCLick();

    boolean getEnableRecOpt();

    long getInterval();

    long getValidInterval();

    int getValidRecCount();
}
