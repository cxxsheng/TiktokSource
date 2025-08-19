package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.172y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210085172y extends InterfaceC21248317yo<InterfaceC210085172y> {
    public static final C17T8 LLI = C17T8.LIZ;

    boolean getEnable();

    long getFollowShowInterval();

    String getFollowUpdateTip();

    int getInterval();

    String getRestoreTip();
}
