package Y;

import X.C1717240ugB;
import X.C1719980ukb;
import X.C1720070ukk;
import X.C1721670unK;
import X.C1723450uqC;
import X.C1725140usv;
import X.C1726340uur;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C559630LqQ;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnableCFGradientColorExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ACallableS15S0210000_34 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS15S0210000_34 aCallableS15S0210000_34) {
        IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh get data isRefreshData=");
        sb.append(((C1720070ukk) aCallableS15S0210000_34.l0).LIZ);
        sb.append(" refreshUseNetData=");
        sb.append(aCallableS15S0210000_34.z2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (aCallableS15S0210000_34.z2) {
            String conversationId = ((ActionBarLogic) aCallableS15S0210000_34.l1).getSessionInfo().getConversationId();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            if (C1719980ukb.LIZJ == null) {
                C1719980ukb.LIZIZ.remove(conversationId);
            }
            C1719980ukb.LIZJ = null;
        }
        List<C1721670unK> listLIZJ = C1719980ukb.LIZ.LIZJ(((ActionBarLogic) aCallableS15S0210000_34.l1).getParams(), (C1720070ukk) aCallableS15S0210000_34.l0);
        ((ActionBarLogic) aCallableS15S0210000_34.l1).onFetchData(listLIZJ);
        return listLIZJ;
    }

    public static final Object call$1(ACallableS15S0210000_34 aCallableS15S0210000_34) {
        boolean zBooleanValue;
        C1725140usv c1725140usv = (C1725140usv) aCallableS15S0210000_34.l0;
        boolean z = aCallableS15S0210000_34.z2;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aCallableS15S0210000_34.l1);
        c1725140usv.getClass();
        System.currentTimeMillis();
        try {
            if (z) {
                c1725140usv.LIZIZ(mutableList);
            } else if (mutableList.size() != 0) {
                Message message = (Message) mutableList.get(0);
                if (message.getMsgType() == 7 && C1717240ugB.LIZ(message) && mutableList.size() > 1) {
                    message = (Message) mutableList.get(1);
                }
                Boolean boolLIZ = c1725140usv.LIZ(mutableList, message, false);
                MutableLiveData<Boolean> mutableLiveData = c1725140usv.LIZLLL;
                if (mutableLiveData != null) {
                    if (boolLIZ == null) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = boolLIZ.booleanValue();
                    }
                    mutableLiveData.postValue(Boolean.valueOf(zBooleanValue));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.int73", "chspeem", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        c1725140usv.LJ((Message) mutableList.get(0));
        System.currentTimeMillis();
        return 0;
    }

    public static final Object call$2(ACallableS15S0210000_34 aCallableS15S0210000_34) {
        int i;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        C1726340uur c1726340uurLJFF;
        boolean zLIZ = IMEnableCFGradientColorExp.LIZ();
        if (!zLIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMVHBackgroundManager value ");
            sb.append(((Boolean) IMEnableCFGradientColorExp.LIZ.getValue()).booleanValue());
            sb.append(" enableNewMoment:");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            sb.append(platformAbility.getMoment().LJJL());
            sb.append(" CloseFriendsFeatureExperiment:");
            sb.append(platformAbility.getMoment().LJJLIIIJJIZ());
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
        }
        String uid = ((IMUser) aCallableS15S0210000_34.l0).getUid();
        String str = null;
        if (uid != null && (c1726340uurLJFF = PlatformAbility.LIZIZ.getFriends().LJFF(uid)) != null) {
            i = c1726340uurLJFF.LIZ;
        } else {
            i = -1;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((SessionInfo) aCallableS15S0210000_34.l1).getConversationId());
        if (conversationLJII != null && (settingInfo = conversationLJII.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("a:cell_bubble_color");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMVHBackgroundManager uid:");
        sb2.append(((IMUser) aCallableS15S0210000_34.l0).getUid());
        sb2.append(" isEnable:");
        sb2.append(zLIZ);
        sb2.append(" isCloseFriend:");
        sb2.append(i);
        sb2.append(" setting:");
        sb2.append(str);
        sb2.append(" isChangeBubbleColor:");
        sb2.append(aCallableS15S0210000_34.z2);
        IMLog.i(StringBuilderCache.release(sb2));
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("to_user_id", ((IMUser) aCallableS15S0210000_34.l0).getUid());
        c1849320y7D.LJI(Boolean.valueOf(zLIZ), "is_libra_enable");
        c1849320y7D.LJIL(i, "close_friend_type");
        c1849320y7D.LJJIFFI("ext_setting", str);
        c1849320y7D.LJI(Boolean.valueOf(aCallableS15S0210000_34.z2), "is_purple_bubble_color");
        C1866710yZG.LJFF("close_friend_im_background_info", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS15S0210000_34(Object obj, C1725140usv c1725140usv, boolean z, List<Message> list) {
        this.$t = list;
        this.l0 = obj;
        this.z2 = c1725140usv;
        this.l1 = z;
    }
}
