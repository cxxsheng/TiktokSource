package X;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.ss.android.ugc.aweme.im.format.model.response.Format;

/* renamed from: X.1IiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2394821IiD extends MessageOrBuilder {
    ByteString getAudioData();

    int getAudioDataPartSize();

    int getBits();

    int getChannels();

    boolean getDone();

    Format.ErrorCode getErrCode();

    int getErrCodeValue();

    String getFormat();

    ByteString getFormatBytes();

    int getId();

    int getRate();

    String getStreamId();

    ByteString getStreamIdBytes();
}
