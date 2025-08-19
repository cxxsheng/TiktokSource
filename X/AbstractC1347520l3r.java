package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0l3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1347520l3r extends FrameLayout {
    public Aweme a;
    public String b;
    public JSONObject c;
    public boolean d;
    public int e;
    public C1318760kJT f;
    public String g;
    public Fragment h;
    public int i;
    public boolean j;
    public boolean k;

    public static /* synthetic */ void getMAwemeFromPage$annotations() {
    }

    public abstract void LIZIZ();

    public abstract void LIZJ(C1318760kJT c1318760kJT);

    public abstract int getLayout();

    public final Aweme getMAweme() {
        return this.a;
    }

    public final int getMAwemeFromPage() {
        return this.i;
    }

    public final C1318760kJT getMDataCenter() {
        return this.f;
    }

    public final String getMEnterMethodValue() {
        return this.g;
    }

    public final String getMEventType() {
        return this.b;
    }

    public final Fragment getMFragment() {
        return this.h;
    }

    public final boolean getMIsFromPostList() {
        return this.j;
    }

    public final boolean getMIsMyProfile() {
        return this.d;
    }

    public final boolean getMIsStoryListPlayer() {
        return this.k;
    }

    public final int getMPageType() {
        return this.e;
    }

    public final JSONObject getMRequestId() {
        return this.c;
    }

    public final void setMAweme(Aweme aweme) {
        this.a = aweme;
    }

    public final void setMAwemeFromPage(int i) {
        this.i = i;
    }

    public final void setMDataCenter(C1318760kJT c1318760kJT) {
        this.f = c1318760kJT;
    }

    public final void setMFragment(Fragment fragment) {
        this.h = fragment;
    }

    public final void setMIsFromPostList(boolean z) {
        this.j = z;
    }

    public final void setMIsMyProfile(boolean z) {
        this.d = z;
    }

    public final void setMIsStoryListPlayer(boolean z) {
        this.k = z;
    }

    public final void setMPageType(int i) {
        this.e = i;
    }

    public final void setMRequestId(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public final void setMEnterMethodValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public final void setMEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setDataCenter(C1318760kJT c1318760kJT) {
        if (c1318760kJT == null) {
            return;
        }
        this.f = c1318760kJT;
        LIZJ(c1318760kJT);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.BaseVideoItemLayout", "com_ss_android_ugc_aweme_interaction_barrage_widget_BaseVideoItemLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZ(VideoItemParams videoItemParams) {
        if (videoItemParams != null) {
            this.a = videoItemParams.getAweme();
            this.e = videoItemParams.getPageType();
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            this.b = eventType;
            this.c = videoItemParams.LJJIJIIJIL();
            this.d = videoItemParams.LJJJJZ();
            String strLJIJI = videoItemParams.LJIJI();
            Intrinsics.checkNotNullExpressionValue(strLJIJI, "getEnterMethodValue(...)");
            this.g = strLJIJI;
            this.h = videoItemParams.fragment;
            this.i = videoItemParams.LJI();
            this.j = videoItemParams.isFromPostList;
            this.k = videoItemParams.LJJJLL();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC1347520l3r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1347520l3r(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "";
        this.g = "click";
        LayoutInflater.from(getContext()).inflate(getLayout(), this);
        LIZIZ();
    }
}
