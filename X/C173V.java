package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.173V, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C173V extends InterfaceC21248317yo<C173V> {
    public static final C21077517Tm LLF = C21077517Tm.LIZ;

    boolean getControlEnable();

    int getEndTimeInterval();

    int getEndTimesLimit();

    int getRefuseInterval();

    int getRefuseIntevalDelay();

    int getRefuseTimeLimit();

    int getStartInterval();
}
