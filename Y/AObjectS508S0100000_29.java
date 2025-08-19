package Y;

import X.C1351240l9r;
import X.C1362400lRr;
import X.C1381430lwY;
import X.C1405240mYx;
import X.C1405800mZr;
import X.C20234613zh;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezdatanode.state.DataNodeState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class AObjectS508S0100000_29 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        return ((C1351240l9r) aObjectS508S0100000_29.l0).q;
    }

    public static final Object invoke$13(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        throw ((NullPointerException) aObjectS508S0100000_29.l0);
    }

    public static final Object invoke$14(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        throw ((NullPointerException) aObjectS508S0100000_29.l0);
    }

    public static final Object invoke$1(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        C1351240l9r c1351240l9r = (C1351240l9r) aObjectS508S0100000_29.l0;
        int i = C1351240l9r.S;
        return c1351240l9r.getCurrentAweme();
    }

    public static final Object invoke$2(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        C1351240l9r c1351240l9r = (C1351240l9r) aObjectS508S0100000_29.l0;
        int i = C1351240l9r.S;
        return c1351240l9r.getEnterFrom();
    }

    public static final Object invoke$5(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        ((C1362400lRr) aObjectS508S0100000_29.l0).LIZ(true);
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        IllegalArgumentException illegalArgumentException = (IllegalArgumentException) aObjectS508S0100000_29.l0;
        int i = VerticalViewPager.K4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerticalViewPageronTouchEvent->");
        sb.append(illegalArgumentException);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$11(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        IllegalStateException illegalStateException = (IllegalStateException) aObjectS508S0100000_29.l0;
        int i = VerticalViewPager.K4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerticalViewPageronTouchEvent->");
        sb.append(illegalStateException);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$12(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        Exception exc = (Exception) aObjectS508S0100000_29.l0;
        int i = VerticalViewPager.K4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerticalViewPager draw error->");
        sb.append(exc);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$3(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        C1381430lwY c1381430lwY = ((Face2FaceAddFriendActivity) aObjectS508S0100000_29.l0).b;
        if (c1381430lwY == null) {
            return null;
        }
        return c1381430lwY.d.getValue();
    }

    public static final Object invoke$6(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        boolean z;
        if (((C1405800mZr) aObjectS508S0100000_29.l0).LIZJ == DataNodeState.IDLE) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$7(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        boolean z;
        if (((C1405800mZr) aObjectS508S0100000_29.l0).LIZJ == DataNodeState.LOADING) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$8(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        Exception exc = (Exception) aObjectS508S0100000_29.l0;
        int i = VerticalViewPager.K4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerticalViewPagercompleteScroll try fix->");
        sb.append(exc);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$9(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        Drawable drawable = (Drawable) aObjectS508S0100000_29.l0;
        int i = VerticalViewPager.K4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerticalViewPagersetPageMarginDrawable:");
        sb.append(drawable);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$4(AObjectS508S0100000_29 aObjectS508S0100000_29) {
        int i;
        C1405240mYx c1405240mYx;
        IFeedViewHolder curFeedViewHolder = ((C20234613zh) aObjectS508S0100000_29.l0).getCurFeedViewHolder();
        if ((curFeedViewHolder instanceof VideoViewHolder) && (c1405240mYx = (C1405240mYx) curFeedViewHolder.getDelegateP(C1405240mYx.class)) != null) {
            int[] iArr = new int[2];
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1405240mYx.LIZ, R.id.be5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
            }
            i = iArr[1];
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public AObjectS508S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
