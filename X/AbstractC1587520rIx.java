package X;

import Y.AObjectS199S0200000_32;
import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.PublicAreaBadgeInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessagePriority;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0rIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1587520rIx<T extends IBaseLiveMessage> {
    public String LIZ;
    public final T LIZIZ;
    public final int LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public final MessageSceneType LJIIIIZZ;
    public Spannable LJIIIZ;
    public Long LJIIJ;
    public Optional<DisplayTimeRecorder> LJIIJJI;
    public PublicAreaBadgeInfo LJIIL;
    public final Map<String, String> LJIILIIL;
    public Long LJIILJJIL;
    public Long LJIILL;
    public Long LJIILLIIL;
    public Boolean LJIIZILJ;
    public long LJIJ;
    public final long LJIJI;
    public long LJIJJ;
    public boolean LJIJJLI;
    public long LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public PSMessagePriority LJJIFFI;
    public PSMessageAction LJJII;
    public long LJJIII;
    public InterfaceC1590650rO0 LJJIIJ;
    public Map<String, String> LJJIIJZLJL;
    public boolean LJJIIZ;
    public C1589090rLU LJJIIZI;

    public AbstractC1587520rIx() {
        throw null;
    }

    public boolean LIZJ() {
        return false;
    }

    public Spannable LJ() {
        return null;
    }

    public abstract Spannable LJFF();

    public String LJIIIZ() {
        return null;
    }

    public void LJIIJ(HashMap<String, String> map) {
    }

    public MessageIdentity LJIILL() {
        return null;
    }

    public AbstractC1588420rKP LJIJJ() {
        return null;
    }

    public abstract IBaseUser LJJIFFI();

    public boolean LJJIII() {
        return false;
    }

    public void LJJIIZI() {
    }

    public void LJJIJIIJIL() {
    }

    public DisplayTimeRecorder LJJIJLIJ() {
        return null;
    }

    public Boolean LJJIIZ() {
        return Boolean.FALSE;
    }

    public final String LIZLLL() {
        LJJIIZI();
        return null;
    }

    public Long LJI() {
        return 0L;
    }

    public Long LJII() {
        return 0L;
    }

    public Long LJIIIIZZ() {
        return 0L;
    }

    public int LJIIL() {
        return C1303410jui.LIZJ();
    }

    public int LJIJI() {
        return C1303410jui.LIZJ();
    }

    public C1586890rHw LJJI() {
        return new C1586890rHw();
    }

    public final C2582509xU LJIILIIL() {
        T t2 = this.LIZIZ;
        if (t2 instanceof InterfaceC1588040rJn) {
            return ((InterfaceC1588040rJn) t2).getStatusInfo();
        }
        return null;
    }

    public Spannable LJIILJJIL() {
        if (this.LJIIIZ == null) {
            this.LJIIIZ = LJ();
        }
        return this.LJIIIZ;
    }

    public final long LJIILLIIL() {
        T t2 = this.LIZIZ;
        if (t2 != null) {
            return t2.getMessageId();
        }
        return -1L;
    }

    public Spannable LJIJ() {
        if (this.LJIIIZ == null) {
            this.LJIIIZ = LJ();
        }
        return this.LJIIIZ;
    }

    public Long LJIIZILJ() {
        T t2 = this.LIZIZ;
        if (t2 != null) {
            return Long.valueOf(t2.getReceiveTime());
        }
        return 0L;
    }

    public C261490A6m LJIJJLI() {
        if (LJJ() != null && LJJ().getPersonalizedInfo() != null) {
            return LJJ().getPersonalizedInfo();
        }
        return null;
    }

    public IPublicAreaCommon LJJ() {
        if (LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE.INSTANCE.getValue().booleanValue()) {
            T t2 = this.LIZIZ;
            if (t2 instanceof IPublicScreenMessage) {
                return ((IPublicScreenMessage) t2).getOrInitPublicAreaCommon();
            }
        }
        return null;
    }

    public final String LJJII() {
        if (LJJIFFI() == null) {
            return "";
        }
        return LJJIFFI().getIdString();
    }

    public final boolean LJJIIJZLJL() {
        T t2 = this.LIZIZ;
        if (t2 != null && t2.isInsert() && LJJIIJ()) {
            return true;
        }
        return false;
    }

    public final Optional<DisplayTimeRecorder> LJJIJ() {
        if (this.LJIIJJI == null) {
            this.LJIIJJI = Optional.LIZJ(LJJIJLIJ());
        }
        return this.LJIIJJI;
    }

    public final long LJIL() {
        if (this.LIZIZ.getBaseMessage() != null && this.LIZIZ.getBaseMessage().getPriorityScore() != 0) {
            return this.LIZIZ.getBaseMessage().getPriorityScore();
        }
        return this.LIZLLL;
    }

    public final boolean LJJIIJ() {
        if (ServiceManager.getService(IMiddlewareUserService.class) == null) {
            return false;
        }
        return TextUtils.equals(LJJII(), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
    }

    public void LJJIJIIJI() {
        if (LJJIFFI() == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(LJJIFFI());
        userProfileEvent.setClickUserPosition("comment_area");
        RxBus.LIZJ().LIZ(userProfileEvent);
        LJJIL("default_user");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.live.base.model.user.IBaseUserBase] */
    public C1587540rIz LJIIJJI() {
        ?? currentUser;
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        User user = null;
        if (ServiceManager.getService(IRoomContextService.class) != null && ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(null, 0L).getUser() != null) {
            user = ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(null, 0L).getUser();
        }
        if (ServiceManager.getService(IMiddlewareUserService.class) != null && (currentUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser()) != 0 && (user == null || !TextUtils.equals(currentUser.getIdString(), user.getIdString()))) {
            user = currentUser;
        }
        c1587540rIzLIZ.LIZ = LJIJI();
        c1587540rIzLIZ.LIZLLL = LJIIL();
        c1587540rIzLIZ.LIZJ = LJIIL();
        c1587540rIzLIZ.LIZIZ = LJIIL();
        c1587540rIzLIZ.LJ = C1303410jui.LIZJ();
        LJJIIZI();
        c1587540rIzLIZ.LJIIIZ = false;
        if (user != null) {
            c1587540rIzLIZ.LJI = user.getIdString();
            c1587540rIzLIZ.LJII = user.getWebcastId();
            c1587540rIzLIZ.LJIIIIZZ = user.getNickName();
        }
        return c1587540rIzLIZ;
    }

    public final void LJJIL(String str) {
        HashMap<String, String> map = new HashMap<>();
        C1587060rID.LIZ(map, this.LIZIZ);
        Map<String, String> map2 = this.LJJIIJZLJL;
        if (map2 != null) {
            map.putAll(map2);
        }
        LJIIJ(map);
        C1587060rID.LIZIZ(this.LIZIZ.getMessageMethod(), str, map);
    }

    public final void LIZIZ(C1586890rHw c1586890rHw) {
        boolean z;
        IImageModel identityLabel;
        if (this.LIZIZ != null && LJJIFFI() != null) {
            MessageIdentity messageIdentityLJIILL = LJIILL();
            if (messageIdentityLJIILL != null && messageIdentityLJIILL.getShowIdentity() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z && messageIdentityLJIILL != null && (identityLabel = messageIdentityLJIILL.getIdentityLabel()) != null) {
                c1586890rHw.LIZ(new AObjectS199S0200000_32(this, identityLabel, 2));
                return;
            }
            IBaseUser iBaseUserLJJIFFI = LJJIFFI();
            LJJIIZI();
            c1586890rHw.LIZIZ(C1596190rWw.LJII(iBaseUserLJJIFFI, null, true, this.LJ));
        }
    }

    public boolean LJJIJIL(Context context) {
        long messageId;
        String webcastId;
        if (LJJIFFI() == null) {
            return false;
        }
        String strLIZIZ = C1587960rJf.LIZIZ(LJJIFFI());
        T t2 = this.LIZIZ;
        if (t2 == null) {
            messageId = 0;
        } else {
            messageId = t2.getMessageId();
        }
        C1575390qzO c1575390qzO = new C1575390qzO(strLIZIZ);
        c1575390qzO.LJIIJJI = OpenInputSource.LongPressMessage;
        c1575390qzO.LJI = System.currentTimeMillis();
        boolean zEquals = TextUtils.equals(LJJII(), this.LJFF);
        String strLJJII = LJJII();
        if (LJJIFFI() == null) {
            webcastId = null;
        } else {
            webcastId = LJJIFFI().getWebcastId();
        }
        C1575430qzS c1575430qzS = new C1575430qzS("message", 2, strLJJII, messageId, zEquals, strLIZIZ, webcastId);
        c1575430qzS.LJIIJ = this.LIZIZ.isFromOtherIntercomRoom();
        c1575430qzS.LJIIIZ = LJJIFFI();
        c1575430qzS.LIZ(PushMessageHelper.MESSAGE_TYPE, this.LIZIZ.getMessageMethod());
        c1575430qzS.LIZ("is_reply_user_show", "0");
        c1575390qzO.LJ = c1575430qzS;
        RxBus.LIZJ().LIZ(c1575390qzO);
        return true;
    }

    public AbstractC1587520rIx(T t2, MessageSceneType messageSceneType) {
        this(t2, 0);
        this.LJIIIIZZ = messageSceneType;
    }

    public AbstractC1587520rIx(T t2, int i) {
        this.LIZ = "默认优先级";
        this.LJIIIIZZ = MessageSceneType.PUBLIC_SCREEN;
        this.LJIILIIL = new HashMap();
        this.LJIILJJIL = 0L;
        this.LJIILL = 0L;
        this.LJIILLIIL = 0L;
        this.LJIIZILJ = null;
        this.LJIJ = 0L;
        this.LJIJI = System.nanoTime();
        this.LJIJJ = 0L;
        this.LJIL = 0L;
        this.LJJ = false;
        this.LJJI = false;
        this.LJJIFFI = PSMessagePriority.NORMAL;
        this.LJJII = PSMessageAction.UNKNOW;
        this.LJJIII = 0L;
        this.LJJIIJ = null;
        this.LJJIIJZLJL = null;
        this.LIZIZ = t2;
        this.LIZJ = i;
    }

    public AbstractC1587520rIx(T t2, MessageSceneType messageSceneType, int i) {
        this(t2, i);
        this.LJIIIIZZ = messageSceneType;
    }

    public void LJJIJL(View view, final TextMessageRenderViewHolder textMessageRenderViewHolder, InterfaceC1385405Np interfaceC1385405Np) {
        ALogger.d("PSOperatePanel", "onViewClickStandardize");
        if (C1587820rJR.LIZIZ(this.LIZIZ) && C1578090r3k.LIZ() != null) {
            if (C1578090r3k.LIZ().LIZLLL(this.LIZIZ, view, new InterfaceC1588210rK4() { // from class: X.0rJ0
                @Override // X.InterfaceC1588210rK4
                public final void LIZ() {
                    AbstractC1587520rIx abstractC1587520rIx = this.LIZ;
                    InterfaceC1586920rHz interfaceC1586920rHz = textMessageRenderViewHolder;
                    abstractC1587520rIx.LJII = false;
                    if (interfaceC1586920rHz != null) {
                        ALogger.d("PSAudienceOperatePanel_Log", "messageViewInterface != null");
                        interfaceC1586920rHz.updateBackground();
                    }
                }
            })) {
                this.LJII = true;
                if (interfaceC1385405Np != null) {
                    ((TextMessageWidget) interfaceC1385405Np).th();
                }
                LJJIL("audience_action_sheet");
                return;
            }
            this.LJII = false;
            LJJIJIIJI();
            return;
        }
        if (ServiceManager.getService(IInteractivityInjectService.class) != null) {
            ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).openPSOperatePanel(this.LIZIZ, view.getContext(), null, new InterfaceC1578460r4L() { // from class: X.0rIw
                @Override // X.InterfaceC1578460r4L
                public final void onFailed() {
                    ALogger.d("PSOperatePanel", "open panel fail");
                    this.LIZ.LJJIJIIJI();
                }

                @Override // X.InterfaceC1578460r4L
                public final void onSuccess() {
                    ALogger.d("PSOperatePanel", "success open panel");
                    this.LIZ.LJJIL("action_sheet");
                }
            });
        } else {
            LJJIJIIJI();
        }
        C1587060rID.LIZJ(this, MiPushMessage.KEY_CONTENT);
    }
}
