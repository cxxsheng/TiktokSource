package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.172x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210084172x extends InterfaceC21248317yo<InterfaceC210084172x> {
    public static final C21078317Tu LJLLJ = C21078317Tu.LIZ;

    boolean getAggressivePreload();

    boolean getCheckActiveUser();

    boolean getCheckMuteState();

    boolean getCheckNeverOpenInvite();

    boolean getCheckPkTime();
}
