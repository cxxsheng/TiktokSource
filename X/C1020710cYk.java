package X;

import android.os.Bundle;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020710cYk {
    public final InterfaceC1020700cYj LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public List<? extends Aweme> LIZLLL;
    public FeedItemList LJ;
    public FeedItemList LJFF;
    public Message LJI;
    public int LJII;

    public final boolean LIZJ() {
        if (!this.LIZIZ && this.LJ == null) {
            return false;
        }
        return true;
    }

    public final FeedItemList LIZ() {
        FeedItemList feedItemList;
        String str;
        List<? extends Aweme> list = null;
        if (LIZJ()) {
            feedItemList = this.LJ;
            if (feedItemList == null) {
                str = "dataFromCache";
                Intrinsics.throwUninitializedPropertyAccessException(str);
                feedItemList = null;
            }
        } else {
            feedItemList = this.LJFF;
            if (feedItemList == null) {
                str = "normalData";
                Intrinsics.throwUninitializedPropertyAccessException(str);
                feedItemList = null;
            }
        }
        FeedItemList feedItemListM841clone = feedItemList.m841clone();
        List list2 = this.LIZLLL;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("awemeList");
            list2 = null;
        }
        List<? extends Aweme> list3 = this.LIZLLL;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("awemeList");
        } else {
            list = list3;
        }
        feedItemListM841clone.setItems(list2.subList(1, list.size()));
        return feedItemListM841clone;
    }

    public final boolean LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept(): ");
        sb.append(this.LJII);
        CrashlyticsWrapper.log(4, "FirstFeedSplitter", StringBuilderCache.release(sb));
        if (3 != this.LJII) {
            return true;
        }
        return false;
    }

    public C1020710cYk(C1020630cYc splitHelper) {
        Intrinsics.checkNotNullParameter(splitHelper, "splitHelper");
        this.LIZ = splitHelper;
        this.LJII = 1;
    }

    public final void LIZLLL(long j, boolean z, boolean z2) {
        long j2;
        Message messageObtainMessage = ((C0G80) this.LIZ).mHandler.obtainMessage(0);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        if (z) {
            j2 = 0;
        } else {
            j2 = j;
        }
        if (z) {
            Message message = this.LJI;
            if (message != null) {
                C0G80 c0g80 = (C0G80) this.LIZ;
                c0g80.getClass();
                QmiHandler.removeMessages2(c0g80.mHandler, 0, message.obj);
                this.LJI = null;
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_splitter_data", true);
            if (this.LIZIZ) {
                bundle.putBoolean("is_from_feed_cache", true);
            }
            messageObtainMessage.setData(bundle);
        }
        messageObtainMessage.obj = LIZ();
        Object obj = this.LIZ;
        if (!z2) {
            j = j2;
        }
        C0G80 c0g802 = (C0G80) obj;
        c0g802.getClass();
        c0g802.mHandler.sendMessageDelayed(messageObtainMessage, j);
        this.LJI = messageObtainMessage;
        CrashlyticsWrapper.log(4, "FirstFeedSplitter", "postStepTwoData(): immediate=" + z);
    }
}
