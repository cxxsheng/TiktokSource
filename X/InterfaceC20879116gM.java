package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20879116gM extends InterfaceC21248317yo<InterfaceC20879116gM> {
    public static final C17UN LLIILII = C17UN.LIZ;

    boolean getClosedChannelOpt();

    boolean getMultiBackupFirstSeiOpt();

    boolean getPkBackupFirstSeiOpt();

    boolean getSeiLoadRefactor();

    int getSeiVerMaxCount();

    boolean getSkipCheckOpt();

    int getSwitchSceneSkipCheckTime();

    boolean getUnloadMultiBySeiVer();

    boolean getUnloadMultiBySource();

    boolean getUnloadPkBySeiVer();

    boolean getUnloadPkBySource();
}
