package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578850r4y {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.a100.a314.a999");
        spmLIZ.addArg("info", info);
        C928320a9j.LIZ(spmLIZ, "ChatChannelTracer");
    }

    @JvmStatic
    public static final void LJ(ChatChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create success, channelInfo is ");
        sb.append(LIZ(channel));
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJII(String inviteId) {
        Intrinsics.checkNotNullParameter(inviteId, "inviteId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse inviteId error,inviteId:");
        sb.append(inviteId);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJIIIZ(ChatChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("join success, channelInfo is ");
        sb.append(LIZ(channel));
        LIZIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(InterfaceC1579180r5V interfaceC1579180r5V) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{channelId: ");
        sb.append(interfaceC1579180r5V.getChannelId());
        sb.append(", channelName:");
        sb.append((String) interfaceC1579180r5V.getChannelName().c);
        sb.append(", isOwner: ");
        sb.append(((Boolean) interfaceC1579180r5V.LIZ().c).booleanValue());
        sb.append(", count: ");
        sb.append(((Number) interfaceC1579180r5V.getMemberCount().c).longValue());
        sb.append(", linkState: ");
        sb.append(((Boolean) interfaceC1579180r5V.LIZJ().c).booleanValue());
        sb.append(", inviteState: ");
        sb.append(((Boolean) interfaceC1579180r5V.LJIJJLI().c).booleanValue());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJIIJ(InterfaceC1579180r5V chatChannel) {
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update owner, channelId is ");
        sb.append(chatChannel.getChannelId());
        sb.append(", isOwner is ");
        sb.append(((Boolean) chatChannel.LIZ().c).booleanValue());
        sb.append(", ownerId is ");
        sb.append(((User) chatChannel.getOwner().c).getIdStr());
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJFF(InterfaceC1579180r5V channel, String source) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dissolve success, channelId is ");
        sb.append(channel.getChannelId());
        sb.append(", source is ");
        sb.append(source);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJIIIIZZ(long j, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add item failed, channelId is ");
        sb.append(j);
        sb.append(", reason is ");
        sb.append(reason);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJIIJJI(InterfaceC1579180r5V channel, String source) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quit success, channelId is ");
        sb.append(channel.getChannelId());
        sb.append(", source is ");
        sb.append(source);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJIIL(long j, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rtcInfo update failed, channelId is ");
        sb.append(j);
        sb.append(", reason is ");
        sb.append(reason);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJI(long j, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable state is ");
        sb.append(z);
        sb.append(", reason is ");
        sb.append(str);
        sb.append(", room is ");
        sb.append(j);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZLLL(long j, long j2, String content, String emojiName) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(emojiName, "emojiName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send chat success, channelId is ");
        sb.append(j);
        sb.append(", content is ");
        sb.append(content);
        sb.append(", emojiId is ");
        sb.append(j2);
        sb.append(", emojiName is ");
        sb.append(emojiName);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZJ(long j, String content, long j2, String emojiName, Throwable th) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(emojiName, "emojiName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send chat failed, channelId is ");
        sb.append(j);
        sb.append(", content is ");
        sb.append(content);
        sb.append(", emojiId is ");
        sb.append(j2);
        sb.append(", emojiName is ");
        sb.append(emojiName);
        sb.append(", reason=");
        sb.append(C1578840r4x.LIZ(th));
        LIZIZ(StringBuilderCache.release(sb));
    }
}
