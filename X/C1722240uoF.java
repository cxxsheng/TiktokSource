package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0uoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722240uoF extends StateableShareChannel implements C16BF {
    public final int LJIILJJIL;
    public final int LJIILL;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 13;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_coupon_icon;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel
    public final int LJIILL() {
        return 0;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return this.LJIILL;
    }

    @Override // X.C16BF
    public final void onCanceled() {
        IMLog.i("FansGroupCouponChannel", "cancel send coupon");
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final void LIZIZ() {
        if (!this.LJIIJJI) {
            SessionInfo sessionInfo = this.LIZ.LIZ;
            if (sessionInfo instanceof GroupSessionInfo) {
                if (((GroupSessionInfo) sessionInfo).getReachCouponShareFreq()) {
                    RemoteImageView remoteImageView = this.LJIIL;
                    if (remoteImageView != null) {
                        remoteImageView.setAlpha(0.5f);
                    }
                    DmtTextView dmtTextView = this.LJIILIIL;
                    if (dmtTextView != null) {
                        dmtTextView.setAlpha(0.5f);
                        return;
                    }
                    return;
                }
                RemoteImageView remoteImageView2 = this.LJIIL;
                if (remoteImageView2 != null) {
                    remoteImageView2.setAlpha(1.0f);
                }
                DmtTextView dmtTextView2 = this.LJIILIIL;
                if (dmtTextView2 == null) {
                    return;
                }
                dmtTextView2.setAlpha(1.0f);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722240uoF(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIILJJIL = R.drawable.im_coupon_icon;
        this.LJIILL = R.string.__res_0x7f113daf;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel, X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1719980ukb.LIZIZ(13, this.LIZ.LIZ.getConversationId());
        return super.LJII(context, null);
    }

    @Override // X.C16BF
    public final void onSendCouponResult(JSONObject result, boolean z) {
        JSONObject jSONObjectLIZ;
        Intrinsics.checkNotNullParameter(result, "result");
        IMLog.i("FansGroupCouponChannel", "onSendCouponResult result " + result + "  isSuccess " + z);
        if (z) {
            try {
                C398301Zy c398301Zy = (C398301Zy) GsonUtil.LJ(C398301Zy.class, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(result));
                if (c398301Zy != null) {
                    jSONObjectLIZ = c398301Zy.LIZ();
                } else {
                    jSONObjectLIZ = null;
                }
                ShareFansCouponContent shareFansCouponContent = (ShareFansCouponContent) GsonUtil.LJ(ShareFansCouponContent.class, String.valueOf(jSONObjectLIZ));
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = this.LIZ.LIZ.getConversationId();
                c1743650vMmLIZIZ.LJIIJ(shareFansCouponContent);
                c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0EhV
                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation, Message message) {
                        Long lValueOf;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("send coupon msg success msg ");
                        if (message != null) {
                            lValueOf = Long.valueOf(message.getMsgId());
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        IMLog.i("FansGroupCouponChannel", StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("send coupon msg failed error ");
                        sb.append(iMError);
                        IMLog.i("FansGroupCouponChannel", StringBuilderCache.release(sb));
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.pa.cha1.cou33", "osencou1res", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.i("FansGroupCouponChannel", "send coupon fail " + e.getMessage());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel
    public final void LJIILLIIL(Context context, String groupId, String groupType) {
        String uid;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        PanelApi panelApiLIZ = C1710270uUw.LIZ(context);
        if (panelApiLIZ != null) {
            if (panelApiLIZ.getPanelType() != 2) {
                z = true;
            } else {
                z = false;
            }
            panelApiLIZ.resetPanel(0, "FansGroupCoupon", z, false);
        }
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("conversation_id", groupId);
        linkedHashMap.put("group_type", groupType);
        PlatformAbility.LIZIZ.getShopping().LJIILL(context, uid, linkedHashMap, this);
        C1854550yFe.LJLL(1, groupId, groupType);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel
    public final void LJIIZILJ(Context context, int i, String groupId, String groupType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        super.LJIIZILJ(context, i, groupId, groupType);
        C1854550yFe.LJLL(0, groupId, groupType);
    }
}
