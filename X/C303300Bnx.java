package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.DSConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Date;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Bnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303300Bnx extends LiveRecyclableWidget implements Observer<KVData> {
    public HSImageView a;
    public RoomContext b;
    public boolean c;
    public AnimatorSet d;
    public boolean e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4121;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final HSImageView Ig() {
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            return hSImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animImage");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet2 = this.d;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewFindViewById = findViewById(R.id.lkp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewFindViewById;
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.a = hSImageView;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        AnimatorSet animatorSet;
        KVData kVData = (KVData) obj;
        Object obj2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_end_live")) {
            Object data = kVData.getData();
            if (data instanceof Boolean) {
                obj2 = data;
            }
            Boolean bool = (Boolean) obj2;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                this.c = zBooleanValue;
                if (zBooleanValue && (animatorSet = this.d) != null) {
                    animatorSet.end();
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean zBooleanValue;
        String str;
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderWith;
        long duration;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOn1;
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        this.b = roomContextLIZLLL;
        if (roomContextLIZLLL != null && (interfaceC1162204ZtOn1 = roomContextLIZLLL.On1()) != null) {
            zBooleanValue = interfaceC1162204ZtOn1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.e = zBooleanValue;
        RoomContext roomContext = this.b;
        if (roomContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContext.S6.LIZ(roomContext, MiddlewareRoomContext.z8[220])) != null) {
            str = (String) interfaceC1162304Zu.getValue();
        } else {
            str = null;
        }
        this.dataCenter.observe("cmd_end_live", this);
        Object obj = this.dataCenter.get("cmd_end_live", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.c = ((Boolean) obj).booleanValue();
        if (this.e && !TextUtils.isEmpty(str) && !this.c) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_INSIDE);
            c1615680s2NLJIIJJI.LJII(str);
            c1615680s2NLJIIJJI.LJFF(Ig());
            float fLIZJ = C1621630sBy.LIZJ(126.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(Ig(), "translationY", fLIZJ, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(600L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(Ig(), "alpha", 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            objectAnimatorOfFloat2.setDuration(600L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(Ig(), "translationY", 0.0f, -fLIZJ);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
            objectAnimatorOfFloat3.setDuration(600L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(Ig(), "alpha", 1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
            objectAnimatorOfFloat4.setDuration(600L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.d = animatorSet;
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            AnimatorSet animatorSet2 = this.d;
            if (animatorSet2 != null && (builderPlay = animatorSet2.play(objectAnimatorOfFloat3)) != null && (builderWith = builderPlay.with(objectAnimatorOfFloat4)) != null) {
                DSConfig dSConfig = C303320Bnz.LIZ;
                if (dSConfig != null) {
                    duration = dSConfig.getDuration();
                } else {
                    duration = PageSessionHandleDelay.DEFAULT;
                }
                builderWith.after(duration + 600);
            }
            AnimatorSet animatorSet3 = this.d;
            if (animatorSet3 != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0Bny
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C303300Bnx c303300Bnx = this.a;
                        if (c303300Bnx.c) {
                            animation.end();
                            return;
                        }
                        c303300Bnx.getClass();
                        HashMap map = new HashMap();
                        map.put("channel_type", "room_enter");
                        C2359291HGy.LIZLLL().sendLog("livesdk_consumer_assistant_animation_show", map, C274780Aj3.class, Room.class);
                        View view2 = this.a.contentView;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOn12;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view2 = this.a.contentView;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        RoomContext roomContext2 = this.a.b;
                        if (roomContext2 != null && (interfaceC1162204ZtOn12 = roomContext2.On1()) != null) {
                            interfaceC1162204ZtOn12.setValue(Boolean.FALSE);
                        }
                        DataCenter dataCenter = this.a.dataCenter;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("data_enter_room_guide_anim_finish", Boolean.TRUE);
                        }
                        String str2 = C303320Bnz.LIZIZ.format(new Date());
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        SPHelper.getEditor().putInt(str2, SPHelper.getSp().getInt(str2, 0) + 1).apply();
                    }
                });
            }
            AnimatorSet animatorSet4 = this.d;
            if (animatorSet4 != null) {
                animatorSet4.setStartDelay(300L);
            }
            AnimatorSet animatorSet5 = this.d;
            if (animatorSet5 != null) {
                animatorSet5.start();
            }
        }
    }
}
