package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import defpackage.v2;
import org.json.JSONObject;

/* renamed from: X.16L2, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16L2 extends LinearLayout {
    public TextView a;
    public TextView b;
    public Context c;
    public Aweme d;
    public String e;
    public Activity f;
    public JSONObject g;
    public int h;
    public boolean i;
    public String j;

    public void setPoiTagVisible(boolean z) {
    }

    private OpenPlatformAnchorExtra getAnchorExtra() {
        return LIZ(this.d);
    }

    public String getOpenPlatformIcon() {
        Aweme aweme = this.d;
        if (aweme == null || aweme.getAnchorInfo() == null || this.d.getAnchorInfo().getType() == null || this.d.getAnchorInfo().getType().intValue() != 15 || this.d.getAnchorInfo().getExtra() == null || getAnchorExtra() == null || getAnchorExtra().getAnchorInfo() == null || getAnchorExtra().getAnchorInfo().getIcon() == null) {
            return null;
        }
        return getAnchorExtra().getAnchorInfo().getIcon();
    }

    public String getOpenPlatformName() {
        Aweme aweme = this.d;
        if (aweme == null || aweme.getAnchorInfo() == null || this.d.getAnchorInfo().getType() == null || this.d.getAnchorInfo().getType().intValue() != 15 || this.d.getAnchorInfo().getExtra() == null || getAnchorExtra() == null || getAnchorExtra().getAnchorInfo() == null || getAnchorExtra().getAnchorInfo().getName() == null) {
            return null;
        }
        return getAnchorExtra().getAnchorInfo().getName();
    }

    public void setFollowPageType(String str) {
        this.j = str;
    }

    public void setPageType(int i) {
        this.h = i;
    }

    public void setRequestId(JSONObject jSONObject) {
        this.g = jSONObject;
    }

    public static OpenPlatformAnchorExtra LIZ(Aweme aweme) {
        try {
            return (OpenPlatformAnchorExtra) new Gson().fromJson(aweme.getAnchorInfo().getExtra(), OpenPlatformAnchorExtra.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.AbstractFeedTagLayout", "getAnchorExtra", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.AbstractFeedTagLayout", "com_ss_android_ugc_aweme_base_ui_AbstractFeedTagLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean LIZIZ(Aweme aweme) {
        OpenPlatformAnchorExtra openPlatformAnchorExtraLIZ;
        if (aweme == null || aweme.getAnchorInfo() == null || aweme.getAnchorInfo().getType() == null || aweme.getAnchorInfo().getType().intValue() != 15 || aweme.getAnchorInfo().getExtra() == null || (openPlatformAnchorExtraLIZ = LIZ(aweme)) == null || openPlatformAnchorExtraLIZ.getAnchorInfo() == null) {
            return false;
        }
        return !TextUtils.isEmpty(openPlatformAnchorExtraLIZ.getAnchorInfo().getName());
    }

    public C16L2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = "list";
    }

    public C16L2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = "list";
    }
}
