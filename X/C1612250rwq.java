package X;

import O.O;
import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG_V2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.LIVE_UNIFIED_HEADER_AND_BORDER_SIZE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612250rwq extends AbstractC1612110rwc implements Observer<KVData> {
    public final HSImageView d;
    public final HSImageView e;
    public final HSImageView f;
    public HSImageView g;
    public C2519809nN h;
    public final String i;
    public IRoom j;
    public final Lazy k;

    @Override // X.AbstractC1612110rwc
    public final String LJFF() {
        return this.i;
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIZ() {
        ALogger.d(this.i, "onWidgetPrepareViewOnLoad");
        LJIILJJIL(true);
    }

    @Override // X.AbstractC1612110rwc
    public final void LJII() {
        this.j = getRoom();
        IMessageManager iMessageManager = (IMessageManager) getDataCenter().get("data_message_manager", (String) null);
        if (iMessageManager != null && getRoom() != null) {
            String ownerUserIdString = getRoom().getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            this.h = new C2519809nN(iMessageManager, ownerUserIdString, new ALambdaS916S0100000_32(this, 77));
        }
    }

    @Override // X.AbstractC1612110rwc
    public final void LJI() {
        if (LIVE_UNIFIED_HEADER_AND_BORDER_SIZE.INSTANCE.getValue().booleanValue()) {
            UIUtils.setViewVisibility(this.e, 8);
            HSImageView hSImageView = this.f;
            this.g = hSImageView;
            UIUtils.setViewVisibility(hSImageView, 0);
        } else {
            this.g = this.e;
        }
        if (C1617406Ev.LIZ.getValue().booleanValue() && this.a.isAnchor() && !DataCenterMiddlewareExKt.LIZ(this.a.getDataCenter())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS40S0100000_2(this, 502));
        }
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIIZZ() {
        InterfaceC1612810rxk interfaceC1612810rxk;
        View contentView;
        Object tag;
        IBaseUser owner;
        getDataCenter().removeObserver(this);
        LIVE_LANDSCAPE_OPT_CONFIG_V2 live_landscape_opt_config_v2 = LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE;
        if (live_landscape_opt_config_v2.getValue() != null && live_landscape_opt_config_v2.getValue().LJ()) {
            IRoom room = getRoom();
            if (room != null && (owner = room.getOwner()) != null) {
                C1750506ma.LIZ(owner);
            } else {
                return;
            }
        }
        C2519809nN c2519809nN = this.h;
        if (c2519809nN != null) {
            c2519809nN.a.removeMessageListener(c2519809nN);
        }
        this.h = null;
        try {
            C0ZSR c0zsrNh1 = LIZ().nh1();
            c0zsrNh1.getClass();
            Object obj = ((ConcurrentHashMap) c0zsrNh1.b).get(InterfaceC1612590rxO.class);
            if (obj instanceof InterfaceC1612810rxk) {
                interfaceC1612810rxk = (InterfaceC1612810rxk) obj;
            } else {
                interfaceC1612810rxk = null;
            }
            InterfaceC1612590rxO interfaceC1612590rxO = (InterfaceC1612590rxO) interfaceC1612810rxk;
            if (interfaceC1612590rxO != null) {
                contentView = interfaceC1612590rxO.getContentView();
            } else {
                contentView = null;
            }
            if (this.d != null && contentView != null && contentView.getParent() == null) {
                HSImageView hSImageView = this.d;
                if (hSImageView != null && hSImageView.getTag(R.id._1ef_res_0x7f0ab273) != null) {
                    HSImageView hSImageView2 = this.d;
                    if (hSImageView2 != null) {
                        tag = hSImageView2.getTag(R.id._1ef_res_0x7f0ab273);
                    } else {
                        tag = null;
                    }
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.live.base.model.user.IBaseUser");
                    LJIIL((IBaseUser) tag);
                }
                HSImageView hSImageView3 = this.d;
                if (hSImageView3 != null) {
                    hSImageView3.setImageDrawable(null);
                }
                HSImageView hSImageView4 = this.d;
                if (hSImageView4 != null) {
                    hSImageView4.setBackgroundDrawable(null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.el.use77", "ounl", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e(this.i, e);
        }
    }

    public final void LJIILIIL(IImageModel iImageModel) {
        HSImageView hSImageView = this.g;
        if (hSImageView == null) {
            return;
        }
        if (iImageModel != null) {
            if (new SSettingKey<Boolean>() { // from class: X.0ard
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                int iLIZJ = C1621630sBy.LIZJ(51.0f);
                ImageLoader.LJIILJJIL(this.g, iImageModel, null, iLIZJ, iLIZJ, null, null, true);
                return;
            } else {
                ImageLoader.LJFF(this.g, iImageModel);
                return;
            }
        }
        hSImageView.setImageDrawable(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    @Override // X.AbstractC1612110rwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r3) {
        /*
            r2 = this;
            java.lang.String r1 = r2.i
            java.lang.String r0 = "onWidgetRoomEntered"
            com.bytedance.android.live.core.log.ALogger.d(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r2.j
            if (r0 == 0) goto L5c
            if (r3 == 0) goto L5c
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r0.getOwner()
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getOwner()
            if (r1 == 0) goto L5c
            if (r0 == 0) goto L5c
            com.bytedance.android.live.api.IImageModel r1 = r1.getAvatarThumb()
            com.bytedance.android.live.api.IImageModel r0 = r0.getAvatarThumb()
            if (r1 == 0) goto L5c
            if (r0 == 0) goto L5c
            boolean r0 = r1.equalsOnlyUri(r0)
            if (r0 == 0) goto L5c
            r0 = 0
        L2c:
            r2.LJIILJJIL(r0)
            boolean r0 = r2.isAnchor()
            if (r0 == 0) goto L5b
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r2.getDataCenter()
            if (r0 == 0) goto L5b
            X.078V r1 = X.C1673506aA.LJFF()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.GROUP_PURCHASE
            boolean r0 = r1.LJIJJLI(r0)
            if (r0 == 0) goto L52
            X.0auM r1 = X.C946120acR.LIZ()
            if (r1 == 0) goto L52
            com.bytedance.android.live.core.widget.HSImageView r0 = r2.d
            r1.uJ(r0)
        L52:
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r2.getDataCenter()
            java.lang.String r0 = "data_toolbar_visible"
            r1.observe(r0, r2)
        L5b:
            return
        L5c:
            r0 = 1
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1612250rwq.LJIIJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    public final void LJIIL(IBaseUser iBaseUser) {
        String strC;
        String strValueOf;
        String str;
        if (iBaseUser != null) {
            if (iBaseUser.getAvatarThumb() != null) {
                strValueOf = String.valueOf(iBaseUser.getAvatarThumb());
            } else {
                strValueOf = "";
            }
            String idString = iBaseUser.getIdString();
            String nickName = iBaseUser.getNickName();
            if (this.d.getVisibility() == 0) {
                str = "VISIABLE";
            } else {
                str = "INVISIABLE";
            }
            strC = O.C("{\"uri\":\"", strValueOf, "\",\"anchor_id\":\"", idString, "\",\"name\":\"", nickName, "\",\"mUserHead visible\":\"", str, "\"\"}");
            Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        } else {
            strC = "null";
        }
        ALogger.e(this.i, strC);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC957230auM interfaceC957230auMLIZ;
        KVData kVData = (KVData) obj;
        if (this.a.isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            if (key.hashCode() == 1324558617 && key.equals("data_toolbar_visible") && TextUtils.equals((String) kVData.getData(), "GROUP_PURCHASE") && (interfaceC957230auMLIZ = C946120acR.LIZ()) != null) {
                interfaceC957230auMLIZ.uJ(this.d);
            }
        }
    }

    public final void LJIILJJIL(boolean z) {
        IBaseUser owner;
        IImageModel iImageModelLIZ;
        if (!this.a.isViewValid()) {
            return;
        }
        IRoom room = getRoom();
        if (room != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        LJIIL(owner);
        if (owner != null && z) {
            this.d.setTag(R.id._1ef_res_0x7f0ab273, owner);
            if (ImageUtil.LIZIZ(this.a.getContext()) && this.a.getAvatarThumb() != null) {
                C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(this.a.getContext());
                c1615680s2NLJIIJJI.LJI = this.a.getAvatarThumb();
                c1615680s2NLJIIJJI.LJIIIIZZ(R.drawable.__res_0x7f086941);
                c1615680s2NLJIIJJI.LJIIJ();
                c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
                int iLIZJ = C1621630sBy.LIZJ(32.0f);
                c1615680s2NLJIIJJI.LJIIIZ(iLIZJ, iLIZJ);
                c1615680s2NLJIIJJI.LJFF(this.d);
                LIVE_LANDSCAPE_OPT_CONFIG_V2 live_landscape_opt_config_v2 = LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE;
                if (live_landscape_opt_config_v2.getValue() == null || !live_landscape_opt_config_v2.getValue().LJ()) {
                    C1750506ma.LIZ(owner);
                }
            }
            if (new SSettingKey<Integer>() { // from class: X.0ZwG
            }.getValue().intValue() > 0 && this.a.getAvatarThumb() == null) {
                this.d.setActualImageResource(R.drawable.__res_0x7f086941);
            }
            InterfaceC1703006ev border = owner.getBorder();
            if (border != null) {
                InterfaceC670420QBh interfaceC670420QBhLIZ = C1635900sYz.LIZ();
                C0AXZ c0axz = (C0AXZ) border;
                String strLIZIZ = c0axz.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.i);
                sb.append(": updateUserInfo");
                C1604960rl5 c1604960rl5 = (C1604960rl5) interfaceC670420QBhLIZ.getDressData(strLIZIZ, 1, StringBuilderCache.release(sb));
                if (c1604960rl5 != null) {
                    iImageModelLIZ = c1604960rl5.LIZIZ;
                } else {
                    iImageModelLIZ = c0axz.LIZ();
                }
                LJIILIIL(iImageModelLIZ);
                return;
            }
            LJIILIIL(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612250rwq(C1612020rwT userInfoAbility, HSImageView mUserHead, HSImageView oldAvatarBorder, HSImageView newAvatarBorder) {
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        Intrinsics.checkNotNullParameter(mUserHead, "mUserHead");
        Intrinsics.checkNotNullParameter(oldAvatarBorder, "oldAvatarBorder");
        Intrinsics.checkNotNullParameter(newAvatarBorder, "newAvatarBorder");
        this.d = mUserHead;
        this.e = oldAvatarBorder;
        this.f = newAvatarBorder;
        this.i = "UserInfoAvatarElement";
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(userInfoAbility, 45));
    }
}
