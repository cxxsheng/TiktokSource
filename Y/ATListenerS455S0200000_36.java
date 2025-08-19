package Y;

import X.AbstractC1840380xsn;
import X.AbstractC1842920xwt;
import X.AbstractC1858830yMY;
import X.C1830220xcP;
import X.C579300Mh3;
import X.C579310Mh4;
import X.InterfaceC1830260xcT;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.sdk.module.session.InteractiveNoticeViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.SearchHeadListViewV2;
import com.ss.android.ugc.aweme.im.sdk.searchshare.view.SearchShareHeadView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ATListenerS455S0200000_36 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS455S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS455S0200000_36 aTListenerS455S0200000_36, View view, MotionEvent motionEvent) {
        Activity activity;
        Window window;
        Context context = (Context) aTListenerS455S0200000_36.l0;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && (window = activity.getWindow()) != null && motionEvent != null && motionEvent.getAction() == 0) {
            C1830220xcP c1830220xcP = (C1830220xcP) aTListenerS455S0200000_36.l1;
            InterfaceC1830260xcT listener = c1830220xcP.getListener();
            if (listener != null) {
                listener.LIZLLL();
            }
            window.setSoftInputMode(c1830220xcP.getSoftInputMode());
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS455S0200000_36 aTListenerS455S0200000_36, View view, MotionEvent motionEvent) {
        Activity activity;
        Window window;
        Context context = (Context) aTListenerS455S0200000_36.l0;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && (window = activity.getWindow()) != null && motionEvent != null && motionEvent.getAction() == 0) {
            SearchHeadListViewV2 searchHeadListViewV2 = (SearchHeadListViewV2) aTListenerS455S0200000_36.l1;
            window.setSoftInputMode(searchHeadListViewV2.getSoftInputMode());
            AbstractC1840380xsn<?> abstractC1840380xsn = searchHeadListViewV2.g;
            if (abstractC1840380xsn != null) {
                abstractC1840380xsn.pl1();
            }
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS455S0200000_36 aTListenerS455S0200000_36, View view, MotionEvent motionEvent) {
        AbstractC1858830yMY abstractC1858830yMY = (AbstractC1858830yMY) aTListenerS455S0200000_36.l0;
        AtomicBoolean atomicBoolean = (AtomicBoolean) aTListenerS455S0200000_36.l1;
        abstractC1858830yMY.getClass();
        if (motionEvent.getAction() == 0) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            C579300Mh3 c579300Mh3 = C579310Mh4.LIZJ;
            AvatarImageView avatarImageView = abstractC1858830yMY.e;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            c579300Mh3.getClass();
            if (C579300Mh3.LIZIZ(avatarImageView, rawX, rawY, x, y, null)) {
                atomicBoolean.set(true);
            } else {
                atomicBoolean.set(false);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS455S0200000_36 aTListenerS455S0200000_36, View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            int rawX = (int) event.getRawX();
            int rawY = (int) event.getRawY();
            C579300Mh3 c579300Mh3 = C579310Mh4.LIZJ;
            AvatarImageView avatarImageViewI2 = ((InteractiveNoticeViewHolder) aTListenerS455S0200000_36.l0).i2();
            float x = event.getX();
            float y = event.getY();
            c579300Mh3.getClass();
            if (C579300Mh3.LIZIZ(avatarImageViewI2, rawX, rawY, x, y, null)) {
                ((AtomicBoolean) aTListenerS455S0200000_36.l1).set(true);
            } else {
                ((AtomicBoolean) aTListenerS455S0200000_36.l1).set(false);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS455S0200000_36 aTListenerS455S0200000_36, View view, MotionEvent motionEvent) {
        Activity activity;
        AbstractC1842920xwt<?> abstractC1842920xwt = ((SearchShareHeadView) aTListenerS455S0200000_36.l0).f;
        if (abstractC1842920xwt != null) {
            abstractC1842920xwt.l.setValue(Boolean.TRUE);
        }
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        Window window = null;
        if (IMIncentiveMangoControlSettings.LIZ().LIZJ()) {
            Activity activityLIZIZ = IMExtensionsKt.LIZIZ((Context) aTListenerS455S0200000_36.l1);
            if (activityLIZIZ != null) {
                window = activityLIZIZ.getWindow();
            }
        } else {
            Context context = (Context) aTListenerS455S0200000_36.l1;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                window = activity.getWindow();
            }
        }
        if (window != null && motionEvent != null && motionEvent.getAction() == 0) {
            SearchShareHeadView searchShareHeadView = (SearchShareHeadView) aTListenerS455S0200000_36.l0;
            window.setSoftInputMode(searchShareHeadView.getSoftInputMode());
            AbstractC1842920xwt<?> abstractC1842920xwt2 = searchShareHeadView.f;
            if (abstractC1842920xwt2 != null) {
                abstractC1842920xwt2.q.setValue(Boolean.TRUE);
            }
        }
        return false;
    }
}
