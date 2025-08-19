package com.bytedance.android.live.lynx.ui;

import Y.AUListenerS221S0100000_37;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.live.lynx.ui.LynxLottieView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class LynxLottieView extends LynxUI<LottieAnimationView> implements ImageAssetDelegate {
    public boolean a;
    public boolean b;
    public boolean c;
    public Set<String> d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public long k;
    public String l;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onDetach() {
        super.onDetach();
        ((LottieAnimationView) this.mView).removeAllAnimatorListeners();
        ((LottieAnimationView) this.mView).removeAllUpdateListeners();
        ((LottieAnimationView) this.mView).cancelAnimation();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.b && !this.c && !this.i) {
            ((LottieAnimationView) this.mView).playAnimation();
        }
        this.i = false;
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public final void setAutoPlay(boolean z) {
        this.b = z;
    }

    @LynxProp(defaultBoolean = true, name = "keeplastframe")
    public final void setKeepLastFrame(boolean z) {
        this.a = z;
    }

    @LynxProp(name = "progress")
    public final void setProgress(float f) {
        ((LottieAnimationView) this.mView).setProgress(f);
    }

    @LynxProp(name = "speed")
    public final void setSpeed(float f) {
        ((LottieAnimationView) this.mView).setSpeed(f);
    }

    @LynxProp(defaultInt = 0, name = "startframe")
    public final void setStartFrame(int i) {
        ((LottieAnimationView) this.mView).setMinFrame(i);
    }

    @LynxProp(defaultInt = 6, name = "rate")
    public final void setUpdateRate(int i) {
        if (i <= 0) {
            return;
        }
        this.e = i;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        Set<String> setKeySet;
        super.setEvents(map);
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        this.d = setKeySet;
    }

    @LynxProp(defaultInt = -1, name = "repetcount")
    public final void setRepeat(int i) {
        if (i < 0) {
            i = -1;
        }
        ((LottieAnimationView) this.mView).setRepeatCount(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxLottieView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = true;
        this.e = 6;
        this.g = -1;
        this.j = -1;
        this.k = -1L;
    }

    @LynxProp(defaultInt = -1, name = "endframe")
    public final void setEndFrame(int i) {
        if (i < 0) {
            ((LottieAnimationView) this.mView).setMaxFrame(UserPublishActiveness.INVALID_VALUE);
        }
        ((LottieAnimationView) this.mView).setMaxFrame(i);
    }

    @LynxProp(defaultBoolean = false, name = "loop")
    public final void setLoop(boolean z) {
        if (z) {
            ((LottieAnimationView) this.mView).setRepeatCount(-1);
        } else {
            ((LottieAnimationView) this.mView).setRepeatCount(0);
        }
    }

    @LynxProp(defaultBoolean = false, name = "play")
    public final void setPlay(boolean z) {
        if (z) {
            this.i = true;
            this.c = false;
        } else {
            ((LottieAnimationView) this.mView).cancelAnimation();
            this.c = true;
        }
    }

    public final void setSrcUrl(String str) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0) {
            String strSubstring = str.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.l = strSubstring;
            ((LottieAnimationView) this.mView).setImageAssetDelegate(this);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        lottieAnimationView.useHardwareAcceleration(true);
        lottieAnimationView.enableMergePathsForKitKatAndAbove(true);
        lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0zY9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                int frame;
                float durationFrames;
                Intrinsics.checkNotNullParameter(animation, "animation");
                LynxLottieView lynxLottieView = this.a;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) lynxLottieView.mView;
                if (lottieAnimationView2 != null) {
                    frame = lottieAnimationView2.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = ((LottieAnimationView) this.a.mView).getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                lynxLottieView.LIZ(frame, (int) durationFrames, this.a.h, "cancel");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                int frame;
                float durationFrames;
                Intrinsics.checkNotNullParameter(animation, "animation");
                LynxLottieView lynxLottieView = this.a;
                lynxLottieView.h++;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) lynxLottieView.mView;
                if (lottieAnimationView2 != null) {
                    frame = lottieAnimationView2.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = ((LottieAnimationView) this.a.mView).getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                lynxLottieView.LIZ(frame, (int) durationFrames, this.a.h, "repeat");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                float durationFrames;
                Intrinsics.checkNotNullParameter(animation, "animation");
                LynxLottieView lynxLottieView = this.a;
                int frame = 0;
                lynxLottieView.h = 0;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) lynxLottieView.mView;
                if (lottieAnimationView2 != null) {
                    frame = lottieAnimationView2.getFrame();
                }
                LottieComposition composition = ((LottieAnimationView) this.a.mView).getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                lynxLottieView.LIZ(frame, (int) durationFrames, this.a.h, "start");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int frame;
                float durationFrames;
                float minFrame;
                Intrinsics.checkNotNullParameter(animation, "animation");
                LynxLottieView lynxLottieView = this.a;
                T t2 = lynxLottieView.mView;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) t2;
                if (lottieAnimationView2 != null) {
                    LottieAnimationView lottieAnimationView3 = (LottieAnimationView) t2;
                    if (lynxLottieView.a) {
                        minFrame = lottieAnimationView3.getMaxFrame();
                    } else {
                        minFrame = lottieAnimationView3.getMinFrame();
                    }
                    lottieAnimationView2.setFrame((int) minFrame);
                }
                LynxLottieView lynxLottieView2 = this.a;
                LottieAnimationView lottieAnimationView4 = (LottieAnimationView) lynxLottieView2.mView;
                if (lottieAnimationView4 != null) {
                    frame = lottieAnimationView4.getFrame();
                } else {
                    frame = 0;
                }
                LottieComposition composition = ((LottieAnimationView) this.a.mView).getComposition();
                if (composition != null) {
                    durationFrames = composition.getDurationFrames();
                } else {
                    durationFrames = 0.0f;
                }
                lynxLottieView2.LIZ(frame, (int) durationFrames, this.a.h, "completion");
            }
        });
        lottieAnimationView.addAnimatorUpdateListener(new AUListenerS221S0100000_37(this, 0));
        try {
            Field declaredField = LottieAnimationView.class.getDeclaredField("autoPlay");
            declaredField.setAccessible(true);
            declaredField.set(lottieAnimationView, Boolean.TRUE);
            return lottieAnimationView;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.lyn24", "cv", "java/lang/Exception", ProfileManager.VERSION);
            return lottieAnimationView;
        }
    }

    @LynxProp(name = "json")
    public final void setJson(String str) {
        if (str != null && str.length() != 0) {
            ((LottieAnimationView) this.mView).setAnimationFromJson(str, null);
            if (!this.c && this.b) {
                ((LottieAnimationView) this.mView).playAnimation();
            } else {
                ((LottieAnimationView) this.mView).cancelAnimation();
            }
            this.c = false;
            this.b = true;
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        ImageView.ScaleType scaleType;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        if (Intrinsics.areEqual(objectFit, "cover")) {
            scaleType = ImageView.ScaleType.CENTER_CROP;
        } else if (Intrinsics.areEqual(objectFit, "contain")) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        } else {
            scaleType = ImageView.ScaleType.CENTER;
        }
        ((ImageView) this.mView).setScaleType(scaleType);
    }

    @LynxProp(name = "playstatus")
    public final void setPlay(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual("play", status)) {
            ((LottieAnimationView) this.mView).playAnimation();
            this.i = true;
            this.c = false;
        } else {
            if (!Intrinsics.areEqual("pause", status)) {
                return;
            }
            ((LottieAnimationView) this.mView).cancelAnimation();
            this.c = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0vjj] */
    @Override // com.airbnb.lottie.ImageAssetDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap fetchBitmap(com.airbnb.lottie.LottieImageAsset r12) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.ui.LynxLottieView.fetchBitmap(com.airbnb.lottie.LottieImageAsset):android.graphics.Bitmap");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:5:0x0011, B:7:0x001b, B:9:0x0025, B:13:0x0031, B:26:0x006d, B:28:0x0073, B:29:0x0076, B:16:0x003a, B:34:0x008b, B:37:0x0092, B:43:0x00a2, B:44:0x00a9, B:46:0x00b2, B:47:0x00d9, B:19:0x0043, B:21:0x004b, B:23:0x0064, B:31:0x0082, B:49:0x00e1), top: B:54:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092 A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:5:0x0011, B:7:0x001b, B:9:0x0025, B:13:0x0031, B:26:0x006d, B:28:0x0073, B:29:0x0076, B:16:0x003a, B:34:0x008b, B:37:0x0092, B:43:0x00a2, B:44:0x00a9, B:46:0x00b2, B:47:0x00d9, B:19:0x0043, B:21:0x004b, B:23:0x0064, B:31:0x0082, B:49:0x00e1), top: B:54:0x0011 }] */
    @com.lynx.tasm.behavior.LynxProp(name = "src")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSrc(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.ui.LynxLottieView.setSrc(java.lang.String):void");
    }

    public final void LIZ(final int i, final int i2, final int i3, final String str) {
        LynxContext lynxContext;
        EventEmitter eventEmitter;
        Set<String> set = this.d;
        if (set != null && set.contains(str) && (lynxContext = getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            final int sign = getSign();
            eventEmitter.sendCustomEvent(new LynxCustomEvent(str, sign) { // from class: X.0amA
                @Override // com.lynx.tasm.event.LynxCustomEvent
                public final Map<String, Object> eventParams() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i4 = i;
                    int i5 = i2;
                    int i6 = i3;
                    linkedHashMap.put("current", Integer.valueOf(i4));
                    linkedHashMap.put("total", Integer.valueOf(i5));
                    linkedHashMap.put("loopIndex", Integer.valueOf(i6));
                    return linkedHashMap;
                }
            });
        }
    }
}
