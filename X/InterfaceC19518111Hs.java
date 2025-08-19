package X;

import com.bytedance.timon.protobuf.model.TimonAction;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;
import java.util.Map;

/* renamed from: X.11Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19518111Hs extends MessageOrBuilder {
    boolean containsPermissions(String str);

    TimonAction.Action getAction();

    int getActionValue();

    boolean getIsActive();

    String getName();

    ByteString getNameBytes();

    Map<String, Integer> getPermissions();

    int getPermissionsCount();

    Map<String, Integer> getPermissionsMap();

    int getPermissionsOrDefault(String str, int i);

    int getPermissionsOrThrow(String str);

    long getTimestamps(int i);

    int getTimestampsCount();

    List<Long> getTimestampsList();
}
