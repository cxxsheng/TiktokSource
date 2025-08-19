package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvComponentEmptyView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    private final ConstraintLayout getKtvComponentInfoContainer() {
        return (ConstraintLayout) this.a.getValue();
    }

    private final LinearLayout getKtvComponentSingInfoContainer() {
        return (LinearLayout) this.e.getValue();
    }

    private final LinearLayout getKtvComponentSingInfoHintContainer() {
        return (LinearLayout) this.b.getValue();
    }

    private final TextView getKtvComponentSingInfoHintName() {
        return (TextView) this.c.getValue();
    }

    private final TextView getKtvComponentSingInfoHintSinger() {
        return (TextView) this.d.getValue();
    }

    private final HSImageView getKtvComponentSingerAvatar() {
        return (HSImageView) this.f.getValue();
    }

    private final TextView getKtvComponentSingerInfoHint() {
        return (TextView) this.g.getValue();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.singer.KtvComponentEmptyView", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_singer_KtvComponentEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(KtvMusic ktvMusic) {
        if (ktvMusic == null) {
            return;
        }
        LinearLayout ktvComponentSingInfoContainer = getKtvComponentSingInfoContainer();
        if (ktvComponentSingInfoContainer != null) {
            UtilityKotlinExtentionsKt.LJIJI(ktvComponentSingInfoContainer);
        }
        LinearLayout ktvComponentSingInfoHintContainer = getKtvComponentSingInfoHintContainer();
        if (ktvComponentSingInfoHintContainer != null) {
            UtilityKotlinExtentionsKt.LJIL(ktvComponentSingInfoHintContainer);
        }
        String strLJIJJ = ktvMusic.LJIJJ();
        String strRelease = "";
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        String strLJIIJ = ktvMusic.LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        ConstraintLayout ktvComponentInfoContainer = getKtvComponentInfoContainer();
        if (ktvComponentInfoContainer != null) {
            UtilityKotlinExtentionsKt.LJIL(ktvComponentInfoContainer);
            ktvComponentInfoContainer.setBackground(null);
        }
        TextView ktvComponentSingInfoHintName = getKtvComponentSingInfoHintName();
        if (ktvComponentSingInfoHintName != null) {
            UtilityKotlinExtentionsKt.LJIL(ktvComponentSingInfoHintName);
            ktvComponentSingInfoHintName.setText(strLJIJJ);
        }
        TextView ktvComponentSingInfoHintSinger = getKtvComponentSingInfoHintSinger();
        if (ktvComponentSingInfoHintSinger != null) {
            UtilityKotlinExtentionsKt.LJIL(ktvComponentSingInfoHintSinger);
            if (strLJIIJ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" -");
                sb.append(LIZ(10, strLJIIJ));
                strRelease = StringBuilderCache.release(sb);
            }
            ktvComponentSingInfoHintSinger.setText(strRelease);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.livesdk.message.model.KtvMusic r17) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentEmptyView.LIZLLL(com.bytedance.android.livesdk.message.model.KtvMusic):void");
    }

    public static String LIZ(int i, String str) {
        if (str.length() > i) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvComponentEmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d3d61, this);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 470));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 472));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 473));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 474));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 471));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 475));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 476));
    }

    public final void LIZJ(int i, IImageModel iImageModel, int i2, float f, String str) {
        LinearLayout ktvComponentSingInfoContainer = getKtvComponentSingInfoContainer();
        if (ktvComponentSingInfoContainer != null) {
            ktvComponentSingInfoContainer.setBackground(null);
            ktvComponentSingInfoContainer.setBackgroundResource(i);
            HSImageView ktvComponentSingerAvatar = getKtvComponentSingerAvatar();
            if (ktvComponentSingerAvatar != null) {
                UtilityKotlinExtentionsKt.LJIL(ktvComponentSingerAvatar);
                if (iImageModel != null) {
                    ImageLoader.LJFF(ktvComponentSingerAvatar, iImageModel);
                } else {
                    LiveImageUtils.LJIIJJI(ktvComponentSingerAvatar, i2);
                }
            }
            TextView ktvComponentSingerInfoHint = getKtvComponentSingerInfoHint();
            if (ktvComponentSingerInfoHint != null) {
                UtilityKotlinExtentionsKt.LJIL(ktvComponentSingerInfoHint);
                ktvComponentSingerInfoHint.setTextSize(f);
                ktvComponentSingerInfoHint.setText(str);
            }
        }
    }
}
