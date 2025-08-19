package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.InvalidProtocolBufferException;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678350tfS {
    public final AlienCardTemplateRefreshMessage parseFrom(byte[] data) throws InvalidProtocolBufferException {
        AlienCardTemplateRefreshMessage.NotifyType notifyType;
        AlienCardTemplateRefreshMessage.AlienCardEventCastType alienCardEventCastType;
        Intrinsics.checkNotNullParameter(data, "data");
        AlienCardTemplateRefreshMessage alienCardTemplateRefreshMessage = new AlienCardTemplateRefreshMessage();
        CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(data);
        while (true) {
            try {
                int tag = codedInputStreamNewInstance.readTag();
                if (tag != 0) {
                    if (tag != 8) {
                        if (tag != 16) {
                            if (tag != 26) {
                                if (tag != 34) {
                                    if (tag != 42) {
                                        codedInputStreamNewInstance.skipField(tag);
                                    } else {
                                        alienCardTemplateRefreshMessage.LJ = codedInputStreamNewInstance.readString();
                                    }
                                } else {
                                    alienCardTemplateRefreshMessage.LIZLLL = codedInputStreamNewInstance.readString();
                                }
                            } else {
                                alienCardTemplateRefreshMessage.LIZJ = codedInputStreamNewInstance.readString();
                            }
                        } else {
                            int int32 = codedInputStreamNewInstance.readInt32();
                            AlienCardTemplateRefreshMessage.NotifyType.Companion.getClass();
                            if (int32 == 1) {
                                notifyType = AlienCardTemplateRefreshMessage.NotifyType.MODIFY;
                            } else {
                                notifyType = AlienCardTemplateRefreshMessage.NotifyType.REFRESH;
                            }
                            alienCardTemplateRefreshMessage.LIZIZ = notifyType;
                        }
                    } else {
                        int int322 = codedInputStreamNewInstance.readInt32();
                        AlienCardTemplateRefreshMessage.AlienCardEventCastType.Companion.getClass();
                        if (int322 == 1) {
                            alienCardEventCastType = AlienCardTemplateRefreshMessage.AlienCardEventCastType.UNICAST;
                        } else {
                            alienCardEventCastType = AlienCardTemplateRefreshMessage.AlienCardEventCastType.MULTICAST;
                        }
                        alienCardTemplateRefreshMessage.LIZ = alienCardEventCastType;
                    }
                } else {
                    return alienCardTemplateRefreshMessage;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.real_time.AlienCardTemplateRefreshMessage", "merf", "java/io/IOException", ProfileManager.VERSION);
                throw new InvalidProtocolBufferException(e.getMessage());
            }
        }
    }
}
