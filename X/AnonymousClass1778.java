package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.1778, reason: invalid class name */
/* loaded from: classes39.dex */
public interface AnonymousClass1778 extends InterfaceC21248317yo<AnonymousClass1778> {
    public static final C17U3 LLFFF = C17U3.LIZ;

    int getCount();

    long getDelay();

    long getInterval();

    int getPanelCount();

    long getPanelInterval();

    long getValidInterval();
}
