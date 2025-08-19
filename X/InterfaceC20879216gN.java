package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16gN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20879216gN extends InterfaceC21248317yo<InterfaceC20879216gN> {
    public static final C17TN LLIILZL = C17TN.LIZ;

    int getUnloadBySeiSourceCount();

    int getUnloadBySourceTimeLimit();

    int getUnloadByVerFrequencyTime();

    int getUnloadByVerTimeLimit();
}
