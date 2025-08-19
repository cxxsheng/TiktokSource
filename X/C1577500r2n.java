package X;

import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.VSShowChatMessageCommentRoleConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577500r2n {
    public static final /* synthetic */ C1577500r2n LIZ = new C1577500r2n();

    @JvmStatic
    public static InterfaceC1594020rTR LIZ(IBaseLiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof C07SE) {
            final C07SE c07se = (C07SE) message;
            return new InterfaceC1594020rTR(c07se) { // from class: X.07Sd
                public final C07SE a;

                @Override // X.InterfaceC1594020rTR
                public final boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC1594020rTR
                public final ScreenChatMessageContentExt getContentExt() {
                    return null;
                }

                @Override // X.InterfaceC1594020rTR
                public final int getScore() {
                    return 0;
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean isHot() {
                    return false;
                }

                @Override // X.InterfaceC1594020rTR
                public final IBaseLiveMessage getMessage() {
                    return this.a;
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean LIZIZ() {
                    return this.a.LIZIZ();
                }

                @Override // X.InterfaceC1594020rTR
                public final List<String> LIZJ() {
                    return this.a.LIZJ();
                }

                @Override // X.InterfaceC1594020rTR
                public final String LIZLLL() {
                    return C1594000rTP.LIZ(this);
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean LJFF() {
                    return C1594000rTP.LIZJ(this);
                }

                @Override // X.InterfaceC1594020rTR
                public final int LJI() {
                    return C1594000rTP.LIZIZ(this);
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean LJII() {
                    return C1594000rTP.LIZLLL(this);
                }

                @Override // X.InterfaceC1594020rTR
                public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                    return this.a.getLandscapeAreaCommon();
                }

                @Override // X.InterfaceC1594020rTR
                public final C07SQ getMedal() {
                    return this.a.getMedal();
                }

                @Override // X.InterfaceC1594020rTR
                public final long getMessageId() {
                    return this.a.getMessageId();
                }

                @Override // X.InterfaceC1594020rTR
                public final IBaseUser getUserInfo() {
                    return this.a.getUserInfo();
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean isSelfSendFake() {
                    return this.a.isSelfSendFake();
                }

                @Override // X.InterfaceC1594020rTR
                public final String LJ() {
                    C0A6Y officialCommentConfig = this.a.getOfficialCommentConfig();
                    if (officialCommentConfig != null) {
                        return officialCommentConfig.LIZ;
                    }
                    return null;
                }

                @Override // X.InterfaceC1594020rTR
                public final CharSequence getChatContent() {
                    String charactorName;
                    StringBuilder sb = StringBuilderCache.get();
                    VSShowChatMessageCommentRoleConfig vSShowChatMessageCommentRoleConfigLJIJJLI = this.a.LJIJJLI();
                    String str = "";
                    if (vSShowChatMessageCommentRoleConfigLJIJJLI == null || (charactorName = vSShowChatMessageCommentRoleConfigLJIJJLI.getCharactorName()) == null) {
                        charactorName = "";
                    }
                    sb.append(charactorName);
                    String chatContent = this.a.getChatContent();
                    if (chatContent != null) {
                        str = chatContent;
                    }
                    sb.append(str);
                    return StringBuilderCache.release(sb);
                }

                {
                    Intrinsics.checkNotNullParameter(c07se, "showChatMessage");
                    this.a = c07se;
                }
            };
        }
        if (message instanceof ICommonChatMessage) {
            ICommonChatMessage iCommonChatMessage = (ICommonChatMessage) message;
            if (iCommonChatMessage.getRichDisplayText() == null && iCommonChatMessage.getSelfFakeRichContent() == null) {
                return new C1950107dg(iCommonChatMessage);
            }
            return new C1577360r2Z(iCommonChatMessage);
        }
        if (message instanceof IScreenMessage) {
            return new C07TG((IScreenMessage) message);
        }
        if (message instanceof IAudioChatMessage) {
            final IAudioChatMessage iAudioChatMessage = (IAudioChatMessage) message;
            return new InterfaceC1594020rTR(iAudioChatMessage) { // from class: X.07TA
                public final IAudioChatMessage a;

                @Override // X.InterfaceC1594020rTR
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC1594020rTR
                public final List<String> LIZJ() {
                    return null;
                }

                @Override // X.InterfaceC1594020rTR
                public final String LJ() {
                    return null;
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC1594020rTR
                public final ScreenChatMessageContentExt getContentExt() {
                    return null;
                }

                @Override // X.InterfaceC1594020rTR
                public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                    return null;
                }

                @Override // X.InterfaceC1594020rTR
                public final C07SQ getMedal() {
                    return null;
                }

                @Override // X.InterfaceC1594020rTR
                public final int getScore() {
                    return 0;
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean isHot() {
                    return false;
                }

                @Override // X.InterfaceC1594020rTR
                public final IBaseLiveMessage getMessage() {
                    return this.a;
                }

                @Override // X.InterfaceC1594020rTR
                public final String LIZLLL() {
                    return C1594000rTP.LIZ(this);
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean LJFF() {
                    return C1594000rTP.LIZJ(this);
                }

                @Override // X.InterfaceC1594020rTR
                public final int LJI() {
                    return C1594000rTP.LIZIZ(this);
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean LJII() {
                    return C1594000rTP.LIZLLL(this);
                }

                @Override // X.InterfaceC1594020rTR
                public final long getMessageId() {
                    return this.a.getMessageId();
                }

                @Override // X.InterfaceC1594020rTR
                public final IBaseUser getUserInfo() {
                    return this.a.getUserInfo();
                }

                @Override // X.InterfaceC1594020rTR
                public final boolean isSelfSendFake() {
                    return this.a.isInsert();
                }

                @Override // X.InterfaceC1594020rTR
                public final CharSequence getChatContent() {
                    String content = this.a.getContent();
                    if (content == null) {
                        return "";
                    }
                    return content;
                }

                {
                    Intrinsics.checkNotNullParameter(iAudioChatMessage, "audioChatMessage");
                    this.a = iAudioChatMessage;
                }
            };
        }
        if (message instanceof IEmojiChatMessage) {
            return new C1577510r2o((IEmojiChatMessage) message);
        }
        if (message instanceof IRoomMessage) {
            final IRoomMessage iRoomMessage = (IRoomMessage) message;
            if (iRoomMessage.getRoomMessageType() == 4) {
                return new InterfaceC1594020rTR(iRoomMessage) { // from class: X.07cO
                    public final IRoomMessage a;

                    @Override // X.InterfaceC1594020rTR
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final List<String> LIZJ() {
                        return null;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final String LJ() {
                        return null;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final boolean LJIIIIZZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final ScreenChatMessageContentExt getContentExt() {
                        return null;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                        return null;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final /* bridge */ /* synthetic */ C07SQ getMedal() {
                        return null;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final int getScore() {
                        return 0;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final IBaseUser getUserInfo() {
                        return null;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final boolean isHot() {
                        return false;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final boolean isSelfSendFake() {
                        return false;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final IBaseLiveMessage getMessage() {
                        return this.a;
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final String LIZLLL() {
                        return C1594000rTP.LIZ(this);
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final boolean LJFF() {
                        return C1594000rTP.LIZJ(this);
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final int LJI() {
                        return C1594000rTP.LIZIZ(this);
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final boolean LJII() {
                        return C1594000rTP.LIZLLL(this);
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final long getMessageId() {
                        return this.a.getMessageId();
                    }

                    @Override // X.InterfaceC1594020rTR
                    public final CharSequence getChatContent() {
                        String content = this.a.getContent();
                        if (content == null) {
                            return "";
                        }
                        return content;
                    }

                    {
                        Intrinsics.checkNotNullParameter(iRoomMessage, "welcomeMessage");
                        this.a = iRoomMessage;
                    }
                };
            }
            return null;
        }
        return null;
    }
}
