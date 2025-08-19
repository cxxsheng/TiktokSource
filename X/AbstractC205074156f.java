package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralNoticeUpdateType;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.156f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC205074156f implements InterfaceC205077156i {
    public static final /* synthetic */ int LIZIZ = 0;
    public long LIZ;

    @Override // X.InterfaceC205077156i
    public void LLJZ() {
    }

    @Override // X.InterfaceC205077156i
    public boolean LLJZIJLIL(NoticeCount noticeCount) {
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        return true;
    }

    @Override // X.InterfaceC205077156i
    public void LLL(AnonymousClass1561 multiNoticeResult, String str) {
        Intrinsics.checkNotNullParameter(multiNoticeResult, "multiNoticeResult");
    }

    @Override // X.InterfaceC205077156i
    public void LLLF(int i, C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
    }

    @Override // X.InterfaceC205077156i
    public int LLLFF(NoticeCount noticeCount, String logId) {
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        Intrinsics.checkNotNullParameter(logId, "logId");
        return -1;
    }

    @Override // X.InterfaceC205077156i
    public void LLLFFI(C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
    }

    @Override // X.InterfaceC205077156i
    public void LLLFZ(List list, boolean z) {
    }

    @Override // X.InterfaceC205077156i
    public boolean LLLI(int i, AnonymousClass1561 anonymousClass1561) {
        return this instanceof C205073156e;
    }

    @Override // X.InterfaceC205077156i
    public void LLLII(int i, List list, List list2) {
    }

    @Override // X.InterfaceC205077156i
    public boolean LLLIIIIL(int i, C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        return true;
    }

    @Override // X.InterfaceC205077156i
    public void LLLIIIL(int i, List list, boolean z) {
    }

    @Override // X.InterfaceC205077156i
    public void LLLIIL(Message msg, NoticeList noticeList, List<NoticeCount> noticeCountList) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        Intrinsics.checkNotNullParameter(noticeCountList, "noticeCountList");
    }

    @Override // X.InterfaceC205077156i
    public boolean LLLIILIL(BaseNotice notice, int i, AnonymousClass1561 anonymousClass1561, Integer num, String str) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        return false;
    }

    @Override // X.InterfaceC205077156i
    public void LLLIL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static C205080156l LIZ(AnonymousClass1561 noticeListStruct) {
        GeneralNoticeUpdateType generalNoticeUpdateType;
        BaseNotice baseNotice;
        GeneralNoticeUpdateType[] generalNoticeUpdateTypeArrValues;
        int length;
        int i;
        Intrinsics.checkNotNullParameter(noticeListStruct, "noticeListStruct");
        int iLJ = noticeListStruct.LJ();
        int iLJIILL = noticeListStruct.LJIILL();
        GeneralNoticeUpdateType.Companion.getClass();
        boolean z = true;
        try {
            generalNoticeUpdateTypeArrValues = GeneralNoticeUpdateType.values();
            length = generalNoticeUpdateTypeArrValues.length;
        } catch (NoSuchElementException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.be.gen38", "fint3", "java/util/NoSuchElementException", ProfileManager.VERSION);
            generalNoticeUpdateType = GeneralNoticeUpdateType.UPDATE;
        }
        for (i = 0; i < length; i++) {
            generalNoticeUpdateType = generalNoticeUpdateTypeArrValues[i];
            if (generalNoticeUpdateType.getValue() == iLJIILL) {
                if (generalNoticeUpdateType != GeneralNoticeUpdateType.NON_UPDATE) {
                    z = false;
                }
                List<BaseNotice> listLJJIJIL = C158Z.LIZIZ.LJJIJIL(iLJ, noticeListStruct.LJIIL(), z);
                if (listLJJIJIL != null && !listLJJIJIL.isEmpty()) {
                    baseNotice = listLJJIJIL.get(0);
                } else {
                    baseNotice = null;
                }
                return new C205080156l(generalNoticeUpdateType, baseNotice);
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final boolean LIZIZ(int i, C157B c157b) {
        if (i != 5 || c157b == null || c157b.LJIILLIIL) {
            return false;
        }
        long j = c157b.LJIIZILJ;
        if (this.LIZ > j) {
            return false;
        }
        this.LIZ = j;
        return true;
    }
}
