package X;

import com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CAX, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CAX implements IVideoTalkLayoutConfig {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final Class<? extends C0CAV> LJFF;
    public final int LJI;

    public C0CAX() {
        throw null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final int getUiLayoutId() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isCenter() {
        return LinkMicUILayout.isCPosition(this.LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isDynamic() {
        return LinkMicUILayout.isDynamicWindow(this.LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isEqual() {
        if (this.LIZ == 12) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isFloat() {
        if (this.LIZ == 8) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isKTV() {
        if (this.LIZ == 9) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isValid() {
        return !Intrinsics.areEqual(this, C0CD9.LJII);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isWindowDynamic() {
        if (this.LIZ == 8) {
            int i = this.LIZIZ;
            if (i == 7 || i == 52) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isAudioChatLinkRoomFight() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (this.LIZ != 16 || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null || !value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig
    public final boolean isVideoTalkLinkRoomFight() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (this.LIZ != 16 || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null || value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append("(scene=");
        sb.append(this.LIZ);
        sb.append(",uiLayout=");
        sb.append(this.LIZIZ);
        sb.append(",seiVer=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0CAX(int i, int i2, int i3, int i4, int i5, String str, Class cls) {
        this(i, i2, i3, i4, str, cls, 0);
    }

    public C0CAX(int i, int i2, int i3, int i4, String str, Class cls, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = str;
        this.LJFF = cls;
        this.LJI = i5;
    }
}
