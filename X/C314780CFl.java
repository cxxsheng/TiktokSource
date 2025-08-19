package X;

import com.bytedance.android.live.api.exceptions.local.ApiLocalException;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarCameraPositionController;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarBgController;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0CFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314780CFl {
    public final boolean LIZ;
    public VideoShowMode LIZIZ;
    public boolean LIZJ;
    public final DigitAvatarMsgController LIZLLL;
    public final IMiddlewareLiveComposerManager LJ;
    public final CompositeDisposable LJFF;
    public boolean LJI;
    public String LJII;
    public VideoShowMode LJIIIIZZ;
    public final VideoDigitAvatarBgController LJIIIZ;
    public final DigitAvatarCameraPositionController LJIIJ;
    public boolean LJIIJJI;
    public AvatarGender LJIIL;
    public AvatarGender LJIILIIL;
    public final C314830CFq LJIILJJIL;
    public long LJIILL;

    public final void LIZIZ() {
        String str = this.LJII;
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("向道具发送形象数据，avatarData=");
            sb.append(str);
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
            this.LIZLLL.LJ(str);
        }
    }

    public final void LIZ() {
        if (this.LJIILL > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIILL;
            boolean z = this.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C310700Bzt.LJ(linkedHashMap, z);
            linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audinece_connection_avatar_model_duration", linkedHashMap, C274780Aj3.class, IRoom.class);
            this.LJIILL = 0L;
        }
    }

    public final void LIZJ(AvatarGender avatarGender) {
        boolean z;
        if (this.LIZ && C309430Bxq.LJ() != 12) {
            z = false;
        } else {
            z = true;
        }
        VideoDigitAvatarBgController videoDigitAvatarBgController = this.LJIIIZ;
        videoDigitAvatarBgController.LIZJ = false;
        videoDigitAvatarBgController.LIZ(avatarGender, z);
    }

    public static void LJII(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c311320C2dLIZ.l.LIZ(c311320C2dLIZ, C311320C2d.r[10])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue() != z) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        }
    }

    public final void LIZLLL(VideoShowMode lastShowMode) {
        this.LJIIIIZZ = lastShowMode;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null) {
            Intrinsics.checkNotNullParameter(lastShowMode, "lastShowMode");
            ((InterfaceC1162304Zu) c311320C2dLIZ.e.LIZ(c311320C2dLIZ, C311320C2d.r[3])).setValue(lastShowMode);
        }
    }

    public final void LJI(final VideoShowMode videoShowMode, final VideoShowMode videoShowMode2, boolean z, final C0CG2 c0cg2, String str) {
        if (C310600Bzj.LIZJ()) {
            ALogger.i("KtvDigitAvatar", "video chorus can not switch mode");
            return;
        }
        C0C1Q.LJJJJJ.getClass();
        C0C1Q c0c1qLIZ = C0C34.LIZ();
        if (c0c1qLIZ != null) {
            c0c1qLIZ.LJI(videoShowMode, this.LJIIIIZZ, z, new InterfaceC312730C7o(videoShowMode, c0cg2, videoShowMode2) { // from class: X.0CFj
                public final /* synthetic */ VideoShowMode LIZIZ;
                public final /* synthetic */ VideoShowMode LIZJ;

                @Override // X.InterfaceC312730C7o
                public final void onSuccess() {
                    InterfaceC1616790s4A<C0C74> interfaceC1616790s4AGl1;
                    this.LIZ.LJ.removeCurrentPanelSticker("livedigitavatar", "VideoShowModeProcessor_startUseNonDigitAvatarMode_onSuccess");
                    this.LIZ.getClass();
                    C314780CFl.LJII(false);
                    this.LIZ.LIZ();
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ != null) {
                        c311320C2dLIZ.ll1(this.LIZIZ);
                    }
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null && (interfaceC1616790s4AGl1 = c311320C2dLIZ2.gl1()) != null) {
                        interfaceC1616790s4AGl1.LIZ(new C0C74(this.LIZJ, this.LIZIZ, true));
                    }
                }

                @Override // X.InterfaceC312730C7o
                public final void onError(Exception error) throws JSONException {
                    InterfaceC1616790s4A<C0C74> interfaceC1616790s4AGl1;
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show mode 切换失败，from=");
                    sb.append(this.LIZJ);
                    sb.append(", to=");
                    sb.append(this.LIZIZ);
                    ALogger.e("KtvDigitAvatar", StringBuilderCache.release(sb), error);
                    C0CB7.LJIIJJI(error, this.LIZIZ.name());
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    String strName = this.LIZIZ.name();
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJIILLIIL(error, strName);
                    this.LIZ.getClass();
                    if ((error instanceof ApiLocalException) && ((ApiException) error).getErrorCode() == -10) {
                        ToastUtil.centerToast(R.string.__res_0x7f119b0e);
                    }
                    this.LIZ.LIZIZ = this.LIZJ;
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ != null) {
                        c311320C2dLIZ.ll1(this.LIZJ);
                    }
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null && (interfaceC1616790s4AGl1 = c311320C2dLIZ2.gl1()) != null) {
                        interfaceC1616790s4AGl1.LIZ(new C0C74(this.LIZJ, this.LIZIZ, false));
                    }
                }

                {
                    this.LIZJ = videoShowMode2;
                }
            }, str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0CFq] */
    public C314780CFl(boolean z, VideoShowMode showMode, boolean z2, DigitAvatarMsgController avatarMsgController, IMiddlewareLiveComposerManager stickerComposerManager) {
        Intrinsics.checkNotNullParameter(showMode, "showMode");
        Intrinsics.checkNotNullParameter(avatarMsgController, "avatarMsgController");
        Intrinsics.checkNotNullParameter(stickerComposerManager, "stickerComposerManager");
        this.LIZ = z;
        this.LIZIZ = showMode;
        this.LIZJ = z2;
        this.LIZLLL = avatarMsgController;
        this.LJ = stickerComposerManager;
        this.LJFF = new CompositeDisposable();
        this.LJIIIIZZ = this.LIZIZ;
        this.LJIIIZ = new VideoDigitAvatarBgController(avatarMsgController, z, true);
        this.LJIIJ = new DigitAvatarCameraPositionController(avatarMsgController, z);
        AvatarGender avatarGender = AvatarGender.Male;
        this.LJIIL = avatarGender;
        this.LJIILIIL = avatarGender;
        this.LJIILJJIL = new InterfaceC1698806eF() { // from class: X.0CFq
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                boolean z3;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
                Integer num = (Integer) obj;
                if (num == null || num.intValue() != 2) {
                    this.a.LIZLLL(VideoShowMode.AUDIO);
                }
                C314780CFl c314780CFl = this.a;
                if (num != null && num.intValue() == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (c314780CFl.LIZJ != z3) {
                    c314780CFl.LIZJ = z3;
                    if (z3) {
                        C311320C2d.q.getClass();
                        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                        if (c311320C2dLIZ != null && (interfaceC1162204ZtIl1 = c311320C2dLIZ.il1()) != null) {
                            interfaceC1162204ZtIl1.setValue(Boolean.FALSE);
                        }
                    }
                    C314780CFl.LJFF(c314780CFl, c314780CFl.LIZIZ, true, null, "online", 4);
                }
            }
        };
    }

    public final void LJ(final AvatarGender avatarGender, final Sticker sticker, final VideoShowMode videoShowMode, boolean z, final C0CG2 c0cg2, String str) {
        ALogger.i("KtvDigitAvatar", "开始使用avatar进行演唱");
        C0C1Q.LJJJJJ.getClass();
        C0C1Q c0c1qLIZ = C0C34.LIZ();
        if (c0c1qLIZ != null) {
            c0c1qLIZ.LJI(VideoShowMode.DIGIT_AVATAR, this.LJIIIIZZ, z, new InterfaceC312730C7o(sticker, avatarGender, c0cg2, videoShowMode) { // from class: X.0CFk
                public final /* synthetic */ Sticker LIZIZ;
                public final /* synthetic */ AvatarGender LIZJ;
                public final /* synthetic */ VideoShowMode LIZLLL;

                @Override // X.InterfaceC312730C7o
                public final void onSuccess() {
                    InterfaceC1616790s4A<C0C74> interfaceC1616790s4AGl1;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
                    InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
                    C311340C2f value;
                    this.LIZ.LJ.addCurrentSticker("livedigitavatar", this.LIZIZ, "VideoShowModeProcessor_startAvatarModeInner_onSuccess");
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ != null && (interfaceC1162204ZtCl1 = c311320C2dLIZ.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null) {
                        C314780CFl c314780CFl = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("avatar形象审核情况：audited=");
                        sb.append(value.LJ);
                        sb.append(",auditOk=");
                        sb.append(value.LIZJ);
                        sb.append(", avatarData=");
                        sb.append(value.LIZLLL);
                        sb.append(' ');
                        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
                        String str2 = value.LIZLLL;
                        if (value.LIZJ && str2 != null && str2.length() != 0) {
                            ALogger.i("KtvDigitAvatar", "等待avatar演唱道具ready");
                            c314780CFl.LJI = true;
                            c314780CFl.LJII = str2;
                        } else if (!value.LIZ && str2 != null && str2.length() != 0 && !value.LJ) {
                            ToastUtil.centerToast(R.string.__res_0x7f119d78);
                        }
                    }
                    this.LIZ.LJIILIIL = this.LIZJ;
                    C314780CFl.LJII(true);
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null && (interfaceC1162204ZtIl1 = c311320C2dLIZ2.il1()) != null) {
                        interfaceC1162204ZtIl1.setValue(Boolean.TRUE);
                    }
                    this.LIZ.LIZJ(this.LIZJ);
                    this.LIZ.LJIILL = System.currentTimeMillis();
                    C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ3 != null) {
                        c311320C2dLIZ3.ll1(VideoShowMode.DIGIT_AVATAR);
                    }
                    C311320C2d c311320C2dLIZ4 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ4 != null && (interfaceC1616790s4AGl1 = c311320C2dLIZ4.gl1()) != null) {
                        interfaceC1616790s4AGl1.LIZ(new C0C74(this.LIZLLL, VideoShowMode.DIGIT_AVATAR, true));
                    }
                }

                @Override // X.InterfaceC312730C7o
                public final void onError(Exception error) throws JSONException {
                    InterfaceC1616790s4A<C0C74> interfaceC1616790s4AGl1;
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show mode 切换失败，from=");
                    sb.append(this.LIZLLL);
                    sb.append(", to=");
                    VideoShowMode videoShowMode2 = VideoShowMode.DIGIT_AVATAR;
                    sb.append(videoShowMode2);
                    ALogger.e("KtvDigitAvatar", StringBuilderCache.release(sb), error);
                    C0CB7.LJIIJJI(error, "DIGIT_AVATAR");
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJIILLIIL(error, "DIGIT_AVATAR");
                    this.LIZ.getClass();
                    if ((error instanceof ApiLocalException) && ((ApiException) error).getErrorCode() == -10) {
                        ToastUtil.centerToast(R.string.__res_0x7f119b0e);
                    }
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ != null) {
                        c311320C2dLIZ.ml1(false);
                    }
                    this.LIZ.LIZIZ = this.LIZLLL;
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null) {
                        c311320C2dLIZ2.ll1(this.LIZ.LJIIIIZZ);
                    }
                    this.LIZ.LJ.removeCurrentPanelSticker("livedigitavatar", "VideoShowModeProcessor_startAvatarModeInner_onError");
                    C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ3 != null && (interfaceC1616790s4AGl1 = c311320C2dLIZ3.gl1()) != null) {
                        interfaceC1616790s4AGl1.LIZ(new C0C74(this.LIZLLL, videoShowMode2, false));
                    }
                }

                {
                    this.LIZLLL = videoShowMode;
                }
            }, str);
        }
    }

    public static void LJFF(C314780CFl c314780CFl, VideoShowMode videoShowMode, boolean z, C0CG2 c0cg2, String str, int i) {
        AvatarGender avatarGenderLIZJ;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
        C311340C2f value;
        C0CG2 c0cg22 = c0cg2;
        String str2 = null;
        if ((i & 4) != 0) {
            c0cg22 = null;
        }
        if ((i & 8) == 0) {
            str2 = str;
        }
        if (!c314780CFl.LIZJ) {
            LJII(false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start show mode: ");
        sb.append(videoShowMode);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
        int i2 = C0C33.LIZ[videoShowMode.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (!c314780CFl.LIZ || (C311630C3i.LIZJ() && C311630C3i.LIZ(C313670CBe.LJ().getCurrentRoom()))) {
                        c314780CFl.LJI(videoShowMode, c314780CFl.LJIIIIZZ, z, c0cg22, str2);
                        return;
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f11953d);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("anchor no support show mode: ");
                    sb2.append(videoShowMode);
                    ALogger.e("KtvDigitAvatar", StringBuilderCache.release(sb2));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            c314780CFl.LJI(videoShowMode, c314780CFl.LJIIIIZZ, z, c0cg22, str2);
            return;
        }
        VideoShowMode videoShowMode2 = c314780CFl.LJIIIIZZ;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ == null || (interfaceC1162204ZtCl1 = c311320C2dLIZ.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null || (avatarGenderLIZJ = value.LIZIZ) == null) {
            avatarGenderLIZJ = C311350C2g.LIZJ();
        }
        Sticker sticker = (Sticker) ((LinkedHashMap) C314990CGg.LIZ).get(avatarGenderLIZJ);
        if (sticker != null) {
            c314780CFl.LJIIJJI = false;
            c314780CFl.LJ(avatarGenderLIZJ, sticker, videoShowMode2, z, c0cg22, str2);
        } else {
            ALogger.w("KtvDigitAvatar", "使用avatar展示模式，but形象道具还未下载好, so等待avatar下载完成");
            ToastUtil.centerToast(R.string.__res_0x7f119d7b);
            c314780CFl.LJIIJJI = true;
            c314780CFl.LJIIL = avatarGenderLIZJ;
        }
    }
}
