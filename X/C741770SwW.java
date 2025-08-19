package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741770SwW extends C741830Swc {
    public final TagInteractionStickerStruct getStruct() {
        return getBean();
    }

    @Override // X.C741830Swc, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.tagView.EditTagView", "com_ss_android_ugc_aweme_tag_widget_tagView_EditTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(Function1<? super TagInteractionStickerStruct, TagInteractionStickerStruct> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        setBean(block.invoke(getBean()));
        int i = getBean().type;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 8) {
                        getTypeImageView().setVisibility(8);
                    } else {
                        getTypeImageView().setImageResource(R.drawable.__res_0x7f08313c);
                        getTypeImageView().setVisibility(0);
                    }
                } else {
                    getTypeImageView().setImageResource(R.drawable.__res_0x7f083141);
                    getTypeImageView().setVisibility(0);
                }
            } else {
                getTypeImageView().setImageResource(R.drawable.__res_0x7f083140);
                getTypeImageView().setVisibility(0);
            }
        } else {
            getTypeImageView().setImageResource(R.drawable.__res_0x7f083142);
            getTypeImageView().setVisibility(0);
        }
        getTextView().setText(getBean().title);
        if (getCurOrientation() != getBean().orientation) {
            int i2 = this.f2258m;
            int i3 = this.a.orientation;
            if (i2 != i3) {
                this.f2258m = i3;
                this.d.LIZ();
                requestLayout();
                return;
            }
            return;
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C741770SwW(Context context, TagInteractionStickerStruct bean) {
        super(context, bean, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
    }
}
