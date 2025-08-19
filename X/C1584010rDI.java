package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0rDI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584010rDI extends ConstraintLayout implements InterfaceC1583770rCu {
    public RecyclerView a;
    public C1583860rD3 b;
    public RtlViewPagerShower c;
    public InterfaceC1584070rDO d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    private int getLayoutResource() {
        return R.layout.__res_0x7f0d422a;
    }

    @Override // X.InterfaceC1583770rCu
    public final void LLIZLLLIL(IActivityEmoji iActivityEmoji) {
    }

    @Override // X.InterfaceC1583770rCu
    public final /* synthetic */ void LLJLILLLLZIIL(FusionEmoji fusionEmoji) {
    }

    public void setOnEmojiSelectListener(InterfaceC1584070rDO interfaceC1584070rDO) {
        this.d = interfaceC1584070rDO;
    }

    public C1584010rDI(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(getLayoutResource(), this);
    }

    public final void D1(int i) {
        int i2 = i / this.j;
        if (i2 >= 0 && i2 < this.g) {
            this.e = i2;
            this.c.LIZIZ(i2);
        }
    }

    @Override // X.InterfaceC1583770rCu
    public final void H0(BaseEmoji baseEmoji) {
        if (baseEmoji != null && this.d != null) {
            if (baseEmoji.getIconId() == R.drawable.__res_0x7f086779) {
                this.d.LIZ();
            } else {
                this.d.LIZIZ(baseEmoji);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.EmojiSelectPanel", "com_bytedance_android_livesdk_widget_EmojiSelectPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
