package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.172h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210068172h extends InterfaceC21248317yo<InterfaceC210068172h> {
    public static final C17TB LLII = C17TB.LIZ;

    String getBattleConfigSetting();

    int getDuration();

    String getSecToUid();

    String getSignExtra();

    long getToRoomId();

    String getToUserId();
}
