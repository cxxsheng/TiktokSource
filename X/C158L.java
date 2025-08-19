package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCountUseDotCountManagerExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueManager;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.158L, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C158L extends C03OC {
    public static final C158L LIZ = new C158L();
    public static final MutableLiveData<List<Integer>> LIZIZ;
    public static final MutableLiveData LIZJ;

    static {
        MutableLiveData<List<Integer>> mutableLiveData = new MutableLiveData<>();
        LIZIZ = mutableLiveData;
        LIZJ = mutableLiveData;
    }

    public static boolean LIZIZ(int i) {
        if (!NoticeCountUseDotCountManagerExp.LIZ() || !C1867440yaR.LIZ() || !NoticeCountServiceImpl.LIZIZ().getDowngradeGroupList().contains(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC769202sh
    public final void LIZ(List<Integer> groupList) {
        Intrinsics.checkNotNullParameter(groupList, "groupList");
        if (NoticeCountUseDotCountManagerExp.LIZ()) {
            LIZIZ.postValue(groupList);
            if (!C205160159n.LIZLLL()) {
                List listLIZ = InteractiveGroupValueManager.LIZ();
                ArrayList arrayList = new ArrayList();
                for (Object obj : groupList) {
                    if (listLIZ.contains(Integer.valueOf(((Number) obj).intValue()))) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC1861480yQp abstractC1861480yQpLJ = IMInternalProxy.get().getNoticeService().LJ(PlatformAbility.LIZIZ.getSocialNotice().LIZJ(((Number) it.next()).intValue()));
                    if (abstractC1861480yQpLJ != null && (abstractC1861480yQpLJ instanceof AnonymousClass1592)) {
                        NoticeCountServiceImpl.LIZIZ().updateNoticeSessionRips(abstractC1861480yQpLJ);
                    }
                }
            }
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDowngradeChange: ");
            sb.append(groupList);
            socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
        }
    }
}
