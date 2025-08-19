package X;

import com.bytedance.android.ec.model.response.anchorv3.AuctionUserOrderInfoStruct;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.RecordList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384111IEk {
    public static final C20591615b5 LIZ(AuctionUserOrderInfoStruct auctionUserOrderInfoStruct) {
        Intrinsics.checkNotNullParameter(auctionUserOrderInfoStruct, "<this>");
        String userName = auctionUserOrderInfoStruct.getUserName();
        String str = "";
        if (userName == null) {
            userName = "";
        }
        String userAvatar = auctionUserOrderInfoStruct.getUserAvatar();
        if (userAvatar != null) {
            str = userAvatar;
        }
        return new C20591615b5(userName, str, auctionUserOrderInfoStruct.getPrice(), auctionUserOrderInfoStruct.getRecordTime(), auctionUserOrderInfoStruct.getTextStatus());
    }

    public static final C20591615b5 LIZIZ(RecordList recordList) {
        Intrinsics.checkNotNullParameter(recordList, "<this>");
        String userName = recordList.getUserName();
        if (userName == null) {
            userName = "";
        }
        String userAvatar = recordList.getUserAvatar();
        if (userAvatar == null) {
            userAvatar = "";
        }
        long price = recordList.getPrice();
        String recordTime = recordList.getRecordTime();
        if (recordTime == null) {
            recordTime = "";
        }
        String textStatus = recordList.getTextStatus();
        if (textStatus == null) {
            textStatus = "";
        }
        return new C20591615b5(userName, userAvatar, price, recordTime, textStatus);
    }
}
