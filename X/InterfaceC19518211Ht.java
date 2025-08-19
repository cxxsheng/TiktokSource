package X;

import com.bytedance.timon.protobuf.model.TimonLog;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import java.util.List;
import java.util.Map;

/* renamed from: X.11Ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19518211Ht extends MessageOrBuilder {
    boolean containsParams(String str);

    TimonLog.Action getAction();

    int getActionValue();

    int getApiId();

    String getApiName();

    ByteString getApiNameBytes();

    int getAppMode();

    String getBpeaToken();

    ByteString getBpeaTokenBytes();

    int getCount();

    int getHashToken();

    boolean getIsDowngrade();

    Map<String, String> getParams();

    int getParamsCount();

    Map<String, String> getParamsMap();

    String getParamsOrDefault(String str, String str2);

    String getParamsOrThrow(String str);

    long getTimestamps(int i);

    int getTimestampsCount();

    List<Long> getTimestampsList();

    String getTopPage();

    ByteString getTopPageBytes();

    TimonLog.LogType getType();

    int getTypeValue();
}
