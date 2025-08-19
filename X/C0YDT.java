package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDT, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDT extends AndroidView implements C0YD4 {
    public int a;
    public int b;
    public String c;
    public int d;
    public String e;
    public boolean f;
    public int g;
    public int h;

    @Override // X.C0YD4
    public boolean getEnableMagnifyTransition() {
        return this.f;
    }

    @Override // X.C0YD4
    public int getMAwemeIndex() {
        return this.h;
    }

    private final C0YD9 getVirtualItemCenter() {
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (topActivity instanceof IMainActivity) && NewHubbleHomePageSearchPlan.LIZ()) {
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of((FragmentActivity) topActivity);
            if (viewModelProviderOf != null) {
                return (C0YD7) viewModelProviderOf.get(C0YD7.class);
            }
            return null;
        }
        InterfaceC1181330gjo interfaceC1181330gjoLIZ = SearchResultActivityStack.LIZ();
        if (interfaceC1181330gjoLIZ != null) {
            return interfaceC1181330gjoLIZ.C1();
        }
        return null;
    }

    public final void getAwemeId() {
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        if (this.c.length() > 0) {
            return;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        String aid = null;
        if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null && this.b != -1 && getMAwemeIndex() < awemeList.size()) {
            Aweme aweme = awemeList.get(getMAwemeIndex());
            if (aweme != null) {
                aid = aweme.getAid();
            }
            this.c = String.valueOf(aid);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.C0YD4
    public int getItemOffset() {
        int top = getTop();
        int i = this.g;
        int height = getHeight();
        int i2 = i - top;
        int screenHeight = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        String str = this.e;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    this.a = ((this.d + ((screenHeight - height) / 2)) + i2) - (height / 2);
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    this.a = -1;
                    break;
                }
                break;
            case 50359046:
                if (str.equals("leading")) {
                    this.a = i2 - this.d;
                    break;
                }
                break;
            case 1276059676:
                if (str.equals("trailing")) {
                    this.a = i2 - (this.d + height);
                    break;
                }
                break;
        }
        return this.a;
    }

    public final void setAnchorIndex(int i) {
        setMAwemeIndex(i);
    }

    public final void setAnchorMargin(int i) {
        this.d = i;
    }

    public final void setEnableMagnifyTransition(boolean z) {
        this.f = z;
    }

    public void setMAwemeIndex(int i) {
        this.h = i;
    }

    public final void setRootHeight(int i) {
        this.g = i;
    }

    public final void setAnchorType(String anchorType) {
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        this.e = anchorType;
    }

    public final void setAwemeId(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.c = awemeId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YDT(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.c = "";
        this.e = "none";
        this.f = true;
        this.h = -1;
    }

    public final void setSessionId(int i) {
        this.b = i;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.virtualitem.SearchVirtualItemForLynx", "com_ss_android_ugc_aweme_xsearch_virtualitem_SearchVirtualItemForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i, int i2, int i3) {
        C0YD0 c0yd0LIZIZ;
        Set<WeakReference<View>> set;
        if (getTop() == i && i2 == this.g && i3 == getHeight()) {
            return;
        }
        if (getMAwemeIndex() != -1 && this.a >= 0 && !Intrinsics.areEqual(this.e, "none")) {
            getAwemeId();
            C0YD9 virtualItemCenter = getVirtualItemCenter();
            if (virtualItemCenter != null) {
                virtualItemCenter.pj0(getMAwemeIndex(), new C0YD8(this.a, this.b, new WeakReference(this)), this.c);
            }
        }
        if (this.f && (c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b)) != null && (set = c0yd0LIZIZ.LJFF) != null) {
            set.add(new WeakReference<>(this));
        }
    }
}
