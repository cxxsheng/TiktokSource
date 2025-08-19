package Y;

import X.C1676090tbo;
import X.C1676140tbt;
import X.C1676200tbz;
import X.C1676310tcA;
import X.C1676390tcI;
import X.RunnableC1676290tc8;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.photos.feed.entrance.slidesphotos.FeedPhotosOptComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AObjectS134S0300000_33 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObjectS134S0300000_33 aObjectS134S0300000_33, Object obj) {
        ((FeedPinchPresenterV2) aObjectS134S0300000_33.l0).Y((ImageView) aObjectS134S0300000_33.l1, (Bitmap) aObjectS134S0300000_33.l2);
    }

    public static final void onChanged$0(AObjectS134S0300000_33 aObjectS134S0300000_33, Object obj) {
        ((QPlayVM) aObjectS134S0300000_33.l0).c.removeObserver(aObjectS134S0300000_33);
        ((FeedPhotosOptComponent) aObjectS134S0300000_33.l1).LJLJJLL((Fragment) aObjectS134S0300000_33.l2);
    }

    public static final void onChanged$1(AObjectS134S0300000_33 aObjectS134S0300000_33, Object obj) {
        String appId;
        String mpName;
        C1676090tbo c1676090tbo;
        if (((Boolean) obj).booleanValue()) {
            C1676390tcI c1676390tcIW = ((C1676140tbt) aObjectS134S0300000_33.l0).W();
            FeedDirectPlayCardInfo feedDirectPlayCardInfo = ((C1676140tbt) aObjectS134S0300000_33.l0).d;
            if (feedDirectPlayCardInfo != null && Intrinsics.areEqual(feedDirectPlayCardInfo.isUnityNativeGame(), Boolean.TRUE)) {
                C1676140tbt c1676140tbt = (C1676140tbt) aObjectS134S0300000_33.l0;
                if (c1676140tbt.h <= 0 && c1676390tcIW != null) {
                    c1676140tbt.T(c1676390tcIW);
                    ((C1676140tbt) aObjectS134S0300000_33.l0).h++;
                    ((FeedDirectPlayCardViewModel) aObjectS134S0300000_33.l1).h.postValue(Boolean.FALSE);
                    C1676390tcI c1676390tcIW2 = ((C1676140tbt) aObjectS134S0300000_33.l0).W();
                    if (c1676390tcIW2 != null) {
                        c1676390tcIW2.LIZJ();
                    }
                    C1676200tbz c1676200tbzV = ((C1676140tbt) aObjectS134S0300000_33.l0).V();
                    if ((c1676200tbzV != null && c1676200tbzV.LIZIZ()) || (c1676090tbo = ((C1676140tbt) aObjectS134S0300000_33.l0).b) == null) {
                        return;
                    }
                    c1676090tbo.LIZ(true);
                    return;
                }
            }
            FeedDirectPlayCardInfo feedDirectPlayCardInfo2 = ((C1676140tbt) aObjectS134S0300000_33.l0).d;
            if (feedDirectPlayCardInfo2 == null || (appId = feedDirectPlayCardInfo2.getAppId()) == null) {
                return;
            }
            C1676140tbt c1676140tbt2 = (C1676140tbt) aObjectS134S0300000_33.l0;
            Fragment fragment = (Fragment) aObjectS134S0300000_33.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observe get blankDetect, appId: ");
            sb.append(appId);
            C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            FeedDirectPlayCardInfo feedDirectPlayCardInfo3 = c1676140tbt2.d;
            if (feedDirectPlayCardInfo3 == null || (mpName = feedDirectPlayCardInfo3.getMpName()) == null) {
                mpName = "";
            }
            sb2.append(mpName);
            sb2.append("加载失败，已为你自动播放下一条视频");
            DmtToast.makeNeutralToast(fragment.getContext(), StringBuilderCache.release(sb2)).show();
            ThreadUtils.LIZIZ(new RunnableC1676290tc8(c1676140tbt2.videoItemParams.mFeedContext, appId, "blank"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$3(Y.AObjectS134S0300000_33 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS134S0300000_33.onChanged$3(Y.AObjectS134S0300000_33, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$4(Y.AObjectS134S0300000_33 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS134S0300000_33.onChanged$4(Y.AObjectS134S0300000_33, java.lang.Object):void");
    }

    public AObjectS134S0300000_33(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
