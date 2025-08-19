package Y;

import X.C1715240ucx;
import X.C1716570uf6;
import X.C1745420vPd;
import X.C1746200vQt;
import X.C1746240vQx;
import X.C577040MdP;
import X.InterfaceC1720860um1;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.KeyWordAnimateViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFrescoPreloadControlExp;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.KeywordAnimate;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public class ACallableS2S1110000_34 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;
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

    public static final Object call$0(ACallableS2S1110000_34 aCallableS2S1110000_34) {
        C1746240vQx c1746240vQx = (C1746240vQx) aCallableS2S1110000_34.l1;
        String str = aCallableS2S1110000_34.s0;
        String str2 = c1746240vQx.LIZJ;
        Intrinsics.checkNotNull(str2);
        return Boolean.valueOf(C1746240vQx.LIZIZ(str, str2, aCallableS2S1110000_34.z2));
    }

    public static final Object call$2(ACallableS2S1110000_34 aCallableS2S1110000_34) {
        String strLIZ;
        KeyWordAnimateViewModel keyWordAnimateViewModel = (KeyWordAnimateViewModel) aCallableS2S1110000_34.l1;
        String str = aCallableS2S1110000_34.s0;
        boolean z = aCallableS2S1110000_34.z2;
        keyWordAnimateViewModel.getClass();
        KeywordAnimate keywordAnimateLJ = IMResourceManager.LJ(str);
        if (keywordAnimateLJ != null) {
            String strLIZ2 = keywordAnimateLJ.LIZ();
            InterfaceC1720860um1 value = keyWordAnimateViewModel.Yk1().getValue();
            if (value != null) {
                strLIZ = value.LIZ();
            } else {
                strLIZ = null;
            }
            if (!StringsKt__StringsJVMKt.equals$default(strLIZ2, strLIZ, false, 2, null)) {
                keywordAnimateLJ.l = z;
                keyWordAnimateViewModel.Yk1().postValue(keywordAnimateLJ);
            }
        }
        KeyWordAnimateViewModel.b = false;
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS2S1110000_34 aCallableS2S1110000_34) {
        int iLIZJ;
        String str;
        boolean z;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        if (ImFrescoPreloadControlExp.LIZ()) {
            iLIZJ = ((C1716570uf6) ImFrescoPreloadControlExp.LIZIZ.getValue()).LIZJ();
        } else {
            iLIZJ = 15;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(((List) aCallableS2S1110000_34.l1).size(), iLIZJ);
        int i = 0;
        int i2 = 0;
        while (true) {
            int iLJIIIZ = 1;
            if (i >= iCoerceAtMost || i2 >= iLIZJ) {
                break;
            }
            Message message = (Message) ((List) aCallableS2S1110000_34.l1).get(i);
            if (aCallableS2S1110000_34.z2 && !message.isSelf() && !message.isDeleted() && !message.isRecalled()) {
                linkedHashSet2.add(message);
            }
            SplitDataEx<?> splitDataExLIZLLL = C1715240ucx.LIZ.LIZLLL(message);
            if (splitDataExLIZLLL instanceof C577040MdP) {
                C577040MdP c577040MdP = (C577040MdP) splitDataExLIZLLL;
                List<C1746200vQt> listLJIIJJI = c577040MdP.LJIIJJI();
                if (listLJIIJJI != null) {
                    Iterator<T> it = listLJIIJJI.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(it.next());
                    }
                }
                if (!c577040MdP.LIZ.isRecalled()) {
                    if (c577040MdP.LIZ.isDeleted()) {
                        iLJIIIZ = 0;
                    } else {
                        iLJIIIZ = c577040MdP.LJIIIZ();
                    }
                }
                i2 += iLJIIIZ;
            } else {
                i2 += 2;
            }
            i++;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            C1746200vQt c1746200vQt = (C1746200vQt) it2.next();
            if (!C1745420vPd.LJIJ(c1746200vQt.LIZIZ) && !C1745420vPd.LJIJJ(c1746200vQt.LIZIZ)) {
                z = false;
            } else {
                z = true;
            }
            ImFrescoHelper.LJJIJLIJ(ImFrescoHelper.LIZ, c1746200vQt, z, false, "MsgPicPreload", 12);
        }
        String str2 = aCallableS2S1110000_34.s0;
        Iterator it3 = linkedHashSet2.iterator();
        while (it3.hasNext()) {
            Message message2 = (Message) it3.next();
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            long sender = message2.getSender();
            message2.getSecSender();
            GroupMemberManager.LJIILL(sender, AFLambdaS367S0000000_13.get$arr$(119), str, "MessageAdapter-preload-avatar");
        }
        return Unit.INSTANCE;
    }

    public ACallableS2S1110000_34(Object obj, String str, boolean z, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.z2 = z;
    }
}
